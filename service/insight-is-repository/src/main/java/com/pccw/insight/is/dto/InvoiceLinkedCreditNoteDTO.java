package com.pccw.insight.is.dto;

import java.io.Serializable;

public class InvoiceLinkedCreditNoteDTO implements Serializable{	
	/**
	 * 
	 */
	private static final long serialVersionUID = 9025055220590788387L;
	
	private Integer invLineID;	
	private double amount;
	private int invoiceId;
	private String description;
	private Integer currentStep;
	public Integer getInvLineID() {
		return invLineID;
	}
	public void setInvLineID(Integer invLineID) {
		this.invLineID = invLineID;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public int getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Integer getCurrentStep() {
		return currentStep;
	}
	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}
}
