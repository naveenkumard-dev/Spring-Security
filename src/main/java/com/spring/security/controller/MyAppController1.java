package com.spring.security.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class MyAppController1 {

	@GetMapping("/greet/{userName}")
	public String greet(@PathVariable("userName") String userName) {
		return "Hi " + userName + " Good Mornig ";
	}
}
