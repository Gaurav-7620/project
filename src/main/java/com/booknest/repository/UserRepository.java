package com.booknest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.booknest.model.User;

public interface UserRepository extends JpaRepository <User, Long>{
	
	User findByEmailAndPassword(String email, String password);
	User findByPassword(String password);
	User findByEmail(String email);
	boolean existsByEmail(String email);
}
