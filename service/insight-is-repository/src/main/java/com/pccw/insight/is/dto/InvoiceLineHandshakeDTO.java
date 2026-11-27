package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class InvoiceLineHandshakeDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2749076507456674898L;
	
	private Integer id;
	private BigDecimal invAmount;
	private Integer currentStep;
	private String description;
	private String vendorRef;
	private Integer taxFlag;
	private String taxCode;
	private BigDecimal disputeAmount;
	private String glCode;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public BigDecimal getInvAmount() {
		return invAmount;
	}
	public void setInvAmount(BigDecimal invAmount) {
		this.invAmount = invAmount;
	}
	public Integer getCurrentStep() {
		return currentStep;
	}
	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getVendorRef() {
		return vendorRef;
	}
	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}
	public Integer getTaxFlag() {
		return taxFlag;
	}
	public void setTaxFlag(Integer taxFlag) {
		this.taxFlag = taxFlag;
	}
	public String getTaxCode() {
		return taxCode;
	}
	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}
	public BigDecimal getDisputeAmount() {
		return disputeAmount;
	}
	public void setDisputeAmount(BigDecimal disputeAmount) {
		this.disputeAmount = disputeAmount;
	}
	public String getGlCode() {
		return glCode;
	}
	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}
		
}
