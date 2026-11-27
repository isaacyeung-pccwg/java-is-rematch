package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

public class CNCreditFilterResultDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 7035396377681940361L;
	
	private Integer id;
	private Integer costItemId;	
    private Integer originalInvoiceId;
	private String createUser;
	private Date createDate;	
	private String lastUpdUser;
	private Date lastUpdDate;	
	private Double crdQuantity;
	private Double crdAmount;
	private Double crQuantity;
	private Double crAmount;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getCostItemId() {
		return costItemId;
	}
	public void setCostItemId(Integer costItemId) {
		this.costItemId = costItemId;
	}
	public Integer getOriginalInvoiceId() {
		return originalInvoiceId;
	}
	public void setOriginalInvoiceId(Integer originalInvoiceId) {
		this.originalInvoiceId = originalInvoiceId;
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
	public Double getCrdQuantity() {
		return crdQuantity;
	}
	public void setCrdQuantity(Double crdQuantity) {
		this.crdQuantity = crdQuantity;
	}
	public Double getCrdAmount() {
		return crdAmount;
	}
	public void setCrdAmount(Double crdAmount) {
		this.crdAmount = crdAmount;
	}
	public Double getCrQuantity() {
		return crQuantity;
	}
	public void setCrQuantity(Double crQuantity) {
		this.crQuantity = crQuantity;
	}
	public Double getCrAmount() {
		return crAmount;
	}
	public void setCrAmount(Double crAmount) {
		this.crAmount = crAmount;
	}
			
}
