package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Calendar;

public class MatchCIDTO implements Serializable{

	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5124834321616535626L;
	
	
	private int id;
	private Integer invLineId;
	private Integer costItemId;
	private BigDecimal quantity;
	private BigDecimal amount;
	private String glCode;
	private Integer voucherId;
	private Integer voucherLine;
	private Integer orgInvId;
	private Integer orgInvLineId;
	private String createUser;
	private Timestamp createDate;
	private String lastUpdUser;
	private Timestamp lastUpdDate;
	
	private Integer originalInvoiceID;
	private Integer originalInvLineID;

	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}

	public Integer getInvLineId() {
		return invLineId;
	}

	public void setInvLineId(Integer invLineId) {
		this.invLineId = invLineId;
	}

	public Integer getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(Integer costItemId) {
		this.costItemId = costItemId;
	}

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public Integer getVoucherId() {
		return voucherId;
	}

	public void setVoucherId(Integer voucherId) {
		this.voucherId = voucherId;
	}

	public Integer getVoucherLine() {
		return voucherLine;
	}

	public void setVoucherLine(Integer voucherLine) {
		this.voucherLine = voucherLine;
	}

	public Integer getOrgInvId() {
		return orgInvId;
	}

	public void setOrgInvId(Integer orgInvId) {
		this.orgInvId = orgInvId;
	}

	public Integer getOrgInvLineId() {
		return orgInvLineId;
	}

	public void setOrgInvLineId(Integer orgInvLineId) {
		this.orgInvLineId = orgInvLineId;
	}

	public String getCreateUser() {
		return createUser;
	}

	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

	public Timestamp getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Timestamp createDate) {
		this.createDate = createDate;
	}

	public String getLastUpdUser() {
		return lastUpdUser;
	}

	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}

	public Timestamp getLastUpdDate() {
		return lastUpdDate;
	}

	public void setLastUpdDate(Timestamp lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
	}

	public Integer getOriginalInvoiceID() {
		return originalInvoiceID;
	}

	public void setOriginalInvoiceID(Integer originalInvoiceID) {
		this.originalInvoiceID = originalInvoiceID;
	}

	public Integer getOriginalInvLineID() {
		return originalInvLineID;
	}

	public void setOriginalInvLineID(Integer originalInvLineID) {
		this.originalInvLineID = originalInvLineID;
	}
	
	
}
