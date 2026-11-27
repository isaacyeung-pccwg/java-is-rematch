package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PayToResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3747247120084464819L;
	@JsonProperty("pay_to_code")
	private String payToCode;

	/**
	 * @return the payToCode
	 */
	public String getPayToCode() {
		return payToCode;
	}

	/**
	 * @param payToCode
	 *            the payToCode to set
	 */
	public void setPayToCode(String payToCode) {
		this.payToCode = payToCode;
	}

}
