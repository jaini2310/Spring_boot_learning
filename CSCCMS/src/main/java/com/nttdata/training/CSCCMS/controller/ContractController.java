package com.nttdata.training.CSCCMS.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.nttdata.training.CSCCMS.dto.request.ContractDocumentRequestDTO;
import com.nttdata.training.CSCCMS.dto.request.ContractRenewalRequestDTO;
import com.nttdata.training.CSCCMS.dto.request.ContractRequestDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractDocumentResponseDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractRenewalResponseDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractResponseDTO;
import com.nttdata.training.CSCCMS.entity.ContractStatus;
import com.nttdata.training.CSCCMS.service.ContractService;

import java.math.BigDecimal;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/contracts")
@RequiredArgsConstructor
public class ContractController {

	private final ContractService contractService;

	@PostMapping
	public ResponseEntity<ContractResponseDTO> createContract(@Valid @RequestBody ContractRequestDTO request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(contractService.createContract(request));
	}

	@PostMapping("/{contractId}/renewals")
	public ResponseEntity<ContractRenewalResponseDTO> addRenewal(@PathVariable Long contractId,
			@Valid @RequestBody ContractRenewalRequestDTO request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(contractService.addRenewal(contractId, request));
	}

	@PostMapping("/{contractId}/documents")
	public ResponseEntity<ContractDocumentResponseDTO> addDocument(@PathVariable Long contractId,
			@Valid @RequestBody ContractDocumentRequestDTO request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(contractService.addDocument(contractId, request));
	}

	@PutMapping("/{contractId}/status")
	public ResponseEntity<ContractResponseDTO> updateStatus(@PathVariable Long contractId,
			@RequestParam ContractStatus status) {

		return ResponseEntity.ok(contractService.updateStatus(contractId, status));
	}

	@GetMapping("/search")
	public ResponseEntity<Page<ContractResponseDTO>> searchContracts(@RequestParam(required = false) String clientName,
			@RequestParam(required = false) ContractStatus status,

			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,

			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,

			@RequestParam(required = false) BigDecimal contractValue,

			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate renewalDate,

			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "startDate") String sortBy,
			@RequestParam(defaultValue = "desc") String direction) {

		return ResponseEntity.ok(contractService.searchContracts(clientName, status, startDate, endDate, contractValue,
				renewalDate, page, size, sortBy, direction));
	}

	@GetMapping
	public ResponseEntity<Page<ContractResponseDTO>> getAllContracts(@RequestParam(defaultValue = "0") int page,

			@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "startDate") String sortBy,
			@RequestParam(defaultValue = "desc") String direction) {

		return ResponseEntity.ok(contractService.getAllContracts(page, size, sortBy, direction));
	}
}
