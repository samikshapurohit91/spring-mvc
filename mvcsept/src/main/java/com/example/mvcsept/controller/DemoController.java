package com.example.mvcsept.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.mvcsept.entity.User;

import ch.qos.logback.core.model.Model;
import jakarta.validation.Valid;

@Controller
public class DemoController {
	
	
	@GetMapping("/demo")
	public String baseRequest() {
		return "demo.jsp";
	}
	
	@GetMapping("/model")
	public ModelAndView getModel(Model model) {
		
		System.out.println("In /model");
		ModelAndView mv = new ModelAndView();
		mv.setViewName("demo.jsp");
		return mv ;
		
	}
	
	@GetMapping("/userRegisterationForm")
	public ModelAndView getUserRegisterationForm(Model model) {
		ModelAndView mv= new ModelAndView();
		mv.setViewName("user.jsp");
		mv.addObject("user",new User());
		return mv;
		
	}
	
	@PostMapping("/register")
	public String registerUser(@Valid @ModelAttribute("user") User user,BindingResult result) {
		if(result.hasErrors()){
			System.out.println("validation failed");
			return "user.jsp";
			
		}else {
			System.out.println("Validate user");
			return "home.jsp";
		}
		
	}
	
}


