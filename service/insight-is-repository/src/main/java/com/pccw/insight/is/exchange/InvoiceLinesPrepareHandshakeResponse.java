package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceLinesPrepareHandshakeResponse implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6534997545996106469L;


	@JsonProperty("invoice_line_id")
	private String invoiceLineId;
	
	@JsonProperty("current_step")
	private Integer currentStep;
	
	@JsonProperty("invoice_amount")
	private BigDecimal invoiceAmount;
	
	@JsonProperty("description")
	private String description;
	
	@JsonProperty("vendor_reference")
	private String vendorReference;
	
	@JsonProperty("tax_flag")
	private Integer taxFlag;
	
	@JsonProperty("dispute_amount")
	private BigDecimal disputeAmount;
	
	@JsonProperty("gl_code")
	private String glCode;
	
	@JsonProperty("total_match_ci_amount")
	private BigDecimal totalMatchCIAmt;
		
	@JsonProperty("tax_detail")
	private TaxDetailPrepareHandshakeResponse taxDetail;
	
	
	@JsonProperty("matched_cost_items")
	private List<MatchedCostItemsPrepareHandshakeResponse> matchedCostItems;


	public String getInvoiceLineId() {
		return invoiceLineId;
	}


	public void setInvoiceLineId(String invoiceLineId) {
		this.invoiceLineId = invoiceLineId;
	}


	public Integer getCurrentStep() {
		return currentStep;
	}


	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}


	public BigDecimal getInvoiceAmount() {
		return invoiceAmount;
	}


	public void setInvoiceAmount(BigDecimal invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public String getVendorReference() {
		return vendorReference;
	}


	public void setVendorReference(String vendorReference) {
		this.vendorReference = vendorReference;
	}


	public Integer getTaxFlag() {
		return taxFlag;
	}


	public void setTaxFlag(Integer taxFlag) {
		this.taxFlag = taxFlag;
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


	public TaxDetailPrepareHandshakeResponse getTaxDetail() {
		return taxDetail;
	}


	public void setTaxDetail(TaxDetailPrepareHandshakeResponse taxDetail) {
		this.taxDetail = taxDetail;
	}


	public List<MatchedCostItemsPrepareHandshakeResponse> getMatchedCostItems() {
		return matchedCostItems;
	}


	public void setMatchedCostItems(List<MatchedCostItemsPrepareHandshakeResponse> matchedCostItems) {
		this.matchedCostItems = matchedCostItems;
	}


	public BigDecimal getTotalMatchCIAmt() {
		return totalMatchCIAmt;
	}


	public void setTotalMatchCIAmt(BigDecimal totalMatchCIAmt) {
		this.totalMatchCIAmt = totalMatchCIAmt;
	}
	
}
