package com.nttdata.training.CSCCMS.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nttdata.training.CSCCMS.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
	
	Optional<Client> findByEmail(String email);
	
	boolean existsByEmail(String email);
	

}
