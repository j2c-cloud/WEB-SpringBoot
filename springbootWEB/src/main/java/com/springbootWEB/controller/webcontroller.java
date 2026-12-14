package com.springbootWEB.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class webcontroller {

	@GetMapping("/index")
	
	public String MostrarWeb() {
		return "index";
	}
	
	@GetMapping("/fiscal")
	public String Fiscal() {
		return "fiscal";
	}
	@GetMapping("/laboral")
	public String Laboral() 
	{
		return "laboral";
	}
	@GetMapping("/contable")
	public String Contable() {
		return "contable";
	}
}

