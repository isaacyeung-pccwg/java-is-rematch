package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

public class CheckDupInvNumDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8351395227009119717L;
	private String id;
	private String vendorCode;
	private String signedCo;
	private String normalizedInvoiceNum;
	private String message;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getSignedCo() {
		return signedCo;
	}

	public void setSignedCo(String signedCo) {
		this.signedCo = signedCo;
	}

	public String getNormalizedInvoiceNum() {
		return normalizedInvoiceNum;
	}

	public void setNormalizedInvoiceNum(String normalizedInvoiceNum) {
		this.normalizedInvoiceNum = normalizedInvoiceNum;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
