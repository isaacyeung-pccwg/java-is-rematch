package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.pccw.insight.is.exchange.ReceivingInfoUpdateRequest;

public class CreateIsMatchCiDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;

	
	private String username;
	
	private Long id;  //ISMatchCI id
	private String costItemId;
	private Long invLineId;
	
	private Long voucherId;
	private Long voucherLine;
	
	private BigDecimal paAmount;    
	private BigDecimal paAmountUsd;     
	private BigDecimal paQuantity;   
	private String glCode;
	
	private List<ReceivingInfoUpdateRequest> receivingInfoList;
	
	private String errorMsg;
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getCostItemId() {
		return costItemId;
	}
	public void setCostItemId(String costItemId) {
		this.costItemId = costItemId;
	}
	public Long getInvLineId() {
		return invLineId;
	}
	public void setInvLineId(Long invLineId) {
		this.invLineId = invLineId;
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
	public String getGlCode() {
		return glCode;
	}
	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}
	public String getErrorMsg() {
		return errorMsg;
	}
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public BigDecimal getPaAmountUsd() {
		return paAmountUsd;
	}
	public void setPaAmountUsd(BigDecimal paAmountUsd) {
		this.paAmountUsd = paAmountUsd;
	}
	
}