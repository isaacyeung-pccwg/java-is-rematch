package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrDefaultApproverListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 256632322526159537L;
	@JsonProperty("ceo")
	private List<CrDefaultCeoApproverResponse> ceo;
	@JsonProperty("cfo")
	private List<CrDefaultCfoApproverResponse> cfo;

	public List<CrDefaultCeoApproverResponse> getCeo() {
		return ceo;
	}

	public void setCeo(List<CrDefaultCeoApproverResponse> ceo) {
		this.ceo = ceo;
	}

	public List<CrDefaultCfoApproverResponse> getCfo() {
		return cfo;
	}

	public void setCfo(List<CrDefaultCfoApproverResponse> cfo) {
		this.cfo = cfo;
	}

}
