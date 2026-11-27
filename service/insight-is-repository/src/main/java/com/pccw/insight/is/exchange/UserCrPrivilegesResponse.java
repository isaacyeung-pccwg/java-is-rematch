package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UserCrPrivilegesResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1864426086412459340L;
	@JsonProperty("cr_no")
	private Integer crNo;
	@JsonProperty("role")
	private String role;

	public Integer getCrNo() {
		return crNo;
	}

	public void setCrNo(Integer crNo) {
		this.crNo = crNo;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

}
