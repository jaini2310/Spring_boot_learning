package com.nttdata.training.CSCCMS.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.nttdata.training.CSCCMS.dto.request.ClientRequestDTO;
import com.nttdata.training.CSCCMS.dto.response.ClientResponseDTO;
import com.nttdata.training.CSCCMS.dto.response.ContractResponseDTO;

public interface ClientService {

	ClientResponseDTO createClient(ClientRequestDTO request);

	List<ClientResponseDTO> getAllClients();

	ClientResponseDTO updateClient(Long clientId, ClientRequestDTO request);

	ClientResponseDTO getClientById(Long clientId);

	Page<ContractResponseDTO> getContractsByClient(Long clientId, int page, int size, String sortBy, String direction);
}
