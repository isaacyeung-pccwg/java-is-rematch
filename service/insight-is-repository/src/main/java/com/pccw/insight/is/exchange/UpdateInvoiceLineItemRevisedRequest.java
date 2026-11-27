package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateInvoiceLineItemRevisedRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2630514075326707756L;

	@JsonProperty("line_item_id")
	private Integer lineItemId;
	
	@JsonProperty("invoice_amt")
	private BigDecimal invoiceAmt;
	
	@JsonProperty("dispute_amt")
	private BigDecimal disputeAmt;
	
	@JsonProperty("payment_amt")
	private BigDecimal paymentAmt;
	
	@JsonProperty("cn_offset_amt")
	private BigDecimal cnOffsetAmt;
	
	@JsonProperty("item_tax_amt")
	private BigDecimal itemTaxAmt;
	
	@JsonProperty("reverse_tax_amt")
	private BigDecimal reverseTaxAmt;
	
	@JsonProperty("invoice_line_number")
	private Integer invoiceLineNumber;
	
	@JsonProperty("description")
	private String description;
	
	@JsonProperty("period_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date periodFrom;
	
	@JsonProperty("period_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date periodTo;
	
	@JsonProperty("charge_qty")
	private BigDecimal chargeQty;
	
	@JsonProperty("vendor_ref")
	private String vendorRef;
	
	@JsonProperty("payment_flag")
	private String paymentFlag;
	
	@JsonProperty("tax_flag")
	private Integer taxFlag;
	
	@JsonProperty("gl_code")
	private String glCode;
	
	@JsonProperty("tax_code")
	private String taxCode;
	
	@JsonProperty("pr_requester")
	private String prRequester;
	
	@JsonProperty("po_num")
	private String poNum;

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public BigDecimal getInvoiceAmt() {
		return invoiceAmt;
	}

	public void setInvoiceAmt(BigDecimal invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	public BigDecimal getDisputeAmt() {
		return disputeAmt;
	}

	public void setDisputeAmt(BigDecimal disputeAmt) {
		this.disputeAmt = disputeAmt;
	}

	public BigDecimal getPaymentAmt() {
		return paymentAmt;
	}

	public void setPaymentAmt(BigDecimal paymentAmt) {
		this.paymentAmt = paymentAmt;
	}

	public BigDecimal getCnOffsetAmt() {
		return cnOffsetAmt;
	}

	public void setCnOffsetAmt(BigDecimal cnOffsetAmt) {
		this.cnOffsetAmt = cnOffsetAmt;
	}

	public BigDecimal getItemTaxAmt() {
		return itemTaxAmt;
	}

	public void setItemTaxAmt(BigDecimal itemTaxAmt) {
		this.itemTaxAmt = itemTaxAmt;
	}

	public BigDecimal getReverseTaxAmt() {
		return reverseTaxAmt;
	}

	public void setReverseTaxAmt(BigDecimal reverseTaxAmt) {
		this.reverseTaxAmt = reverseTaxAmt;
	}

	public Integer getInvoiceLineNumber() {
		return invoiceLineNumber;
	}

	public void setInvoiceLineNumber(Integer invoiceLineNumber) {
		this.invoiceLineNumber = invoiceLineNumber;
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

	public BigDecimal getChargeQty() {
		return chargeQty;
	}

	public void setChargeQty(BigDecimal chargeQty) {
		this.chargeQty = chargeQty;
	}

	public String getVendorRef() {
		return vendorRef;
	}

	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}

	public String getPaymentFlag() {
		return paymentFlag;
	}

	public void setPaymentFlag(String paymentFlag) {
		this.paymentFlag = paymentFlag;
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

	public String getPrRequester() {
		return prRequester;
	}

	public String getPoNum() {
		return poNum;
	}

	public void setPoNum(String poNum) {
		this.poNum = poNum;
	}

	public void setPrRequester(String prRequester) {
		this.prRequester = prRequester;
	}

	public String getTaxCode() {
		return taxCode;
	}

	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}		
}
