package com.nttdata.training.CSCCMS.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contract extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="Contract_Number", nullable = false, unique = true)
	private String contractNumber;
	
	@Column(name="Contract_Value", nullable = false)
	private BigDecimal contractValue;
	
	@Column(name="Contract_Start_Data", nullable = false)
	private LocalDate startDate;
	
	@Column(name="Contract_End_Data", nullable = false)
	private LocalDate endDate;
	
	@Enumerated(EnumType.STRING)
	private ContractStatus status;
	
	@ManyToOne
	@JoinColumn(name = "Client_id")
	private Client client;
	
	@Column(name="Contract_Renewals")
	@OneToMany(mappedBy="contract", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<ContractRenewal> contractRenewals;
	
	@Column(name="Contract_Documents")
	@OneToMany(mappedBy="contract", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<ContractDocument> contractDocuments;
	
	

}
