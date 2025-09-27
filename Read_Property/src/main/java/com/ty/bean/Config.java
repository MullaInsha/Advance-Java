package com.ty.bean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages="com.ty.bean")
public class Config {	
	@Bean(name="mobile")
	@Scope(value="prototype")
	public Mobile getMobile() {
		return new Mobile();
	}
}
