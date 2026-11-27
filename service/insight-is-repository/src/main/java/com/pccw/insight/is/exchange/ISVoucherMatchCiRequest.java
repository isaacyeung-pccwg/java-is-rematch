package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ISVoucherMatchCiRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7274192695961125988L;

	@JsonProperty("match_ci_id")
	private Integer matchCiId;
	
	@JsonProperty("invoice_line_id")
	private Integer invLineId;
	
	@JsonProperty("voucher_line")
	private Integer voucherLine;

	public Integer getMatchCiId() {
		return matchCiId;
	}

	public void setMatchCiId(Integer matchCiId) {
		this.matchCiId = matchCiId;
	}

	public Integer getInvLineId() {
		return invLineId;
	}

	public void setInvLineId(Integer invLineId) {
		this.invLineId = invLineId;
	}

	public Integer getVoucherLine() {
		return voucherLine;
	}

	public void setVoucherLine(Integer voucherLine) {
		this.voucherLine = voucherLine;
	}

}
