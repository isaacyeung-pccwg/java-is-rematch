package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrDebtorListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1714770961617884368L;
	@JsonProperty("debtor_list")
	private List<CrDebtorResponse> debtorList;

	public List<CrDebtorResponse> getDebtorList() {
		return debtorList;
	}

	public void setDebtorList(List<CrDebtorResponse> debtorList) {
		this.debtorList = debtorList;
	}

}
