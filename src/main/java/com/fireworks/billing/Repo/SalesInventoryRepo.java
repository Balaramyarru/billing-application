package com.fireworks.billing.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fireworks.billing.BO.SalesInventoryBO;
import com.fireworks.billing.DTO.SalesInventoryDTO;

@Repository
public interface SalesInventoryRepo extends JpaRepository<SalesInventoryDTO, Long> {
	
    Optional<SalesInventoryDTO> findByItemCode(String itemCode);
}