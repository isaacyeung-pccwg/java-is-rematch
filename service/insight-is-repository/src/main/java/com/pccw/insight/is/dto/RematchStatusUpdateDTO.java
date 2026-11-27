package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RematchStatusUpdateDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;

	private String username;
	private Long voucherLine;
    private String linestatus;
    private Long invLineId;
    
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public Long getVoucherLine() {
		return voucherLine;
	}
	public void setVoucherLine(Long voucherLine) {
		this.voucherLine = voucherLine;
	}
	public String getLinestatus() {
		return linestatus;
	}
	public void setLinestatus(String linestatus) {
		this.linestatus = linestatus;
	}
	public Long getInvLineId() {
		return invLineId;
	}
	public void setInvLineId(Long invLineId) {
		this.invLineId = invLineId;
	}
    
    
    
}