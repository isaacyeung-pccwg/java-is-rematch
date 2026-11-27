package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CNOriginalDetailRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -105395755583619693L;

	@JsonProperty(value = "invoice_line_item_id")
	private Integer invoiceLineItemId;

	@JsonProperty(value = "is_match_ci_id")
	private Integer isMatchCiId;
	
	@JsonProperty(value = "cost_item_id")
	private Integer costItemId;
	
	@JsonProperty(value = "org_inv_line")
	private Integer orgInvLine;
	
	@JsonProperty(value = "org_inv_line_id")
	private Integer orgInvLineId;
	
	@JsonProperty(value = "org_invoice_id")
	private Integer orgInvoiceId;
	
	@JsonProperty(value = "vendor_circuit_id")
	private String vendorCircuitId;
	
	@JsonProperty(value = "po_num")
	private String poNum;
	
	@JsonProperty(value = "paid_currency")
	private String paidCurrency;
	
	@JsonProperty(value = "vendor_ref_no")
	private String vendorRefNo;
	
	@JsonProperty(value = "po_line_num")
	private Integer poLineNum;

	@JsonProperty(value = "paid_unit_price")
	private Double paidUnitPrice;
	
	@JsonProperty(value = "signed_company_id")
	private Integer signedCompanyId;
	
	@JsonProperty(value = "vendor_code")
	private String vendorCode;
	
	@JsonProperty(value = "req_detail_id")
	private Integer reqDetailId;
	
	@JsonProperty(value = "term_req_id")
	private Integer termReqId;
	
	@JsonProperty(value = "wo_num")
	private String woNum;
	
	@JsonProperty(value = "gl_code")
	private String glcode;
	
	@JsonProperty(value = "paid_quantity")
	private Double paidQuantity;
	
	@JsonProperty(value = "paid_amt")
	private Double paidAmt;
	
	@JsonProperty(value = "debit_memo_no")
	private String debitMemoNo;
	
	@JsonProperty(value = "cost_type")
	private String costType;
	
	@JsonProperty(value = "paid_amt_usd")
	private Double paidAmtUsd;
	
	@JsonProperty(value = "crd_quantity")
	private Double crdQuantity;
	
	@JsonProperty(value = "crd_amt_usd")
	private Double crdAmtUsd;
	
	@JsonProperty(value = "crd_amount")
	private Double crdAmount;
	
	@JsonProperty(value = "cr_quantity")
	private Double crQuantity;
	
	@JsonProperty(value = "cr_amt")
	private Double crAmount;
	
	@JsonProperty(value = "with_hold_amount")
	private Double withHoldAmount;
	
	@JsonProperty(value = "with_hold_amount_usd")
	private Double withHoldAmountUsd;
	
	@JsonProperty(value = "cn_type")
	private String cnType;
	
	@JsonProperty("cn_receiving_info_list")
	private List<CNOriginalReceivingDetailRequest> cnReceivingInfoList;
	
	public Integer getInvoiceLineItemId() {
		return invoiceLineItemId;
	}

	public void setInvoiceLineItemId(Integer invoiceLineItemId) {
		this.invoiceLineItemId = invoiceLineItemId;
	}

	public Integer getIsMatchCiId() {
		return isMatchCiId;
	}

	public void setIsMatchCiId(Integer isMatchCiId) {
		this.isMatchCiId = isMatchCiId;
	}

	public Integer getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(Integer costItemId) {
		this.costItemId = costItemId;
	}

	public Integer getOrgInvLineId() {
		return orgInvLineId;
	}

	public void setOrgInvLineId(Integer orgInvLineId) {
		this.orgInvLineId = orgInvLineId;
	}

	public Integer getOrgInvoiceId() {
		return orgInvoiceId;
	}

	public void setOrgInvoiceId(Integer orgInvoiceId) {
		this.orgInvoiceId = orgInvoiceId;
	}

	public String getVendorCircuitId() {
		return vendorCircuitId;
	}

	public void setVendorCircuitId(String vendorCircuitId) {
		this.vendorCircuitId = vendorCircuitId;
	}

	public String getPoNum() {
		return poNum;
	}

	public void setPoNum(String poNum) {
		this.poNum = poNum;
	}

	public String getPaidCurrency() {
		return paidCurrency;
	}

	public void setPaidCurrency(String paidCurrency) {
		this.paidCurrency = paidCurrency;
	}

	public String getVendorRefNo() {
		return vendorRefNo;
	}

	public void setVendorRefNo(String vendorRefNo) {
		this.vendorRefNo = vendorRefNo;
	}

	public Integer getPoLineNum() {
		return poLineNum;
	}

	public void setPoLineNum(Integer poLineNum) {
		this.poLineNum = poLineNum;
	}

	public Double getPaidUnitPrice() {
		return paidUnitPrice;
	}

	public void setPaidUnitPrice(Double paidUnitPrice) {
		this.paidUnitPrice = paidUnitPrice;
	}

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

	public Integer getReqDetailId() {
		return reqDetailId;
	}

	public void setReqDetailId(Integer reqDetailId) {
		this.reqDetailId = reqDetailId;
	}

	public Integer getTermReqId() {
		return termReqId;
	}

	public void setTermReqId(Integer termReqId) {
		this.termReqId = termReqId;
	}

	public String getWoNum() {
		return woNum;
	}

	public void setWoNum(String woNum) {
		this.woNum = woNum;
	}

	public String getGlcode() {
		return glcode;
	}

	public void setGlcode(String glcode) {
		this.glcode = glcode;
	}

	public Double getPaidQuantity() {
		return paidQuantity;
	}

	public void setPaidQuantity(Double paidQuantity) {
		this.paidQuantity = paidQuantity;
	}

	public Double getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(Double paidAmt) {
		this.paidAmt = paidAmt;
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

	public Double getPaidAmtUsd() {
		return paidAmtUsd;
	}

	public void setPaidAmtUsd(Double paidAmtUsd) {
		this.paidAmtUsd = paidAmtUsd;
	}

	public Double getCrdQuantity() {
		return crdQuantity;
	}

	public void setCrdQuantity(Double crdQuantity) {
		this.crdQuantity = crdQuantity;
	}

	public Double getCrdAmtUsd() {
		return crdAmtUsd;
	}

	public void setCrdAmtUsd(Double crdAmtUsd) {
		this.crdAmtUsd = crdAmtUsd;
	}

	public Double getCrdAmount() {
		return crdAmount;
	}

	public void setCrdAmount(Double crdAmount) {
		this.crdAmount = crdAmount;
	}

	public Double getWithHoldAmount() {
		return withHoldAmount;
	}

	public void setWithHoldAmount(Double withHoldAmount) {
		this.withHoldAmount = withHoldAmount;
	}

	public Double getWithHoldAmountUsd() {
		return withHoldAmountUsd;
	}

	public void setWithHoldAmountUsd(Double withHoldAmountUsd) {
		this.withHoldAmountUsd = withHoldAmountUsd;
	}

	public String getCnType() {
		return cnType;
	}

	public void setCnType(String cnType) {
		this.cnType = cnType;
	}

	public List<CNOriginalReceivingDetailRequest> getCnReceivingInfoList() {
		return cnReceivingInfoList;
	}

	public void setCnReceivingInfoList(List<CNOriginalReceivingDetailRequest> cnReceivingInfoList) {
		this.cnReceivingInfoList = cnReceivingInfoList;
	}

	public Integer getOrgInvLine() {
		return orgInvLine;
	}

	public void setOrgInvLine(Integer orgInvLine) {
		this.orgInvLine = orgInvLine;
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


}
