package com.nttdata.training.CSCCMS.service.impl.test;

import com.nttdata.training.CSCCMS.dto.request.ClientRequestDTO;
import com.nttdata.training.CSCCMS.entity.Client;
import com.nttdata.training.CSCCMS.repo.ClientRepository;
import com.nttdata.training.CSCCMS.repo.ContractRepository;
import com.nttdata.training.CSCCMS.service.impl.ClientServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

	@Mock
	private ClientRepository clientRepository;

	@Mock
	private ContractRepository contractRepository;

	@InjectMocks
	private ClientServiceImpl clientService;

	@Test
	void createClientTest() {

		ClientRequestDTO request = new ClientRequestDTO();
		request.setName("Mastercard");
		request.setEmail("abc@gmail.com");
		//request.setNumber("9876543210");

		when(clientRepository.existsByEmail(anyString())).thenReturn(false);

		Client client = new Client();
		client.setId(1L);
		client.setName(request.getName());
		client.setEmail(request.getEmail());
		client.setPhone(request.getNumber());

		when(clientRepository.save(any(Client.class))).thenReturn(client);

		assertEquals("ABC", clientService.createClient(request).getName());

		verify(clientRepository, times(1)).save(any(Client.class));
	}
}