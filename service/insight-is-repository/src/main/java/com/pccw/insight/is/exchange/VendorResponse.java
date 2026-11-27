package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VendorResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4179035058985843420L;

	@JsonProperty("epicor_vendor_code")
	private String epicorVendorCode;

	@JsonProperty("vendor_name")
	private String vendorName;

	@JsonProperty("vendor_addr")
	private String vendorAddr;
	@JsonProperty("vendor_group_name")
	private String vendorGroupName;
	@JsonProperty("vendor_group_id")
	private Integer vendorGroupId;
	@JsonProperty("payment_group_name")
	private String paymentGroupName;
	@JsonProperty("payment_group_id")
	private Integer paymentGroupId;
	@JsonProperty("vendor_type")
	private String vendorType;
	@JsonProperty("vendor_vip")
	private Boolean vendorVIP;

	public String getEpicorVendorCode() {
		return epicorVendorCode;
	}

	public void setEpicorVendorCode(String epicorVendorCode) {
		this.epicorVendorCode = epicorVendorCode;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getVendorAddr() {
		return vendorAddr;
	}

	public void setVendorAddr(String vendorAddr) {
		this.vendorAddr = vendorAddr;
	}

	public String getVendorGroupName() {
		return vendorGroupName;
	}

	public void setVendorGroupName(String vendorGroupName) {
		this.vendorGroupName = vendorGroupName;
	}

	public Integer getVendorGroupId() {
		return vendorGroupId;
	}

	public void setVendorGroupId(Integer vendorGroupId) {
		this.vendorGroupId = vendorGroupId;
	}

	public String getPaymentGroupName() {
		return paymentGroupName;
	}

	public void setPaymentGroupName(String paymentGroupName) {
		this.paymentGroupName = paymentGroupName;
	}

	public Integer getPaymentGroupId() {
		return paymentGroupId;
	}

	public void setPaymentGroupId(Integer paymentGroupId) {
		this.paymentGroupId = paymentGroupId;
	}

	public String getVendorType() {
		return vendorType;
	}

	public void setVendorType(String vendorType) {
		this.vendorType = vendorType;
	}

	public Boolean getVendorVIP() {
		return vendorVIP;
	}

	public void setVendorVIP(Boolean vendorVIP) {
		this.vendorVIP = vendorVIP;
	}
	
	
}
