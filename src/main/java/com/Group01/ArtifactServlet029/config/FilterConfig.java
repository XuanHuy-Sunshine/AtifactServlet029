package com.Group01.ArtifactServlet029.config;

import org.sitemesh.config.ConfigurableSiteMeshFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

	@Bean
	public FilterRegistrationBean<ConfigurableSiteMeshFilter> sitemesh() {
	    FilterRegistrationBean<ConfigurableSiteMeshFilter> bean =
	            new FilterRegistrationBean<>();
	    bean.setFilter(new ConfigurableSiteMeshFilter());
	    bean.addUrlPatterns("/*");
	    return bean;
	}
}