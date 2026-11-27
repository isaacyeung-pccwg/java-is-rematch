package com.pccw.insight.is.dto;

import java.io.Serializable;

public class EventLogTypeDTO implements Serializable{
		
	/**
	 * 
	 */
	private static final long serialVersionUID = -4134202393320707517L;
	
	private String codeValue;
	private String description;
	
	public String getCodeValue() {
		return codeValue;
	}
	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	
}
