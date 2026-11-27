package com.pccw.insight.is.util;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.ResourceUtils;
import org.springframework.util.SystemPropertyUtils;

@Component
public class InsightPropertiesUtil implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 3355187816925324610L;

	private static final Logger LOGGER = LoggerFactory.getLogger(InsightPropertiesUtil.class);

	private String remoteEsbUrl;
	private String remoteWsUrl;
	private String keyStoreType;
	private String keyStorePath;
	private String keyStorePassword;
	private String keyAlias;
	private String esbCommonBasePath;
	private String esbIsdBasePath;
	private String esbPctBasePath;
	private String wsIsdBasePath;
	private String wsEpicorBasePath;
	private String wsSalesBasePath;
	private String oldSmBasePath;
	private String authorizeUrl;
	private String apiGatewayPrefix;
	private boolean needAuthorize;
	private String skipAuthorizeUri;
	private String hmacPathMapping;
	private String hmacKeyid;
	private String hmacKey;
	private String pathMapping;
	private boolean devMode;
	private String devUser;
	private String oAuthAccessToken;
	private String currentUserWsUrl;
	private String currentUserWsOauthToken;
	private String emailCommonBasePath;
	private String emailCommonSender;
	private String javaPrefix;
	private String mulePrefix;

	private String smSenderEmail;

	private Integer limit;
	private Long userNameCachedTime;
	private Long userEmailCachedTime;
	private Long userInvStatusCachedTime;
	private Long invSearchCachedTime;
	private String eventLogImageFileSourcePath;
	private String eventLogImageFileDestPath;
	private String eventLogPRFileSourcePath;
	private String eventLogPRFileDestPath;
	
	public String oldISWebUrl;
	private String oldBRWebUrl;
	private String cxfRemedyChidTicketSubmitUrl;
	private String cxfRemedyUserName;
	private String cxfRemedyPwd;
	
	private String commonEnironment;

	public String getJavaPrefix() {
		return javaPrefix;
	}

	@Autowired
	@Value("${javaPrefix:}")
	public void setJavaPrefix(String javaPrefix) {
		this.javaPrefix = javaPrefix;
	}

	public String getMulePrefix() {
		return mulePrefix;
	}

	@Autowired
	@Value("${mulePrefix:}")
	public void setMulePrefix(String mulePrefix) {
		this.mulePrefix = mulePrefix;
	}

	public String getWsIsdBasePath() {
		return wsIsdBasePath;
	}

	@Autowired
	@Value("${wsIsdBasePath:}")
	public void setWsIsdBasePath(String wsIsdBasePath) {
		this.wsIsdBasePath = wsIsdBasePath;
	}

	public String getWsEpicorBasePath() {
		return wsEpicorBasePath;
	}

	@Autowired
	@Value("${wsEpicorBasePath:}")
	public void setWsEpicorBasePath(String wsEpicorBasePath) {
		this.wsEpicorBasePath = wsEpicorBasePath;
	}

	public String getWsSalesBasePath() {
		return wsSalesBasePath;
	}
	
	@Autowired
	@Value("${wsSalesBasePath:}")
	public void setWsSalesBasePath(String wsSalesBasePath) {
		this.wsSalesBasePath = wsSalesBasePath;
	}
	
	public String getKeyAlias() {
		return keyAlias;
	}

	public String getRemoteEsbUrl() {
		return remoteEsbUrl;
	}

	public String getRemoteWsUrl() {
		return remoteWsUrl;
	}

	public String getKeyStoreType() {
		return keyStoreType;
	}

	public String getKeyStorePath() {
		return keyStorePath;
	}

	public String getKeyStorePassword() {
		return keyStorePassword;
	}

	public String getEsbCommonBasePath() {
		return esbCommonBasePath;
	}

	@Autowired
	@Value("${esbCommonBasePath:}")
	public void setEsbCommonBasePath(String esbCommonBasePath) {
		this.esbCommonBasePath = esbCommonBasePath;
	}

	public String getEsbIsdBasePath() {
		return esbIsdBasePath;
	}

	@Autowired
	@Value("${esbIsdBasePath:}")
	public void setEsbIsdBasePath(String esbIsdBasePath) {
		this.esbIsdBasePath = esbIsdBasePath;
	}

	public String getEsbPctBasePath() {
		return esbPctBasePath;
	}

	public String getOldSmBasePath() {
		return oldSmBasePath;
	}

	@Autowired
	@Value("${oldSmBasePath:}")
	public void setOldSmBasePath(String oldSmBasePath) {
		this.oldSmBasePath = oldSmBasePath;
	}

	public String getSmSenderEmail() {
		return smSenderEmail;
	}

	@Autowired
	@Value("${smSenderEmail:}")
	public void setSmSenderEmail(String smSenderEmail) {
		this.smSenderEmail = smSenderEmail;
	}

	@Autowired
	@Value("${esbPctBasePath:}")
	public void setEsbPctBasePath(String esbPctBasePath) {
		this.esbPctBasePath = esbPctBasePath;
	}

	@Autowired
	@Value("${remoteWsUrl:}")
	public void setRemoteWsUrl(String path) {
		if (this.remoteWsUrl == null) {
			this.remoteWsUrl = path;
			LOGGER.info("RemoteWsUrl-> " + this.remoteWsUrl);
		}
	}

	@Autowired
	@Value("${remoteEsbUrl:}")
	public void setRemoteEsbUrl(String path) {
		if (this.remoteEsbUrl == null) {
			this.remoteEsbUrl = path;
			LOGGER.info("RemoteEsbUrl-> " + this.remoteEsbUrl);
		}
	}

	@Autowired
	@Value("${keyStorePath:}")
	public void setKeyStorePath(String keyStorePath) {
		if (this.keyStorePath == null) {
			this.keyStorePath = keyStorePath;
			LOGGER.info("keyStorePath-> " + this.keyStorePath);
		}
	}

	// TODO: use Char[]
	@Autowired
	@Value("${keyStorePassword:}")
	public void setKeyStorePassword(String keyStorePassword) {
		if (this.keyStorePassword == null) {
			this.keyStorePassword = keyStorePassword;
			LOGGER.info("keyStorePassword-> " + this.keyStorePassword);
		}
	}

	@Autowired
	@Value("${keyStoreType:}")
	public void setKeyStoreType(String keyStoreType) {
		if (this.keyStoreType == null) {
			this.keyStoreType = keyStoreType;
			LOGGER.info("keyStoreType-> " + this.keyStoreType);
		}
	}

	@Autowired
	@Value("${keyAlias:}")
	public void setKeyAlias(String keyAlias) {
		if (this.keyAlias == null) {
			this.keyAlias = keyAlias;
			LOGGER.info("keyAlias-> " + this.keyAlias);
		}
	}

	public String getAuthorizeUrl() {
		return authorizeUrl;
	}

	@Autowired
	@Value("${authorizeUrl:}")
	public void setAuthorizeUrl(String authorizeUrl) {
		this.authorizeUrl = authorizeUrl;
	}

	public boolean isNeedAuthorize() {
		return needAuthorize;
	}

	@Autowired
	@Value("${needAuthorize:false}")
	public void setNeedAuthorize(boolean needAuthorize) {
		this.needAuthorize = Boolean.valueOf(needAuthorize).booleanValue();
		LOGGER.info("needAuthorize-> " + this.needAuthorize);
	}

	public List<String> getSkipAuthorizeUri() {
		List<String> skipAuthorizeUris = Arrays.asList(skipAuthorizeUri.split(","));
		return skipAuthorizeUris;
	}

	@Autowired
	@Value("${skipAuthorizeUri:}")
	public void setSkipAuthorizeUri(String skipAuthorizeUri) {
		this.skipAuthorizeUri = skipAuthorizeUri;
	}

	public String getHmacPathMapping() {
		return hmacPathMapping;
	}

	@Autowired
	@Value("${hmacPathMapping:}")
	public void setHmacPathMapping(String hmacPathMapping) {
		this.hmacPathMapping = hmacPathMapping;
	}

	public String getHmacKeyid() {
		return hmacKeyid;
	}

	@Autowired
	@Value("${hmacKeyid:}")
	public void setHmacKeyid(String hmacKeyid) {
		this.hmacKeyid = hmacKeyid;
	}

	public String getHmacKey() {
		return hmacKey;
	}

	@Autowired
	@Value("${hmacKey:}")
	public void setHmacKey(String hmacKey) {
		this.hmacKey = hmacKey;
	}

	public String getPathMapping() {
		return pathMapping;
	}

	@Autowired
	@Value("${pathMapping:}")
	public void setPathMapping(String pathMapping) {
		this.pathMapping = pathMapping;
	}

	public boolean getDevMode() {
		return devMode;
	}

	@Autowired
	@Value("${devMode:true}")
	public void setDevMode(boolean devMode) {
		this.devMode = Boolean.valueOf(devMode).booleanValue();
	}

	public String getDevUser() {
		return devUser;
	}

	@Autowired
	@Value("${devUser:QCRequester1}")
	public void setDevUser(String devUser) {
		this.devUser = devUser;
	}

	public String getOAuthAccessToken() {
		return oAuthAccessToken;
	}

	@Autowired
	@Value("${oAuthAccessToken:}")
	public void setOAuthAccessToken(String oAuthAccessToken) {
		this.oAuthAccessToken = oAuthAccessToken;
	}

	public String getCurrentUserWsUrl() {
		return currentUserWsUrl;
	}

	@Autowired
	@Value("${currentUserWsUrl:}")
	public void setCurrentUserWsUrl(String currentUserWsUrl) {
		this.currentUserWsUrl = currentUserWsUrl;
	}

	public String getCurrentUserWsOauthToken() {
		return currentUserWsOauthToken;
	}

	@Autowired
	@Value("${currentUserWsOauthToken:}")
	public void setCurrentUserWsOauthToken(String currentUserWsOauthToken) {
		this.currentUserWsOauthToken = currentUserWsOauthToken;
	}

	public String getMuleCommonUrl() {
		LOGGER.info("getMuleCommonUrl-> " + this.mulePrefix + this.esbCommonBasePath);
		return this.mulePrefix + this.esbCommonBasePath;
	}

	public String getMuleIsdUrl() {
		LOGGER.info("getMuleIsdUrl-> " + this.mulePrefix + this.esbIsdBasePath);
		return this.mulePrefix + this.esbIsdBasePath;
	}

	public String getApiGatewayCommonUrl() {
		LOGGER.info("getApiGatewayCommonUrl-> " + this.apiGatewayPrefix + this.esbCommonBasePath);
		return this.apiGatewayPrefix + this.esbCommonBasePath;
	}

	public String getApiGatewayIsdUrl() {
		LOGGER.info("getApiGatewayIsdUrl-> " + this.apiGatewayPrefix + this.esbIsdBasePath);
		return this.apiGatewayPrefix + this.esbIsdBasePath;
	}

	public String getApiGatewayPctUrl() {
		LOGGER.info("getApiGatewayPctUrl-> " + this.apiGatewayPrefix + this.esbPctBasePath);
		return this.apiGatewayPrefix + this.esbPctBasePath;
	}

	public String getApiGatewayWsIsdUrl() {
		LOGGER.info("getApiGatewayWsIsdUrl-> " + this.apiGatewayPrefix + this.wsIsdBasePath);
		return this.apiGatewayPrefix + this.wsIsdBasePath;
	}

	public String getRemoteEsbCommonUrl() {
		LOGGER.info("getRemoteEsbCommonUrl-> " + this.remoteEsbUrl + this.esbCommonBasePath);
		return this.remoteEsbUrl + this.esbCommonBasePath;
	}

	public String getRemoteEsbIsdUrl() {
		LOGGER.info("getRemoteEsbIsdUrl-> " + this.remoteEsbUrl + this.esbIsdBasePath);
		return this.remoteEsbUrl + this.esbIsdBasePath;
	}

	public String getRemotePctCommonUrl() {
		LOGGER.info("getRemotePctCommonUrl-> " + this.remoteEsbUrl + this.esbPctBasePath);
		return this.remoteEsbUrl + this.esbPctBasePath;
	}

	public String getRemoteWsIsdUrl() {
		LOGGER.info("getRemoteWsIsdUrl-> " + this.remoteWsUrl + this.wsIsdBasePath);
		return this.remoteWsUrl + this.wsIsdBasePath;
	}

	public static String resolvePlaceholders(String prop) {
		if (!ResourceUtils.isUrl(prop)) {
			prop = SystemPropertyUtils.resolvePlaceholders(prop);
		}
		return prop;
	}

	public String getEmailCommonBasePath() {
		return emailCommonBasePath;
	}

	@Autowired
	@Value("${commonEmailPrefix:}")
	public void setEmailCommonBasePath(String emailCommonBasePath) {
		this.emailCommonBasePath = emailCommonBasePath;
	}
	
	public String getEmailCommonSender() {
		return emailCommonSender;
	}

	@Autowired
	@Value("${commonEmailSender:developers@pccwglobal.com}")
	public void setEmailCommonSender(String emailCommonSender) {
		this.emailCommonSender = emailCommonSender;
	}


	public String getApiGatewayPrefix() {
		return apiGatewayPrefix;
	}

	@Autowired
	@Value("${apiGatewayPrefix:}")
	public void setApiGatewayPrefix(String apiGatewayPrefix) {
		this.apiGatewayPrefix = apiGatewayPrefix;
	}

	public Integer getLimit() {
		return limit;
	}

	@Autowired
	@Value("${limit:}")
	public void setLimit(Integer limit) {
		this.limit = limit;
	}

	public Long getUserEmailCachedTime() {
		return userEmailCachedTime;
	}

	@Autowired
	@Value("${userEmailCachedTime:86400001}")
	public void setUserEmailCachedTime(Long userEmailCachedTime) {
		this.userEmailCachedTime = userEmailCachedTime;
	}

	public Long getUserNameCachedTime() {
		return userNameCachedTime;
	}

	@Autowired
	@Value("${userNameCachedTime:86400001}")
	public void setUserNameCachedTime(Long userNameCachedTime) {
		this.userNameCachedTime = userNameCachedTime;
	}

	public Long getUserInvStatusCachedTime() {
		return userInvStatusCachedTime;
	}

	@Autowired
	@Value("${userInvStatusCachedTime:86400001}")
	public void setUserInvStatusCachedTime(Long userInvStatusCachedTime) {
		this.userInvStatusCachedTime = userInvStatusCachedTime;
	}

	public Long getInvSearchCachedTime() {
		return invSearchCachedTime;
	}

	@Autowired
	@Value("${invSearchCachedTime:86400001}")
	public void setInvSearchCachedTime(Long invSearchCachedTime) {
		this.invSearchCachedTime = invSearchCachedTime;
	}

	public String getEventLogImageFileSourcePath() {
		return eventLogImageFileSourcePath;
	}

	@Autowired
	@Value("${eventLogImageFileSourcePath:}")
	public void setEventLogImageFileSourcePath(String eventLogImageFileSourcePath) {
		this.eventLogImageFileSourcePath = eventLogImageFileSourcePath;
	}

	public String getEventLogImageFileDestPath() {
		return eventLogImageFileDestPath;
	}

	@Autowired
	@Value("${eventLogImageFileDestPath:}")
	public void setEventLogImageFileDestPath(String eventLogImageFileDestPath) {
		this.eventLogImageFileDestPath = eventLogImageFileDestPath;
	}
	
