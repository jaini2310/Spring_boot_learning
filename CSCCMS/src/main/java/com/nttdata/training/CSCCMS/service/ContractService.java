package com.nttdata.training.CSCCMS.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;

import com.nttdata.training.CSCCMS.dto.request.ContractDocumentRequestDTO;
import com.nttdata.training.CSCCMS.dto.request.ContractRenewalRequestDTO;
import com.nttdata.training.CSCCMS.dto.request.ContractRequestDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractDocumentResponseDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractRenewalResponseDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractResponseDTO;
import com.nttdata.training.CSCCMS.entity.ContractStatus;

public interface ContractService {

	ContractResponseDTO createContract(ContractRequestDTO request);

	Page<ContractResponseDTO> getAllContracts(int page, int size, String sortBy, String direction);

	ContractRenewalResponseDTO addRenewal(Long contractId, ContractRenewalRequestDTO request);

	ContractDocumentResponseDTO addDocument(Long contractId, ContractDocumentRequestDTO request);

	ContractResponseDTO updateStatus(Long contractId, com.nttdata.training.CSCCMS.entity.ContractStatus status);

	Page<ContractResponseDTO> searchContracts(String clientName, ContractStatus status, LocalDate startDate,
			LocalDate endDate, BigDecimal contractValue, LocalDate renewalDate, int page, int size, String sortBy,
			String direction);

}
