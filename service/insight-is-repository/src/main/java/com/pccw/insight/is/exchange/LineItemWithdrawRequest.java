package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemWithdrawRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2983610503773330091L;

	@JsonProperty("line_item_id")
	@NotNull
	private Integer lineItemId;

	@JsonProperty("withdraw_reason")
	@NotNull
	private String withdrawReason;
	
	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public String getWithdrawReason() {
		return withdrawReason;
	}

	public void setWithdrawReason(String withdrawReason) {
		this.withdrawReason = withdrawReason;
	}
}
