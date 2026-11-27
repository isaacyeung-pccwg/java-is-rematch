package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrApproverInfoResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2434122982212741268L;

	@JsonProperty("login_name")
	private String loginName;

	@JsonProperty("first_name")
	private String firstName;
	@JsonProperty("last_name")
	private String lastName;
	@JsonProperty("nick_name")
	private String nickName;
	@JsonProperty("budget_from")
	private Double budgetFrom;
	@JsonProperty("budget_to")
	private Double budgetTo;

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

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
	}

	public Double getBudgetFrom() {
		return budgetFrom;
	}

	public void setBudgetFrom(Double budgetFrom) {
		this.budgetFrom = budgetFrom;
	}

	public Double getBudgetTo() {
		return budgetTo;
	}

	public void setBudgetTo(Double budgetTo) {
		this.budgetTo = budgetTo;
	}

}
