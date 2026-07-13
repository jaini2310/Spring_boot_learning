package com.nttdata.training.CSCCMS.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.nttdata.training.CSCCMS.entity.ContractStatus;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class ContractRequestDTO {
	
	@NotBlank(message = "Contract number is required")
	private String contractNumber;

	@DecimalMin(value = "0.0", inclusive = false,
	message="Contract value must be greater then zero")
	private BigDecimal contractValue;

	@NotNull(message="Start Date is required")
	private LocalDate startDate;

	@NotNull(message="End Date is required")
	private LocalDate endDate;

	@NotNull(message="Contract Status is required")
	private ContractStatus status;
	
	@NotNull(message = "Client Id is required")
	private Long clientId;
	
}
