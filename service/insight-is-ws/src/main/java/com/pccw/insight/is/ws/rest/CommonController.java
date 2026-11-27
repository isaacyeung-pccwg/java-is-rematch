package com.pccw.insight.is.ws.rest;

import com.pccw.insight.is.util.InsightStringUtil;
import com.pccw.insight.is.util.exception.InsightApplicationException;
import com.pccw.insight.is.util.ws.BaseController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.pccw.insight.is.InvSettleConstants;
import com.pccw.insight.is.exchange.CommonEventLogListResponse;
import com.pccw.insight.is.exchange.EventLogTypeListResponse;
import com.pccw.insight.is.exchange.PaymentRoleListResponse;
import com.pccw.insight.is.exchange.SignedCompanyDefaultValueListResponse;
import com.pccw.insight.is.exchange.SignedCompanyListResponse;
import com.pccw.insight.is.exchange.SignedCompanyResponse;
import com.pccw.insight.is.exchange.UsdExchangeListResponse;
import com.pccw.insight.is.exchange.UserFuncListResponse;
import com.pccw.insight.is.exchange.VendorDefaultValueListResponse;
import com.pccw.insight.is.service.CommonService;
import com.pccw.insight.is.service.UserAuthService;

@RestController
@RequestMapping("common")
public class CommonController extends BaseController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CommonController.class);

	@Autowired
	@Qualifier("commonServiceImpl")
	private CommonService commonService;

	@Autowired
	@Qualifier("userAuthServiceImpl")
	UserAuthService userAuthService;

	// Common Service Spec - 1. List Signed Company
	@RequestMapping(value = "/signedCompany/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody SignedCompanyListResponse getSignedCompanyList(
			@RequestParam(value = "invoice_id", required = false) Integer invoiceId,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		return commonService.getSignedCompanyList(invoiceId, username);
	}

	// Common Service Spec - 151. Get Signed Company Database v0.1
	@RequestMapping(value = "/signedCompany", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody SignedCompanyResponse getSignedCompany(
			@RequestParam(value = "signed_company_id") String signedCompanyId) throws InsightApplicationException {

		SignedCompanyResponse response = new SignedCompanyResponse();
		response.setDatabaseName(commonService.getSignedCompany(signedCompanyId));
		return response;
	}

	// Common Service Spec - 39. List Event Log Type
	@RequestMapping(value = "/eventLogType/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody EventLogTypeListResponse getEventLogList(@RequestParam(value = "code_type") String codeType,
			@RequestParam(value = "code_cat") String codeCat,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_SORTBY_DEFAULT_CODEVALUE) String sortBy,
			@RequestParam(value = "dir", required = false, defaultValue = InvSettleConstants.SORT_SEQ_DEFAULT) String dir)
					throws InsightApplicationException {

		LOGGER.debug("eventLogTypeListController");
		LOGGER.debug("codeType " + codeType);
		LOGGER.debug("codeCat " + codeCat);
		LOGGER.debug("sortBy " + sortBy);
		LOGGER.debug("dir " + dir);
		EventLogTypeListResponse response = commonService.getEventLogType(codeType, codeCat, sortBy, dir);

		return response;
	}

	// Common Service Spec - 41. List Event Log
	@RequestMapping(value = "/eventLog/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CommonEventLogListResponse getEventLogList(@RequestParam(value = "ref_id") Integer refId,
			@RequestParam(value = "type", required = false) String type,
			@RequestParam(value = "level_ind", required = false) String levelInd,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) Integer offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) Integer limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_EVENTLOG_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false) String sortSequence,
			@RequestParam(value = "count_only", required = false, defaultValue = "false") Boolean countOnly,
			@RequestParam(value = "all_data", required = false, defaultValue = "false") Boolean allData)
					throws InsightApplicationException {

		LOGGER.debug("commonEventLogListController");
		LOGGER.debug("ref_id " + refId);
		LOGGER.debug("type " + type);
		LOGGER.debug("level_ind " + levelInd);

		CommonEventLogListResponse response = commonService.getCommonEventLogList(refId, type, levelInd, offset, limit,
				sortBy, sortSequence, allData);

		return response;
	}

	// Common Service Spec - 106. List USD Exchange Data
	@RequestMapping(value = "/usd/exchange/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody UsdExchangeListResponse getUsdExchangeList() throws InsightApplicationException {

		LOGGER.debug("commonUsdExchangeListController");

		UsdExchangeListResponse response = commonService.getUsdExchangeList();

		return response;
	}

	// Common Service Spec - 107. Retrieve Default Setting of Signed Company
	@RequestMapping(value = "/signedCompany/defaultValue", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody SignedCompanyDefaultValueListResponse getSignedCompanyDefaultValueList(
			@RequestParam(value = "signed_company_id") Integer signedCompanyId,
			@RequestParam(value = "creator_login") String creatorLogin) throws InsightApplicationException {

		LOGGER.debug("SignedCompanyDefaultValueListController");

		SignedCompanyDefaultValueListResponse response = commonService.getSignedCompanyDefaultValueList(signedCompanyId,
				creatorLogin);

		return response;
	}

	// Common Service Spec - 108. Retrieve Default Setting of Vendor
	@RequestMapping(value = "/vendor/defaultValue", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody VendorDefaultValueListResponse getVendorDefaultValueList(
			@RequestParam(value = "vendor_code") String vendorCode) throws InsightApplicationException {

		LOGGER.debug("VendorDefaultValueListController");

		VendorDefaultValueListResponse response = commonService.getVendorDefaultValueList(vendorCode);

		return response;
	}

	// Common Service Spec - 152. Get User Functions
	@RequestMapping(value = "/userFunction/{login}", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody UserFuncListResponse getUserFunction(@PathVariable("login") String login)
			throws InsightApplicationException {
		LOGGER.info("===== start getUserFunction login: " + InsightStringUtil.convObjToStr(login));
		return userAuthService.getUserFunction(InsightStringUtil.convObjToStr(login));
	}

	// Common Service Spec - 153. Get Payment Role
	@RequestMapping(value = "/getPaymentRole/{login}", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody PaymentRoleListResponse getPaymentRole(@PathVariable("login") String login)
			throws InsightApplicationException {
		// LOGGER.info("===== start getUserFunction login: " +
		// InsightStringUtil.convObjToStr(login));
		return userAuthService.getPaymentRole(InsightStringUtil.convObjToStr(login));
	}

}
