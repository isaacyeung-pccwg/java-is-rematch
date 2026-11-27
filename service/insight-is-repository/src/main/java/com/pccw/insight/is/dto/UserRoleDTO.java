package com.pccw.insight.is.dto;

import java.io.Serializable;

public class UserRoleDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8631050731565700442L;
	/**
	 * 
	 */

	private String actionUser;

	private String loginName;

	private String role;

	private String roleName;

	public String getActionUser() {
		return actionUser;
	}

	public String getLoginName() {
		return loginName;
	}

	public String getRole() {
		return role;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setActionUser(String actionUser) {
		this.actionUser = actionUser;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
}
