package com.pccw.insight.is.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import com.pccw.insight2.jwt.common.JwtConstant;
import com.pccw.insight.is.web.client.TykRestClient;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpRequest;
import org.mitre.dsmiley.httpproxy.ProxyServlet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;

public class TYKProxyServlet extends ProxyServlet {
	
	private final Logger logger = LoggerFactory.getLogger(TYKProxyServlet.class);

	private TykRestClient tykRestClient = null;
	
	private String tykGWURL; //https://api.test.corp.consoleconnect.com/billingplatform 
	
	private String tokenURL; // = "https://auth.test.consoleconnect.com/oauth/token";
	 
	private String clientId; // = "xZjExfflQ8mE4U8MwQYCY3xutK4hmlZS";
		
	private String clientSecret;// = "TfF33myv60Zf7rBFCs4C-Mn75N-yFpN9AzFgIkv_RscpFfSnCjDNO4zg11epI_Fd";
		
	private String audience ;//= "api.test.corp.consoleconnect.com";	

	@Override
	public void init() throws ServletException {
		super.init();
		tykGWURL = getConfigParam("tykGWURL");
		tokenURL = getConfigParam("tokenURL");
		clientId = getConfigParam("clientId");
		clientSecret = getConfigParam("clientSecret");
		audience = getConfigParam("audience");
	}

	@Override
	protected void copyRequestHeaders(HttpServletRequest servletRequest, HttpRequest proxyRequest) {
		super.copyRequestHeaders(servletRequest, proxyRequest);
		HttpSession session = servletRequest.getSession();
		String existToken = (String)session.getAttribute("AuthToken");
		String personUuid = (String)session.getAttribute(JwtConstant.JWT_REMOTE_USER);
		if ( existToken == null ) {
			tykRestClient = new TykRestClient(tykGWURL, tokenURL, clientId, clientSecret, audience, personUuid);
			HttpHeaders header = this.tykRestClient.getHeaders();
			String tykToken = (String)header.getFirst("Authorization");
			proxyRequest.addHeader("Authorization", tykToken);
			tykToken = tykToken.replace("Bearer ", "");
			tykToken = tykToken.replace("bearer ", "");
			session.setAttribute("AuthToken", tykToken);
		} else {
			logger.debug("Reuse Exist Auth0 Token");
			//Pass Token to TYK
			proxyRequest.addHeader("Authorization", String.format("Bearer %s", existToken));
		}
		
	}
}
