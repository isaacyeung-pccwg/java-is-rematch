package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ApproverslRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8365864565440078016L;

	@JsonProperty(value = "number")
	@NotNull
	private String number;
	@JsonProperty("login_name")
	@NotNull
	private String loginName;

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

}
