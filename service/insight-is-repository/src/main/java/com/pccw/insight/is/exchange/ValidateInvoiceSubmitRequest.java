package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ValidateInvoiceSubmitRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2418297406149053641L;

	@JsonProperty("line_item_id")
	private Integer lineItemId;
	@JsonProperty("line_item_cur_step")
	private Integer lineItemCurStep;

	@JsonProperty("line_item_status")
	private String lineItemStatus;

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public Integer getLineItemCurStep() {
		return lineItemCurStep;
	}

	public void setLineItemCurStep(Integer lineItemCurStep) {
		this.lineItemCurStep = lineItemCurStep;
	}

	public String getLineItemStatus() {
		return lineItemStatus;
	}

	public void setLineItemStatus(String lineItemStatus) {
		this.lineItemStatus = lineItemStatus;
	}

}
