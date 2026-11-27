package com.pccw.insight.is.web.jwt.common;

public class JwtConstant {

  public static final String JWT_COOKIE_NAME = "IST";

  public static final String INSIGHT_LOGIN = "http://insight.pccwglobal.com/insight/loginName";
  public static final String INSIGHT_USER_KEY = "http://insight.pccwglobal.com/insight/userKey";
  public static final String INSIGHT_SESSION_EXPIRY = "http://insight.pccwglobal.com/insight/sessionExpiry";
  public static final String SESSION_REMARKS = "http://insight.pccwglobal.com/insight/sessionRemarks";

  public static final String DEFAULT_ISSUER = "sender";
  public static final String DEFAULT_AUDIENCE = "PCCW Global";
  public static final String DEFAULT_SUBJECT  = "Subject";
  public static final String DUPLICAETE_LOGIN ="Duplicate Login";

  public static final String JWT_ASSERTION_KEY = "jwt-token-assertion";


  public static final String ISSUER_KEY = "ISSUER";
  public static final String AUDIENCE_KEY = "AUDIENCE";
  public static final String TOKEN_EXPIRY_MINUTES_KEY = "TOKEN_EXPIRY_MINUTES";
  public static final String TOKEN_VALIDITY_MINUTES_KEY = "TOKEN_VALIDITY_MINUTES";
  public static final String NOT_BEFORE_MINUTES_KEY = "NOT_BEFORE_MINUTES" ;
  public static final String SUBJECT_KEY = "SUBJECT" ;

  public static final String  JSON_WEB_KEY_KEY= "JSON_WEB_KEY" ;


  public static final String SYS_CONFIG_SESSION_TIMEOUT = "SESSION_TIMEOUT";


  public static final String NO_SESSION = "NO_SESSION";
  public static final String SESSION_EXPIRED = "SESSION_EXPIRED";
  public static final String SAME_SESSION = "SAME_SESSION";

  public static final String TAKE_OVER_SESSION = "TAKE_OVER_SESSION";

  public static final String CONCURRENT_LOGIN = "CONCURRENT_LOGIN";

  public static final String SESSION_STATUS ="SESSION_STATUS";

  public static final String CONCURRENT_URL = "CONCURRENT_URL";
  public static final String LOGOUT_URL = "LOGOUT_URL";
  public static final String SKIP = "SKIP";

  public static final String JWT_REMOTE_USER = "JWT_REMOTE_USER";
  public static final String JWT_REMOTE_USER_LOGIN = "JWT_REMOTE_USER_LOGIN";

  public static final String IS_CONCURRENT = "IS_CONCURRENT";
}
