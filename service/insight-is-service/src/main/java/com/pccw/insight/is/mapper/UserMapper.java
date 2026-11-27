package com.pccw.insight.is.mapper;

import java.util.List;
import java.util.Map;

import com.pccw.insight.is.exchange.PaymentRoleResponse;

public interface UserMapper {
	public List<Map<String, Object>> getUserFunction(String loginName);

	public List<PaymentRoleResponse> getPaymentRole(String username);   
}
