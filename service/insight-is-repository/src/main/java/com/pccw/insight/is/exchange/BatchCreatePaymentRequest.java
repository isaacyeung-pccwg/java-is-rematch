package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonProperty;

public class BatchCreatePaymentRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1273213224088259505L;

	@JsonProperty(value = "disbursement_id",required = false)
	private int disbId;
	@JsonProperty(value = "disbursement_amount",required = true)
	private BigDecimal disbAmount;
	@JsonProperty("voucher_id")
	private int voucherId;
	@JsonProperty("voucher_amount")
	private BigDecimal voucherAmount;
	@JsonProperty("create_user")
	private String createUser;
	@JsonProperty(value = "create_date",required = false)
	private String createDate;
	@JsonProperty("last_update_user")
	private String lastUpdateUser;
	@JsonProperty(value = "last_update_date",required = false)
	private String lastUpdateDate;
	public BigDecimal getDisbAmount() {
		return disbAmount;
	}
	public void setDisbAmount(BigDecimal disbAmount) {
		this.disbAmount = disbAmount;
	}
	public int getVoucherId() {
		return voucherId;
	}
	public void setVoucherId(int voucherId) {
		this.voucherId = voucherId;
	}
	public BigDecimal getVoucherAmount() {
		return voucherAmount;
	}
	public void setVoucherAmount(BigDecimal voucherAmount) {
		this.voucherAmount = voucherAmount;
	}
	public String getCreateUser() {
		return createUser;
	}
	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}
	public String getLastUpdateUser() {
		return lastUpdateUser;
	}
	public void setLastUpdateUser(String lastUpdateUser) {
		this.lastUpdateUser = lastUpdateUser;
	}
	public String getLastUpdateDate() {
		return lastUpdateDate;
	}
	public void setLastUpdateDate(String lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}
	public String getCreateDate() {
		return createDate;
	}
	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}
	public int getDisbId() {
		return disbId;
	}
	public void setDisbId(int disbId) {
		this.disbId = disbId;
	}

	
}
