package com.pccw.insight.is.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Hashtable;

@Scope("singleton")
@Component
public class UserNameUtil implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 3344187816925324610L;

	private static final Logger LOGGER = LoggerFactory.getLogger(UserNameUtil.class);

	@Autowired
	transient private InsightPropertiesUtil insightPropertiesUtil;

	private Hashtable<String, String> usernameTable;
	private Calendar createStamp;

	public UserNameUtil() {
		init();
	}

	public void init() {
		usernameTable = new Hashtable<String, String>();
		createStamp = Calendar.getInstance();
	}

	private boolean isExpired() {
		Calendar currentStamp = Calendar.getInstance();
		Long diff = currentStamp.getTimeInMillis() - createStamp.getTimeInMillis();
		Long cachedTime = insightPropertiesUtil.getUserNameCachedTime();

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

	public String getUserFullname(String userLogin) {

		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
		} else {

			LOGGER.debug("It is not expired");

			return (String) usernameTable.get(userLogin);
		}
	}

	public void setUserFullName(String userLogin, String userFullName) {
		usernameTable.put(userLogin, new String(userFullName));
	}
}
