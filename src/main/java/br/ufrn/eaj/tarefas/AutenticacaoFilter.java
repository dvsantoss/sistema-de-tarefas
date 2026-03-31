package br.ufrn.eaj.tarefas;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class AutenticacaoFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String requestUri = req.getRequestURI();

        if (requestUri.equals("/login") || 
            requestUri.startsWith("/assets") ||
            requestUri.equals("/") ||
            requestUri.equals("")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("email") == null) {
            res.setStatus(HttpServletResponse.SC_FOUND);
            res.setHeader("Location", "/login");
            return;
        }

        chain.doFilter(request, response);
    }
}
