package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RefVatCodeListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7835600363170846648L;
	
	@JsonProperty("ref_vat_code_list")
	private List<RefVatCodeResponse> refVatCodeList;

	public List<RefVatCodeResponse> getRefVatCodeList() {
		return refVatCodeList;
	}

	public void setRefVatCodeList(List<RefVatCodeResponse> refVatCodeList) {
		this.refVatCodeList = refVatCodeList;
	}

}
