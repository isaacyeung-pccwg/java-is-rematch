package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ImportLineItemDatabaseValueResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7553432788645798352L;

	@JsonProperty("desc")
	private String desc;
	
	@JsonProperty("start_date")
	private String startDate;
	
	@JsonProperty("end_date")
	private String endDate;
	
	@JsonProperty("qty")
	private String qty;
	
	@JsonProperty("vendor_ref")
	private String vendorRef;
	
	@JsonProperty("po_number")
	private String poNumber;
	
	@JsonProperty("invoice_amount")
	private String invoiceAmount;
	
	@JsonProperty("disputed_amount")
	private String disputedAmount;
	
	@JsonProperty("pr_requester")
	private String prRequester;
	
	@JsonProperty("tax_info")
	private String taxInfo;
	
	@JsonProperty("gl_code")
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
