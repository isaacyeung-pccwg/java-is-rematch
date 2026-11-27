package com.pccw.insight.is.util.jwt.exception;

import java.util.ArrayList;
import java.util.List;

public class BaseException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	private String errorCode;
	private String errorMsg;
	private List<String> fields = new ArrayList<String>();
	private List<String> details = new ArrayList<String>();
	
	public BaseException() {
		super();
	}

	public BaseException(Throwable t, String errorCode, String errorMessage) {
		super(t);
		this.errorCode = errorCode;
		this.errorMsg = errorMessage;
	}

	public BaseException(String errorCode, String errorMessage) {
		this.errorCode = errorCode;
		this.errorMsg = errorMessage;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public List<String> getFields() {
		return fields;
	}

	public void setFields(List<String> fields) {
		this.fields = fields;
	}

	public List<String> getDetails() {
		return details;
	}

	public void setDetails(List<String> details) {
		this.details = details;
	}

}
