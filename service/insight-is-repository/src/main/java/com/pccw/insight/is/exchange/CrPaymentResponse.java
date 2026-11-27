package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrPaymentResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7547957755600517361L;

	@JsonProperty("deliverer")
	private String deliverer;

	@JsonProperty("delivery_log")
	private String deliveryLog;
	@JsonProperty("delivery_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")

	private Date deliveryDate;
	@JsonProperty("reference")
	private String reference;

	public String getDeliverer() {
		return deliverer;
	}

	public void setDeliverer(String deliverer) {
		this.deliverer = deliverer;
	}

	public String getDeliveryLog() {
		return deliveryLog;
	}

	public void setDeliveryLog(String deliveryLog) {
		this.deliveryLog = deliveryLog;
	}

	public Date getDeliveryDate() {
		return deliveryDate;
	}

	public void setDeliveryDate(Date deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

}
