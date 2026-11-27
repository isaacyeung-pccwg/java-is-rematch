package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentFlagResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7079576255646296332L;
	
	@JsonProperty("payment_flag_desc")
	private String paymentFlagDesc;	
	
	@JsonProperty("payment_flag")
	private String paymentFlag;

	public String getPaymentFlagDesc() {
		return paymentFlagDesc;
	}

	public void setPaymentFlagDesc(String paymentFlagDesc) {
		this.paymentFlagDesc = paymentFlagDesc;
	}

	public String getPaymentFlag() {
		return paymentFlag;
	}

	public void setPaymentFlag(String paymentFlag) {
		this.paymentFlag = paymentFlag;
	}
			
}
