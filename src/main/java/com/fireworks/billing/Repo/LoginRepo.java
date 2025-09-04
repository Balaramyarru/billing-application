package com.fireworks.billing.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fireworks.billing.DTO.LoginDTO;

@Repository
public interface LoginRepo  extends JpaRepository<LoginDTO,Long> {

    LoginDTO findByUsername(String username);
	
}

