package com.example.auth.util;

import java.security.Key;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.crypto.spec.SecretKeySpec;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {
	 private final String SECRET = "+d3gI0NS2vllxTn7hgdyftmdQPI2AspG/9Xy88iOsyg="; //256 bit encoded secret
	 
	 private Key getSigningKey() {
	        byte[] keyBytes = SECRET.getBytes();
	        return new SecretKeySpec(keyBytes, SignatureAlgorithm.HS256.getJcaName());	
	    }

	
	public String generateToken(UserDetails userDetails) {
		
		Map<String, Object> claims = new HashMap<>();
		claims.put("roles", userDetails.getAuthorities());

        return Jwts.builder()
        	.setClaims(claims)
            .setSubject(userDetails.getUsername())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
            .signWith(getSigningKey(), SignatureAlgorithm.HS256)
            .compact();
    }
	
	 private Claims extractAllClaims(String token) {
	        return Jwts.parserBuilder()
	            .setSigningKey(getSigningKey())
	            .build()
	            .parseClaimsJws(token)
	            .getBody();
	    }

	 public List<String> extractRoles(String token)
	 {
		 Claims claims = extractAllClaims(token);
		 Object roles = claims.get("roles");
		 
		 if(roles instanceof List<?>)
		 {
			 return ((List<?>) roles).stream().map(Object::toString).collect(Collectors.toList());
		 }
		 
		 return Collections.emptyList();
	 }
	
	 public String extractUsername(String token) {
	        return extractAllClaims(token).getSubject();
	    }

	 public Date extractExpiration(String token) {
	        return extractAllClaims(token).getExpiration();
	    }
	
	 private boolean isTokenExpired(String token) {
	        return extractExpiration(token).before(new Date());
	    }
	 public boolean validateToken(String token, org.springframework.security.core.userdetails.UserDetails userDetails) {
	        final String username = extractUsername(token);
	        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	    }

}
