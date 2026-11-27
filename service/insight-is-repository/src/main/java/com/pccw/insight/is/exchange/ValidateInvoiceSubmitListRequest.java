package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ValidateInvoiceSubmitListRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8107160421518459762L;

	@JsonProperty("invoice_id")
	private Integer invoiceId;
	@JsonProperty("invoice_status")
	private String invoiceStatus;
	@JsonProperty("vendor_code")
	private String vendorCode;
	@JsonProperty("invoice_num")
	private String invoiceNum;
	@JsonProperty("line_item_list")
	private List<ValidateInvoiceSubmitRequest> lineItemList;
	@JsonProperty("document_checking")
	private Boolean documentChecking;
	
	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getInvoiceStatus() {
		return invoiceStatus;
	}

	public void setInvoiceStatus(String invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getInvoiceNum() {
		return invoiceNum;
	}

	public void setInvoiceNum(String invoiceNum) {
		this.invoiceNum = invoiceNum;
	}

	public List<ValidateInvoiceSubmitRequest> getLineItemList() {
		return lineItemList;
	}

	public void setLineItemList(List<ValidateInvoiceSubmitRequest> lineItemList) {
		this.lineItemList = lineItemList;
	}

	public Boolean getDocumentChecking() {
		return documentChecking;
	}

	public void setDocumentChecking(Boolean documentChecking) {
		this.documentChecking = documentChecking;
	}

}
