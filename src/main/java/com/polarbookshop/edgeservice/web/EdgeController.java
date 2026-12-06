package com.polarbookshop.edgeservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.polarbookshop.edgeservice.config.EdgeProperties;

@RestController
public class EdgeController {
	private final EdgeProperties edgeProperties;
	
	public EdgeController(EdgeProperties edgeProperties) {
		this.edgeProperties = edgeProperties;
	}
	
	@GetMapping("/")
	public String getGreeting() {
		return edgeProperties.getGreeting();
	}
}
