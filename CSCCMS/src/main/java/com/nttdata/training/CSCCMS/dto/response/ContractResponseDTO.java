package com.nttdata.training.CSCCMS.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.nttdata.training.CSCCMS.entity.ContractStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContractResponseDTO {
	
	private Long id;
	
	private String contractNumber;
	
	private BigDecimal contractValue;
	
	private LocalDate startDate;
	
	private LocalDate endDate;
	
	private ContractStatus status;
	
	private Long clientId;

}
