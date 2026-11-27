package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SearchInvoiceStatusListResponse implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1154020804343970852L;
	
	@JsonProperty("status_list")
	private List<SearchInvoiceStatusResponse> searchInvoiceStatusList;

	public List<SearchInvoiceStatusResponse> getSearchInvoiceStatusList() {
		return searchInvoiceStatusList;
	}

	public void setSearchInvoiceStatusList(List<SearchInvoiceStatusResponse> searchInvoiceStatusList) {
		this.searchInvoiceStatusList = searchInvoiceStatusList;
	}
	
	

}
