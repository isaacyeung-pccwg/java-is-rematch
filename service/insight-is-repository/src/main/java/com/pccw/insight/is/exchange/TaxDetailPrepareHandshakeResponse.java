package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TaxDetailPrepareHandshakeResponse implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6534997545996106469L;


	@JsonProperty("english_name")
	private String englishName;
	
	@JsonProperty("rate")
	private BigDecimal rate;
	
	@JsonProperty("tax_account")
	private String taxAccount;
	
	@JsonProperty("reverse_tax_account")
	private String reverseTaxAccount;
	
	@JsonProperty("alias_tax_code")
	private String aliasTaxCode;
	
	@JsonProperty("non_deduct_rate")
	private BigDecimal nonDeductRate;
	
	@JsonProperty("non_deduct_account")
	private String nonDeductAccount;

	@JsonProperty("non_deduct_Flag")
	private String nonDeductFlag;
	
	@JsonProperty("reverse_tax_Flag")
	private String reverseTaxFlag;

	public String getEnglishName() {
		return englishName;
	}

	public void setEnglishName(String englishName) {
		this.englishName = englishName;
	}

	public BigDecimal getRate() {
		return rate;
	}

	public void setRate(BigDecimal rate) {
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

	public String getAliasTaxCode() {
		return aliasTaxCode;
	}

	public void setAliasTaxCode(String aliasTaxCode) {
		this.aliasTaxCode = aliasTaxCode;
	}

	public BigDecimal getNonDeductRate() {
		return nonDeductRate;
	}

	public void setNonDeductRate(BigDecimal nonDeductRate) {
		this.nonDeductRate = nonDeductRate;
	}

	public String getNonDeductAccount() {
		return nonDeductAccount;
	}

	public void setNonDeductAccount(String nonDeductAccount) {
		this.nonDeductAccount = nonDeductAccount;
	}

	public String getNonDeductFlag() {
		return nonDeductFlag;
	}

	public void setNonDeductFlag(String nonDeductFlag) {
		this.nonDeductFlag = nonDeductFlag;
	}

	public String getReverseTaxFlag() {
		return reverseTaxFlag;
	}

	public void setReverseTaxFlag(String reverseTaxFlag) {
		this.reverseTaxFlag = reverseTaxFlag;
	}

	
}
