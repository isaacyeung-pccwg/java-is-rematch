package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemDenyRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2983610503773330091L;

	@JsonProperty("line_item_id")
	@NotNull
	private Integer lineItemId;

	@JsonProperty("deny_reason")
	@NotNull
	private String denyReason;
	
	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public String getDenyReason() {
		return denyReason;
	}

	public void setDenyReason(String denyReason) {
		this.denyReason = denyReason;
	}
}
