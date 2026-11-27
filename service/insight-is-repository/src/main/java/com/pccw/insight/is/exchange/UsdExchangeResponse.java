package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UsdExchangeResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3775325691690116325L;

	@JsonProperty("currency_code")
	private String currencyCode;
	@JsonProperty("to_usd_exchange_rate")
	private Double toUsdExchangeRate;
	@JsonProperty("from_usd_exchange_rate")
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

}
