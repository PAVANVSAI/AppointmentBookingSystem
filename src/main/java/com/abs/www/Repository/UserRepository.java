package com.abs.www.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.abs.www.Entity.User;
public interface UserRepository extends JpaRepository<User,Integer> {
	Optional<User> findByEmail(String email);
	Boolean existsByEmail(String email);
	
}
