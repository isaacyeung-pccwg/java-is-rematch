package com.pccw.insight.is.dto;

import java.io.Serializable;

public class LineItemRequesterDTO implements Serializable{
			
	/**
	 * 
	 */
	private static final long serialVersionUID = -779057596638146777L;
	
	private String loginName;
	private String staffNameLast;
	private String staffNameFirst;
	private String staffNickName;
	
	public String getLoginName() {
		return loginName;
	}
	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}
	
	public String getStaffNameLast() {
		return staffNameLast;
	}
	public void setStaffNameLast(String staffNameLast) {
		this.staffNameLast = staffNameLast;
	}
	
	public String getStaffNameFirst() {
		return staffNameFirst;
	}
	public void setStaffNameFirst(String staffNameFirst) {
		this.staffNameFirst = staffNameFirst;
	}
	
	public String getStaffNickName() {
		return staffNickName;
	}
	public void setStaffNickName(String staffNickName) {
		this.staffNickName = staffNickName;
	}
	
	
	

}
