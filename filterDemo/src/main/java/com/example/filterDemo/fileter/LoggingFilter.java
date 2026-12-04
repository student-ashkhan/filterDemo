package com.example.filterDemo.fileter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

//@Component
public class LoggingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {

long startTime = System.currentTimeMillis();
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse =(HttpServletResponse) servletResponse;

        String reqId = UUID.randomUUID().toString();
        httpResponse.setHeader("X-reqId",reqId);

        //req log
        System.out.println("Incoming req" + ((HttpServletRequest) servletRequest).getMethod()
        +" " +((HttpServletRequest) servletRequest).getRequestURI());

        filterChain.doFilter(servletRequest,servletResponse);

        long duration = System.currentTimeMillis() - startTime;

//        /res log status
        System.out.println("Response status"+httpResponse.getStatus());

        System.out.println("Api response time " + duration);

    }
}
