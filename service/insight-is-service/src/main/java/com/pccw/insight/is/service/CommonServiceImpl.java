package com.pccw.insight.is.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;

import com.pccw.insight.is.util.exception.InsightApplicationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pccw.insight.is.util.CommonUsdExchangeRateUtil;
import com.pccw.insight.is.util.InvStatusUtil;
import com.pccw.insight.is.dto.CommonEventLogDTO;
import com.pccw.insight.is.dto.EventLogTypeDTO;
import com.pccw.insight.is.dto.SignedCompanyDTO;
import com.pccw.insight.is.dto.UsdExchangeDTO;
import com.pccw.insight.is.dto.UserDTO;
import com.pccw.insight.is.exchange.CommonEventLogListResponse;
import com.pccw.insight.is.exchange.CommonEventLogResponse;
import com.pccw.insight.is.exchange.EventLogTypeListResponse;
import com.pccw.insight.is.exchange.EventLogTypeResponse;
import com.pccw.insight.is.exchange.SignedCompanyDefaultValueListResponse;
import com.pccw.insight.is.exchange.SignedCompanyDefaultValueResponse;
import com.pccw.insight.is.exchange.SignedCompanyListResponse;
import com.pccw.insight.is.exchange.SignedCompanyResponse;
import com.pccw.insight.is.exchange.UsdExchangeListResponse;
import com.pccw.insight.is.exchange.UsdExchangeResponse;
import com.pccw.insight.is.exchange.VendorDefaultValueListResponse;

import com.pccw.insight.is.mapper.InvoiceSettlementMapper;

@Service
public class CommonServiceImpl implements CommonService {

	@Autowired
	transient private InvoiceSettlementMapper invoiceSettlementMapper;
	
	@Autowired
	transient private CommonUsdExchangeRateUtil commonUsdExchangeRateUtil;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(CommonServiceImpl.class);

	@Override
	public String getSignedCompany(String signedCompanyId) throws InsightApplicationException {

		String CoCode = invoiceSettlementMapper.getSignedCompany(signedCompanyId);

		LOGGER.debug("dbName : " + CoCode);

		return CoCode;
	}

	@Override
	public EventLogTypeListResponse getEventLogType(String codeType, String codeCat, String sortBy, String dir)
			throws InsightApplicationException {

		EventLogTypeListResponse response = new EventLogTypeListResponse();

		List<EventLogTypeResponse> typeList = new ArrayList<EventLogTypeResponse>();

		List<EventLogTypeDTO> typeDTOList = invoiceSettlementMapper.getEventLogTypeList(codeType, codeCat, sortBy, dir);

		// Query event log type from database

		if (typeDTOList != null) {
			LOGGER.debug("typeDTOList length : " + typeDTOList.size());
		

		for (int i = 0; i < typeDTOList.size(); i++) {

			EventLogTypeDTO dto = typeDTOList.get(i);
			EventLogTypeResponse rspObj = new EventLogTypeResponse();
			rspObj.setCode(dto.getCodeValue());
			rspObj.setDesc(dto.getDescription());
			typeList.add(rspObj);
		}
		
		}
		
		response.setEventLogTypeList(typeList);
		return response;
	}

	@Override
	public CommonEventLogListResponse getCommonEventLogList(Integer refId, String type, String levelInd, Integer offset,
			Integer limit, String sortBy, String sortSequence, Boolean allData)
					throws InsightApplicationException {

		CommonEventLogListResponse response = new CommonEventLogListResponse();

		List<CommonEventLogResponse> logList = new ArrayList<CommonEventLogResponse>();

		Integer totalCount = invoiceSettlementMapper.getEventLogTotalCount(refId, type, levelInd);
		LOGGER.debug("totalcount: " + totalCount);
		
		List<CommonEventLogDTO> logDTOList = invoiceSettlementMapper.getCommonEventLogList(refId, type, levelInd,
					offset, limit, sortBy, sortSequence, allData);
		// Query event log from database

		if (logDTOList != null) {
				LOGGER.debug("logDTOList length : " + logDTOList.size());
			

			for (int i = 0; i < logDTOList.size(); i++) {

				String[] actionCollection;
				CommonEventLogDTO dto = logDTOList.get(i);
				CommonEventLogResponse rspObj = new CommonEventLogResponse();
				rspObj.setId(dto.getId());
				rspObj.setType(dto.getDocType());
				String description = invoiceSettlementMapper.getDescription(dto.getDocType());
				rspObj.setTypeDesc(description);
				rspObj.setDetail(dto.getDescription());
				rspObj.setAttachmentFilename(dto.getAttachment());
				rspObj.setOriginalFile(dto.getOriginalFile());
				rspObj.setCreateDate(dto.getLogDate());
				rspObj.setCreatedBy(dto.getLogUser());
				rspObj.setCreatedByFullname(getUserFullName(dto.getLogUser()));
				if(dto.getAction() == null || "".equals(dto.getAction())){
					actionCollection = null;
				}else{					 
					actionCollection = dto.getAction().split(";");
				}		
				
				rspObj.setAction(actionCollection);
				logList.add(rspObj);
			}
		}

		response.setEventLogList(logList);
		response.setOffset(offset);
		response.setLimit(limit);
		response.setCount(logList.size());
		response.setTotalCount(totalCount);
		return response;
	}

