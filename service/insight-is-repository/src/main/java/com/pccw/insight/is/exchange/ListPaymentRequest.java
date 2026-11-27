package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.dto.PaymentReferenceList;

public class ListPaymentRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 591231526351220L;


	
	@JsonProperty("payment_reference_list")
	private List<PaymentReferenceList> paymentReferenceList;

	public List<PaymentReferenceList> getPaymentReferenceList() {
		return paymentReferenceList;
	}
	
	public void setPaymentReferenceList(List<PaymentReferenceList> paymentReferenceList) {
		this.paymentReferenceList = paymentReferenceList;
	}



	
	
	
	
	

	
	
	



}
