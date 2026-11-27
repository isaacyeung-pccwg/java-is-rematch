package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceRejectRequest implements Serializable{


	/**
	 * 
	 */
	private static final long serialVersionUID = 3961211035959264231L;
	
	@JsonProperty("invoice_id")
	private Integer invoiceId;
	
	@JsonProperty("reject_reason")
	private String rejectReason;

	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getRejectReason() {
		return rejectReason;
	}

	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}
	
}
