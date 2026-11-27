package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TaxCodeListResponse implements Serializable{

		
	/**
	 * 
	 */
	private static final long serialVersionUID = 6165823950711456267L;
	
	@JsonProperty("tax_code_list")
	private List<TaxCodeResponse> taxCodeList;

	public List<TaxCodeResponse> getTaxCodeList() {
		return taxCodeList;
	}

	public void setTaxCodeList(List<TaxCodeResponse> taxCodeList) {
		this.taxCodeList = taxCodeList;
	}
   

}
