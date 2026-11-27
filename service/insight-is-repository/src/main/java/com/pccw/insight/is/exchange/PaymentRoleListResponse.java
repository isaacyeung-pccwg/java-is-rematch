package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentRoleListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7655640847439910631L;
	
	@JsonProperty("payment_role")
	private List<PaymentRoleResponse> paymentRoleList;

	public List<PaymentRoleResponse> getPaymentRoleList() {
		return paymentRoleList;
	}

	public void setPaymentRoleList(List<PaymentRoleResponse> paymentRoleList) {
		this.paymentRoleList = paymentRoleList;
	}


}
