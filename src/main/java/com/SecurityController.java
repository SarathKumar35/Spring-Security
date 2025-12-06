package com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {
	
	@GetMapping(value="/getManager")
	public String user() {
		return "I am the Manager";
	}
	
	@GetMapping(value="/getAdmin")
	public String admin() {
		return "I am the Admin";
	}
	
	@GetMapping(value="/getCustomer")
	public String customer() {
		return "I am the Customer";
	}

}

