package com.abs.www.Service;


import static org.springframework.security.core.userdetails.User.builder;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.abs.www.Entity.User;
import com.abs.www.Repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	private final UserRepository userRepository;
	public CustomUserDetailsService(UserRepository userRepository) {
		this.userRepository=userRepository;
	}
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException  {
		User ud=userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User not found with email: "+email) );
		System.out.println(ud.getEmail());
		System.out.println(ud.getRole());
		System.out.println(ud.getEnabled());
		return builder()
				.username(ud.getEmail())
				.password(ud.getPassword())
				.roles(ud.getRole().name())
				.disabled(!ud.getEnabled())
				.build();
	}
}
