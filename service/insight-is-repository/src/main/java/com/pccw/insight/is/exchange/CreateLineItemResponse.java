package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateLineItemResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2733550471279442296L;
	@JsonProperty("line_item_id")
	private String lineItemId;
	@JsonProperty("invoice_line")
	private Integer invoiceLine;

	/**
	 * @return the lineItemId
	 */
	public String getLineItemId() {
		return lineItemId;
	}

	/**
	 * @param lineItemId
	 *            the lineItemId to set
	 */
	public void setLineItemId(String lineItemId) {
		this.lineItemId = lineItemId;
	}

	/**
	 * @return the invoiceLine
	 */
	public Integer getInvoiceLine() {
		return invoiceLine;
	}

	/**
	 * @param invoiceLine
	 *            the invoiceLine to set
	 */
	public void setInvoiceLine(Integer invoiceLine) {
		this.invoiceLine = invoiceLine;
	}

}
