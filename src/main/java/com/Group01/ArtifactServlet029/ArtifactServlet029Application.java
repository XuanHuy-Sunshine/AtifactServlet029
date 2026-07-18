package com.Group01.ArtifactServlet029;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ImportResource;
import org.springframework.boot.web.servlet.ServletComponentScan;


@SpringBootApplication
@ServletComponentScan
public class ArtifactServlet029Application  extends SpringBootServletInitializer  {
	    

	public static void main(String[] args) {
		System.out.println("HelloServlet_sitemesh called 00 1");
		SpringApplication.run(ArtifactServlet029Application.class, args);

		
	}

}
