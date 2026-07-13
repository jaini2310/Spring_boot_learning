package com.nttdata.training.CSCCMS.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContractRenewalRequestDTO {
	
	@NotNull(message = "Renewal Date is required")
	private LocalDate renewalDate;
	
	@NotNull(message = "New End Date is required")
	private LocalDate newEndDate;
	
	@NotBlank(message = "Remarks are required")
	private String remarks;
	

}
