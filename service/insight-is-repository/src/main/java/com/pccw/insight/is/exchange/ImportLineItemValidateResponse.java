package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ImportLineItemValidateResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4821184289724188359L;
	
	@JsonProperty("desc")
	private String desc;
	
	@JsonProperty("is_desc_valid")
	private Boolean isDescValid;
	
	@JsonProperty("desc_error_msg")
	private String descErrorMsg;

	@JsonProperty("start_date")
	private String startDate;
	
	@JsonProperty("is_start_date_valid")
	private Boolean isStartDateValid;
	
	@JsonProperty("start_date_error_msg")
	private String startDateErrorMsg;
	
	@JsonProperty("end_date")
	private String endDate;
	
	@JsonProperty("is_end_date_valid")
	private Boolean isEndDateValid;
	
	@JsonProperty("end_date_error_msg")
	private String endDateErrorMsg;
	
	@JsonProperty("qty")
	private String qty;
	
	@JsonProperty("is_qty_valid")
	private Boolean isQtyValid;
	
	@JsonProperty("qty_error_msg")
	private String qtyErrorMsg;
	
	@JsonProperty("vendor_ref")
	private String vendorRef;
	
	@JsonProperty("is_vendor_ref_valid")
	private Boolean isVendorRefValid;
	
	@JsonProperty("vendor_ref_error_msg")
	private String vendorRefErrorMsg;
	
	@JsonProperty("po_number")
	private String poNumber;
	
	@JsonProperty("is_po_number_valid")
	private Boolean isPoNumberValid;
	
	@JsonProperty("po_number_error_msg")
	private String poNumberErrorMsg;
	
	@JsonProperty("invoice_amount")
	private String invoiceAmount;
	
	@JsonProperty("is_invoice_amount_valid")
	private Boolean isInvoiceAmountValid;
	
	@JsonProperty("invoice_amount_error_msg")
	private String invoiceAmountErrorMsg;
	
	@JsonProperty("disputed_amount")
	private String disputedAmount;
	
	@JsonProperty("is_disputed_amount_valid")
	private Boolean isDisputedAmountValid;

	@JsonProperty("disputed_amount_error_msg")
	private String disputedAmountErrorMsg;
	
	@JsonProperty("pr_requester")
	private String prRequester;
	
	@JsonProperty("is_pr_requester_valid")
	private Boolean isPrRequesterValid;
	
	@JsonProperty("pr_requester_error_msg")
	private String prRequesterErrorMsg;
	
	@JsonProperty("tax_info")
	private String taxInfo;
	
	@JsonProperty("is_tax_info_valid")
	private Boolean isTaxInfoValid;
	
	@JsonProperty("tax_info_error_msg")
	private String taxInfoErrorMsg;
	
	@JsonProperty("gl_code")
	private String glCode;
	
	@JsonProperty("is_gl_code_valid")
	private Boolean isGlCodeValid;
	
	@JsonProperty("gl_code_error_msg")
	private String glCodeErrorMsg;

	@JsonProperty("row_has_error")
	private Boolean rowHasError;
	
	@JsonProperty("row_error_msg")
	private List<String> rowErrorMsg;
	
	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public Boolean getIsDescValid() {
		return isDescValid;
	}

	public void setIsDescValid(Boolean isDescValid) {
		this.isDescValid = isDescValid;
	}

	public String getDescErrorMsg() {
		return descErrorMsg;
	}

	public void setDescErrorMsg(String descErrorMsg) {
		this.descErrorMsg = descErrorMsg;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public Boolean getIsStartDateValid() {
		return isStartDateValid;
	}

	public void setIsStartDateValid(Boolean isStartDateValid) {
		this.isStartDateValid = isStartDateValid;
	}

	public String getStartDateErrorMsg() {
		return startDateErrorMsg;
	}

	public void setStartDateErrorMsg(String startDateErrorMsg) {
		this.startDateErrorMsg = startDateErrorMsg;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public Boolean getIsEndDateValid() {
		return isEndDateValid;
	}

	public void setIsEndDateValid(Boolean isEndDateValid) {
		this.isEndDateValid = isEndDateValid;
	}

	public String getEndDateErrorMsg() {
		return endDateErrorMsg;
	}

	public void setEndDateErrorMsg(String endDateErrorMsg) {
		this.endDateErrorMsg = endDateErrorMsg;
	}

	public String getQty() {
		return qty;
	}

	public void setQty(String qty) {
		this.qty = qty;
	}

	public Boolean getIsQtyValid() {
		return isQtyValid;
	}

	public void setIsQtyValid(Boolean isQtyValid) {
		this.isQtyValid = isQtyValid;
	}

	public String getQtyErrorMsg() {
		return qtyErrorMsg;
	}

	public void setQtyErrorMsg(String qtyErrorMsg) {
		this.qtyErrorMsg = qtyErrorMsg;
	}

	public String getVendorRef() {
		return vendorRef;
	}

	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}

	public Boolean getIsVendorRefValid() {
		return isVendorRefValid;
	}

	public void setIsVendorRefValid(Boolean isVendorRefValid) {
		this.isVendorRefValid = isVendorRefValid;
	}

	public String getVendorRefErrorMsg() {
		return vendorRefErrorMsg;
	}

	public void setVendorRefErrorMsg(String vendorRefErrorMsg) {
		this.vendorRefErrorMsg = vendorRefErrorMsg;
	}

	public String getPoNumber() {
		return poNumber;
	}

	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}

	public Boolean getIsPoNumberValid() {
		return isPoNumberValid;
	}

	public void setIsPoNumberValid(Boolean isPoNumberValid) {
		this.isPoNumberValid = isPoNumberValid;
	}

	public String getPoNumberErrorMsg() {
		return poNumberErrorMsg;
	}

	public void setPoNumberErrorMsg(String poNumberErrorMsg) {
		this.poNumberErrorMsg = poNumberErrorMsg;
	}

	public String getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(String invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public Boolean getIsInvoiceAmountValid() {
		return isInvoiceAmountValid;
	}

	public void setIsInvoiceAmountValid(Boolean isInvoiceAmountValid) {
		this.isInvoiceAmountValid = isInvoiceAmountValid;
	}

	public String getInvoiceAmountErrorMsg() {
		return invoiceAmountErrorMsg;
	}

	public void setInvoiceAmountErrorMsg(String invoiceAmountErrorMsg) {
		this.invoiceAmountErrorMsg = invoiceAmountErrorMsg;
	}

	public String getDisputedAmount() {
		return disputedAmount;
	}

	public void setDisputedAmount(String disputedAmount) {
		this.disputedAmount = disputedAmount;
	}

	public Boolean getIsDisputedAmountValid() {
		return isDisputedAmountValid;
	}

	public void setIsDisputedAmountValid(Boolean isDisputedAmountValid) {
		this.isDisputedAmountValid = isDisputedAmountValid;
	}

	public String getDisputedAmountErrorMsg() {
		return disputedAmountErrorMsg;
	}

	public void setDisputedAmountErrorMsg(String disputedAmountErrorMsg) {
		this.disputedAmountErrorMsg = disputedAmountErrorMsg;
	}

	public String getPrRequester() {
		return prRequester;
	}

	public void setPrRequester(String prRequester) {
		this.prRequester = prRequester;
	}

	public Boolean getIsPrRequesterValid() {
		return isPrRequesterValid;
	}

	public void setIsPrRequesterValid(Boolean isPrRequesterValid) {
		this.isPrRequesterValid = isPrRequesterValid;
	}

	public String getPrRequesterErrorMsg() {
		return prRequesterErrorMsg;
	}

	public void setPrRequesterErrorMsg(String prRequesterErrorMsg) {
		this.prRequesterErrorMsg = prRequesterErrorMsg;
	}

	public String getTaxInfo() {
		return taxInfo;
	}

	public void setTaxInfo(String taxInfo) {
		this.taxInfo = taxInfo;
	}

	public Boolean getIsTaxInfoValid() {
		return isTaxInfoValid;
	}

	public void setIsTaxInfoValid(Boolean isTaxInfoValid) {
		this.isTaxInfoValid = isTaxInfoValid;
	}

	public String getTaxInfoErrorMsg() {
		return taxInfoErrorMsg;
	}

	public void setTaxInfoErrorMsg(String taxInfoErrorMsg) {
		this.taxInfoErrorMsg = taxInfoErrorMsg;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public Boolean getIsGlCodeValid() {
		return isGlCodeValid;
	}

	public void setIsGlCodeValid(Boolean isGlCodeValid) {
		this.isGlCodeValid = isGlCodeValid;
	}

	public String getGlCodeErrorMsg() {
		return glCodeErrorMsg;
	}

	public void setGlCodeErrorMsg(String glCodeErrorMsg) {
		this.glCodeErrorMsg = glCodeErrorMsg;
	}

	public Boolean getRowHasError() {
		return rowHasError;
	}

	public void setRowHasError(Boolean rowHasError) {
		this.rowHasError = rowHasError;
	}

	public List<String> getRowErrorMsg() {
		return rowErrorMsg;
	}

	public void setRowErrorMsg(List<String> rowErrorMsg) {
		this.rowErrorMsg = rowErrorMsg;
	}
	
}
