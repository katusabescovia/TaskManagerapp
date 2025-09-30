package com.example.taskmanager.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private com.example.taskmanager.service.UserService userService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        System.out.println("=== JWT FILTER START ===");
        System.out.println("Request URI: " + request.getRequestURI());
        
        String jwt = getJwtFromRequest(request);
        System.out.println("JWT Token found: " + (jwt != null));
        
        if (StringUtils.hasText(jwt)) {
            System.out.println("JWT Token: " + jwt.substring(0, Math.min(20, jwt.length())) + "...");
            
            try {
                String username = jwtUtil.extractUsername(jwt);
                System.out.println("Extracted username: " + username);
                
                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    System.out.println("Loading user details for: " + username);
                    
                    UserDetails userDetails = userService.loadUserByUsername(username);
                    System.out.println("User details loaded: " + userDetails.getUsername());
                    
                    boolean isValid = jwtUtil.validateToken(jwt, userDetails);
                    System.out.println("Token validation result: " + isValid);
                    
                    if (isValid) {
                        UsernamePasswordAuthenticationToken authentication = 
                            new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(authentication);
                        System.out.println("✅ AUTHENTICATION SET SUCCESSFULLY!");
                    } else {
                        System.out.println("❌ Token validation failed");
                    }
                } else {
                    System.out.println("❌ Username is null or already authenticated");
                }
            } catch (Exception e) {
                System.out.println("❌ ERROR in JWT filter: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("❌ No JWT token found in request");
        }

        System.out.println("=== JWT FILTER END ===");
        filterChain.doFilter(request, response);
    }

    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        System.out.println("Authorization Header: " + bearerToken);
        
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}