package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CnCostItemResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7383418524976724976L;
	
	@JsonProperty("org_invoice_id")
	private String orgInvoiceId;
	
	@JsonProperty("org_invoice_line")
	private String orgInvoiceLine;
	
	@JsonProperty("invoice_line_id")
	private Integer invoiceLineId;
	
	@JsonProperty("vendor_ref")
	private String vendorRef;
	
	@JsonProperty("invoice_num")
	private String invoiceNum;
	
	@JsonProperty("cost_item_id")
	private Integer costItemId;
	
	@JsonProperty("currency")
	private String currency;
	
	@JsonProperty("unit_price")
	private Double unitPrice;
	
	@JsonProperty("charge_to_company")
	private String chargeToCompany;
	
	@JsonProperty("vendor")
	private String vendor;
	
	@JsonProperty("vendor_sr_number")
	private String vendorSrNumber;
	
	@JsonProperty("po_number")
	private String poNumber;
	
	@JsonProperty("pr_id")
	private String prId;
	
	@JsonProperty("service_id")
	private String serviceId;
	
	@JsonProperty("status")
	private String status;
	
	@JsonProperty("requester")
	private String requester;
	
	@JsonProperty("requester_fullname")
	private String requesterFullName;
	
	@JsonProperty("cost_item_matching_id")
	private Integer costItemMatchingId;
	
	@JsonProperty("type")
	private String type;

	public Integer getCostItemMatchingId() {
		return costItemMatchingId;
	}

	public void setCostItemMatchingId(Integer costItemMatchingId) {
		this.costItemMatchingId = costItemMatchingId;
	}

	public String getOrgInvoiceId() {
		return orgInvoiceId;
	}

	public void setOrgInvoiceId(String orgInvoiceId) {
		this.orgInvoiceId = orgInvoiceId;
	}

	public String getOrgInvoiceLine() {
		return orgInvoiceLine;
	}

	public void setOrgInvoiceLine(String orgInvoiceLine) {
		this.orgInvoiceLine = orgInvoiceLine;
	}

	public Integer getInvoiceLineId() {
		return invoiceLineId;
	}

	public void setInvoiceLineId(Integer invoiceLineId) {
		this.invoiceLineId = invoiceLineId;
	}

	public String getVendorRef() {
		return vendorRef;
	}

	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}

	public String getInvoiceNum() {
		return invoiceNum;
	}

	public void setInvoiceNum(String invoiceNum) {
		this.invoiceNum = invoiceNum;
	}

	public Integer getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(Integer costItemId) {
		this.costItemId = costItemId;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public String getChargeToCompany() {
		return chargeToCompany;
	}

	public void setChargeToCompany(String chargeToCompany) {
		this.chargeToCompany = chargeToCompany;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	public String getVendorSrNumber() {
		return vendorSrNumber;
	}

	public void setVendorSrNumber(String vendorSrNumber) {
		this.vendorSrNumber = vendorSrNumber;
	}

	public String getPoNumber() {
		return poNumber;
	}

	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}

	public String getPrId() {
		return prId;
	}

	public void setPrId(String prId) {
		this.prId = prId;
	}

	public String getServiceId() {
		return serviceId;
	}

	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public String getRequesterFullName() {
		return requesterFullName;
	}

	public void setRequesterFullName(String requesterFullName) {
		this.requesterFullName = requesterFullName;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

}
