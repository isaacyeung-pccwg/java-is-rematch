package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemListRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3509161219219051525L;

	@JsonProperty("invoice_amt")
	@NotNull
	private Double invoiceAmt;

	@JsonProperty("dispute_amt")
	@NotNull
	private Double disputeAmt;

	@JsonProperty("paid_amt")
	@NotNull
	private Double paidAmt;

	@JsonProperty("payment_amt")
	@NotNull
	private Double paymentAmt;

	@JsonProperty("period_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date periodFrom;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	@JsonProperty("period_to")
	private Date periodTo;

	@JsonProperty("cn_offset_amt")
	@NotNull
	private Double cnOffsetAmt;

	@JsonProperty("item_tax_amt")
	@NotNull
	private Double itemTaxAmt;

	@JsonProperty("item_reverse_tax_amt")
	@NotNull
	private Double itemReverseTaxAmt;

	@JsonProperty("invoice_line")
	@NotNull
	private int invoiceLine;

	@JsonProperty("description")
	@NotNull
	private String description;
	@JsonProperty("lilne_status")
	private String lineStatus;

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
	private String prRequester;
	@JsonProperty("current_step")
	private Integer currentStep;
	@JsonProperty("inv_current_step")
	@NotNull
	private Integer invCurrentStep;

	@JsonProperty("invoice_status")
	@NotNull
	private String invoiceStatus;

	/**
	 * @return the invoiceAmt
	 */
	public Double getInvoiceAmt() {
		return invoiceAmt;
	}

	/**
	 * @param invoiceAmt
	 *            the invoiceAmt to set
	 */
	public void setInvoiceAmt(Double invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	/**
	 * @return the disputeAmt
	 */
	public Double getDisputeAmt() {
		return disputeAmt;
	}

	/**
	 * @param disputeAmt
	 *            the disputeAmt to set
	 */
	public void setDisputeAmt(Double disputeAmt) {
		this.disputeAmt = disputeAmt;
	}

	/**
	 * @return the paidAmt
	 */
	public Double getPaidAmt() {
		return paidAmt;
	}

	/**
	 * @param paidAmt
	 *            the paidAmt to set
	 */
	public void setPaidAmt(Double paidAmt) {
		this.paidAmt = paidAmt;
	}

	/**
	 * @return the paymentAmt
	 */
	public Double getPaymentAmt() {
		return paymentAmt;
	}

	/**
	 * @param paymentAmt
	 *            the paymentAmt to set
	 */
	public void setPaymentAmt(Double paymentAmt) {
		this.paymentAmt = paymentAmt;
	}

	/**
	 * @return the periodFrom
	 */
	public Date getPeriodFrom() {
		return periodFrom;
	}

	/**
	 * @param periodFrom
	 *            the periodFrom to set
	 */
	public void setPeriodFrom(Date periodFrom) {
		this.periodFrom = periodFrom;
	}

	/**
	 * @return the periodTo
	 */
	public Date getPeriodTo() {
		return periodTo;
	}

	/**
	 * @param periodTo
	 *            the periodTo to set
	 */
	public void setPeriodTo(Date periodTo) {
		this.periodTo = periodTo;
	}

	/**
	 * @return the cnOffsetAmt
	 */
	public Double getCnOffsetAmt() {
		return cnOffsetAmt;
	}

	/**
	 * @param cnOffsetAmt
	 *            the cnOffsetAmt to set
	 */
	public void setCnOffsetAmt(Double cnOffsetAmt) {
		this.cnOffsetAmt = cnOffsetAmt;
	}

	/**
	 * @return the itemTaxAmt
	 */
	public Double getItemTaxAmt() {
		return itemTaxAmt;
	}

	/**
	 * @param itemTaxAmt
	 *            the itemTaxAmt to set
	 */
	public void setItemTaxAmt(Double itemTaxAmt) {
		this.itemTaxAmt = itemTaxAmt;
	}

	/**
	 * @return the itemReverseTaxAmt
	 */
	public Double getItemReverseTaxAmt() {
		return itemReverseTaxAmt;
	}

	/**
	 * @param itemReverseTaxAmt
	 *            the itemReverseTaxAmt to set
	 */
	public void setItemReverseTaxAmt(Double itemReverseTaxAmt) {
		this.itemReverseTaxAmt = itemReverseTaxAmt;
	}

	/**
	 * @return the invoiceLine
	 */
	public int getInvoiceLine() {
		return invoiceLine;
	}

	/**
	 * @param invoiceLine
	 *            the invoiceLine to set
	 */
	public void setInvoiceLine(int invoiceLine) {
		this.invoiceLine = invoiceLine;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description
	 *            the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return the lineStatus
	 */
	public String getLineStatus() {
		return lineStatus;
	}

	/**
	 * @param lineStatus
	 *            the lineStatus to set
	 */
	public void setLineStatus(String lineStatus) {
		this.lineStatus = lineStatus;
	}

	/**
	 * @return the chargeQty
	 */
	public Double getChargeQty() {
		return chargeQty;
	}

	/**
	 * @param chargeQty
	 *            the chargeQty to set
	 */
	public void setChargeQty(Double chargeQty) {
		this.chargeQty = chargeQty;
	}

	/**
	 * @return the vendorRef
	 */
	public String getVendorRef() {
		return vendorRef;
	}

	/**
	 * @param vendorRef
	 *            the vendorRef to set
	 */
	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}

	/**
	 * @return the poNum
	 */
	public String getPoNum() {
		return poNum;
	}

	/**
	 * @param poNum
	 *            the poNum to set
	 */
	public void setPoNum(String poNum) {
		this.poNum = poNum;
	}

	/**
	 * @return the nettingFlag
	 */
	public String getNettingFlag() {
		return nettingFlag;
	}

	/**
	 * @param nettingFlag
	 *            the nettingFlag to set
	 */
	public void setNettingFlag(String nettingFlag) {
		this.nettingFlag = nettingFlag;
	}

	/**
	 * @return the taxFlag
	 */
	public Integer getTaxFlag() {
		return taxFlag;
	}

	/**
	 * @param taxFlag
	 *            the taxFlag to set
	 */
	public void setTaxFlag(Integer taxFlag) {
		this.taxFlag = taxFlag;
	}

	/**
	 * @return the glCode
	 */
	public String getGlCode() {
		return glCode;
	}

	/**
	 * @param glCode
	 *            the glCode to set
	 */
	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	/**
	 * @return the taxCode
	 */
	public String getTaxCode() {
		return taxCode;
	}

	/**
	 * @param taxCode
	 *            the taxCode to set
	 */
	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}

	/**
	 * @return the prRequester
	 */
	public String getPrRequester() {
		return prRequester;
	}

	/**
	 * @param prRequester
	 *            the prRequester to set
	 */
	public void setPrRequester(String prRequester) {
		this.prRequester = prRequester;
	}

	/**
	 * @return the currentStep
	 */
	public Integer getCurrentStep() {
		return currentStep;
	}

	/**
	 * @param currentStep
	 *            the currentStep to set
	 */
	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}

	/**
	 * @return the invCurrentStep
	 */
	public Integer getInvCurrentStep() {
		return invCurrentStep;
	}

	/**
	 * @param invCurrentStep
	 *            the invCurrentStep to set
	 */
	public void setInvCurrentStep(Integer invCurrentStep) {
		this.invCurrentStep = invCurrentStep;
	}

	/**
	 * @return the invoiceStatus
	 */
	public String getInvoiceStatus() {
		return invoiceStatus;
	}

	/**
	 * @param invoiceStatus
	 *            the invoiceStatus to set
	 */
	public void setInvoiceStatus(String invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}

}
