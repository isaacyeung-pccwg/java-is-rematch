package com.pccw.insight.is.dto;

import java.io.Serializable;

public class TaxCodeDTO implements Serializable{
		
	/**
	 * 
	 */
	private static final long serialVersionUID = 1800946952242013445L;

	private String taxCode;
	private String englishName;
	
	public String getTaxCode() {
		return taxCode;
	}
	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}
	public String getEnglishName() {
		return englishName;
	}
	public void setEnglishName(String englishName) {
		this.englishName = englishName;
	}
	
}
