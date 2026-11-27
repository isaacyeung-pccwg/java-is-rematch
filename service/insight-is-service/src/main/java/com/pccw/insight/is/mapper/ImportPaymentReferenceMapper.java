package com.pccw.insight.is.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.pccw.insight.is.dto.AddIsDisbursementDTO;
import com.pccw.insight.is.dto.BatchCreatePaymentDTO;

public interface ImportPaymentReferenceMapper {

	Map<String, Object> getCompanyInfoByInvoiceDb(@Param("invoiceDatabaseNo")String invoiceDatabaseNo);

	int checkDisbNumExist(@Param("disbursementNo")String disbursementNo,@Param("signedCo") int signedCo);

	String checkVendorCodeExist(@Param("vendorCode")String vendorCode);

	List<Map<String, Object>> getIsIdStatusByVoucher(@Param("applyToNum")String applyToNum,@Param("signedCo") int signedCo);

	int checkVoucherExist(@Param("applyToNum") String applyToNum);

	void addIsDisbursement(AddIsDisbursementDTO distDto);

	void createIsPayment(BatchCreatePaymentDTO item);

	void updateVoucherNotes(BatchCreatePaymentDTO item);

	List<Map<String, Object>> getVoucherInfo(@Param("voucherNumber") String voucherNumber, @Param("isId")  String isId);

	List<Map<String, Object>> getInvCurrentStep(@Param("applyToNum")String applyToNum,@Param("signedCo") int signedCo);

	

}
