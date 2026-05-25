package com.example.spring_security_application.configuration;

import com.example.spring_security_application.service.JWTService;
import com.example.spring_security_application.service.MyUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JWTFilter extends OncePerRequestFilter {

    @Autowired
    private JWTService jwtService;

    @Autowired
    private MyUserDetailsService myUserDetailsService;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request)
    {
        String path= request.getServletPath();
        return path.equals("/register") || path.equals("/userLogin");

    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String username = null;
        String token =null;

        if(authHeader!=null && authHeader.startsWith("Bearer "))
        {
            token = authHeader.substring(7);
            username = jwtService.extractUserName(token);
        }

        if(username != null && SecurityContextHolder.getContext().getAuthentication() == null)
        {

            UserDetails userDetails = myUserDetailsService.loadUserByUsername(username);
            if(jwtService.validateToken(token, userDetails)) {

                UsernamePasswordAuthenticationToken upToken = new
                        UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                upToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                WebAuthenticationDetails details = (WebAuthenticationDetails) upToken.getDetails();
                System.out.println(details.getRemoteAddress());
                System.out.println(details.getSessionId());

                SecurityContextHolder.getContext().setAuthentication(upToken);

            }
        }

        filterChain.doFilter(request, response);
        }

        }



