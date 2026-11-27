package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;


public class CNReceivingInfoDTO implements Serializable {

	private static final long serialVersionUID = -8620541640100413918L;
	
	private Integer id;
	private Integer ciMatchID;
	private Integer ciMatchReceiptID;
	private Integer receiptID;
	private Timestamp confirmDate;	
	private String createUser;
	private Timestamp createDate;	
	private String lastUpdUser;
	private Timestamp lastUpdDate;
	private Double MPaidQuantity;	
	private Double MCrdQuantity;	
	private Double MCrQuantity;	
	private Timestamp ReDateFrom;	
	private Timestamp ReDateTo;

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

	public Integer getCiMatchReceiptID() {
		return ciMatchReceiptID;
	}

	public void setCiMatchReceiptID(Integer ciMatchReceiptID) {
		this.ciMatchReceiptID = ciMatchReceiptID;
	}

	public Timestamp getConfirmDate() {
		return confirmDate;
	}

	public void setConfirmDate(Timestamp confirmDate) {
		this.confirmDate = confirmDate;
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

	public Double getMPaidQuantity() {
		return MPaidQuantity;
	}

	public void setMPaidQuantity(Double mPaidQuantity) {
		MPaidQuantity = mPaidQuantity;
	}

	public Double getMCrdQuantity() {
		return MCrdQuantity;
	}

	public void setMCrdQuantity(Double mCrdQuantity) {
		MCrdQuantity = mCrdQuantity;
	}

	public Double getMCrQuantity() {
		return MCrQuantity;
	}

	public void setMCrQuantity(Double mCrQuantity) {
		MCrQuantity = mCrQuantity;
	}

	public Timestamp getReDateFrom() {
		return ReDateFrom;
	}

	public void setReDateFrom(Timestamp reDateFrom) {
		ReDateFrom = reDateFrom;
	}

	public Timestamp getReDateTo() {
		return ReDateTo;
	}

	public void setReDateTo(Timestamp reDateTo) {
		ReDateTo = reDateTo;
	}

	public Integer getReceiptID() {
		return receiptID;
	}

	public void setReceiptID(Integer receiptID) {
		this.receiptID = receiptID;
	}
	

	
	
}
