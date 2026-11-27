package com.pccw.insight.is.web.filter;


import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

public class NoHashRedirectFilter implements Filter {

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    private FilterConfig filterConfig;

    private String serverName;


    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        this.filterConfig = filterConfig;

        serverName = filterConfig.getInitParameter("serverName");
        log.debug("serverName = {}", serverName);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;

        String requestUri = httpServletRequest.getRequestURI();
        String contextPath = httpServletRequest.getContextPath();
        String id = httpServletRequest.getParameter("id");

        Map<String, String[]> paramMap = httpServletRequest.getParameterMap();

        if (!StringUtils.isAnyEmpty(requestUri, contextPath, id)) {
            log.debug("serverName = {}", serverName);
            log.debug("requestUri = {}", requestUri);

            log.debug("contextPath = {}", contextPath);

            UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(serverName + requestUri.replace(contextPath, contextPath + "/#") + "/" + id);
            for (Map.Entry<String, String[]> param : paramMap.entrySet()) {
                if (!StringUtils.equals("id", param.getKey()) && !StringUtils.equals("ticket", param.getKey())) {
                    builder = builder.queryParam(param.getKey(), param.getValue());
                }
            }
            String newPath = builder.build().toString();

            log.debug("url = {}", newPath);

            httpServletResponse.sendRedirect(newPath);
            return;
        }

        filterChain.doFilter(httpServletRequest, httpServletResponse);
    }

    @Override
    public void destroy() {
    }
}
