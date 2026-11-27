package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CurrencyListResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -226261786781965939L;
	
	
	@JsonProperty("currency_list")	
	private List<CurrencyResponse> currencyList;


	public List<CurrencyResponse> getCurrencyList() {
		return currencyList;
	}


	public void setCurrencyList(List<CurrencyResponse> currencyList) {
		this.currencyList = currencyList;
	}
	
}
