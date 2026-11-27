package com.pccw.insight.is.util;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Hashtable;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("singleton")
@Component
public class CommonUsdExchangeRateUtil implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -723788076675625190L;

	private static final Logger LOGGER = LoggerFactory.getLogger(CommonUsdExchangeRateUtil.class);

	@Autowired
	transient private InsightPropertiesUtil insightPropertiesUtil;
	private List<String> currencyList;
	private Hashtable<Object, Object> toUsdExchangeRateTable;
	private Hashtable<Object, Object> fromUsdExchangeRateTable;
	private Calendar createStamp;

	public CommonUsdExchangeRateUtil() {
		init();
	}

	public void init() {
		toUsdExchangeRateTable = new Hashtable<Object, Object>();
		fromUsdExchangeRateTable = new Hashtable<Object, Object>();
		currencyList = new ArrayList<String>();
		createStamp = Calendar.getInstance();
	}

	private boolean isExpired() {
		Calendar currentStamp = Calendar.getInstance();
		Long diff = currentStamp.getTimeInMillis() - createStamp.getTimeInMillis();
		Long cachedTime = insightPropertiesUtil.getInvSearchCachedTime();

		LOGGER.debug("diff : " + diff);
		LOGGER.debug("cachedTime : " + cachedTime);
		return (diff >= cachedTime);
	}

	/**
	 * @return the createStamp
	 */
	public Calendar getCreateStamp() {
		return createStamp;
	}

	public List<String> getCurrencyList() {

		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
		} else {

			LOGGER.debug("It is not expired");

			return currencyList;
		}
	}

	public Hashtable<Object, Object> getToUsdExchangeRateTable() {
		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
		} else {

			LOGGER.debug("It is not expired");

			return toUsdExchangeRateTable;
		}
	}

	public Hashtable<Object, Object> getFromUsdExchangeRateTable() {
		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
		} else {

			LOGGER.debug("It is not expired");

			return fromUsdExchangeRateTable;
		}
	}

	public Double getToUsdExchangeRate(String currencyCode) {

		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
		} else {

			LOGGER.debug("It is not expired");

			return (Double) toUsdExchangeRateTable.get(currencyCode);
		}
	}

	public Double getFromUsdExchangeRate(String currencyCode) {

		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
		} else {

			LOGGER.debug("It is not expired");

			return (Double) fromUsdExchangeRateTable.get(currencyCode);
		}
	}

	public void setCurrencyList(List<String> currencyList) {
		this.currencyList = currencyList;
	}

	public void setToUsdExchangeRate(String currencyCode, Double toUsdRate) {
		toUsdExchangeRateTable.put(currencyCode, new Double(toUsdRate));
	}

	public void setFromUsdExchangeRate(String currencyCode, Double fromUsdRate) {
		fromUsdExchangeRateTable.put(currencyCode, new Double(fromUsdRate));
	}
}
