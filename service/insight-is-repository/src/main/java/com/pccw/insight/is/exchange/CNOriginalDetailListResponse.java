package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CNOriginalDetailListResponse implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = -7033840241949191911L;
	
	@JsonProperty("cn_org_inv_list")
	private List<CNOriginalDetailResponse> cnOrgInvList;

	public List<CNOriginalDetailResponse> getCnOrgInvList() {
		return cnOrgInvList;
	}

	public void setCnOrgInvList(List<CNOriginalDetailResponse> cnOrgInvList) {
		this.cnOrgInvList = cnOrgInvList;
	}
	
}
