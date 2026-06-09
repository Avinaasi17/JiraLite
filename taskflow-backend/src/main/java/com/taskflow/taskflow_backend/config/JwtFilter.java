package com.taskflow.taskflow_backend.config;

import com.taskflow.taskflow_backend.service.CustomUserDetailsService;
import com.taskflow.taskflow_backend.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private CustomUserDetailsService userService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String path = request.getServletPath();

        if (path.equals("/auth/login")
                || path.equals("/auth/register")) {

            filterChain.doFilter(request, response);
            return;
        }

        String header =
                request.getHeader("Authorization");

        if (header == null
                || !header.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);
            return;
        }


        String token =
                header.substring(7);

        System.out.println("TOKEN = " + token);

        if (!jwtService.isTokenValid(token)) {
            System.out.println("INVALID TOKEN");
            filterChain.doFilter(request, response);
            return;
        }


        try {

            if (jwtService.isTokenValid(token)) {

                String email =
                        jwtService.extractEmail(token);

                UserDetails user =
                        userService.loadUserByUsername(email);

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                user,
                                null,
                                user.getAuthorities()
                        );

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(auth);

                System.out.println(
                        "AUTH SUCCESS FOR " + email
                );

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        filterChain.doFilter(request, response);
    }
}