package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RematchMatchCiDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;

	
	private String username;
	private Long id;
	private Long voucherId;
	private Long voucherLine;
	private BigDecimal rematchableAmt;
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getVoucherId() {
		return voucherId;
	}
	public void setVoucherId(Long voucherId) {
		this.voucherId = voucherId;
	}
	public Long getVoucherLine() {
		return voucherLine;
	}
	public void setVoucherLine(Long voucherLine) {
		this.voucherLine = voucherLine;
	}
	public BigDecimal getRematchableAmt() {
		return rematchableAmt;
	}
	public void setRematchableAmt(BigDecimal rematchableAmt) {
		this.rematchableAmt = rematchableAmt;
	}
	
	
	
	
}