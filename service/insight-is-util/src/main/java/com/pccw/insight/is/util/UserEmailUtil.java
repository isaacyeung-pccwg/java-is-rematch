package com.pccw.insight.is.util;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Hashtable;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("singleton")
@Component
public class UserEmailUtil implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1830204273233525447L;

	private static final Logger LOGGER = LoggerFactory.getLogger(UserEmailUtil.class);

	@Autowired
	transient private InsightPropertiesUtil insightPropertiesUtil;

	private Hashtable<String, String> useremailTable;
	private Calendar createStamp;

	public UserEmailUtil() {
		init();
	}

	public void init() {
		useremailTable = new Hashtable<String, String>();
		createStamp = Calendar.getInstance();
	}

	private boolean isExpired() {
		Calendar currentStamp = Calendar.getInstance();
		Long diff = currentStamp.getTimeInMillis() - createStamp.getTimeInMillis();
		Long cachedTime = insightPropertiesUtil.getUserEmailCachedTime();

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

	public String getEmail(String userLogin) {

		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
		} else {

			LOGGER.debug("It is not expired");

			return (String) useremailTable.get(userLogin);
		}
	}

	public void setEmail(String userLogin, String email) {
		useremailTable.put(userLogin, new String(email));
	}
}
