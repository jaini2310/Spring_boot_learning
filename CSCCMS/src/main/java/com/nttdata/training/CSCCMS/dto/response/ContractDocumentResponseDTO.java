package com.nttdata.training.CSCCMS.dto.response;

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
public class ContractDocumentResponseDTO {
	
	private Long id;
	
	private String documentName;
	
	private String documentUrl;
	
	private Long contractId;

}
