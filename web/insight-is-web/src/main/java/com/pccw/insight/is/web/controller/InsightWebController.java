package com.pccw.insight.is.web.controller;

import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InsightWebController implements ErrorController {

  private static final Logger LOGGER = LoggerFactory.getLogger(InsightWebController.class);

  @GetMapping("/error")
  public String handleError() {
    return "forward:/index.html";
  }

  @GetMapping("/notFound")
  public String notFound() {
    return "forward:/index.html";
  }

  @GetMapping("/concurrent")
  public String concurrent(HttpSession session) {
    LOGGER.warn("concurrent login, clearing session");
    if (session != null) {
      session.invalidate();
    }
    return "concurrent.html";
  }

}

