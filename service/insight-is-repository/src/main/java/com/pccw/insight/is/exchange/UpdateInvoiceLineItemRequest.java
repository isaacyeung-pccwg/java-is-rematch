package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateInvoiceLineItemRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7454272079855421042L;

	@JsonProperty("line_item_id")
	private Integer lineItemId;
	
	@JsonProperty("invoice_amt")
	private Double invoiceAmt;
	
	@JsonProperty("dispute_amt")
	private Double disputeAmt;
	
	@JsonProperty("paid_amt")
	private Double paidAmt;
	
	@JsonProperty("payment_amt")
	private Double paymentAmt;
	
	@JsonProperty("cn_offset_amt")
	private Double cnOffsetAmt;
	
	@JsonProperty("item_tax_amt")
	private Double itemTaxAmt;
	
	@JsonProperty("reverse_tax_amt")
	private Double reverseTaxAmt;
	
	@JsonProperty("invoice_line")
	private Integer invoiceLine;
	
	@JsonProperty("description")
	private String description;
	
	@JsonProperty("period_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date periodFrom;
	
	@JsonProperty("period_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date periodTo;
	
	@JsonProperty("charge_qty")
	private Double chargeQty;
	
	@JsonProperty("vendor_ref")
	private String vendorRef;
	
	@JsonProperty("po_num")
	private String poNum;
	
	@JsonProperty("netting_flag")
	private String nettingFlag;
	
	@JsonProperty("tax_flag")
	private Integer taxFlag;
	
	@JsonProperty("gl_code")
	private String glCode;
	
	@JsonProperty("tax_code")
	private String taxCode;
	
	@JsonProperty("pr_requester")
	private String PrRequester;
	
	@JsonProperty("current_step")
	private Integer currentStep;
	
	@JsonProperty("inv_current_step")
	private Integer invCurrentStep;

	@JsonProperty("line_status")
	private String lineStatus;
	
	@JsonProperty("line_status_in_db")
	private String lineStatusIndb;
	
	@JsonProperty("local_save_event_log")
	private List<InsertISLineItemEventLogRequest> eventLogList;
	
	@JsonProperty("cost_item_info_all_data")
	private List<CostItemRequest> costItemList;
	
	@JsonProperty("cn_original_invoice_all_data")
	private List<CNOriginalDetailRequest> cnOrgDetailList;
	
	public List<CostItemRequest> getCostItemList() {
		return costItemList;
	}

	public void setCostItemList(List<CostItemRequest> costItemList) {
		this.costItemList = costItemList;
	}

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public Double getInvoiceAmt() {
		return invoiceAmt;
	}

	public void setInvoiceAmt(Double invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	public Double getDisputeAmt() {
		return disputeAmt;
	}

	public void setDisputeAmt(Double disputeAmt) {
		this.disputeAmt = disputeAmt;
	}

	public Double getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(Double paidAmt) {
		this.paidAmt = paidAmt;
	}

	public Double getPaymentAmt() {
		return paymentAmt;
	}

	public void setPaymentAmt(Double paymentAmt) {
		this.paymentAmt = paymentAmt;
	}

	public Double getCnOffsetAmt() {
		return cnOffsetAmt;
	}

	public void setCnOffsetAmt(Double cnOffsetAmt) {
		this.cnOffsetAmt = cnOffsetAmt;
	}

	public Double getItemTaxAmt() {
		return itemTaxAmt;
	}

	public void setItemTaxAmt(Double itemTaxAmt) {
		this.itemTaxAmt = itemTaxAmt;
	}

	public Double getReverseTaxAmt() {
		return reverseTaxAmt;
	}

	public void setReverseTaxAmt(Double reverseTaxAmt) {
		this.reverseTaxAmt = reverseTaxAmt;
	}

	public Integer getInvoiceLine() {
		return invoiceLine;
	}

	public void setInvoiceLine(Integer invoiceLine) {
		this.invoiceLine = invoiceLine;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getPeriodFrom() {
		return periodFrom;
	}

	public void setPeriodFrom(Date periodFrom) {
		this.periodFrom = periodFrom;
	}

	public Date getPeriodTo() {
		return periodTo;
	}

	public void setPeriodTo(Date periodTo) {
		this.periodTo = periodTo;
	}

	public Double getChargeQty() {
		return chargeQty;
	}

	public void setChargeQty(Double chargeQty) {
		this.chargeQty = chargeQty;
	}

	public String getVendorRef() {
		return vendorRef;
	}

	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}

	public String getPoNum() {
		return poNum;
	}

	public void setPoNum(String poNum) {
		this.poNum = poNum;
	}

	public String getNettingFlag() {
		return nettingFlag;
	}

	public void setNettingFlag(String nettingFlag) {
		this.nettingFlag = nettingFlag;
	}

	public Integer getTaxFlag() {
		return taxFlag;
	}

	public void setTaxFlag(Integer taxFlag) {
		this.taxFlag = taxFlag;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public String getTaxCode() {
		return taxCode;
	}

	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}

	public String getPrRequester() {
		return PrRequester;
	}

	public void setPrRequester(String prRequester) {
		PrRequester = prRequester;
	}

	public Integer getCurrentStep() {
		return currentStep;
	}

	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}

	public Integer getInvCurrentStep() {
		return invCurrentStep;
	}

	public void setInvCurrentStep(Integer invCurrentStep) {
		this.invCurrentStep = invCurrentStep;
	}

	public String getLineStatus() {
		return lineStatus;
	}

	public void setLineStatus(String lineStatus) {
		this.lineStatus = lineStatus;
	}

	public List<InsertISLineItemEventLogRequest> getEventLogList() {
		return eventLogList;
	}

	public void setEventLogList(List<InsertISLineItemEventLogRequest> eventLogList) {
		this.eventLogList = eventLogList;
	}

	public List<CNOriginalDetailRequest> getCnOrgDetailList() {
		return cnOrgDetailList;
	}

	public void setCnOrgDetailList(List<CNOriginalDetailRequest> cnOrgDetailList) {
		this.cnOrgDetailList = cnOrgDetailList;
	}

	public String getLineStatusIndb() {
		return lineStatusIndb;
	}

	public void setLineStatusIndb(String lineStatusIndb) {
		this.lineStatusIndb = lineStatusIndb;
	}
	
}
