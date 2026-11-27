package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.dto.PaymentReferenceListDTO;


public class UpdatePaymentReferencesRequest implements Serializable {
	
	private static final long serialVersionUID = -2076196898784977851L;
	
	@JsonProperty("payment_reference_list")
	private List<PaymentReferenceListDTO> paymentReferenceList;

	public List<PaymentReferenceListDTO> getPaymentReferenceList() {
		return paymentReferenceList;
	}

	public void setPaymentReferenceList(
			List<PaymentReferenceListDTO> paymentReferenceList) {
		this.paymentReferenceList = paymentReferenceList;
	}



	

	


	

}