package com.spring.with.basic.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicSecurityController {

	
	@GetMapping("/welcome")
	public String BasicSecurity() {
		return "Welcome to REST API with BASIC Security";
	}
}
