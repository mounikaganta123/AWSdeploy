package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

public class csecontroller {
	@RestController

	public class Csecontroller {

		@GetMapping("/home")
		public String rocks() {
			return "Welcome to Jekins AWS";
		}
		@GetMapping("/cse")
			public String rocks1() {
				return "Welcome to CSE";
			}
}
}