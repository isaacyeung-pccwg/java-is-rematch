package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

public class InvoiceHeaderDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5129528956337424545L;

	private int signedCo;
	private String vendorCode;
	private String currency;
    private Integer invcurrentstep;
    private Integer nextpaymentseq;
    
	
	
	public int getSignedCo() {
		return signedCo;
	}
	public void setSignedCo(int signedCo) {
		this.signedCo = signedCo;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Integer getInvcurrentstep() {
		return invcurrentstep;
	}
	public void setInvcurrentstep(Integer invcurrentstep) {
		this.invcurrentstep = invcurrentstep;
	}
	public Integer getNextpaymentseq() {
		return nextpaymentseq;
	}
	public void setNextpaymentseq(Integer nextpaymentseq) {
		this.nextpaymentseq = nextpaymentseq;
	}	
}
