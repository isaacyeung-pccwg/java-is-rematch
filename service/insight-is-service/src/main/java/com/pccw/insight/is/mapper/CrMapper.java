package com.pccw.insight.is.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

public interface CrMapper {

	List<String> getDistinctPurchaseType(@Param("coEntity")String coEntity);

	List<Map<String, Object>> getSubTypeByPurchaseType(@Param("purchaseType")String purchaseTypeName,
			@Param("coEntity")String coEntity);

	List<Map<String, Object>> getChargeTypeBySubType(@Param("subType")int subTypeId,
			@Param("coEntity")String coEntity);

	int updateProcessStatus(@Param("username")String username, @Param("crId")int crId);

	List<Map<String,Object>> getCostRPaymentDetails(@Param("crId")int crId);

	void updatePaymentLog(@Param("username")String username, @Param("payment") BigDecimal payment,
			@Param("payAll") int payAll, @Param("payLogID")int payLogID);
}
