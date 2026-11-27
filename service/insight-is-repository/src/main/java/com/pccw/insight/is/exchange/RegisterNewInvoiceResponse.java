package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class RegisterNewInvoiceResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4854926265090471962L;

	@JsonProperty(value = "invoice_id")
	private Integer invoiceId;

	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

}
