package com.nttdata.training.CSCCMS.service.impl.test;

import com.nttdata.training.CSCCMS.dto.request.ContractRequestDTO;
import com.nttdata.training.CSCCMS.entity.*;
import com.nttdata.training.CSCCMS.repo.*;
import com.nttdata.training.CSCCMS.service.impl.ContractServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContractRenewalServiceImplTest {

	@Mock
	private ContractRepository contractRepository;

	@Mock
	private ClientRepository clientRepository;

	@Mock
	private ContractRenewalRepository renewalRepository;

	@Mock
	private ContractDocumentRepository documentRepository;

	@InjectMocks
	private ContractServiceImpl contractService;

	@Test
	void createContractTest() {

		ContractRequestDTO request = new ContractRequestDTO();

		request.setContractNumber("CNT-1001");
		request.setContractValue(new BigDecimal("50000"));
		request.setStartDate(LocalDate.now());
		request.setEndDate(LocalDate.now().plusMonths(12));
		request.setStatus(ContractStatus.ACTIVE);
		request.setClientId(1L);

		when(contractRepository.existsByContractNumberAndStatus(anyString(), any())).thenReturn(false);

		Client client = new Client();
		client.setId(1L);

		when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

		Contract contract = new Contract();

		contract.setId(1L);
		contract.setContractNumber("CNT-1001");
		contract.setContractValue(new BigDecimal("50000"));
		contract.setStatus(ContractStatus.ACTIVE);
		contract.setClient(client);

		when(contractRepository.save(any(Contract.class))).thenReturn(contract);

		assertEquals("CNT-1001", contractService.createContract(request).getContractNumber());

		verify(contractRepository).save(any(Contract.class));
	}
}