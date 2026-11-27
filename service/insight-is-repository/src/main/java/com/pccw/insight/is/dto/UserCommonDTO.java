package com.pccw.insight.is.dto;

import java.io.Serializable;

public class UserCommonDTO implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 75189922827512988L;
	
	private String loginName;
	private String staffNameFirst;
	private String staffNameLast;
	private String staffNickname;
	
	public String getLoginName() {
		return loginName;
	}
	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}
	public String getStaffNameFirst() {
		return staffNameFirst;
	}	
	public void setStaffNameFirst(String staffNameFirst) {
		this.staffNameFirst = staffNameFirst;
	}
	public String getStaffNameLast() {
		return staffNameLast;
	}
	public void setStaffNameLast(String staffNameLast) {
		this.staffNameLast = staffNameLast;
	}
	public String getStaffNickname() {
		return staffNickname;
	}
	public void setStaffNickname(String staffNickname) {
		this.staffNickname = staffNickname;
	}
}
