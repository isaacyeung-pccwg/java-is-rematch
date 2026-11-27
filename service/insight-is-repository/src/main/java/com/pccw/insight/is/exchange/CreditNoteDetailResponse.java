package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreditNoteDetailResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6149136148377482835L;

	@JsonProperty("invoice_line_item_id")
	private int invoiceLineItemId;
	@JsonProperty("invoice_line")
	private int invoiceLine;
	@JsonProperty("original_invoice_id")
	private int originalInvoiceId;
	@JsonProperty("original_line_item_id")
	private int originalLineItemId;
	@JsonProperty("original_invoice_line")
	private Integer originalInvoiceLine;
	@JsonProperty("invoice_id")
	private int invoiceId;
	@JsonProperty("invoice_full_id")
	private String invoiceFullId;
	@JsonProperty("gc_status")
	private String gcStatus;
	@JsonProperty("line_status")
	private String lineStatus;
	@JsonProperty("status")
	private String status;
	@JsonProperty("desc")
	private String desc;
	@JsonProperty("currency")
	private String currency;
	@JsonProperty("line_amt")
	private String lineAmt;
	@JsonProperty("offset_amt")
	private String offsetAmt;
	@JsonProperty("refund_amt")
	private String refundAmt;
	@JsonProperty("cost_item_id")
	private String costItemId;

	
	
	public String getInvoiceFullId() {
		return invoiceFullId;
	}

	public void setInvoiceFullId(String invoiceFullId) {
		this.invoiceFullId = invoiceFullId;
	}

	/**
	 * @return the invoiceLineItemId
	 */
	public int getInvoiceLineItemId() {
		return invoiceLineItemId;
	}

	/**
	 * @param invoiceLineItemId
	 *            the invoiceLineItemId to set
	 */
	public void setInvoiceLineItemId(int invoiceLineItemId) {
		this.invoiceLineItemId = invoiceLineItemId;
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
	 * @return the originalInvoiceId
	 */
	public int getOriginalInvoiceId() {
		return originalInvoiceId;
	}

	/**
	 * @param originalInvoiceId
	 *            the originalInvoiceId to set
	 */
	public void setOriginalInvoiceId(int originalInvoiceId) {
		this.originalInvoiceId = originalInvoiceId;
	}

	/**
	 * @return the originalLineItemId
	 */
	public int getOriginalLineItemId() {
		return originalLineItemId;
	}

	/**
	 * @param originalLineItemId
	 *            the originalLineItemId to set
	 */
	public void setOriginalLineItemId(int originalLineItemId) {
		this.originalLineItemId = originalLineItemId;
	}

	/**
	 * @return the originalInvoiceLine
	 */


	/**
	 * @return the invoiceId
	 */
	public int getInvoiceId() {
		return invoiceId;
	}

	

	public Integer getOriginalInvoiceLine() {
		return originalInvoiceLine;
	}

	public void setOriginalInvoiceLine(Integer originalInvoiceLine) {
		this.originalInvoiceLine = originalInvoiceLine;
	}

	/**
	 * @param invoiceId
	 *            the invoiceId to set
	 */
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	/**
	 * @return the gcStatus
	 */
	public String getGcStatus() {
		return gcStatus;
	}

	/**
	 * @param gcStatus
	 *            the gcStatus to set
	 */
	public void setGcStatus(String gcStatus) {
		this.gcStatus = gcStatus;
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
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @param status
	 *            the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @return the desc
	 */
	public String getDesc() {
		return desc;
	}

	/**
	 * @param desc
	 *            the desc to set
	 */
	public void setDesc(String desc) {
		this.desc = desc;
	}

	/**
	 * @return the currency
	 */
	public String getCurrency() {
		return currency;
	}

	/**
	 * @param currency
	 *            the currency to set
	 */
	public void setCurrency(String currency) {
		this.currency = currency;
	}

	/**
	 * @return the lineAmt
	 */
	public String getLineAmt() {
		return lineAmt;
	}

	/**
	 * @param lineAmt
	 *            the lineAmt to set
	 */

	public void setLineAmt(String lineAmt) {
		this.lineAmt = lineAmt;
	}
	

	/**
	 * @return the offsetAmt
	 */
	public String getOffsetAmt() {
		return offsetAmt;
	}



	/**
	 * @param offsetAmt
	 *            the offsetAmt to set
	 */
	public void setOffsetAmt(String offsetAmt) {
		this.offsetAmt = offsetAmt;
	}

	/**
	 * @return the refundAmt
	 */
	public String getRefundAmt() {
		return refundAmt;
	}

	/**
	 * @param refundAmt
	 *            the refundAmt to set
	 */
	public void setRefundAmt(String refundAmt) {
		this.refundAmt = refundAmt;
	}

	public String getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(String costItemId) {
		this.costItemId = costItemId;
	}
  
	/**
	 * @return the costItemId
	 */
     
}
