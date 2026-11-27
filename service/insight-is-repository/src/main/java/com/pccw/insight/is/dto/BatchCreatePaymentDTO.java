package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class BatchCreatePaymentDTO implements Serializable{



	/**
	 * 
	 */
	private static final long serialVersionUID = -1119886918975142238L;
	private int id;
	private int disbId;
	private BigDecimal disbAmount;
	private int voucherId;
	private BigDecimal voucherAmount;
	private String createUser;
	private String createDate;
	private String lastUpdateUser;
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
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
}