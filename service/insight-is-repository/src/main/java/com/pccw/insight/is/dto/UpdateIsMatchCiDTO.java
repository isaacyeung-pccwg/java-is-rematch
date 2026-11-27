package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.exchange.ReceivingInfoUpdateRequest;

public class UpdateIsMatchCiDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;

	
	private String username;

	private BigDecimal paAmount;   
	private BigDecimal paAmountUsd;     
	private BigDecimal paQuantity;
	private BigDecimal remainingRematchAmt;
	private Long matchCiId;
	
	private Long voucherId;
	private Long voucherLine;
	
	private List<ReceivingInfoUpdateRequest> receivingInfoList;
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public BigDecimal getPaAmount() {
		return paAmount;
	}
	public void setPaAmount(BigDecimal paAmount) {
		this.paAmount = paAmount;
	}
	public BigDecimal getPaQuantity() {
		return paQuantity;
	}
	public void setPaQuantity(BigDecimal paQuantity) {
		this.paQuantity = paQuantity;
	}
	public Long getMatchCiId() {
		return matchCiId;
	}
	public void setMatchCiId(Long matchCiId) {
		this.matchCiId = matchCiId;
	}
	public List<ReceivingInfoUpdateRequest> getReceivingInfoList() {
		return receivingInfoList;
	}
	public void setReceivingInfoList(List<ReceivingInfoUpdateRequest> receivingInfoList) {
		this.receivingInfoList = receivingInfoList;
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
	public BigDecimal getRemainingRematchAmt() {
		return remainingRematchAmt;
	}
	public void setRemainingRematchAmt(BigDecimal remainingRematchAmt) {
		this.remainingRematchAmt = remainingRematchAmt;
	}
	public BigDecimal getPaAmountUsd() {
		return paAmountUsd;
	}
	public void setPaAmountUsd(BigDecimal paAmountUsd) {
		this.paAmountUsd = paAmountUsd;
	}
	
    
	
}