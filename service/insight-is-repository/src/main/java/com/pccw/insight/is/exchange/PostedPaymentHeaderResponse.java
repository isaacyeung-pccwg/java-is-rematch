package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PostedPaymentHeaderResponse implements Serializable {

	private static final long serialVersionUID = -1368653722771694569L;

	@JsonProperty("trx_ctrl_num")
	private String transactionCtrlNo;
	@JsonProperty("state_flag")
	private int stateFlag;
	@JsonProperty("amt_net")
	private BigDecimal amount;
	@JsonProperty("currency_code")
	private String natCurCode;
	@JsonProperty("vendor_code")
	private String vendorCode;
	@JsonProperty("payment_code")
	private String paymentCode;
	@JsonProperty("pay_to_code")
	private String payToCode;
	public String getTransactionCtrlNo() {
		return transactionCtrlNo;
	}
	public void setTransactionCtrlNo(String transactionCtrlNo) {
		this.transactionCtrlNo = transactionCtrlNo;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getNatCurCode() {
		return natCurCode;
	}
	public void setNatCurCode(String natCurCode) {
		this.natCurCode = natCurCode;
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
	public int getStateFlag() {
		return stateFlag;
	}
	public void setStateFlag(int stateFlag) {
		this.stateFlag = stateFlag;
	}

	

}