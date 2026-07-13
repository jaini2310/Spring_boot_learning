package com.nttdata.training.CSCCMS.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
public class ContractRenewal extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="Contract_Renewal_Data", nullable = false)
	private LocalDate renewalDate;
	
	@Column(name="Contract_Renewal_End_Data", nullable = false)
	private LocalDate renewalEndData;
	
	@Column(nullable = false)
	private String remarks;
	
	@ManyToOne
	@JoinColumn(name = "Contract_id")
	private Contract contract;
	
}
