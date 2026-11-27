package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class TblISInvLineInfoByIDDTO implements Serializable{


	/**
	 * 
	 */
	private static final long serialVersionUID = -9116091848388844822L;
	
	private Integer invoiceId;
	private Integer currentStep;
	private Integer invoiceLine;
	
	public Integer getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}
	public Integer getCurrentStep() {
		return currentStep;
	}
	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}
	public Integer getInvoiceLine() {
		return invoiceLine;
	}
	public void setInvoiceLine(Integer invoiceLine) {
		this.invoiceLine = invoiceLine;
	}
	
	
	
}