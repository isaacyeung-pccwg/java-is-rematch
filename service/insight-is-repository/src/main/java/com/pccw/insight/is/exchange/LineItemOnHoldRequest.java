package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemOnHoldRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2983610503773330091L;

	@JsonProperty("line_item_id")
	@NotNull
	private Integer lineItemId;

	@JsonProperty("on_hold_reason")
	@NotNull
	private String onHoldReason;
	
	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public String getOnHoldReason() {
		return onHoldReason;
	}

	public void setOnHoldReason(String onHoldReason) {
		this.onHoldReason = onHoldReason;
	}
}
