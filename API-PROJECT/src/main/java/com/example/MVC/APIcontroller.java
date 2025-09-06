package com.example.MVC;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@org.springframework.stereotype.Controller
public class APIcontroller {

	@Autowired
	Loginrepository repo;
	@RequestMapping("/")
	public String login() {
		return "index.html";
	}
	@RequestMapping("signup")
	public String signup(@RequestParam("username1") String username1, @RequestParam("gmail1") String gmail, @RequestParam("pass1") String pass1,Model m) {	
	Login obj=new Login();
	obj.setUsername(username1);
	obj.setGmail(gmail);
	obj.setPassword(pass1);
	if(username1!="" && gmail!="" &&pass1!="") {
	m.addAttribute("attribute", repo.save(obj));
	}
    return "index3.html";
	
	}
	@RequestMapping("signin")
	public String signin(@RequestParam("username2") String username2, @RequestParam("pass2") String pass2, Model m) {
		try {
		Optional<Login> ob=repo.findById(username2);
		Login ss=null;
		if(ob.isPresent()) {
			ss=ob.get();
		}
		String uname=ss.getUsername();
		String upass=ss.getPassword();
	
		 if(uname.equals(username2)&&upass.equals(pass2) && username2!="" && pass2!="") {
			m.addAttribute("uname", uname);
		return "result.html";
		}
		}
		catch(Exception e) {
			return "index3.html";
		}
		return "index3.html";
	}
	
}
