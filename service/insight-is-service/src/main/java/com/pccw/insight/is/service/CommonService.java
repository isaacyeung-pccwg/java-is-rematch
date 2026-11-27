package com.pccw.insight.is.service;

import com.pccw.insight.is.exchange.CommonEventLogListResponse;
import com.pccw.insight.is.exchange.EventLogTypeListResponse;
import com.pccw.insight.is.exchange.SignedCompanyDefaultValueListResponse;
import com.pccw.insight.is.exchange.SignedCompanyListResponse;
import com.pccw.insight.is.exchange.UsdExchangeListResponse;
import com.pccw.insight.is.exchange.VendorDefaultValueListResponse;
import com.pccw.insight.is.util.exception.InsightApplicationException;

public interface CommonService {

	public EventLogTypeListResponse getEventLogType(String codeType, String codeCat, String sortBy, String dir)
			throws InsightApplicationException;

	public CommonEventLogListResponse getCommonEventLogList(Integer refId, String type, String levelInd, Integer offset,
			Integer limit, String sortBy, String sortSequence, Boolean allData) throws InsightApplicationException;

	public UsdExchangeListResponse getUsdExchangeList() throws InsightApplicationException;

	public SignedCompanyDefaultValueListResponse getSignedCompanyDefaultValueList(Integer signedCompanyId,
			String creatorLogin) throws InsightApplicationException;

	public VendorDefaultValueListResponse getVendorDefaultValueList(String vendorCode)
			throws InsightApplicationException;
	
	public String getSignedCompany(String signedCompanyId)
			throws InsightApplicationException;
	
	public SignedCompanyListResponse getSignedCompanyList(Integer invoiceId, String username) throws InsightApplicationException;
}
