package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateInvoiceLineItemListResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5969611736116809393L;
	
	@JsonProperty("line_item_list")
	private List<UpdateInvoiceLineItemResponse> lineItemList;
	
	@JsonProperty(value = "send_email_result")
	private Boolean sendEmailResult = new Boolean(true);

	public List<UpdateInvoiceLineItemResponse> getLineItemList() {
		return lineItemList;
	}

	public void setLineItemList(List<UpdateInvoiceLineItemResponse> lineItemList) {
		this.lineItemList = lineItemList;
	}

	public Boolean getSendEmailResult() {
		return sendEmailResult;
	}

	public void setSendEmailResult(Boolean sendEmailResult) {
		this.sendEmailResult = sendEmailResult;
	}

}
