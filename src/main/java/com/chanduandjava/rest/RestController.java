package com.chanduandjava.rest;

import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.web.bind.annotation.RestController
public class RestController {

	@GetMapping("/welcome")
	public String welcome()
	{
		return "<h2>welcome to service2 </h2>";
	}
}
