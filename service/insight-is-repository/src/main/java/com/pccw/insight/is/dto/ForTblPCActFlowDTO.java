package com.pccw.insight.is.dto;

import java.io.Serializable;

public class ForTblPCActFlowDTO implements Serializable{
    /**
	 * 
	 */
	private static final long serialVersionUID = -2496468310472964665L;

	private Integer sequence;

    private String button;

    private String status;

    private String role;

    private String roleName;

	public Integer getSequence() {
		return sequence;
	}

	public void setSequence(Integer sequence) {
		this.sequence = sequence;
	}

	public String getButton() {
		return button;
	}

	public void setButton(String button) {
		this.button = button;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}


}