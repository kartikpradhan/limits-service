package com.cando.microservices.limitsservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cando.microservices.limitsservice.beans.Limits;
import com.cando.microservices.limitsservice.configurations.LimitConfiguration;

@RestController
public class LimitServiceController {
	
	@Autowired
	private LimitConfiguration limitConfiguration;
	
	@GetMapping("limit")
	public Limits retrieveLimits() {
		//return new Limits(1, 10000);
		return new Limits(limitConfiguration.getMinimum(), limitConfiguration.getMaximum());
	}

}
