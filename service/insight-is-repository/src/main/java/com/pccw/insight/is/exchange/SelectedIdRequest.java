package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SelectedIdRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6432225458277589752L;

	@JsonProperty("invoice_id")
	private Integer invoiceId;
	
	@JsonProperty("cost_item_id")
	@NotNull
	private Integer costItemId;
	
	@JsonProperty("type")
	private String type;

	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

	public Integer getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(Integer costItemId) {
		this.costItemId = costItemId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
}
