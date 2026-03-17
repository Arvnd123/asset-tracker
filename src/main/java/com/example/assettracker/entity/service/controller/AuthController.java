package com.example.assettracker.entity.service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestController
@RequestMapping("/auth")
public class AuthController {
	@PostMapping("/login")
	public String login() {
		return "Logined";
	}
	
	@PostMapping("/logoutt")
	public String logout() {
		return "loged out";
	}

}
