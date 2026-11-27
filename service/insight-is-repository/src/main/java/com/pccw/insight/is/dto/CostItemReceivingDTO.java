package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class CostItemReceivingDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4080418810629235421L;

	private Integer id;
	private Integer ciMatchID;
	private Integer ciMatchReceiptID;
	private Integer receiptID;
	private Integer costItemID;
	private Timestamp receiveDate;
	private BigDecimal seQuantity;
	private BigDecimal seRemainingQuantity;
	private BigDecimal reQuantity;
	private BigDecimal paQuantity;
	private String createUser;
	private String lastUpdUser;
	private Timestamp createDate;
	private Timestamp lastUpdDate;
	private Timestamp confirmDate;
	private Timestamp reDateFrom;
	private Timestamp reDateTo;
	
	private Integer confirmFlag;
	private Integer handshakeFlag;
	private Integer epicorReceiptID;

	public BigDecimal getSeQuantity() {
		return seQuantity;
	}

	public void setSeQuantity(BigDecimal seQuantity) {
		this.seQuantity = seQuantity;
	}

	public BigDecimal getSeRemainingQuantity() {
		return seRemainingQuantity;
	}

	public void setSeRemainingQuantity(BigDecimal seRemainingQuantity) {
		this.seRemainingQuantity = seRemainingQuantity;
	}

	public BigDecimal getReQuantity() {
		return reQuantity;
	}

	public void setReQuantity(BigDecimal reQuantity) {
		this.reQuantity = reQuantity;
	}

	public BigDecimal getPaQuantity() {
		return paQuantity;
	}

	public void setPaQuantity(BigDecimal paQuantity) {
		this.paQuantity = paQuantity;
	}

	public String getCreateUser() {
		return createUser;
	}

	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

	public String getLastUpdUser() {
		return lastUpdUser;
	}

	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}

	public Timestamp getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Timestamp createDate) {
		this.createDate = createDate;
	}

	public Timestamp getLastUpdDate() {
		return lastUpdDate;
	}

	public void setLastUpdDate(Timestamp lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
	}

	public Timestamp getConfirmDate() {
		return confirmDate;
	}

	public void setConfirmDate(Timestamp confirmDate) {
		this.confirmDate = confirmDate;
	}

	public Timestamp getReDateFrom() {
		return reDateFrom;
	}

	public void setReDateFrom(Timestamp reDateFrom) {
		this.reDateFrom = reDateFrom;
	}

	public Timestamp getReDateTo() {
		return reDateTo;
	}

	public void setReDateTo(Timestamp reDateTo) {
		this.reDateTo = reDateTo;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getCiMatchID() {
		return ciMatchID;
	}

	public void setCiMatchID(Integer ciMatchID) {
		this.ciMatchID = ciMatchID;
	}

	public Integer getReceiptID() {
		return receiptID;
	}

	public void setReceiptID(Integer receiptID) {
		this.receiptID = receiptID;
	}

	public Integer getCostItemID() {
		return costItemID;
	}

	public void setCostItemID(Integer costItemID) {
		this.costItemID = costItemID;
	}

	public Timestamp getReceiveDate() {
		return receiveDate;
	}

	public void setReceiveDate(Timestamp receiveDate) {
		this.receiveDate = receiveDate;
	}

	public Integer getConfirmFlag() {
		return confirmFlag;
	}

	public void setConfirmFlag(Integer confirmFlag) {
		this.confirmFlag = confirmFlag;
	}

	public Integer getHandshakeFlag() {
		return handshakeFlag;
	}

	public void setHandshakeFlag(Integer handshakeFlag) {
		this.handshakeFlag = handshakeFlag;
	}

	public Integer getEpicorReceiptID() {
		return epicorReceiptID;
	}

	public void setEpicorReceiptID(Integer epicorReceiptID) {
		this.epicorReceiptID = epicorReceiptID;
	}

	public Integer getCiMatchReceiptID() {
		return ciMatchReceiptID;
	}

	public void setCiMatchReceiptID(Integer ciMatchReceiptID) {
		this.ciMatchReceiptID = ciMatchReceiptID;
	}
}
