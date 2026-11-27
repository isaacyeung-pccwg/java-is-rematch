package com.pccw.insight.is.util;

import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("singleton")
@Component
public class InvStatusUtil implements Serializable {

	/**
		 * 
		 */
	private static final long serialVersionUID = 313253631771503937L;

	private static final Logger LOGGER = LoggerFactory.getLogger(InvStatusUtil.class);

	@Autowired
	transient private InsightPropertiesUtil insightPropertiesUtil;

	private List<String> invStatusList;
	private Map<Integer, String> invStatusMap;
	private Calendar createStamp;

	public InvStatusUtil() {
		init();
	}

	public void init() {
		invStatusList = null;
		invStatusMap = null;
		createStamp = Calendar.getInstance();
	}

	private boolean isExpired() {
		Calendar currentStamp = Calendar.getInstance();
		Long diff = currentStamp.getTimeInMillis() - createStamp.getTimeInMillis();
		Long cachedTime = insightPropertiesUtil.getUserInvStatusCachedTime();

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

	public List<String> getInvStatusList() {

		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
		} else {

			LOGGER.debug("It is not expired");

			return invStatusList;
		}
	}

	public void setInvStatusList(List<String> invStatusList) {
		this.invStatusList = invStatusList;
	}
	
	public Map<Integer, String> getInvStatusMap() {

		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
			
		} else {

			LOGGER.debug("It is not expired");

			return invStatusMap;
		}
	}

	public void setInvStatusMap(Map<Integer, String> invStatusMap) {
		this.invStatusMap = invStatusMap;
	}
	
}
