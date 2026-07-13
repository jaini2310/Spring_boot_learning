package com.nttdata.training.CSCCMS.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.nttdata.training.CSCCMS.dto.request.ClientRequestDTO;
import com.nttdata.training.CSCCMS.dto.response.ClientResponseDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractResponseDTO;
import com.nttdata.training.CSCCMS.service.ClientService;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

	private final ClientService clientService;

	@PostMapping
	public ResponseEntity<ClientResponseDTO> createClient(@Valid @RequestBody ClientRequestDTO request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(clientService.createClient(request));
	}

	@PutMapping("/{clientId}")
	public ResponseEntity<ClientResponseDTO> updateClient(@PathVariable Long clientId,
			@Valid @RequestBody ClientRequestDTO request) {

		return ResponseEntity.ok(clientService.updateClient(clientId, request));
	}

	@GetMapping("/{clientId}")
	public ResponseEntity<ClientResponseDTO> getClientById(@PathVariable Long clientId) {

		return ResponseEntity.ok(clientService.getClientById(clientId));
	}

	@GetMapping
	public ResponseEntity<List<ClientResponseDTO>> getAllClients() {
		return ResponseEntity.ok(clientService.getAllClients());
	}

	@GetMapping("/{clientId}/contracts")
	public ResponseEntity<Page<ContractResponseDTO>> getContractsByClient(@PathVariable Long clientId,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "startDate") String sortBy,
			@RequestParam(defaultValue = "desc") String direction) {

		return ResponseEntity.ok(clientService.getContractsByClient(clientId, page, size, sortBy, direction));
	}
}