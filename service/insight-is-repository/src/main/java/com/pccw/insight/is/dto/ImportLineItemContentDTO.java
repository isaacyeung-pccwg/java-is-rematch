package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ImportLineItemContentDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -4188583779267341507L;
	
	@JsonProperty(value = "header")
	private List<String> header;
	@JsonProperty(value = "body")
	private  List<List<String>> body;
	
	public List<String> getHeader() {
		return header;
	}
	public void setHeader(List<String> header) {
		this.header = header;
	}
	public  List<List<String>> getBody() {
		return body;
	}
	public void setBody( List<List<String>> body) {
		this.body = body;
	}
}
