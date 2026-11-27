package com.pccw.insight.is.util.jwt.constant;

public class ErrorCode {
	
//	public static final String VALIDATION_ERROR = "1";
//	public static final String OTHER_ERROR = "2";
	public static final String PROCESSOR_REQUESTER_NOT_NULL_THE_SAME_TIME = "3";
//
//	public static final String NOT_FOUND = "X1111";
//	public static final String INVALID = "X1113";
//	public static final String HOLIDAY_ALREADY_EXISTS = "x11112";
	
	
	public static final String AUTHENTICATION_FAIL_CODE = "E00100000001";
	public static final String AUTHENTICATION_FAIL_MSG = "Authentication Failed";
	
	
	public static final String AUTHORIZATION_FAIL_CODE = "E00100000002";
	public static final String AUTHORIZATION_FAIL_MSG = "Authorization Failed";
	
	//Common Error
	
	
	
	public static final String FAILED_TO_APPLY_MESSAGE_TEMPLATE 				     = "E00100000003";
	public static final String INVALID_DATE_RANGE               				     = "E00100000004";
	public static final String FAILED_TO_ADD_ATTACHEMENT_TO_EMAIL                    = "E00100000005";
	public static final String HOLIDAY_ALREADY_EXISTS                                = "E00100000006";
	public static final String INVALID_INPUT_FORMAT 							     = "E00100000007";
	public static final String TITLE_NOT_FOUND									     = "E00100000008";
	public static final String DEPARTMENT_NOT_FOUND 							     = "E00100000009";
	public static final String UNEXPECTED_ERROR					 				     = "E00100000010";
	public static final String VALIDATION_ERROR                                      = "E00100000011";
	public static final String CURRENT_USER_DO_NOT_HAVE_HR_RIGHT                     = "E00100000012";
	public static final String FAILED_TO_SEND_EMAIL                  			     = "E00100000013";
                                                                                     
	//Leave Application Error                                                        
	public static final String LEAVE_APP_REF_NO_NOT_FOUND       				     = "E00100100001";
	public static final String OFFICE_WITH_COUNTRY_ID_NOT_FOUND					     = "E00100100002";
	public static final String LEAVE_APP_INVALID_DATE_RANGE    					     = "E00100100003";
	public static final String CURRENT_USER_NOT_ALLOWED_TO_VIEW_THIS_LEAVE_REQUEST   = "E00100100004";
	public static final String INVALID_LEAVE_APP_STATUS                              = "E00100100005";
	public static final String CURRENT_USER_IS_NOT_THE_PROCESSOR_OF_THIS_LEAVE_APP   = "E00100100006";
	public static final String PROCESSOR_LOGIN_CANNOT_BE_NULL                        = "E00100100007";
	public static final String LEAVE_REQUEST_DATE_REANGE_OVERLAP                     = "E00100100008";
	public static final String REQUIRED_AT_LEAST_1_APPROVER 					     = "E00100100009";
	public static final String NUMBER_OF_DAYS_CANNOT_BE_ZERO 					     = "E00100100010";
	public static final String LEAVE_APPROVER_DUPLICATE 						     = "E00100100011";
	public static final String CURRENT_USER_NOT_ALLOWED_TO_SUBMIT_THIS_LEAVE_REQUEST = "E00100100012";
	public static final String CURRENT_USER_NOT_ALLOWED_TO_UPDATE_THIS_LEAVE_REQUEST = "E00100100013";

	
	//T&E error
	public static final String TRAVEL_AND_EXPENSE_INVALID_DATE_RANGE    		   = "E00100200001";


	
}
