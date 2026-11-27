package com.pccw.insight.is.web.servlet;

import com.pccw.insight.is.web.jwt.common.JwtConstant;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpRequest;
import org.mitre.dsmiley.httpproxy.ProxyServlet;

public class Wso2ProxyServlet extends ProxyServlet {

  private String oAuthToken;

  @Override
  public void init() throws ServletException {
    super.init();

    oAuthToken = getConfigParam("apiToken");
  }

  @Override
  protected void copyRequestHeaders(HttpServletRequest servletRequest, HttpRequest proxyRequest) {
    super.copyRequestHeaders(servletRequest, proxyRequest);
    if (StringUtils.isNotEmpty(oAuthToken)) {
      proxyRequest.addHeader("Authorization", String.format("Bearer %s", oAuthToken));
    }

    HttpSession session = servletRequest.getSession();
    String userKey = (String)session.getAttribute(JwtConstant.JWT_REMOTE_USER);
    if (StringUtils.isNotEmpty(userKey)) {
      proxyRequest.addHeader("userkey", userKey);
    }
  }
}
