package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UsdExchangeListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6289690012176098719L;

	@JsonProperty("currency_list")
	private List<UsdExchangeResponse> currencyList;

	public List<UsdExchangeResponse> getCurrencyList() {
		return currencyList;
	}

	public void setCurrencyList(List<UsdExchangeResponse> currencyList) {
		this.currencyList = currencyList;
	}

}
