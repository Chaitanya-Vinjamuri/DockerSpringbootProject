package com.klef.docker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("dockerapi")
public class ClientController {
	@GetMapping("/")
	public String Home() {
		return "Docker - Spring boot Demo!";
	}
	
	@GetMapping("klu")
	public String klu() {
		return "KL Deemed te be University";
	}
}
