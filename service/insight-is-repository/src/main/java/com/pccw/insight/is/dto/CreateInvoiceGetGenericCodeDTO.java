package com.pccw.insight.is.dto;

import java.io.Serializable;

public class CreateInvoiceGetGenericCodeDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5580565551929074135L;
	
	private int sequence;
	private String button;
	private String status;
	private String role;
	private String roleName;
	
	public int getSequence() {
		return sequence;
	}
	public void setSequence(int sequence) {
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
