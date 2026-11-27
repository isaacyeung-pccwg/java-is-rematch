package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrApproverInfoListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5448947796692447300L;
	@JsonProperty("approvers")
	private List<CrApproverInfoResponse> approvers;

	public List<CrApproverInfoResponse> getApprovers() {
		return approvers;
	}

	public void setApprovers(List<CrApproverInfoResponse> approvers) {
		this.approvers = approvers;
	}

}
