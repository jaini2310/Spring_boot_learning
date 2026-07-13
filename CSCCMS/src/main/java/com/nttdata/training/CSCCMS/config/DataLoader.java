package com.nttdata.training.CSCCMS.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nttdata.training.CSCCMS.entity.Client;
import com.nttdata.training.CSCCMS.entity.Contract;
import com.nttdata.training.CSCCMS.entity.ContractStatus;
import com.nttdata.training.CSCCMS.repo.ClientRepository;
import com.nttdata.training.CSCCMS.repo.ContractRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

	private final ClientRepository clientRepository;
	private final ContractRepository contractRepository;

	@Override
	public void run(String... args) throws Exception {

		if (clientRepository.count() > 0) {
			return;
		}

		Client client = Client.builder().name("ABC Technologies").email("abc@gmail.com").phone("9876543210").build();

		client = clientRepository.save(client);

		Contract contract = Contract.builder().contractNumber("CNT-1001").contractValue(new BigDecimal("50000"))
				.startDate(LocalDate.now()).endDate(LocalDate.now().plusMonths(12)).status(ContractStatus.ACTIVE)
				.client(client).build();

		contractRepository.save(contract);

		System.out.println("Sample Data Loaded Successfully...");
	}
}
