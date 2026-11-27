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
public class InvoiceSearchUtil implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5392396775528599010L;

	private static final Logger LOGGER = LoggerFactory.getLogger(InvoiceSearchUtil.class);

	@Autowired
	transient private InsightPropertiesUtil insightPropertiesUtil;

	private Hashtable<Object, Object> signedCoNameTable;
	private Hashtable<Object, Object> descriptionOfPaymentFlagTable;
	private Calendar createStamp;

	public InvoiceSearchUtil() {
		init();
	}

	public void init() {
		signedCoNameTable = new Hashtable<Object, Object>();
		descriptionOfPaymentFlagTable = new Hashtable<Object, Object>();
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

	public String getSignedCoName(Integer signedCompanyID) {

		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
		} else {

			LOGGER.debug("It is not expired");

			return (String) signedCoNameTable.get(signedCompanyID.toString());
		}
	}

	public String getDescriptionOfPaymentFlag(String paymentFlag) {

		if (isExpired()) {

			LOGGER.debug("It is expired");
			init();

			return null;
		} else {

			LOGGER.debug("It is not expired");

			return (String) descriptionOfPaymentFlagTable.get(paymentFlag);
		}
	}

	public void setSignedCoName(Integer signedCompanyID, String signedCoName) {
		signedCoNameTable.put(signedCompanyID.toString(), new String(signedCoName));
	}

	public void setDescriptionOfPaymentFlag(String paymentFlag, String descriptionOfPaymentFlag) {
		descriptionOfPaymentFlagTable.put(paymentFlag, new String(descriptionOfPaymentFlag));
	}
}
