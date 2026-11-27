package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceLineItemRevisedResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3411573044243429009L;
	
	@JsonProperty("line_item_id")
	private Integer lineItemId;

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}
		
}
