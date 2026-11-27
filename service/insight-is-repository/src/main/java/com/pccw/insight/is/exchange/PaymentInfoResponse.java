package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentInfoResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6309963576979227697L;
	@JsonProperty("deliverer")
	@NotNull
	private String deliverer;
	@JsonProperty("delivery_date")
	@NotNull
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date deliveryDate;
	@JsonProperty("reference")
	@NotNull
	private String reference;

	public String getDeliverer() {
		return deliverer;
	}

	public void setDeliverer(String deliverer) {
		this.deliverer = deliverer;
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
