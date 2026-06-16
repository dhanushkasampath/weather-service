package com.learn.weather_service.filters;

import com.learn.weather_service.service.CustomUserDetailsService;
import com.learn.weather_service.util.JWTUtil;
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
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        String token = null;
        String username = null;
        if(Objects.nonNull(authHeader) && authHeader.startsWith("Bearer ")){
            token = authHeader.substring(7);
            username = jwtUtil.extractUsername(token);
        }
        if(Objects.nonNull(username) && Objects.isNull(SecurityContextHolder.getContext().getAuthentication())){
            // fetch user by username
            UserDetails userDetails =customUserDetailsService.loadUserByUsername(username);//
            // validate the token
            if(jwtUtil.isValidateToken(username, userDetails, token)){
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());//Here we set, userDetails.getAuthorities. it is used in .hasAuthorities() method in RequestMatches in SecurityConfig
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));//setting additional request related data to authToken for further auditing purpose
                // set to spring context
                SecurityContextHolder.getContext().setAuthentication(authToken);// here 'authToken' act as the Principal object
            }
        }
        //after doing above things we need to call the next filter
        filterChain.doFilter(request, response);
    }


}
