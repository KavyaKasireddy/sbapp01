package com.vcube.sbapp01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/")
	String hello() {
		return "Spring Boot is Damn easy & super simple and nice tolearn";
	}
}
