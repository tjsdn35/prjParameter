package com.green.basic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.green.basic.vo.DataVo;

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
	
	@RequestMapping("/temp2")
	public String temp2(@RequestParam("a") String a, @RequestParam("b") int b) {
	    System.out.println("a=" + a + ", b=" + (b + 3));
	    return "nono";
	}

	@RequestMapping("/temp3")
	public String temp3(
	        @RequestParam(value = "a", required = false, defaultValue = "기본값") String a,
	        @RequestParam(value = "b", defaultValue = "0") int b) {
	    System.out.println("a=" + a + ", b=" + (b + 3));
	    return "nono";
	}

	@RequestMapping("/temp4")
	public String temp4(DataVo vo) {
	    System.out.println(vo); // toString() 출력
	    return "nono";
	}

	@RequestMapping("/temp5")
	public String temp5(String a, int b, Model model) {
	    model.addAttribute("a", a);
	    model.addAttribute("b", b + 3);
	    return "nono"; // JSP에서 ${a}, ${b} 로 출력
	}

	@RequestMapping("/temp6")
	public ModelAndView temp6(String a, int b) {
	    ModelAndView mv = new ModelAndView();
	    mv.addObject("a", a);
	    mv.addObject("b", b + 3);
	    mv.setViewName("nono");
	    return mv;
	}

	@RequestMapping("/temp7")
	public String temp7(@ModelAttribute("vo") DataVo vo) {
	    return "nono"; // JSP에서 ${vo.a}, ${vo.b} 로 출력
	}

	

}
