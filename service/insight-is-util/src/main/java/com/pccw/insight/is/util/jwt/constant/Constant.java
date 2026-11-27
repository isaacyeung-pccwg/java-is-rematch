package com.pccw.insight.is.util.jwt.constant;

public class Constant {

	public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
	public static final String DATE_FORMAT = "yyyy-MM-dd";
	
	public static final String ESB_WS_URL = "http://localhost:18080/insight-service-ejb/esb/";
	
	
	public static final Integer HTTP_OK = 200;
	public static final Integer HTTP_BAD_REQUEST = 400;
	public static final Integer HTTP_INTERNAL_SERVER_ERROR = 500;
	
	public static final String LEAVE_APP_STATUS_DEFAULT = "0";
	public static final String LEAVE_APP_STATUS_SAVED = "S";
	public static final String LEAVE_APP_STATUS_WAITING = "W";
	public static final String LEAVE_APP_STATUS_CANCELLED = "C";
	public static final String LEAVE_APP_STATUS_APPROVED = "A";
	public static final String LEAVE_APP_STATUS_DENIED = "D";
	public static final String LEAVE_APP_STATUS_ON_HOLD = "H";
	public static final String LEAVE_APP_STATUS_PROCESSED = "P";
	
	
	public static final String LEAVE_APP_APPROVER_STATUS_DEFAULT = "0";
	public static final String LEAVE_APP_APPROVER_STATUS_WAITING = "W";
	public static final String LEAVE_APP_APPROVER_STATUS_APPROVED = "A";
	public static final String LEAVE_APP_APPROVER_STATUS_DENIED = "D";
	public static final String LEAVE_APP_APPROVER_STATUS_ON_HOLD = "H";
	
	public static final String CONFIG_KEY_MAIL_ENABLED = "mail.enabled";
}
