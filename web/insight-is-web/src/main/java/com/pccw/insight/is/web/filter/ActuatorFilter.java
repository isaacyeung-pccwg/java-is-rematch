package com.pccw.insight.is.web.filter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ActuatorFilter implements Filter {

  @Override
  public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
      throws IOException, ServletException {
    HttpServletRequest request = (HttpServletRequest) req;
    HttpServletResponse response = (HttpServletResponse) resp;

    String actuatorPath = "/actuator";
    String contextPath = request.getRequestURI();
    if (contextPath != null && !contextPath.isEmpty()) {
      if (contextPath.toUpperCase().indexOf(actuatorPath.trim().toUpperCase()) > 0) {
        int idx = contextPath.toUpperCase().indexOf(actuatorPath.trim().toUpperCase());

        Map h = new HashMap<String, String>();
        h.put("self", "self");
        h.put("auditevents", "auditevents");
        h.put("beans", "beans");
        h.put("caches", "caches");
        h.put("caches-cache", "caches-cache");
        h.put("health-component", "health-component");
        h.put("health", "health");
        h.put("health-component-instance", "health-component-instance");
        h.put("conditions", "conditions");
        h.put("configprops", "configprops");
        h.put("env-toMatch", "env-toMatch");
        h.put("env", "env");
        h.put("info", "info");
        h.put("loggers-name", "loggers-name");
        h.put("loggers", "loggers");
        h.put("heapdump", "heapdump");
        h.put("threaddump", "threaddump");
        h.put("metrics-requiredMetricName", "metrics-requiredMetricName");
        h.put("metrics", "metrics");
        h.put("scheduledtasks", "scheduledtasks");
        h.put("httptrace", "httptrace");
        h.put("mappings", "mappings");

        String[] x = contextPath.split("/");
        if (x != null) {
          if (x.length == 3) {
            request.getRequestDispatcher(actuatorPath).forward(request, response);
          } else {
            String path = actuatorPath;
            for (int i=3; i<x.length; i++) {
              path += "/" + x[i];
            }
            request
                .getRequestDispatcher(path)
                .forward(request, response);
          }
        }
        return;
      }
    }
    chain.doFilter(request, response);
  }
}
