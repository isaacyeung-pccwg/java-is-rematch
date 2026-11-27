package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UnpostedPaymentHeaderResponse implements Serializable {

	private static final long serialVersionUID = -1368653722771694569L;

	@JsonProperty("trx_ctrl_num")
	private String transactionCtrlNo;
	@JsonProperty("hold_flag")
	private int holdFlag;
	@JsonProperty("amt_payment")
	private BigDecimal amount;
	@JsonProperty("nat_cur_code")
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
	public int getHoldFlag() {
		return holdFlag;
	}
	public void setHoldFlag(int holdFlag) {
		this.holdFlag = holdFlag;
	}
	

}