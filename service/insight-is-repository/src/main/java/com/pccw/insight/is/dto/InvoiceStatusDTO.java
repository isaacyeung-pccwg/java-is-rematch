package com.pccw.insight.is.dto;

import java.io.Serializable;

public class InvoiceStatusDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6310382219077116443L;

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

	@Override
	public String toString() {
		return "InvoiceStatusDTO [sequence=" + sequence + ", button=" + button + ", status=" + status + ", role=" + role
				+ ", roleName=" + roleName + "]";
	}

}
