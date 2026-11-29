package com.ai.finance.reposities;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ai.finance.entity.User;

public interface userrepo extends JpaRepository<User, Long>{
	Optional<User> findByEmail(String email);
}
