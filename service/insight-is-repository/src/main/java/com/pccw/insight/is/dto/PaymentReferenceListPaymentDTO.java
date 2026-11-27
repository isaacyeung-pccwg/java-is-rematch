package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentReferenceListPaymentDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5912374786526351220L;


	
	@JsonProperty("status")
	private String status;
	
	@JsonProperty("trx_ctrl_num")
	private String trxCtrlNum;
	
	@JsonProperty("state_flag")
	private Integer stateFlag ;

	@JsonProperty("amount")
	private Double amount ;
	
	@JsonProperty("currency")
	private String currency ;
	
	@JsonProperty("vendor_code")
	private String vendorCode ;
	
	@JsonProperty("payment_code")
	private String paymentCode ;
	
	
	@JsonProperty("pay_to_code")
	private String payToCode ;
	
	@JsonProperty("detail")
	private List<PaymentDetailDTO> paymentDetail ;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTrxCtrlNum() {
		return trxCtrlNum;
	}

	public void setTrxCtrlNum(String trxCtrlNum) {
		this.trxCtrlNum = trxCtrlNum;
	}

	public Integer getStateFlag() {
		return stateFlag;
	}

	public void setStateFlag(Integer stateFlag) {
		this.stateFlag = stateFlag;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getPaymentCode() {
		return paymentCode;
	}

	public void setPaymentCode(String paymentCode) {
		this.paymentCode = paymentCode;
	}

	public String getPayToCode() {
		return payToCode;
	}

	public void setPayToCode(String payToCode) {
		this.payToCode = payToCode;
	}

	public List<PaymentDetailDTO> getPaymentDetail() {
		return paymentDetail;
	}

	public void setPaymentDetail(List<PaymentDetailDTO> paymentDetail) {
		this.paymentDetail = paymentDetail;
	}
	




}
