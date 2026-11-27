package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrRequesterResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2399516098283967207L;
	@JsonProperty("english_name")
	private String englishName;
	/*@JsonProperty("first_name")
	private String firstName;
	@JsonProperty("last_name")
	private String lastName;
	@JsonProperty("nick_name")
	private String nickName;*/
	@JsonProperty("login_name")
	private String loginName;
	/*@JsonProperty("department_short_name")
	private String departmentShortName;
	@JsonProperty("department_name")
	private String departmentName;
	@JsonProperty("title_short_name")
	private String titleShortName;
	@JsonProperty("title_name")
	private String titleName;*/
	@JsonProperty("currency")
	private String currency;
	/*@JsonProperty("office_location")
	private String officeLocation;
	@JsonProperty("company_name")
	private String companyName;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getNickName() {
		return nickName;
	}

	public void setNickName(String nickName) {
		this.nickName = nickName;
	}*/

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	/*public String getDepartmentShortName() {
		return departmentShortName;
	}

	public void setDepartmentShortName(String departmentShortName) {
		this.departmentShortName = departmentShortName;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getTitleShortName() {
		return titleShortName;
	}

	public void setTitleShortName(String titleShortName) {
		this.titleShortName = titleShortName;
	}

	public String getTitleName() {
		return titleName;
	}

	public void setTitleName(String titleName) {
		this.titleName = titleName;
	}*/

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	/*
	 * public String getOfficeLocation() { return officeLocation; }
	 * 
	 * public void setOfficeLocation(String officeLocation) {
	 * this.officeLocation = officeLocation; }
	 * 
	 * public String getCompanyName() { return companyName; }
	 * 
	 * public void setCompanyName(String companyName) { this.companyName =
	 * companyName; }
	 */

	public String getEnglishName() {
		return englishName;
	}

	public void setEnglishName(String englishName) {
		this.englishName = englishName;
	}

}
