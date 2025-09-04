package com.fireworks.billing.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fireworks.billing.DTO.CustomerDTO;

@Repository
public interface CustomerRepos extends JpaRepository<CustomerDTO, Long> {
    // Optional: Find by email
    boolean existsByEmail(String email);
}