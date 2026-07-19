package com.Group01.ArtifactServlet029.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Group01.ArtifactServlet029.entity.Users;
import com.Group01.ArtifactServlet029.service.UsersService;

@Controller
public class HomeController {
	
	
	// check thư hợp nhất github vào project củ
	// check git push 2
	
	// phải autowired or khai báo contrustor
	@Autowired
	UsersService UsersService;

	@GetMapping({"/","home"})
	public String home() {
		

		List<Users> user_spring_jdbc ;
	    user_spring_jdbc =  UsersService.getAll();
	    
	    // chạy spring boot ko in test dc --> chạy run on  server để  eclipse hỗ trợ
	    System.out.println( "test  homecontroller " );
	    for (Users  userxxx: user_spring_jdbc ) {
	    	System.out.println( "tea :");
	    	System.out.println( userxxx.getName());
	    }
		
		
		return "home";
	}
}

//------------------------------------------------------------


