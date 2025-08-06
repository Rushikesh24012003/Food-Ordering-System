package com.rushi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rushi.model.User;

public interface UserRepository extends JpaRepository<User , Long> {
	
	public User findByEmail(String username);
}
