package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Controller1 {

	 @GetMapping("/get")
	public String myFistProject() {
		return "Hello Nikhil ,Your CICD is Working";
	}
}
