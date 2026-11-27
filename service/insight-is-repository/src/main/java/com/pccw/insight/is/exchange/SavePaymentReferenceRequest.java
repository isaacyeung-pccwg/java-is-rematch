package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SavePaymentReferenceRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3375298256428233256L;
	@JsonProperty("cr_id")
	@NotNull

	private Integer crId;

	@JsonProperty("voucher")

	private VoucherInfoResponse voucher;
	@JsonProperty("payment")

	private PaymentInfoResponse payment;

	public Integer getCrId() {
		return crId;
	}

	public void setCrId(Integer crId) {
		this.crId = crId;
	}

	public VoucherInfoResponse getVoucher() {
		return voucher;
	}

	public void setVoucher(VoucherInfoResponse voucher) {
		this.voucher = voucher;
	}

	public PaymentInfoResponse getPayment() {
		return payment;
	}

	public void setPayment(PaymentInfoResponse payment) {
		this.payment = payment;
	}

}
