package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RegisterInvoiceListRequest implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -2328437547077276486L;
	@JsonProperty("invoice_list")
	@NotNull
	private List<RegisterInvoiceRequest> registerInvoiceList;

	public List<RegisterInvoiceRequest> getRegisterInvoiceList() {
		return registerInvoiceList;
	}

	public void setRegisterInvoiceList(List<RegisterInvoiceRequest> registerInvoiceList) {
		this.registerInvoiceList = registerInvoiceList;
	}
}
