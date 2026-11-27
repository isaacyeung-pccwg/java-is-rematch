package com.pccw.insight.is.exchange;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;

public class RoleResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@JsonProperty("role")
	private String role;

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

}
