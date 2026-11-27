package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateInvoiceResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 8211519282929187837L;
	
	@JsonProperty("invoice_id")
	private int invoiceId;
	
	@JsonProperty(value = "send_email_result")
	private Boolean sendEmailResult = new Boolean(true);

	public int getInvoiceId() {
		return invoiceId;
	}


	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}


	public Boolean getSendEmailResult() {
		return sendEmailResult;
	}


	public void setSendEmailResult(Boolean sendEmailResult) {
		this.sendEmailResult = sendEmailResult;
	}
	
}
