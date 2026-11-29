package com.abs.www.Service;
import org.springframework.stereotype.Service;

import com.abs.www.Entity.User;
import com.abs.www.Repository.UserRepository;
@Service
public class UserService {
	private final UserRepository userRepository;
	public UserService(UserRepository userRepository) {
		this.userRepository=userRepository;
	}
	public User findByEmail(String email) {
		return userRepository.findByEmail(email).orElse(null);
	}
}