//pr file path
	public String getEventLogPRFileSourcePath() {
		return eventLogPRFileSourcePath;
	}

	@Autowired
	@Value("${eventLogPRFileSourcePath:}")
	public void setEventLogPRFileSourcePath(String eventLogPRFileSourcePath) {
		this.eventLogPRFileSourcePath = eventLogPRFileSourcePath;
	}

	public String getEventLogPRFileDestPath() {
		return eventLogPRFileDestPath;
	}

	@Autowired
	@Value("${eventLogPRFileDestPath:}")
	public void setEventLogPRFileDestPath(String eventLogPRFileDestPath) {
		this.eventLogPRFileDestPath = eventLogPRFileDestPath;
	}

	public String getJavaWsIsdUrl() {
		LOGGER.info("getJavaWsIsdUrl-> " + this.javaPrefix + this.wsIsdBasePath);
		return this.javaPrefix + this.wsIsdBasePath;
	}

	public String getOldISWebUrl() {
		return oldISWebUrl;
	}

	public String getOldBRWebUrl() {
		return oldBRWebUrl;
	}

	@Autowired
	@Value("${oldISWebUrl:}")
	public void setOldISWebUrl(String oldISWebUrl) {
		this.oldISWebUrl = oldISWebUrl;
	}

	@Autowired
	@Value("${oldBRWebUrl:}")
	public void setOldBRWebUrl(String oldBRWebUrl) {
		this.oldBRWebUrl = oldBRWebUrl;
	}

	public String getJavaWsEpicorUrl() {
		LOGGER.info("getJavaWsEpicorUrl-> " + this.javaPrefix + this.wsEpicorBasePath);
		return this.javaPrefix + this.wsEpicorBasePath;
	}
	
	public String getJavaWsSalesUrl() {
		LOGGER.info("getJavaWsSalesUrl-> " + this.javaPrefix + this.wsSalesBasePath);
		return this.javaPrefix + this.wsSalesBasePath;
	}

	public String getCxfRemedyChidTicketSubmitUrl() {
		return cxfRemedyChidTicketSubmitUrl;
	}

	@Autowired
	@Value("${cxfRemedyChidTicketSubmitUrl:}")
	public void setCxfRemedyChidTicketSubmitUrl(String cxfRemedyChidTicketSubmitUrl) {
		this.cxfRemedyChidTicketSubmitUrl = cxfRemedyChidTicketSubmitUrl;
	}

	public String getCxfRemedyUserName() {
		return cxfRemedyUserName;
	}

	@Autowired
	@Value("${cxfRemedyUserName:}")
	public void setCxfRemedyUserName(String cxfRemedyUserName) {
		this.cxfRemedyUserName = cxfRemedyUserName;
	}

	public String getCxfRemedyPwd() {
		return cxfRemedyPwd;
	}

	@Autowired
	@Value("${cxfRemedyPwd:}")
	public void setCxfRemedyPwd(String cxfRemedyPwd) {
		this.cxfRemedyPwd = cxfRemedyPwd;
	}

	public String getoAuthAccessToken() {
		return oAuthAccessToken;
	}

	public void setoAuthAccessToken(String oAuthAccessToken) {
		this.oAuthAccessToken = oAuthAccessToken;
	}

	public String getCommonEnironment() {
		return commonEnironment;
	}

	@Autowired
	@Value("${common.environment:prod}")
	public void setCommonEnironment(String commonEnironment) {
		this.commonEnironment = commonEnironment;
	}
}
