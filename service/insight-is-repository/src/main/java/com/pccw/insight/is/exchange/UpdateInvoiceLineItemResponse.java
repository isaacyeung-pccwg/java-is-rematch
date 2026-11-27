package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateInvoiceLineItemResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7648085665712001731L;
	
	@JsonProperty("line_item_id")
	private String lineItemId ;

	public String getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(String lineItemId) {
		this.lineItemId = lineItemId;
	}
	
}
