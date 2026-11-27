package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentReferenceListRequest implements Serializable{

	private static final long serialVersionUID = 2734656920071681643L;

	@JsonProperty("action")
	private String action;
	@JsonProperty("import_record_list")
	private List<PaymentReferenceRequest> paymentReferenceList;
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public List<PaymentReferenceRequest> getPaymentReferenceList() {
		return paymentReferenceList;
	}
	public void setPaymentReferenceList(List<PaymentReferenceRequest> paymentReferenceList) {
		this.paymentReferenceList = paymentReferenceList;
	}
}
