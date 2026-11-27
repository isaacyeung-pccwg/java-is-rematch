package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CopyISResponse implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5047506249486441587L;

	@JsonProperty("invoice_id")
	private int invoiceId;
	
	@JsonProperty("is_id")
	private String isId;

	public int getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getIsId() {
		return isId;
	}

	public void setIsId(String isId) {
		this.isId = isId;
	}
	
		
}
