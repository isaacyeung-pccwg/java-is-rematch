package com.pccw.insight.is.util;

import java.io.Serializable;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InsightWsPathUtil implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1960066958278642045L;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(InsightWsPathUtil.class);
	
	@Autowired
	transient private InsightPropertiesUtil insightPropertiesUtil;
	
	public String getSendEmailWsUrl() {
		return insightPropertiesUtil.getEmailCommonBasePath() + "/pccw-insight-security-rest/app/common/notification";
	}
	
	public String getAddAnEventLogWsUrl() {
		//return insightPropertiesUtil.getApiGatewayIsdUrl() + "/inventoryMgt/inventoryEventLog";
		return insightPropertiesUtil.getMuleIsdUrl() + "/inventoryMgt/inventoryEventLog";
	}
	
	public String getUpdateInventoryStatusWsUrl() {
		//return insightPropertiesUtil.getApiGatewayIsdUrl() + "/inventoryMgt/updateInventoryStatus";
		return insightPropertiesUtil.getMuleIsdUrl() + "/inventoryMgt/updateInventoryStatus";
	}
		
//	public String getUtilizationWsUrl() {
//		//return insightPropertiesUtil.getApiGatewayIsdUrl() + "/inventoryMgt/getUtilization";
//		return insightPropertiesUtil.getMuleIsdUrl() + "/inventoryMgt/getUtilization";
//	}
	
	public String getIsMultipleAssignWsUrl() {
		//return insightPropertiesUtil.getApiGatewayIsdUrl() + "/inventoryMgt/isMultipleAssign";
		return insightPropertiesUtil.getMuleIsdUrl() + "/inventoryMgt/isMultipleAssign";
	}
	
//	public String getInventoryDetailWsUrl() {
//		//return insightPropertiesUtil.getApiGatewayIsdUrl() + "/inventoryMgt/getInventoryDetail";
//		return insightPropertiesUtil.getMuleIsdUrl() + "/inventoryMgt/getInventoryDetail";
//	}
	
//	public String getIdentifyInventoryTypeWsUrl() {
//		//return insightPropertiesUtil.getApiGatewayIsdUrl() + "/inventoryMgt/identifyInventoryType";
//		return insightPropertiesUtil.getMuleIsdUrl() + "/inventoryMgt/identifyInventoryType";
//	}
	
	public String getUserInfoWsUrl() {
		//return insightPropertiesUtil.getApiGatewayCommonUrl()+ "/getUserInfo";
		return insightPropertiesUtil.getMuleCommonUrl()+ "/getUserInfo";
	}

	public String getlistBidManagerWsUrl() {
		//return insightPropertiesUtil.getApiGatewayCommonUrl()+ "/user/list";
		return insightPropertiesUtil.getMuleCommonUrl()+ "/user/list";
	}
	
	public String getAsyncProcessUpdateServiceAssignWsUrl() {
		return insightPropertiesUtil.getJavaWsIsdUrl()+ "/serviceMgt/asyncProcessUpdateServiceAssign";
	}
	
	public String getInventoryEventLogWsUrl() {
		return insightPropertiesUtil.getMuleIsdUrl() + "/inventoryMgt/inventoryEventLog";
	}
	
	public String getAsyncActivateSAPlanWsUrl() {
		return insightPropertiesUtil.getJavaWsIsdUrl()+ "/serviceMgt/asyncProcessActivateSAPlan";
	}
	
	public String getEpicorPayToListWsUrl() {
		return insightPropertiesUtil.getJavaWsEpicorUrl() + "/payTo/list";
	}
	
	public String getEpicorPaymentTypeListWsUrl() {
		return insightPropertiesUtil.getJavaWsEpicorUrl() + "/paymentType/list";
	}
	
	public String getEpicorUnpostPaymentDetailWsUrl() {
		return insightPropertiesUtil.getJavaWsEpicorUrl() + "/getUnpostedPaymentDetail";
	}
	
	public String getEpicorPostedPaymentDetailWsUrl() {
		return insightPropertiesUtil.getJavaWsEpicorUrl() + "/getPostedPaymentDetail";
	}

	public String getEpicorApVoucherHeaderWsUrl() {
		return insightPropertiesUtil.getJavaWsEpicorUrl() + "/getApVoucherHdr";
	}
	
	public String getEpicorUnpostPaymentHeaderWsUrl() {
		return insightPropertiesUtil.getJavaWsEpicorUrl() + "/getUnpostedPaymentHeader";
	}
	
	public String getEpicorPostedPaymentHeaderWsUrl() {
		return insightPropertiesUtil.getJavaWsEpicorUrl() + "/getPostedPaymentHeader";
	}
	
	public String unholdEpicorDisbursementWsUrl() {
		return insightPropertiesUtil.getJavaWsEpicorUrl() + "/unholdDisbursement";
	}
	
	// - checkWoNum
	public String checkEpicorWoNumValidate() {
		return insightPropertiesUtil.getJavaWsEpicorUrl() + "/woNum/validate";
	}
	
	// - MACost
	public String getSalesMACost() {
		return insightPropertiesUtil.getJavaWsSalesUrl() + "/brMaAnalysis";
	}
	
	public String getAsyncProcessPathUtilizationWsUrl() {
		return insightPropertiesUtil.getJavaWsIsdUrl()+ "/report/asyncProcessPathUtilization";
	}
}
