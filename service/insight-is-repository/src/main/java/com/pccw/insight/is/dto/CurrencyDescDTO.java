package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

public class CurrencyDescDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -7100047897825497704L;
	
	
	private String CodeValue;
	private String Description;
	
	public String getCodeValue() {
		return CodeValue;
	}
	public void setCodeValue(String codeValue) {
		CodeValue = codeValue;
	}
	public String getDescription() {
		return Description;
	}
	public void setDescription(String description) {
		Description = description;
	}
		
}
