package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


public class CNOffsetFromMCDTO implements Serializable {

	

	/**
	 * 
	 */
	private static final long serialVersionUID = -5330696992575412130L;
	

	private Integer id;
	
	private Double crAmount;
	
	private Double crQuantity;

	private String createUser;
	
	private Date createDate;
	
	private String lastUpdUser;
	
	private Date lastUpdDate;
	
	private Integer originalInvLineID;
	
	private String glCode;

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

	public String getLastUpdUser() {
		return lastUpdUser;
	}

	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}

	public Date getLastUpdDate() {
		return lastUpdDate;
	}

	public void setLastUpdDate(Date lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
	}

	public Integer getOriginalInvLineID() {
		return originalInvLineID;
	}

	public void setOriginalInvLineID(Integer originalInvLineID) {
		this.originalInvLineID = originalInvLineID;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	
}