	@Override
	public UsdExchangeListResponse getUsdExchangeList() throws InsightApplicationException {

		UsdExchangeListResponse response = new UsdExchangeListResponse();

		List<UsdExchangeResponse> currencyList = new ArrayList<UsdExchangeResponse>();
		List<String> currencyCodeList = commonUsdExchangeRateUtil.getCurrencyList();
		if (currencyCodeList != null && currencyCodeList.size() > 0
				&& commonUsdExchangeRateUtil.getToUsdExchangeRateTable().size() > 0
				&& commonUsdExchangeRateUtil.getFromUsdExchangeRateTable().size() > 0) {
			for (int i = 0; i < currencyCodeList.size(); i++) {
				UsdExchangeResponse rspObj = new UsdExchangeResponse();
				rspObj.setCurrencyCode(currencyCodeList.get(i));
				rspObj.setToUsdExchangeRate(commonUsdExchangeRateUtil.getToUsdExchangeRate(currencyCodeList.get(i)));
				rspObj.setFromUsdExchangeRate(
						commonUsdExchangeRateUtil.getFromUsdExchangeRate(currencyCodeList.get(i)));
				currencyList.add(rspObj);
			}
		} else {
			List<UsdExchangeDTO> toRateDTOList = invoiceSettlementMapper.getToUsdExchangeRateList();
			List<UsdExchangeDTO> fromRateDTOList = invoiceSettlementMapper.getFromUsdExchangeRateList();
			// Query currency from database

			if (toRateDTOList != null) {
				LOGGER.debug("toRateDTOList length : " + toRateDTOList.size());
			}
			UsdExchangeDTO dto = null;
			Hashtable<Object, Object> toUsdExchangeRateTable = new Hashtable<Object, Object>();
			
			if (toRateDTOList != null) {
			for (int i = 0; i < toRateDTOList.size(); i++) {

				dto = toRateDTOList.get(i);
				// UsdExchangeResponse rspObj = new UsdExchangeResponse();
				toUsdExchangeRateTable.put(dto.getCurrencyCode(), new Double(dto.getToUsdExchangeRate()));
				currencyCodeList.add(dto.getCurrencyCode());
				commonUsdExchangeRateUtil.setToUsdExchangeRate(dto.getCurrencyCode(), dto.getToUsdExchangeRate());
			}
			}
			
			if (fromRateDTOList != null) {
				LOGGER.debug("fromRateDTOList length : " + fromRateDTOList.size());
			}

			Hashtable<Object, Object> fromUsdExchangeRateTable = new Hashtable<Object, Object>();
			
			if (fromRateDTOList != null) {
			for (int i = 0; i < fromRateDTOList.size(); i++) {

				dto = fromRateDTOList.get(i);
				// UsdExchangeResponse rspObj = new UsdExchangeResponse();
				fromUsdExchangeRateTable.put(dto.getCurrency(), new Double(dto.getFromUsdExchangeRate()));
				if (!currencyCodeList.contains(dto.getCurrency())) {
					currencyCodeList.add(dto.getCurrency());
				}
				commonUsdExchangeRateUtil.setFromUsdExchangeRate(dto.getCurrency(), dto.getFromUsdExchangeRate());
			}
			}
			/*
			 * if (dto.getCurrencyCode() != null) {
			 * rspObj.setCurrencyCode(dto.getCurrencyCode());
			 * currencyCodeList.add(dto.getCurrencyCode());
			 * commonUsdExchangeRateUtil.setToUsdExchangeRate(dto.
			 * getCurrencyCode(), dto.getToUsdExchangeRate()); } else {
			 * rspObj.setCurrencyCode(dto.getCurrency());
			 * currencyCodeList.add(dto.getCurrency()); }
			 */
			if(currencyCodeList!=null){
			Collections.sort(currencyCodeList);
			for (int i = 0; i < currencyCodeList.size(); i++) {
				UsdExchangeResponse rspObj = new UsdExchangeResponse();
				rspObj.setCurrencyCode(currencyCodeList.get(i));
				rspObj.setToUsdExchangeRate((Double) toUsdExchangeRateTable.get(currencyCodeList.get(i)));
				rspObj.setFromUsdExchangeRate((Double) fromUsdExchangeRateTable.get(currencyCodeList.get(i)));
				currencyList.add(rspObj);
			}
			}

			commonUsdExchangeRateUtil.setCurrencyList(currencyCodeList);
		}
		response.setCurrencyList(currencyList);

		return response;
	}

