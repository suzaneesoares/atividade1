package com.aulaBE.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ControllerTeste {
	
	@GetMapping("/")
	public String index() {
		return "index.html";
	}
	
	@GetMapping("/sobre")
	   public String sobre() {
        return "sobre.html";
	}
	@GetMapping("/visao")
	public String visao() {
		return "visao.html";
	}
	@GetMapping("/missao")
	public String missao() {
		return "missao.html";
	}
	@GetMapping("/valores")
	public String valores() {
		return "valores.html";
	}

        
	


	}

