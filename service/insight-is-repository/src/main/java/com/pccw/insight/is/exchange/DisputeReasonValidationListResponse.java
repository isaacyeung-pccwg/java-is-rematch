package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class DisputeReasonValidationListResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1272075984466410513L;

	@JsonProperty("line_item_list")
	private List<DisputeReasonValidationResponse> lineItemList;

	public List<DisputeReasonValidationResponse> getLineItemList() {
		return lineItemList;
	}

	public void setLineItemList(List<DisputeReasonValidationResponse> lineItemList) {
		this.lineItemList = lineItemList;
	}
	
}
