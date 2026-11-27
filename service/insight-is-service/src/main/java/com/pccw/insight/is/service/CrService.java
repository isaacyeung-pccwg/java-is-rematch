package com.pccw.insight.is.service;

import java.util.List;

import com.pccw.insight.is.dto.CrBatchPaymentDTO;
import com.pccw.insight.is.dto.PurchaseDetailDTO;
import com.pccw.insight.is.exchange.AttachLinkListResponse;
import com.pccw.insight.is.exchange.CancelPaymentRequisitionResponse;
import com.pccw.insight.is.exchange.ChargeIdReferrenceListResponse;
import com.pccw.insight.is.exchange.ChargeMappingListResponse;
import com.pccw.insight.is.exchange.CrApproveResponse;
import com.pccw.insight.is.exchange.CrApproverInfoListResponse;
import com.pccw.insight.is.exchange.CrBatchPaymentListResponse;
import com.pccw.insight.is.exchange.CrCheckInvoiceResponse;
import com.pccw.insight.is.exchange.CrDebtorListResponse;
import com.pccw.insight.is.exchange.CrDefaultApproverListResponse;
import com.pccw.insight.is.exchange.CrDenyResponse;
import com.pccw.insight.is.exchange.CrPaymentReferenceListResponse;
import com.pccw.insight.is.exchange.CrProcessorInfoListResponse;
import com.pccw.insight.is.exchange.CrRegionCodeListResponse;
import com.pccw.insight.is.exchange.CrRequesterListResponse;
import com.pccw.insight.is.exchange.CrStatusListResponse;
import com.pccw.insight.is.exchange.CrVerifierInfoListResponse;
import com.pccw.insight.is.exchange.GetAvaliableRequesterResponse;
import com.pccw.insight.is.exchange.PaymentProcessRequest;
import com.pccw.insight.is.exchange.PaymentRequisitionListResponse;
import com.pccw.insight.is.exchange.PurchaseDetailListResponse;
import com.pccw.insight.is.exchange.SavePaymentReferenceRequest;
import com.pccw.insight.is.exchange.SavelPaymentRequisitionListRequest;
import com.pccw.insight.is.exchange.SavelPaymentRequisitionResponse;
import com.pccw.insight.is.exchange.SubmitPaymentRequisitionResponse;
import com.pccw.insight.is.exchange.UserCrPrivilegesListResponse;
import com.pccw.insight.is.exchange.VerifierChecklistListResponse;
import com.pccw.insight.is.exchange.VerifyPaymentRequisitionRequest;
import com.pccw.insight.is.exchange.ViewPaymentRequisitionDetailResponse;
import com.pccw.insight.is.util.exception.InsightApplicationException;

public interface CrService {
	// public PaymentRequisitionListResponse getPaymentRequisitionStatus(String
	// status, String region, Integer month,
	// Integer vendorId, Integer crRef, Boolean isMyAction, Boolean isMe, String
	// username, Integer offset,
	// Integer limit, String sortBy, String sortSequence) throws
	// InsightApplicationException;

	public CancelPaymentRequisitionResponse cancelPaymentRequisition(String username, Integer id)
			throws InsightApplicationException;

	public UserCrPrivilegesListResponse getUserCrPrivileges(List<Integer> crList, String username)
			throws InsightApplicationException;

	public SubmitPaymentRequisitionResponse submitPaymentRequisition(Integer id) throws InsightApplicationException;

	public AttachLinkListResponse getAttachLink(String roleUser, String username) throws InsightApplicationException;

	public CrDebtorListResponse getCrDebtor(String username) throws InsightApplicationException;

	public CrStatusListResponse getCrStatus(String searchType, String crRef, String requester, Integer month,
			String region, Integer vendorId, String username) throws InsightApplicationException;

	public ChargeIdReferrenceListResponse getChargeId(String companyCode) throws InsightApplicationException;

	public VerifierChecklistListResponse getVerifierChecklist() throws InsightApplicationException;

	public PurchaseDetailListResponse getPurchaseDetail(Integer crId, String username)
			throws InsightApplicationException;

	public SavelPaymentRequisitionResponse savelPaymentRequisition(SavelPaymentRequisitionListRequest crList,
			String username) throws InsightApplicationException;

	public ViewPaymentRequisitionDetailResponse ViewCrDetail(Integer crId, String username)
			throws InsightApplicationException;

	public CrRequesterListResponse getCrRequester() throws InsightApplicationException;

	public CrCheckInvoiceResponse crCheckInvoice(Integer vendorId, String invoiceNumber)
			throws InsightApplicationException;

	public CrVerifierInfoListResponse getCrVerifierInfo(String type) throws InsightApplicationException;

	public CrProcessorInfoListResponse getCrProcessorInfo(String groupId) throws InsightApplicationException;

	public CrApproverInfoListResponse getCrApproverInfo(String groupId, Double approveAmount, String currency)
			throws InsightApplicationException;

	public void undoCrPreprocess(Integer crId) throws InsightApplicationException;

	public void updateCrPreprocess(List<Integer> crIdList) throws InsightApplicationException;

	public void savePurchaseDetails(Integer crId, String roleUser, String coEntity, List<PurchaseDetailDTO> dtoList)
			throws InsightApplicationException;

	public CrDefaultApproverListResponse getCrDefaultApprover() throws InsightApplicationException;

	public CrPaymentReferenceListResponse getCrPaymentReference(Integer crId) throws InsightApplicationException;

	public CrBatchPaymentListResponse batchUpdatePayment(String type, List<CrBatchPaymentDTO> dtoList, String username)
			throws InsightApplicationException;

	public void savePaymentReference(SavePaymentReferenceRequest req) throws InsightApplicationException;

	public void changeFinancialVerifier(Integer crId, String finVerifier) throws InsightApplicationException;

	public CrDenyResponse denyPaymentRequisition(Integer crId, String comment, String username)
			throws InsightApplicationException;

	public CrApproveResponse approvePaymentRequisition(Integer crId, String comment, String username)
			throws InsightApplicationException;

	public CrRegionCodeListResponse getCrRegionCodes() throws InsightApplicationException;

	public void verifyPaymentRequisition(String userName, VerifyPaymentRequisitionRequest request)
			throws InsightApplicationException;

	public ChargeMappingListResponse listChargeMapping(int crId) throws InsightApplicationException;

	public void batchProcessPaymentRequisition(String username, List<PaymentProcessRequest> paymentProcessList)
			throws InsightApplicationException;

}
