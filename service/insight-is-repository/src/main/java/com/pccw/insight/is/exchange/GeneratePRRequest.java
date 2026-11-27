package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonProperty;

public class GeneratePRRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8754433153241775590L;
	
	@JsonProperty("invoice_id")
	private Integer invoiceId;

	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

}

