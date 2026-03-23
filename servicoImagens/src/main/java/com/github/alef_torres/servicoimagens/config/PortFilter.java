package com.github.alef_torres.servicoimagens.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class PortFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String origin = httpRequest.getHeader("Origin");
        String referer = httpRequest.getHeader("Referer");

        // Verifica se a requisição vem do localhost:8080 (Gateway)
        boolean isFromGateway = (origin != null && origin.startsWith("http://localhost:8080")) ||
                                (referer != null && referer.startsWith("http://localhost:8080"));

        if (isFromGateway || httpRequest.getMethod().equalsIgnoreCase("OPTIONS")) {
            chain.doFilter(request, response);
        } else {
            httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
            httpResponse.getWriter().write("Acesso permitido apenas pelo gateway (localhost:8080).");
        }
    }
}
