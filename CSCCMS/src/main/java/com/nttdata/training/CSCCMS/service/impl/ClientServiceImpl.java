package com.nttdata.training.CSCCMS.service.impl;

import org.springframework.data.domain.Page;

import com.nttdata.training.CSCCMS.dto.request.ClientRequestDTO;
import com.nttdata.training.CSCCMS.dto.response.ClientResponseDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractResponseDTO;
import com.nttdata.training.CSCCMS.entity.Client;
import com.nttdata.training.CSCCMS.exception.DuplicateResourceException;
import com.nttdata.training.CSCCMS.exception.ResourceNotFoundException;
import com.nttdata.training.CSCCMS.repo.ClientRepository;
import com.nttdata.training.CSCCMS.repo.ContractRepository;
import com.nttdata.training.CSCCMS.service.ClientService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

	private final ClientRepository clientRepository;
	private final ContractRepository contractRepository;

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED)
	public ClientResponseDTO createClient(ClientRequestDTO request) {

		if (clientRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("Email already exists");
		}

		Client client = Client.builder().name(request.getName()).email(request.getEmail()).phone(request.getNumber())
				.build();

		Client savedClient = clientRepository.save(client);

		return mapToClientResponse(savedClient);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED)
	public ClientResponseDTO updateClient(Long clientId, ClientRequestDTO request) {

		Client client = clientRepository.findById(clientId)
				.orElseThrow(() -> new ResourceNotFoundException("Client not found"));

		client.setName(request.getName());
		client.setEmail(request.getEmail());
		client.setPhone(request.getNumber());

		Client updatedClient = clientRepository.save(client);

		return mapToClientResponse(updatedClient);
	}

	@Override
	@Transactional(readOnly = true)
	public ClientResponseDTO getClientById(Long clientId) {

		Client client = clientRepository.findById(clientId)
				.orElseThrow(() -> new ResourceNotFoundException("Client not found"));

		return mapToClientResponse(client);
	}

	@Override
	@Transactional(readOnly = true)
	public List<ClientResponseDTO> getAllClients() {
		return clientRepository.findAll().stream().map(this::mapToClientResponse).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public Page<ContractResponseDTO> getContractsByClient(Long clientId, int page, int size, String sortBy,
			String direction) {
		if (!clientRepository.existsById(clientId)) {
			throw new ResourceNotFoundException("Client not found");
		}

		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(page, size, sort);

		return contractRepository.findByClientId(clientId, pageable)
				.map(contract -> ContractResponseDTO.builder().id(contract.getId())
						.contractNumber(contract.getContractNumber()).contractValue(contract.getContractValue())
						.startDate(contract.getStartDate()).endDate(contract.getEndDate()).status(contract.getStatus())
						.clientId(contract.getClient().getId()).build());
	}

	private ClientResponseDTO mapToClientResponse(Client client) {
		return ClientResponseDTO.builder().id(client.getId()).name(client.getName()).email(client.getEmail())
				.phone(client.getPhone()).build();
	}
}
