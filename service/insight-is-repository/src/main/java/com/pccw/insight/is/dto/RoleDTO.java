package com.pccw.insight.is.dto;

import java.io.Serializable;

public class RoleDTO implements Serializable {

	/**
	 * 
	 */

	/**
	 * 
	 */
	private static final long serialVersionUID = -4234580743373107326L;
	/**
	 * 
	 */

	private String role;

	private String roleName;

	public String getRole() {
		return role;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

}
