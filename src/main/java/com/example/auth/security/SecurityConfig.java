package com.example.auth.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.auth.service.UserService;
import com.example.auth.util.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;


@EnableWebSecurity
@Configuration
public class SecurityConfig  {
	
	 private final JwtUtil jwtUtil;
	 private final UserDetailsService userDetailsService;
	 private final UserService userService;
	 private final ObjectMapper objectMapper;

	    public SecurityConfig(JwtUtil jwtUtil, UserDetailsService userDetailsService,UserService userService, 
				ObjectMapper objectMapper) {
	        this.jwtUtil = jwtUtil;
	        this.userDetailsService = userDetailsService;
	        this.userService=userService;
	        this.objectMapper=objectMapper;
	    }

	
	@Bean
	   SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
          http
          .csrf(csrf -> csrf.disable())
		        .authorizeHttpRequests(auth -> auth
		            .requestMatchers("/api/auth/authenticate").permitAll()
		            .anyRequest().authenticated()
		        )
		        .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
          
          return http.build();
	    
	  }

	
	 @Bean
	   PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	  }

   /* @Bean
     UserDetailsService userDetailsService(UserRepository userRepo) {
	    return username -> {
	      User user = userRepo.findByUsername(username)
	        .orElseThrow(() -> new UsernameNotFoundException("User not found"));

	      Set<SimpleGrantedAuthority> authorities = user.getRoles().stream()
	        .map(role -> new SimpleGrantedAuthority(role.getName()))
	        .collect(Collectors.toSet());

	      return new org.springframework.security.core.userdetails.User(
	        user.getUsername(), user.getPassword(), authorities);
	    };
	  }*/
	 
	 @Bean
	 public JwtAuthenticationFilter jwtAuthenticationFilter() {
	     return new JwtAuthenticationFilter(jwtUtil, userDetailsService,userService,objectMapper);
	 }

	 
	  @Bean
	   AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	    return config.getAuthenticationManager();
	  }
	  
	  



}