	@Override
	public SignedCompanyDefaultValueListResponse getSignedCompanyDefaultValueList(Integer signedCompanyId,
			String creatorLogin) throws InsightApplicationException {

		SignedCompanyDefaultValueListResponse response = new SignedCompanyDefaultValueListResponse();

		List<SignedCompanyDefaultValueResponse> defaultValueList = new ArrayList<SignedCompanyDefaultValueResponse>();
		String defaultGlCode = invoiceSettlementMapper.getDefaultGlCode(signedCompanyId);

		SignedCompanyDefaultValueResponse rspObj = new SignedCompanyDefaultValueResponse();

		rspObj.setDefaultGlCode(defaultGlCode);
		// String iscLoginName =
		// invoiceSettlementMapper.getISCLoginName(invoiceId);
		String defaultIspp = invoiceSettlementMapper.findDefaultISPP(signedCompanyId, creatorLogin);
		String defaultIsvp = invoiceSettlementMapper.findDefaultISVP(signedCompanyId);
		rspObj.setDefaultIspp(defaultIspp);
		rspObj.setDefaultIsvp(defaultIsvp);
		defaultValueList.add(rspObj);

		response.setDefaultValueList(defaultValueList);

		return response;
	}

	@Override
	public VendorDefaultValueListResponse getVendorDefaultValueList(String vendorCode)
			throws InsightApplicationException {

		VendorDefaultValueListResponse response = new VendorDefaultValueListResponse();

		String defaultIsv = invoiceSettlementMapper.getdefaultIsv(vendorCode);

		response.setDefaultIsv(defaultIsv);
		String vipValue = invoiceSettlementMapper.getVIPVendor(vendorCode);
		if (vipValue != null) {
			if (vipValue.equals("Y")) {
				response.setVipVendor(true);
			}
		} else {
			response.setVipVendor(false);
		}
		return response;
	}

	private String getUserFullName(String userLogin) {

		String fullName = "";
		UserDTO userDTO = null;

		if (userLogin != null && !"".equals(userLogin)) {
			userDTO = invoiceSettlementMapper.getUserFullName(userLogin);
			LOGGER.debug("userDTO " + userDTO);

			if (userDTO != null) {
				LOGGER.debug("userDTO.getUserFullName() " + userDTO.getUserFullName());
				fullName = userDTO.getUserFullName();
			}
		}

		return fullName;
	}

	public SignedCompanyListResponse getSignedCompanyList(Integer invoiceId, String username)
			throws InsightApplicationException {
		
		String creatorLoginName = "";
		String filter1 = "";

		LOGGER.debug("invoiceId : " + invoiceId);
		LOGGER.debug("username : " + username);
				
		if (invoiceId == null) {
			filter1 = invoiceSettlementMapper.getCreatorFilter1(username);
		} else {
			
			if (invoiceId.intValue() <= 0) {
				filter1 = null;
			} else {
				creatorLoginName = invoiceSettlementMapper.getInvoiceCreatorLogin(invoiceId);
			
				filter1 = invoiceSettlementMapper.getCreatorFilter1(creatorLoginName);
			}
		}
		
		if ("ALL".equals(filter1) || "".equals(filter1)){
			filter1 = null;
		}
		
		SignedCompanyListResponse rtnSignedCompanyList = new SignedCompanyListResponse();
		List<SignedCompanyDTO> signedCompanyList = invoiceSettlementMapper.getSignedCompanyList(filter1);
		if (signedCompanyList != null && signedCompanyList.size() > 0) {
			
			for(int i=0; i<signedCompanyList.size(); i++) {
				SignedCompanyDTO dto = signedCompanyList.get(i);
				SignedCompanyResponse resp = new SignedCompanyResponse();
			
				resp.setCompanyId(dto.getCompanyId());
				resp.setCompanyName(dto.getCompanyName());
			
				rtnSignedCompanyList.addSignedCompnay(resp);
			}
		}
		
		return rtnSignedCompanyList;
	}

}
