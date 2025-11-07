package com.firstspringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AdminController {

	@RequestMapping("/Adminpage")
	public String adminpage()
	{
		return "AdminLogin";
	}
}
