package com.green.basic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import ch.qos.logback.core.net.SyslogOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class HomeController {

	@RequestMapping("/")
	public String home() {
		return "home";
	}
	
	@RequestMapping("/test")
	@ResponseBody
	public String test() {
		return "<h2>JSP hello</h2>";
	}
	// /temp?a=hello&b=123
	@RequestMapping("/temp")
	public String temp(String a, int b) {
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "nono";
	}
	
	@RequestMapping("/temp1")
	public String temp1(
			HttpServletRequest request,
			HttpServletResponse response
			) {
		String a = request.getParameter("a");
		int b = Integer.parseInt(request.getParameter("b"));
		
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "nono";
	}

}
