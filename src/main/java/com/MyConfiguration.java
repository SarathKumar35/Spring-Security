package com;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity

public class MyConfiguration extends WebSecurityConfigurerAdapter {
	
	
//	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
//		auth.inMemoryAuthentication().withUser("Admin").password("Admin@123").roles("Admin");
//	}
	
//	@Bean
//	public PasswordEncoder pass() {
//		return NoOpPasswordEncoder.getInstance();
//	}
	
	
//	protected void configure(AuthenticationManagerBuilder auth) throws Exception {    //AuthenticationManagerBuilder  parameter level
//		auth.inMemoryAuthentication().withUser("Admin").password("$2a$12$3RJvLKWeMy/wMauqY2GRiOfYjvA3iPqza6Vou0EPYQyn/RZfxRbey").roles("Admin");
//	}
		
	
	
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.inMemoryAuthentication().withUser("Admin").password("$2a$12$3RJvLKWeMy/wMauqY2GRiOfYjvA3iPqza6Vou0EPYQyn/RZfxRbey").roles("Admin")
		.and().withUser("Customer").password("$2a$12$7C7Rpucl6DQRhoRcgZ8/jOm.0iqZ1AsUH3dwfdN2uVSa83hGiDr7G").roles("Customer")
		.and().withUser("Manager").password("$2a$12$9bBdYOPP4fByvLR2/BtoEu4wfJNxABp8LsR4mz.akHp2exK17xswu").roles("Manager");
	}
	
	@Bean
	public PasswordEncoder pass() {                 //PasswordEncoder -> Interface
		return new BCryptPasswordEncoder(12);
	}
	
	protected void configure(HttpSecurity http) throws Exception {
		http.authorizeRequests().antMatchers("/getManager").hasRole("Manager");
		http.authorizeRequests().antMatchers("/getAdmin").hasAnyRole("Admin","Manager");
		http.authorizeRequests().antMatchers("/getCustomer").permitAll().and().formLogin();
		                   // or
	  //  http.authorizeRequests().antMatchers("/getCustomer").hasAnyRole("Manager","Admin","Customer");
		
	}
}

