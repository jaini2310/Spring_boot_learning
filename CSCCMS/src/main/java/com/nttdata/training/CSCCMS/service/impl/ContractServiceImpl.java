package com.nttdata.training.CSCCMS.service.impl;

import com.nttdata.training.CSCCMS.dto.request.ContractDocumentRequestDTO;
import com.nttdata.training.CSCCMS.dto.request.ContractRenewalRequestDTO;
import com.nttdata.training.CSCCMS.dto.request.ContractRequestDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractDocumentResponseDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractRenewalResponseDTO;

import com.nttdata.training.CSCCMS.dto.response.ContractResponseDTO;

import com.nttdata.training.CSCCMS.entity.Client;
import com.nttdata.training.CSCCMS.entity.Contract;
import com.nttdata.training.CSCCMS.entity.ContractDocument;
import com.nttdata.training.CSCCMS.entity.ContractRenewal;
import com.nttdata.training.CSCCMS.entity.ContractStatus;
import com.nttdata.training.CSCCMS.exception.DuplicateResourceException;
import com.nttdata.training.CSCCMS.exception.ResourceNotFoundException;

import com.nttdata.training.CSCCMS.repo.ClientRepository;
import com.nttdata.training.CSCCMS.repo.ContractDocumentRepository;
import com.nttdata.training.CSCCMS.repo.ContractRenewalRepository;
import com.nttdata.training.CSCCMS.repo.ContractRepository;
import com.nttdata.training.CSCCMS.service.ContractService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {

	private final ContractRepository contractRepository;
	private final ClientRepository clientRepository;
	private final ContractRenewalRepository renewalRepository;
	private final ContractDocumentRepository documentRepository;

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED)
	public ContractResponseDTO createContract(ContractRequestDTO request) {

		if (contractRepository.existsByContractNumberAndStatus(request.getContractNumber(), ContractStatus.ACTIVE)) {
			throw new DuplicateResourceException("Active contract number already exists");
		}

		if (request.getEndDate().isBefore(request.getStartDate())) {
			throw new IllegalArgumentException("End date must be after start date");
		}

		Client client = clientRepository.findById(request.getClientId())
				.orElseThrow(() -> new ResourceNotFoundException("Client not found"));

		Contract contract = Contract.builder().contractNumber(request.getContractNumber())
				.contractValue(request.getContractValue()).startDate(request.getStartDate())
				.endDate(request.getEndDate()).status(request.getStatus()).client(client).build();

		Contract saved = contractRepository.save(contract);

		return mapToContractResponseDTO(saved);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED)
	public ContractRenewalResponseDTO addRenewal(Long contractId, ContractRenewalRequestDTO request) {

		Contract contract = contractRepository.findById(contractId)
				.orElseThrow(() -> new ResourceNotFoundException("Contract not found"));

		if (request.getNewEndDate().isBefore(contract.getEndDate())) {
			throw new IllegalArgumentException("New end date must be after current end date");
		}

		ContractRenewal renewal = ContractRenewal.builder().renewalDate(request.getRenewalDate())
				.renewalEndData(request.getNewEndDate()).remarks(request.getRemarks()).contract(contract).build();

		ContractRenewal savedRenewal = renewalRepository.save(renewal);

		contract.setEndDate(request.getNewEndDate());
		contractRepository.save(contract);

		return mapToRenewalResponse(savedRenewal);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED)
	public ContractDocumentResponseDTO addDocument(Long contractId, ContractDocumentRequestDTO request) {

		Contract contract = contractRepository.findById(contractId)
				.orElseThrow(() -> new ResourceNotFoundException("Contract not found"));

		ContractDocument document = ContractDocument.builder().documentName(request.getDocumentName())
				.documentUrl(request.getDocumentUrl()).contract(contract).build();

		ContractDocument savedDocument = documentRepository.save(document);

		return mapToDocumentResponse(savedDocument);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED)
	public ContractResponseDTO updateStatus(Long contractId, ContractStatus status) {

		Contract contract = contractRepository.findById(contractId)
				.orElseThrow(() -> new ResourceNotFoundException("Contract not found"));

		contract.setStatus(status);

		Contract updated = contractRepository.save(contract);

		return mapToContractResponseDTO(updated);
	}

	@Override
	@Transactional(readOnly = true)
	public Page<ContractResponseDTO> searchContracts(String clientName, ContractStatus status, LocalDate startDate,
			LocalDate endDate, BigDecimal contractValue, LocalDate renewalDate, int page, int size, String sortBy,
			String direction) {

		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(page, size, sort);

		return contractRepository
				.searchContracts(clientName, status, startDate, endDate, contractValue, renewalDate, pageable)
				.map(this::mapToContractResponseDTO);
	}

	private ContractResponseDTO mapToContractResponseDTO(Contract contract) {
		return ContractResponseDTO.builder().id(contract.getId()).contractNumber(contract.getContractNumber())
				.contractValue(contract.getContractValue()).startDate(contract.getStartDate())
				.endDate(contract.getEndDate()).status(contract.getStatus()).clientId(contract.getClient().getId())
				.build();
	}

	private ContractRenewalResponseDTO mapToRenewalResponse(ContractRenewal renewal) {
		return ContractRenewalResponseDTO.builder().id(renewal.getId()).contractId(renewal.getContract().getId())
				.renewalDate(renewal.getRenewalDate()).renewalEndData(renewal.getRenewalEndData())
				.remarks(renewal.getRemarks()).build();
	}

	private ContractDocumentResponseDTO mapToDocumentResponse(ContractDocument document) {
		return ContractDocumentResponseDTO.builder().id(document.getId()).contractId(document.getContract().getId())
				.documentName(document.getDocumentName()).documentUrl(document.getDocumentUrl()).build();
	}

	@Override
	@Transactional(readOnly = true)
	public Page<ContractResponseDTO> getAllContracts(int page, int size, String sortBy, String direction) {

		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(page, size, sort);

		return contractRepository.findAll(pageable).map(this::mapToContractResponseDTO);
	}

}