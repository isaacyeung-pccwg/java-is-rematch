package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AttachLinkListResponse implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -6104505823869106720L;

	@JsonProperty(value = "attach_link_list")
	private List<AttachLinkResponse> attachLinkList;

	public List<AttachLinkResponse> getAttachLinkList() {
		return attachLinkList;
	}

	public void setAttachLinkList(List<AttachLinkResponse> attachLinkList) {
		this.attachLinkList = attachLinkList;
	}

}
