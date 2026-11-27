package com.pccw.insight.is.dto;

import java.io.Serializable;

public class UsdExchangeDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 28709669528040744L;

	private String currencyCode;
	private String currency;
	private Double toUsdExchangeRate;
	private Double fromUsdExchangeRate;

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public Double getToUsdExchangeRate() {
		return toUsdExchangeRate;
	}

	public void setToUsdExchangeRate(Double toUsdExchangeRate) {
		this.toUsdExchangeRate = toUsdExchangeRate;
	}

	public Double getFromUsdExchangeRate() {
		return fromUsdExchangeRate;
	}

	public void setFromUsdExchangeRate(Double fromUsdExchangeRate) {
		this.fromUsdExchangeRate = fromUsdExchangeRate;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

}
