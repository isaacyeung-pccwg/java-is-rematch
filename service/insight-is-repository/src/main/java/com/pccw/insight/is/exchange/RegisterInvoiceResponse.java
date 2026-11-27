package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RegisterInvoiceResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1931214685862834683L;

	@JsonProperty("invoice_id")
	private int id;
	
	@JsonProperty("vendor_code")
	private String  vendorCode;
	
	@JsonProperty("invoice_no")
	private String invoiceNumber;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	};
}
