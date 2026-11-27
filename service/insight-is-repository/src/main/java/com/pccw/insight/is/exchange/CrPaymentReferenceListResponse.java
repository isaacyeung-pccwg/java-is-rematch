package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrPaymentReferenceListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4149305069179051071L;

	@JsonProperty("cr_id")
	private Integer crId;
	@JsonProperty("requester")
	private String requester;
	@JsonProperty("vendor")
	private String vendor;
	@JsonProperty("company")
	private String company;
	@JsonProperty("payee")
	private String payee;
	@JsonProperty("voucher")
	private voucherResponse voucher;
	@JsonProperty("payment")
	private CrPaymentResponse payment;

	public Integer getCrId() {
		return crId;
	}

	public void setCrId(Integer crId) {
		this.crId = crId;
	}

	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getPayee() {
		return payee;
	}

	public void setPayee(String payee) {
		this.payee = payee;
	}

	public voucherResponse getVoucher() {
		return voucher;
	}

	public void setVoucher(voucherResponse voucher) {
		this.voucher = voucher;
	}

	public CrPaymentResponse getPayment() {
		return payment;
	}

	public void setPayment(CrPaymentResponse payment) {
		this.payment = payment;
	}

}
