package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TaxRateFromTaxCodeResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 3847248754870419391L;

	@JsonProperty("rate")
	private Double rate;	
	
	@JsonProperty("tax_account")
	private String taxAccount;

	@JsonProperty("reverse_tax_account")
	private String reverseTaxAccount;
	
	@JsonProperty("non_deduct_account")
	private String nonDeductAccount;
	
	@JsonProperty("reverse_rate")
	private String reverseRate;

	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public String getTaxAccount() {
		return taxAccount;
	}

	public void setTaxAccount(String taxAccount) {
		this.taxAccount = taxAccount;
	}

	public String getReverseTaxAccount() {
		return reverseTaxAccount;
	}

	public void setReverseTaxAccount(String reverseTaxAccount) {
		this.reverseTaxAccount = reverseTaxAccount;
	}

	public String getNonDeductAccount() {
		return nonDeductAccount;
	}

	public void setNonDeductAccount(String nonDeductAccount) {
		this.nonDeductAccount = nonDeductAccount;
	}

	public String getReverseRate() {
		return reverseRate;
	}

	public void setReverseRate(String reverseRate) {
		this.reverseRate = reverseRate;
	}

	
			
}
