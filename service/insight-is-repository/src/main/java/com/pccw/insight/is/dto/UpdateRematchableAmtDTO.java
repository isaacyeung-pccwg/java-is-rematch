package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateRematchableAmtDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;


	private String username;
	private BigDecimal totalPaAmount;
	private BigDecimal rematchableAmt;
	private Long invLineId;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public BigDecimal getTotalPaAmount() {
		return totalPaAmount;
	}
	public void setTotalPaAmount(BigDecimal totalPaAmount) {
		this.totalPaAmount = totalPaAmount;
	}
	public Long getInvLineId() {
		return invLineId;
	}
	public void setInvLineId(Long invLineId) {
		this.invLineId = invLineId;
	}
	public BigDecimal getRematchableAmt() {
		return rematchableAmt;
	}
	public void setRematchableAmt(BigDecimal rematchableAmt) {
		this.rematchableAmt = rematchableAmt;
	}
	
	
	
	
	
	
	
	
}