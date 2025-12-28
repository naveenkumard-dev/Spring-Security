package com.spring.security.config;

import java.security.KeyStore.PasswordProtection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@EnableWebSecurity(debug = true) // This class responsible for to authenticate the user sign in.
public class MySecurityConfig extends WebSecurityConfigurerAdapter {

	/* This methos used to create in-memory user for testing */
	
	// And i have documented the various types doing authentication provider code
	
	/*@Override Method -1
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {

		auth
		.inMemoryAuthentication()
		.withUser("Naveen")
		.password("{noop}JavaDev!23")
		.roles("admin");
	}
	
	@Override Method -2
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {

		auth.inMemoryAuthentication()
		.withUser("Naveen")
		.password("{bcrypt}$2a$12$UIErO9PgULGe0ikXEuibhufe.kgoCdGnWLbkaO4.mMdenbRtsxAzO")
		.roles("admin");
	}
	
	@Override Method -3 Password Encode bean has been injected in MyAppConfig class 
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {

		auth.inMemoryAuthentication()
		.withUser("Naveen")
		.password("$2a$12$UIErO9PgULGe0ikXEuibhufe.kgoCdGnWLbkaO4.mMdenbRtsxAzO")
		.roles("admin");
	}*/
	
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {

		auth.inMemoryAuthentication()
		.withUser("Naveen")
		.password("{bcrypt}$2a$12$SMdE6swsUktPb7q6kXYst.zHVBIWkalS49rhEn6RaSkWgXnZRvwny")
		.roles("admin");
	}
	
	
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		
		http
		.authorizeRequests()
		.anyRequest()
		.authenticated()
		.and()
			.httpBasic()
			.and()
			.formLogin();
		
	}
	
}
