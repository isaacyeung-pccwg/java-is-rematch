package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


public class CNOffsetFromInvLineDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8944037589623181614L;
	
	
	
    private Integer id;
	
	private Double crAmount;
	
	private Double crQuantity;

	private String createUser;
	
	private Date createDate;
	
	private String lastUpdateUser;
	
	private Date lastUpdateDate;

	private String glCode;

	private Integer invLineID;
	
	private Integer originalInvoiceID;
	
	private Integer originalInvLine;

	private Integer originalInvLineID;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Double getCrAmount() {
		return crAmount;
	}

	public void setCrAmount(Double crAmount) {
		this.crAmount = crAmount;
	}

	public Double getCrQuantity() {
		return crQuantity;
	}

	public void setCrQuantity(Double crQuantity) {
		this.crQuantity = crQuantity;
	}

	public String getCreateUser() {
		return createUser;
	}

	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getLastUpdateUser() {
		return lastUpdateUser;
	}

	public void setLastUpdateUser(String lastUpdateUser) {
		this.lastUpdateUser = lastUpdateUser;
	}

	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public Integer getInvLineID() {
		return invLineID;
	}

	public void setInvLineID(Integer invLineID) {
		this.invLineID = invLineID;
	}

	public Integer getOriginalInvoiceID() {
		return originalInvoiceID;
	}

	public void setOriginalInvoiceID(Integer originalInvoiceID) {
		this.originalInvoiceID = originalInvoiceID;
	}

	public Integer getOriginalInvLine() {
		return originalInvLine;
	}

	public void setOriginalInvLine(Integer originalInvLine) {
		this.originalInvLine = originalInvLine;
	}

	public Integer getOriginalInvLineID() {
		return originalInvLineID;
	}

	public void setOriginalInvLineID(Integer originalInvLineID) {
		this.originalInvLineID = originalInvLineID;
	}
	
}
