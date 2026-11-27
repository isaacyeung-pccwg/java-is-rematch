package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class TaxDetailHandShakeDTO implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1823481976839876897L;
	
	private String taxCode;
	private String englishName;
	private BigDecimal rate;
	private String taxAccount;
	private String reverseTaxAccount;
	private String aliasTaxCode;
	private BigDecimal nonDeductRate;
	private String nonDeductAccount;
	public String getTaxCode() {
		return taxCode;
	}
	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}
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
			
}