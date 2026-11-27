package com.pccw.insight.is.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.pccw.insight.is.util.InsightStringUtil;
import com.pccw.insight.is.util.exception.InsightApplicationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pccw.insight.is.mapper.UserMapper;
import com.pccw.insight.is.exchange.PaymentRoleListResponse;
import com.pccw.insight.is.exchange.PaymentRoleResponse;
import com.pccw.insight.is.exchange.UserFuncGrpFilter1Response;
import com.pccw.insight.is.exchange.UserFuncGrpRegionResponse;
import com.pccw.insight.is.exchange.UserFuncGrpResponse;
import com.pccw.insight.is.exchange.UserFuncListResponse;
import com.pccw.insight.is.exchange.UserFuncResponse;

@Service
public class UserAuthServiceImpl implements UserAuthService {
	private static final Logger LOGGER = LoggerFactory.getLogger(UserAuthServiceImpl.class); 

	@Autowired
	transient private UserMapper userMapper;

	@Override
	@Transactional(readOnly = true)
	public UserFuncListResponse getUserFunction(String loginName) throws InsightApplicationException {
		UserFuncListResponse rtnDTO = new UserFuncListResponse(); 
		List<UserFuncResponse> functList = new ArrayList<UserFuncResponse>(); 
		List<String> funcList = new ArrayList<String>(); 

		List<Map<String, Object>> hash = userMapper.getUserFunction(loginName); 

		for(Map<String, Object> map: hash){
			/* if new function CD */
			if(!funcList.contains(InsightStringUtil.convObjToStr(map.get("FUNCTION_CD")))){
				UserFuncResponse userFunc = new UserFuncResponse(); 

				/* loop and get the related group of that function */ 
				String funcCD = InsightStringUtil.convObjToStr(map.get("FUNCTION_CD")); 
				funcList.add(funcCD); 

				List<UserFuncGrpResponse> groups = new ArrayList<UserFuncGrpResponse>(); 
				for(Map<String, Object> mapGrp: hash){

					/* add the group detail within the same function CD */
					if(InsightStringUtil.convObjToStr(mapGrp.get("FUNCTION_CD")).equals(funcCD)){   
						UserFuncGrpResponse funcGrp = new UserFuncGrpResponse(); 
						List<UserFuncGrpRegionResponse> regionList = new ArrayList<UserFuncGrpRegionResponse>(); 
						List<UserFuncGrpFilter1Response> filterList = new ArrayList<UserFuncGrpFilter1Response>();  

						funcGrp.setGroupID(InsightStringUtil.convObjToStr(mapGrp.get("GROUPID"))); 

						/* set Region collection */
						for(String region: InsightStringUtil.convObjToStr(mapGrp.get("Region")).split(",")){
							UserFuncGrpRegionResponse regionItem = new UserFuncGrpRegionResponse(region); 
							regionList.add(regionItem); 
						}

						LOGGER.info("region list size: " + regionList.size());

						/* set Filter1 collection */
						for(String filter: InsightStringUtil.convObjToStr(mapGrp.get("Filter1")).split(",")){
							UserFuncGrpFilter1Response filterItem = new UserFuncGrpFilter1Response(filter);  
							filterList.add(filterItem);   
						}

						LOGGER.info("filter list size: " + filterList.size());

						funcGrp.setRegions(regionList);
						funcGrp.setFilters(filterList); 

						groups.add(funcGrp); 
					}
				} 

				userFunc.setFunction(funcCD); 
				userFunc.setGroups(groups); 
				functList.add(userFunc); 
			} 
		} 

		rtnDTO.setFunctions(functList); 

		return rtnDTO; 
	}

	@Override
	public PaymentRoleListResponse getPaymentRole(String username) {
		PaymentRoleListResponse response = new PaymentRoleListResponse();
		List<PaymentRoleResponse> list = userMapper.getPaymentRole(username);
		response.setPaymentRoleList(list);
		return response;
	};
}
