package com.bimbonet.audicionBimboNet.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.ThreadContext;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class TraceFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        try {
            // 🔹 Generar identificador único por petición
            ThreadContext.put("traceId", UUID.randomUUID().toString());

            filterChain.doFilter(request, response);

        } finally {
            // 🔹 Limpiar para evitar contaminación entre peticiones
            ThreadContext.clearAll();
        }
    }
}
