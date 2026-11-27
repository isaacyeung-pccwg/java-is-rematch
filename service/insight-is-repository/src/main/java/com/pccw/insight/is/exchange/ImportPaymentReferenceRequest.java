package com.pccw.insight.is.exchange;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ImportPaymentReferenceRequest implements Serializable {

	private static final long serialVersionUID = 2637262119097171544L;
	
	@JsonProperty(value = "payment_ref_content")
	@NotNull
	private String paymentRefContent;

	public String getPaymentRefContent() {
		return paymentRefContent;
	}

	public void setPaymentRefContent(String paymentRefContent) {
		this.paymentRefContent = paymentRefContent;
	}

}
