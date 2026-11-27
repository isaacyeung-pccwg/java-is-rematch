package com.pccw.insight.is.web.filter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StaticResourceFilter implements Filter {

  public static final String SESSION_REMAINING_SECONDS = "SESSION_REMAINING_SECONDS";
  private final Logger log = LoggerFactory.getLogger(this.getClass());

  private static List<String> pathsToSkip = Arrays.asList("/static/media/", "manifest.json");

  @Override
  public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
      throws IOException, ServletException {
    HttpServletRequest request = (HttpServletRequest) req;
    HttpServletResponse response = (HttpServletResponse) resp;

    int sessionRemainingSeconds = request.getSession().getMaxInactiveInterval();
    response.addHeader(SESSION_REMAINING_SECONDS, String.valueOf(sessionRemainingSeconds));
    String requestURI = request.getRequestURI();
    if (requestURI != null && !requestURI.isEmpty()) {
      for (String path : pathsToSkip) {
        int idx = requestURI.indexOf(path);
        if (idx >= 0) {
          try {
            log.debug("bypassing sso filter for static resource {}", requestURI);
            request.getRequestDispatcher(requestURI.substring(idx)).forward(request, response);
            return;
          } catch (ServletException | IOException e) {
            log.error(e.getMessage(), e);
          }
        }
      }
    }
    chain.doFilter(request, response);
  }
}
