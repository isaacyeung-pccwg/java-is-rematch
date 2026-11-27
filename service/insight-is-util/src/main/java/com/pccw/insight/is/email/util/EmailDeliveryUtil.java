package com.pccw.insight.is.email.util;

import com.pccw.insight.is.util.InsightPropertiesUtil;
import com.pccw.insight.is.util.InsightWsPathUtil;
import com.pccw.insight.is.util.exception.InsightApplicationException;
import com.pccw.insight.is.util.request.RestRequestClientFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;



@Component("emailDeliveryUtil")
public class EmailDeliveryUtil {

	@Autowired
	transient private InsightPropertiesUtil insightPropertiesUtil;
	
	@Autowired
	transient private InsightWsPathUtil insightWsPathUtil;

	@Autowired
	private RestRequestClientFactory restClientFactory;

	public void send(String userName, EmailContent dto) throws InsightApplicationException {
		if (!"prod".equals(insightPropertiesUtil.getCommonEnironment())) {
			dto.setSubject(String.format("(%s) %s", insightPropertiesUtil.getCommonEnironment(), dto.getSubject()));
		}
		this.restClientFactory.post(userName, insightWsPathUtil.getSendEmailWsUrl(), dto, null);
	}
}


