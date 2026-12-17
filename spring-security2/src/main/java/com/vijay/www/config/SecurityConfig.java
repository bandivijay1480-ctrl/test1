package com.vijay.www.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig  
{ 
 @Bean 
 public UserDetailsService getUserDetailsService(PasswordEncoder encoder) 
 { 
  UserDetailsManager userDetailsManager = new 
InMemoryUserDetailsManager(); 
   
  var user = User.builder() 
       .username("user") 
       .password(encoder.encode("user123")) 
       .roles("USER") 
       .build(); 
   
  var admin = User.builder() 
       .username("admin") 
       .password(encoder.encode("admin123")) 
       .roles("ADMIN") 
       .build(); 
   
  userDetailsManager.createUser(user); 
  userDetailsManager.createUser(admin); 
   
  return userDetailsManager; 
   

 
 } 
  
 @Bean 
 public PasswordEncoder passwordEncoder() 
 { 
  return new BCryptPasswordEncoder(); 
 } 
  
  @Bean 
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception  
  { 
         return http 
                 .csrf(csrf -> csrf.disable()) // Disable CSRF for simplicity 
                 .authorizeHttpRequests(auth -> auth 
                         .requestMatchers("/public").permitAll() 
                         .requestMatchers("/admin").hasRole("ADMIN") 
                         .requestMatchers("/user").hasRole("USER") 
                         .anyRequest().authenticated() 
                 ) 
                 .httpBasic(Customizer.withDefaults()) // Enable basic authentication 
                 .build(); 
    } 
} 
