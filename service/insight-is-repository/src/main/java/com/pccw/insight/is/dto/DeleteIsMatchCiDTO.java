package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.exchange.ReceivingInfoUpdateRequest;

public class DeleteIsMatchCiDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;

	private String username;
	
	private Long matchCiId;
	private Long invLineId;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public Long getMatchCiId() {
		return matchCiId;
	}
	public void setMatchCiId(Long matchCiId) {
		this.matchCiId = matchCiId;
	}
	public Long getInvLineId() {
		return invLineId;
	}
	public void setInvLineId(Long invLineId) {
		this.invLineId = invLineId;
	}
	
	

	
}