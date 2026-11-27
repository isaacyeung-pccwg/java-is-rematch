package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UserCrPrivilegesListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5320863252476600823L;
	@JsonProperty("cr_list")
	private List<UserCrPrivilegesResponse> crList;

	public List<UserCrPrivilegesResponse> getCrList() {
		return crList;
	}

	public void setCrList(List<UserCrPrivilegesResponse> crList) {
		this.crList = crList;
	}

}
