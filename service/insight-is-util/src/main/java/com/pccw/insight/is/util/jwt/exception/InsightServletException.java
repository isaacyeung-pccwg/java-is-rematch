package com.pccw.insight.is.util.jwt.exception;

import javax.servlet.ServletException;

public class InsightServletException extends ServletException {

	public InsightServletException(String msg) {
		super(msg);
	}

	public InsightServletException(String msg, Exception e) {
		super(msg, e);
	}

}
