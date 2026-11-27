package com.pccw.insight.is.service;

import com.pccw.insight.is.dto.BatchCreatePaymentDTO;
import com.pccw.insight.is.dto.BatchPaymentResponseListDTO;
import com.pccw.insight.is.dto.PaymentReferenceRequestDTO;
import com.pccw.insight.is.exchange.*;
import com.pccw.insight.is.util.exception.InsightApplicationException;

import java.util.List;

public interface ImportPaymentReferenceService {

	PaymentReferenceListResponse importPaymentReference(String action,
			String userName, List<PaymentReferenceRequestDTO> dto) throws InsightApplicationException;

	BatchPaymentResponseListDTO batchCreatePaymentList(String userName, List<BatchCreatePaymentDTO> dto) throws InsightApplicationException ;

	PaymentReferenceListResponse validatePaymentRef(String username, String paymentRefContent) throws InsightApplicationException;

	PaymentReferenceListResponse submitPaymentRef(String username,
			String paymentRefContent) throws InsightApplicationException;

	UpdatePaymentReferencesResponse updatePaymentReferences(String username,
			UpdatePaymentReferencesRequest request)  throws InsightApplicationException;

	ValidatePaymentReferenceResponse validatePaymentReference(
			UpdatePaymentReferencesRequest request)  throws InsightApplicationException;

	ListPaymentRequest parsePaymentRef(String username,
			String paymentRefContent)throws InsightApplicationException;

}
