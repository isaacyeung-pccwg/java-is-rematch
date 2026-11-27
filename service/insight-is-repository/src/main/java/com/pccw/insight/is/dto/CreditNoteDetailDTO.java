package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CreditNoteDetailDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5451361559727055093L;
	private Integer originalInvoiceId;
	private Integer id;
	private Integer invoiceLine;
	private int orgInvoiceLine;
	private int invoiceId;
	private String gcstatus;
	private String lineStatus;
	private String description;
	private String currency;

	private double amount;
	private double invAmount;
	private int costItemId;
	private int originalInvLineId;

	/**
	 * @return the originalInvoiceId
	 */
	public Integer getOriginalInvoiceId() {
		return originalInvoiceId;
	}

	/**
	 * @param originalInvoiceId
	 *            the originalInvoiceId to set
	 */
	public void setOriginalInvoiceId(Integer originalInvoiceId) {
		this.originalInvoiceId = originalInvoiceId;
	}

	/**
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * @return the invoiceLine
	 */
	public Integer getInvoiceLine() {
		return invoiceLine;
	}

	/**
	 * @param invoiceLine
	 *            the invoiceLine to set
	 */
	public void setInvoiceLine(Integer invoiceLine) {
		this.invoiceLine = invoiceLine;
	}

	/**
	 * @return the orgInvoiceLine
	 */
	public int getOrgInvoiceLine() {
		return orgInvoiceLine;
	}

	public void setOrgInvoiceLine(int orgInvoiceLine) {
		this.orgInvoiceLine = orgInvoiceLine;
	}


	/**
	 * @return the invoiceId
	 */
	public int getInvoiceId() {
		return invoiceId;
	}
	
	/**
	 * @param invoiceId
	 *            the invoiceId to set
	 */
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	/**
	 * @return the gcstatus
	 */
	public String getGcstatus() {
		return gcstatus;
	}

	/**
	 * @param gcstatus
	 *            the gcstatus to set
	 */
	public void setGcstatus(String gcstatus) {
		this.gcstatus = gcstatus;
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
	 * @return the amount
	 */
	public double getAmount() {
		return amount;
	}

	/**
	 * @param amount
	 *            the amount to set
	 */
	public void setAmount(double amount) {
		this.amount = amount;
	}

	/**
	 * @return the invAmount
	 */
	public double getInvAmount() {
		return invAmount;
	}

	/**
	 * @param invAmount
	 *            the invAmount to set
	 */
	public void setInvAmount(double invAmount) {
		this.invAmount = invAmount;
	}

	/**
	 * @return the costItemId
	 */
	public int getCostItemId() {
		return costItemId;
	}

	/**
	 * @param costItemId
	 *            the costItemId to set
	 */
	public void setCostItemId(int costItemId) {
		this.costItemId = costItemId;
	}

	/**
	 * @return the originalInvLineId
	 */
	public int getOriginalInvLineId() {
		return originalInvLineId;
	}

	/**
	 * @param originalInvLineId
	 *            the originalInvLineId to set
	 */
	public void setOriginalInvLineId(int originalInvLineId) {
		this.originalInvLineId = originalInvLineId;
	}

}
