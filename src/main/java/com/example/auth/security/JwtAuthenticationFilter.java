package com.example.auth.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.auth.dto.UserModel;
import com.example.auth.entity.Role;
import com.example.auth.entity.User;
import com.example.auth.service.UserService;
import com.example.auth.util.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtAuthenticationFilter extends OncePerRequestFilter  {

	private final JwtUtil jwtUtil;
	private final UserDetailsService userDetailsService;
	private final UserService userService;
	private final ObjectMapper objectMapper;

	public JwtAuthenticationFilter(JwtUtil jwtUtil, UserDetailsService userDetailsService,UserService userService, 
			ObjectMapper objectMapper) {
		this.jwtUtil = jwtUtil;
		this.userDetailsService = userDetailsService;
		this.userService=userService;
		this.objectMapper=objectMapper;
	}


	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		final String authHeader = request.getHeader("Authorization");

		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}

		final String jwt = authHeader.substring(7);
		final String username = jwtUtil.extractUsername(jwt);

		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			UserDetails userDetails = userDetailsService.loadUserByUsername(username);

			if (jwtUtil.validateToken(jwt, userDetails)) {
				UsernamePasswordAuthenticationToken authToken =
						new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
				
				User user = userService.getByUsername(username);
				UserModel um = new UserModel();
				//com.example.auth.dto.UserModel userModal = objectMapper.convertValue(user, UserModel.class);
				um.setUsername(user.getUsername());
				um.setEmail(user.getEmail());
				um.setId(user.getId());
				um.setActive(user.isActive());
				List<String> roles = new ArrayList<>();
				for (Role r:user.getRoles())
				{
					roles.add(r.getName());
				}
				um.setRoles(roles);
				SecurityContextThreadLocal.setUserContext(um);	
			

				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authToken);
				
			}
		}

		filterChain.doFilter(request, response);
	}	


}
