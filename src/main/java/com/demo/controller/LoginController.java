package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.demo.beans.User;
import com.demo.service.LoginService;

//@Controller
//@RequestMapping("/login")
public class LoginController {
	
	@Autowired
	LoginService loginService;
	
	//@RequestMapping(value="/login",method=RequestMethod.POST)
	@PostMapping("/login")
	public ModelAndView validateUser(@RequestParam("uname") String uname,@RequestParam String pass ) {
		User u=loginService.validateUser(uname,pass);
		if(u!=null)
		{
			return new ModelAndView("redirect:/product/viewProducts");
		}
		
		return null;
	}
	

}
