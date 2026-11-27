package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PrepareDebitMemoHandshakeRequest implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 363743813444397925L;
	
	@JsonProperty("invoice_id")
	private Integer invoiceId;

	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

	
}
