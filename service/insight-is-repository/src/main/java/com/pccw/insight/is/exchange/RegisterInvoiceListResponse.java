package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RegisterInvoiceListResponse implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -3692415538977143717L;
	
	
	@JsonProperty("invoice_list")
	private List<RegisterInvoiceResponse> registerInvoiceList;
	public List<RegisterInvoiceResponse> getRegisterInvoiceList() {
		return registerInvoiceList;
	}
	public void setRegisterInvoiceList(
			List<RegisterInvoiceResponse> registerInvoiceList) {
		this.registerInvoiceList = registerInvoiceList;
	}
	
}
