package com.pccw.insight.is.dto;

import java.io.Serializable;

public class TransactionCostDTO implements Serializable{
	
		
	/**
	 * 
	 */
	private static final long serialVersionUID = 6836504700630361899L;
	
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
