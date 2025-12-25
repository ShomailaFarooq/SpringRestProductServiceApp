package com.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

//@Controller
public class HelloController {
	
	@RequestMapping("/")
	public String displayHomePage() {
		return "index";
	}
	
	@RequestMapping("/hello")
	public ModelAndView sayHello() {
		String msg="Hello all! Welcome to Spring MVC!";
		return new ModelAndView("hello","msg",msg);
		
	}

}
