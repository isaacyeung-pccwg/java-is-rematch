package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CnCostItemsRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8184794352274804752L;
	
	@JsonProperty(value = "signed_company_id")
	private Integer signedCompanyId;
	@JsonProperty(value = "vendor_code")
	private String vendorCode;
	@JsonProperty(value = "currency")
	private String currency;
	@JsonProperty(value = "invoice_id")
	private Integer invoiceId;	
	@JsonProperty(value = "invoice_num")
	private String invoiceNum;	
	@JsonProperty(value = "vendor_ref")
	private String vendorRef;
	@JsonProperty(value = "po_number")
	private String poNumber;
	@JsonProperty(value = "cost_item_id")
	private String costItemId;
	@JsonProperty(value = "pr_id")
	private String prId;
	@JsonProperty(value = "limit")
	private Integer limit;
	@JsonProperty(value = "offset")
	private Integer offset;
	@JsonProperty(value = "sort_by")
	private String sortBy;
	@JsonProperty(value = "sort_sequence")
	private String sortSequence;
	@JsonProperty(value = "all_data")
	private Boolean allData;

	public Integer getSignedCompanyId() {
		return signedCompanyId;
	}
	public void setSignedCompanyId(Integer signedCompanyId) {
		this.signedCompanyId = signedCompanyId;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Integer getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}
	public String getInvoiceNum() {
		return invoiceNum;
	}
	public void setInvoiceNum(String invoiceNum) {
		this.invoiceNum = invoiceNum;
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
	public String getCostItemId() {
		return costItemId;
	}
	public void setCostItemId(String costItemId) {
		this.costItemId = costItemId;
	}
	public String getPrId() {
		return prId;
	}
	public void setPrId(String prId) {
		this.prId = prId;
	}
	public Integer getLimit() {
		return limit;
	}
	public Integer getOffset() {
		return offset;
	}
	public String getSortBy() {
		return sortBy;
	}
	public String getSortSequence() {
		return sortSequence;
	}
	public Boolean getAllData() {
		return allData;
	}
	public void setLimit(Integer limit) {
		this.limit = limit;
	}
	public void setOffset(Integer offset) {
		this.offset = offset;
	}
	public void setSortBy(String sortBy) {
		this.sortBy = sortBy;
	}
	public void setSortSequence(String sortSequence) {
		this.sortSequence = sortSequence;
	}
	public void setAllData(Boolean allData) {
		this.allData = allData;
	}	

	
}
