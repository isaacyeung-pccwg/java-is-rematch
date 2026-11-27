package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvStatusResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1410786001219039817L;
	
	@JsonProperty("invoice_status_desc")
	private String invoiceStatusDesc;
	
	public String getInvoiceStatusDesc() {
		return invoiceStatusDesc;
	}

	public void setInvoiceStatusDesc(String invoiceStatusDesc) {
		this.invoiceStatusDesc = invoiceStatusDesc;
	}
	
}
