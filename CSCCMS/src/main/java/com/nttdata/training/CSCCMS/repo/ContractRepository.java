package com.nttdata.training.CSCCMS.repo;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nttdata.training.CSCCMS.entity.Contract;
import com.nttdata.training.CSCCMS.entity.ContractStatus;

public interface ContractRepository extends JpaRepository<Contract, Long> {

	boolean existsByContractNumberAndStatus(String contractNumber, ContractStatus status);

	Page<Contract> findByClientId(Long clientId, Pageable pageable);

	Page<Contract> findByStatus(ContractStatus status, Pageable pageable);

	@Query("""
			       SELECT c
			FROM Contract c
			WHERE (:clientName IS NULL OR LOWER(c.client.name) LIKE LOWER(CONCAT('%', :clientName, '%')))
			  AND (:status IS NULL OR c.status = :status)
			  AND (:startDate IS NULL OR c.startDate >= :startDate)
			  AND (:endDate IS NULL OR c.endDate <= :endDate)
			  AND (:contractValue IS NULL OR c.contractValue = :contractValue)
			  AND (:renewalDate IS NULL OR EXISTS (
			        SELECT r
			        FROM ContractRenewal r
			        WHERE r.contract = c
			          AND r.renewalDate = :renewalDate
			  ))
			""")

	Page<Contract> searchContracts(@Param("clientName") String clientName, @Param("status") ContractStatus status,
			@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate,
			@Param("contractValue") BigDecimal contractValue, @Param("renewalDate") LocalDate renewalDate,
			Pageable pageable);

}
