package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;


public class TaxRateFromTaxCodeDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5712231334624094742L;

	private Double rate;	
	
	private String taxAccount;

	private String reverseTaxAccount;
	
	private String nonDeductAccount;
	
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
