package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrApproverDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6529946103023474836L;
	private String loginName;
	private String staffNameFirst;
	private String staffNameLast;
	private String staffNickName;
	private Double budgetFrm;
	private Double budgetTo;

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

	public Double getBudgetFrm() {
		return budgetFrm;
	}

	public void setBudgetFrm(Double budgetFrm) {
		this.budgetFrm = budgetFrm;
	}

	public Double getBudgetTo() {
		return budgetTo;
	}

	public void setBudgetTo(Double budgetTo) {
		this.budgetTo = budgetTo;
	}

}
