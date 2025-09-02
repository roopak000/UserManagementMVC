package com.tka.UserManagementMVC.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tka.UserManagementMVC.entity.Person;
import com.tka.UserManagementMVC.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;
	
	@GetMapping("/home")
	public String showHomePage() {
		return "index";  //This will return index.jsp template
	}
	
	@GetMapping("/login")
	public String showLoginPage() {
		return "login";	  //This will return login.jsp template
	}
	
	@PostMapping("/login-check")
	public String checkLoginPage(@ModelAttribute("user") Person person) {
		//Here we will call the service method to check the user details
		boolean isValidUser = userService.validateUser(person);
		
		if(isValidUser) {
			return "redirect:/users/home"; //If user is valid, redirect to home page
		} else {
			String errorMsg = "Invalid credentials. Please try again.";
			return "redirect:/users/login"; //If user is not valid, redirect to login page
		}
	}
	
	@GetMapping("/register")
	public String showRegisterPage() {
		return "register";	  //This will return register.jsp template
	}
	
	@PostMapping("/register")
	public String insertUserPage(@ModelAttribute("user") Person person) {
		//Here we will call the service method to save the user details
		boolean ack = userService.saveUser(person);
		if(ack) {
			return "redirect:/users/login"; //If user is saved successfully, redirect to login page
		} else {
			String errorMsg = "Registration failed. Please try again.";
			return "redirect:/users/register"; //If user is not saved, redirect to register page
		}
		
	}
}
