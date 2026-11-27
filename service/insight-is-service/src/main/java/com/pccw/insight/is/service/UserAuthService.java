package com.pccw.insight.is.service;

import com.pccw.insight.is.exchange.PaymentRoleListResponse;
import com.pccw.insight.is.exchange.UserFuncListResponse;
import com.pccw.insight.is.util.exception.InsightApplicationException;

public interface UserAuthService {
	public UserFuncListResponse getUserFunction(String loginName) throws InsightApplicationException;

	public PaymentRoleListResponse getPaymentRole(String paymentRoleList);
}
