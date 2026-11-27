package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrRequesterDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2386999796270178699L;

	private String loginName;
	private String staffNameFirst;
	private String staffNameLast;
	private String staffNickName;
	private String title;
	private String titleName;
	private String department;

	private String deptName;
	private String currency;
	private String officeLocation;
	private String coName;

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

	public String getStaffNickName() {
		return staffNickName;
	}

	public void setStaffNickName(String staffNickName) {
		this.staffNickName = staffNickName;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTitleName() {
		return titleName;
	}

	public void setTitleName(String titleName) {
		this.titleName = titleName;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getOfficeLocation() {
		return officeLocation;
	}

	public void setOfficeLocation(String officeLocation) {
		this.officeLocation = officeLocation;
	}

	public String getCoName() {
		return coName;
	}

	public void setCoName(String coName) {
		this.coName = coName;
	}

	;

}
