package com.spring.security.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MyAppController {

	@GetMapping("/get")
	@ResponseBody
	public String getResponse() {

		return "Spring MVC Application";
	}

	@GetMapping("/hello")
	public String getHello() {

		return "helloworld";
	}

	@GetMapping("/bye")
	@ResponseBody
	public String sayBye() {

		return "Bye Bye Team";
	}

}
