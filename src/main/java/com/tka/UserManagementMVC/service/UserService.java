package com.tka.UserManagementMVC.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.UserManagementMVC.dao.UserRepository;
import com.tka.UserManagementMVC.entity.Person;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	
	public boolean saveUser(Person person) {
		//save the user entity in the database
		return userRepository.save(person);
		
	}

	public boolean validateUser(Person person) {
		//Here we will implement the logic to validate the user details
		
		return userRepository.validateUser(person);
	}

	
}
