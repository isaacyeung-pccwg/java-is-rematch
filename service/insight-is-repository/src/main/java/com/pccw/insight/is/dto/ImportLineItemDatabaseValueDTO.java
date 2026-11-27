package com.pccw.insight.is.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ImportLineItemDatabaseValueDTO implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 7807966819824143089L;
	
	private String desc;
	
	private String startDate;
	
	private String endDate;
	
	private String qty;
	
	private String vendorRef;
	
	private String poNumber;
	
	private String invoiceAmount;
	
	private String disputedAmount;
	
	private String prRequester;
	
	private String taxInfo;
	
	private String glCode;

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getQty() {
		return qty;
	}

	public void setQty(String qty) {
		this.qty = qty;
	}

	public String getVendorRef() {
		return vendorRef;
	}

	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}

	public String getPoNumber() {
		return poNumber;
	}

	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}

	public String getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(String invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public String getDisputedAmount() {
		return disputedAmount;
	}

	public void setDisputedAmount(String disputedAmount) {
		this.disputedAmount = disputedAmount;
	}

	public String getPrRequester() {
		return prRequester;
	}

	public void setPrRequester(String prRequester) {
		this.prRequester = prRequester;
	}

	public String getTaxInfo() {
		return taxInfo;
	}

	public void setTaxInfo(String taxInfo) {
		this.taxInfo = taxInfo;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}
}
