package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PostedPaymentDetailResponse implements Serializable {

	private static final long serialVersionUID = -1368653722771694569L;

	@JsonProperty("apply_to_num")
	private String applyToNum;
	@JsonProperty("amt_applied")
	private BigDecimal amount;
	@JsonProperty("vo_amt_applied")
	private BigDecimal voucherAmount;
	@JsonProperty("org_id")
	private String orgId;
	public String getApplyToNum() {
		return applyToNum;
	}
	public void setApplyToNum(String applyToNum) {
		this.applyToNum = applyToNum;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public BigDecimal getVoucherAmount() {
		return voucherAmount;
	}
	public void setVoucherAmount(BigDecimal voucherAmount) {
		this.voucherAmount = voucherAmount;
	}
	public String getOrgId() {
		return orgId;
	}
	public void setOrgId(String orgId) {
		this.orgId = orgId;
	}
	
}
