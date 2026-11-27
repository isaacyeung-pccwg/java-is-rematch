package com.pccw.insight.is.util.exception;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ErrorResponse implements Serializable {
	private static final long serialVersionUID = 568407502079963025L;
	
	@JsonProperty("error_code") 
	private int resultCode; 
	
	@JsonProperty("error_msg") 
	private String resultMessage;

	public ErrorResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ErrorResponse(int code, String msg){
		super();
		this.resultCode = code;
		this.resultMessage = msg;
	}
	
	public int getResultCode() {
		return resultCode;
	}

	public void setResultCode(int resultCode) {
		this.resultCode = resultCode;
	}

	public String getResultMessage() {
		return resultMessage;
	}

	public void setResultMessage(String resultMessage) {
		this.resultMessage = resultMessage;
	}
}