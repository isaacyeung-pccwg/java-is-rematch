package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;


public class CNCreditBackCostItemDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5330696992575412130L;
	
	private Integer id;	
	
	private Double crdQuantity;
	
	private Double crdAmount;
	
	private Double crQuantity;
	
	private Double crAmount;
	
	private String createUser;
	
	private Date createDate;	
	
	private String lastUpdUser;
	
	private Date lastUpdDate;	

	private Integer invLineID;
	
	private Integer costItemID;
	
	private String vendorCircuitID;

	private String poNumber;
	
	private String vendorRefNo;
	
	private Integer pOLineNum;
	
	private Double paidUnitPrice;
	
	private Integer signedCo;
	
	private String vendorCode;
		
	private Integer reqDetailID;
	
	private Integer termReqID;
	
	private String woNum;
	
	private String glCode;
	
	private Double paidQuantity;
	 
	private Double paidAmount;
	
	private String debitMemoNo;
	
	private String costType;
	
	private Integer originalInvoiceID ;
	
	private String paidCurrency;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public Integer getInvLineID() {
		return invLineID;
	}

	public void setInvLineID(Integer invLineID) {
		this.invLineID = invLineID;
	}

	public Integer getCostItemID() {
		return costItemID;
	}

	public void setCostItemID(Integer costItemID) {
		this.costItemID = costItemID;
	}

	public String getVendorCircuitID() {
		return vendorCircuitID;
	}

	public void setVendorCircuitID(String vendorCircuitID) {
		this.vendorCircuitID = vendorCircuitID;
	}

	public String getPoNumber() {
		return poNumber;
	}

	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}

	public String getVendorRefNo() {
		return vendorRefNo;
	}

	public void setVendorRefNo(String vendorRefNo) {
		this.vendorRefNo = vendorRefNo;
	}

	public Integer getpOLineNum() {
		return pOLineNum;
	}

	public void setpOLineNum(Integer pOLineNum) {
		this.pOLineNum = pOLineNum;
	}

	public Double getPaidUnitPrice() {
		return paidUnitPrice;
	}

	public void setPaidUnitPrice(Double paidUnitPrice) {
		this.paidUnitPrice = paidUnitPrice;
	}

	public Integer getSignedCo() {
		return signedCo;
	}

	public void setSignedCo(Integer signedCo) {
		this.signedCo = signedCo;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public Integer getReqDetailID() {
		return reqDetailID;
	}

	public void setReqDetailID(Integer reqDetailID) {
		this.reqDetailID = reqDetailID;
	}

	public Integer getTermReqID() {
		return termReqID;
	}

	public void setTermReqID(Integer termReqID) {
		this.termReqID = termReqID;
	}

	public String getWoNum() {
		return woNum;
	}

	public void setWoNum(String woNum) {
		this.woNum = woNum;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public Double getPaidQuantity() {
		return paidQuantity;
	}

	public void setPaidQuantity(Double paidQuantity) {
		this.paidQuantity = paidQuantity;
	}

	public Double getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}

	public String getDebitMemoNo() {
		return debitMemoNo;
	}

	public void setDebitMemoNo(String debitMemoNo) {
		this.debitMemoNo = debitMemoNo;
	}

	public String getCostType() {
		return costType;
	}

	public void setCostType(String costType) {
		this.costType = costType;
	}

	public Integer getOriginalInvoiceID() {
		return originalInvoiceID;
	}

	public void setOriginalInvoiceID(Integer originalInvoiceID) {
		this.originalInvoiceID = originalInvoiceID;
	}

	public String getPaidCurrency() {
		return paidCurrency;
	}

	public void setPaidCurrency(String paidCurrency) {
		this.paidCurrency = paidCurrency;
	}
		
}
