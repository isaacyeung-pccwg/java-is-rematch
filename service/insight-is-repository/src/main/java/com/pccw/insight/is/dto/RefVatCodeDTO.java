package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class RefVatCodeDTO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -4953967821904164165L;
	
	private Integer id;
	
	private String taxCode;
	
	private String englishName;
	
	private String frenchName;
	
	private String comment;
	
	private String category;
	
	private Date effectiveFrom;
	
	private Date effectiveTo;
	
	private BigDecimal rate;
	
	private BigDecimal reverseRate;
	
	private BigDecimal nonDeductRate;
	
	private String taxAccount;
	
	private String reverseTaxAccount;
	
	private String nonDeductAccount;
	
	private String chargeType;
	
	private String vatCorrection;
	
	private Integer signedCo;
	
	private String aliasTaxCode;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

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

	public String getFrenchName() {
		return frenchName;
	}

	public void setFrenchName(String frenchName) {
		this.frenchName = frenchName;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Date getEffectiveFrom() {
		return effectiveFrom;
	}

	public void setEffectiveFrom(Date effectiveFrom) {
		this.effectiveFrom = effectiveFrom;
	}

	public Date getEffectiveTo() {
		return effectiveTo;
	}

	public void setEffectiveTo(Date effectiveTo) {
		this.effectiveTo = effectiveTo;
	}

	public BigDecimal getRate() {
		return rate;
	}

	public void setRate(BigDecimal rate) {
		this.rate = rate;
	}

	public BigDecimal getReverseRate() {
		return reverseRate;
	}

	public void setReverseRate(BigDecimal reverseRate) {
		this.reverseRate = reverseRate;
	}

	public BigDecimal getNonDeductRate() {
		return nonDeductRate;
	}

	public void setNonDeductRate(BigDecimal nonDeductRate) {
		this.nonDeductRate = nonDeductRate;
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

	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}

	public String getVatCorrection() {
		return vatCorrection;
	}

	public void setVatCorrection(String vatCorrection) {
		this.vatCorrection = vatCorrection;
	}

	public Integer getSignedCo() {
		return signedCo;
	}

	public void setSignedCo(Integer signedCo) {
		this.signedCo = signedCo;
	}

	public String getAliasTaxCode() {
		return aliasTaxCode;
	}

	public void setAliasTaxCode(String aliasTaxCode) {
		this.aliasTaxCode = aliasTaxCode;
	}

}
