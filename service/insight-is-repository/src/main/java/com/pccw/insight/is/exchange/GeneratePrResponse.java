package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GeneratePrResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -741361871473795327L;
	
	@JsonProperty(value = "pr_line_id_list")
	private List<Integer> prLineIdList;
	
	@JsonProperty(value = "send_email_result")
	private Boolean sendEmailResult = new Boolean(true);

	public List<Integer> getPrLineIdList() {
		return prLineIdList;
	}

	public void setPrLineIdList(List<Integer> prLineIdList) {
		this.prLineIdList = prLineIdList;
	}

	public Boolean getSendEmailResult() {
		return sendEmailResult;
	}

	public void setSendEmailResult(Boolean sendEmailResult) {
		this.sendEmailResult = sendEmailResult;
	}
	
}
