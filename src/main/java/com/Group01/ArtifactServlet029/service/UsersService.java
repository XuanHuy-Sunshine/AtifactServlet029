package com.Group01.ArtifactServlet029.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Group01.ArtifactServlet029.entity.Users;
import com.Group01.ArtifactServlet029.repository.Users_JdbcRepository;

@Service
public class UsersService {

		// enject
//		@Autowired
//	    private Users_JdbcRepository repository;
//		
//	    public static List<Users> getAll(){
//	        return repository.findAll();
//	    }
	    
	    
	    ///Constructor Injection
	private final Users_JdbcRepository repository;

    public UsersService(Users_JdbcRepository repository) {
        this.repository = repository;
    }

    public List<Users> getAll() {
        return repository.findAll();
    }
}
