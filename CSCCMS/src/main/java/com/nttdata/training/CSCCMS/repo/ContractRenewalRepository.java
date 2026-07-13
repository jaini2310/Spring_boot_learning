package com.nttdata.training.CSCCMS.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nttdata.training.CSCCMS.entity.ContractRenewal;

@Repository
public interface ContractRenewalRepository extends JpaRepository<ContractRenewal, Long>  {

}
