package com.pccw.insight.is.service;

import com.pccw.insight.is.dto.*;
import com.pccw.insight.is.exchange.*;
import com.pccw.insight.is.util.exception.InsightApplicationException;

import java.math.BigDecimal;
import java.util.List;

public interface InvSettleSevice {
	public List<ExportCSVResponse> export(List<Integer> invoiceIds) throws InsightApplicationException;
	
	public GenerateInvoicePDFListResponse generateInvoicePDF(List<Integer> invoiceIds, String username) throws InsightApplicationException;

	public CostItemReceivingListResponse getCostItemReceivingList(Integer costItemIds, Integer offset,
			Integer limit, String sortBy, String sortSequence, Boolean allData) throws InsightApplicationException;

	public RegisterInvoiceListResponse registerInvoices(RegisterInvoiceListRequest invoiceList, String username)
			throws InsightApplicationException;

	public GeneratePrResponse generatePR(Integer invoiceId, String username) throws InsightApplicationException;

	public MatchedCostItemListResponse getCostItemList(Integer invoiceId, Integer invoiceLineItemId,
			Boolean invoicePrint, Integer offset, Integer limit, String sortBy, String sortSequence, Boolean allData)
					throws InsightApplicationException;

	public InvoiceLineItemResponse getInvoiceLineItem(Integer invoiceLineItemId) throws InsightApplicationException;

	public InvStatusListResponse getInvoiceStatus() throws InsightApplicationException;

	public PaymentFlagListResponse getPaymentFlag() throws InsightApplicationException;

	public CurrencyListResponse getCurrency() throws InsightApplicationException;

	public TransactionCostListResponse getTransactionCost() throws InsightApplicationException;

	public LineItemRequesterListResponse getLineItemRequester() throws InsightApplicationException;

	public TaxCodeListResponse getTaxCode(String signCoId, String chargeType) throws InsightApplicationException;

	public PaymentHistoryListResponse getPaymentHistory(String invoiceId, Integer offset, Integer limit, String sortBy,
			String sortSequence) throws InsightApplicationException;

	public CopyISResponse copyIS(CopyISRequestDTO reqDTO) throws InsightApplicationException;

	// list user added by yoelin
	public UserRoleListResponse getUserRole(Integer invoiceId, String username) throws InsightApplicationException;

	public CostItemInfoListResponse getCostItemInfo(List<Integer> sidList, BigDecimal periodQuantity)
			throws InsightApplicationException;

	public InvoiceHeaderDetailResponse getInvoiceHeaderDetail(Integer invoiceId) throws InsightApplicationException;

	public CreditNoteDetailListResponse getLinkedCreditNoteDetail(Integer invoiceId, Integer offset, Integer limit,
			String sortBy, String sortSequence) throws InsightApplicationException;

	public PayToListResponse getPayToCode(Integer signedCompanyId, String vendorCode, String username, Integer offset,
			Integer limit, String sortBy, String sortSequence) throws InsightApplicationException;

	public PaymentTypeListResponse getPaymentType(Integer signedCompanyId, String username)
			throws InsightApplicationException;

	public VendorGroupListResponse getVendorGroup() throws InsightApplicationException;

	public VendorTypeListResponse getVendorType() throws InsightApplicationException;

	public EventLogListResponse getIsLineItemEventLog(String invoiceId, String lineItemId, Integer offset,
			Integer limit, String sortBy, String sortSequence, Boolean allData)
					throws InsightApplicationException;

	public VendorListResponse getVendorList(VendorListRequestDTO reqDTO) throws InsightApplicationException;

	public CreateLineItemListResponse createLineItem(Integer invoiceId, List<LineItemListRequestDTO> lineItemList,
			String username) throws InsightApplicationException;

	public LineItemResponse getLineItem(int invoiceId, String recordType, String lineStatus, 
			String vendorRef, String poNo, int offset, int limit, String sortBy, String sortSequence, Boolean allData)
					throws InsightApplicationException;

	public EventLogAttachedDocumentResponse getEventLogAttachedDocument(int id, Boolean withAttachment)
			throws InsightApplicationException;

	public CreateInvoiceResponse createInvoice(CreateInvoiceRequestDTO reqDTO) throws InsightApplicationException;

	public UpdateInvoiceResponse updateInvoice(UpdateInvoiceRequestDTO reqDTO, 
			List<InsertISEventLogRequest> eventLogList, List<DeleteInvoiceItemDTO> delItemList, List<UpdateInvoiceLineItemDTO> lineItemList,	
			String nextAction, String nextActionParm, String nextActionObjStep, String invoiceStatusValue, 
			Integer invCurrentStep, Boolean saveLineItemOnly, Integer saveLineItemLineNumber, String username) throws InsightApplicationException;

	public InvoiceSearchListResponse invoiceSearch(InvoiceSearchListDTO reqDTO, String username)
			throws InsightApplicationException;

	public void importLineItems(int invoiceId, List<ImportLineItemDatabaseValueDTO> importDataDTO, String username) throws InsightApplicationException;

	public LineItemStatusListResponse getInvoiceLineItemStatus(Integer invoiceId) throws InsightApplicationException;

	public void validateInvoiceSubmit(Integer invoiceId, String invoiceStatus, String vendorCode, String invoiceNum,
			List<ValidateInvoiceSubmitDTO> dtoList, Boolean documentChecking) throws InsightApplicationException;

	public InsertISEventLogResponse insertISEventLog(InsertISEventLogDTO reqDTO, String username)
			throws InsightApplicationException;

	public InsertISEventLogResponse insertISLineItemEventLog(InsertISLineItemEventLogDTO reqDTO, String username)
			throws InsightApplicationException;

	public ISEventLogListResponse getISEventLogList(Integer invoiceId, String type,
			CommonEventLogListResponse commonResponse, Integer offset, Integer limit, String sortBy,
			String sortSequence) throws InsightApplicationException;

	public SearchInvoiceStatusListResponse getSearchInvoiceStatus(InvoiceSearchListDTO reqDTO, String username)
			throws InsightApplicationException;

	public LineItemCNOrgInvInfoListResponse getLineItemCNOrgInvInfoList(Integer invoiceId, Integer invoiceLineItemId,
			int offset, int limit, String sortBy, String sortSequence, Boolean allData)
					throws InsightApplicationException;

	public UpdateInvoiceLineItemListResponse updateLineItem(Integer invoiceId, Integer signedCompId, 
			List<DeleteInvoiceItemDTO> delItemList, List<UpdateInvoiceLineItemDTO> dtoList,	
			String nextAction, String nextActionParm, String nextActionObjStep, String invoiceStatusValue, 
			Integer invCurrentStep, Boolean saveLineItemOnly, Integer saveLineItemLineNumber, 
			String username) throws InsightApplicationException;

	public CnCostItemListResponse getCnCostItemList(CnCostItemsRequestDTO reqDTO) throws InsightApplicationException;

	public CNReceivingInfoListResponse getCNReceivingInfoList(int offset, int limit, String sortBy, String sortSequence,
			Boolean allData, Integer cnCostItemId) throws InsightApplicationException;

	public CNOriginalDetailListResponse getCNOriginalDetailList(CNOriginalInvoicesDTO dto) throws InsightApplicationException;

	public GetAvaliableRequesterResponse getAvaliableRequester() throws InsightApplicationException;

	public PaymentRequisitionDetailResponse getPaymentRequisitionDetail(String userName, Integer crId)
			throws InsightApplicationException;

	public ListPaymentRequisitionResponse listPaymentRequisition(String userName, String status, String region,
			Integer month, Integer vendorId, Integer crRef, Integer offset, Integer limit, Boolean isMyAction,
			Boolean isMe, String sortBy, String sortSeq, String requester) throws InsightApplicationException;

	public CrIdResponse deleteAttachment(
			String userName, DeleteAttachmentRequest request) throws InsightApplicationException;

	public CrIdResponse deleteAttachmentLink(String userName,
			DeleteAttachmentLinkRequest request) throws InsightApplicationException;

	public void holdPaymentRequisition(String userName, CrReasonRequest request) throws InsightApplicationException;

	
//	public List<RegisteredCoResponse> getRegisteredCoDbName() throws InsightApplicationException;

	public MatchedCIResponse countInvoiceMatchedCI(int invoiceId);

	public ImportLineItemValidateListResponse importLineItemsValidate(ImportLineItemsRequestDTO reqDTO) throws InsightApplicationException;

	public TaxRateFromTaxCodeResponse getTaxRateFromTaxCode(String taxCode, Integer signedCo) throws InsightApplicationException;

	public PrepareVoucherHandshakeResponse postPrepareVoucherHandshake(Integer invoiceId,String username) throws InsightApplicationException;

	public PrepareDebitMemoHandshakeResponse postPrepareDebitMemoHandshake(Integer invoiceId, String username)throws InsightApplicationException;

	public void putVoucher(List<ISVoucherDTO> voucherDtoList, Integer invoiceId) throws InsightApplicationException;

	public DisputeReasonValidationListResponse disputeReasonChecking(Integer invoiceId, String userName) throws InsightApplicationException;

	public ListSignedCompanyCollectionResponse getSignedCompanyForTaxReporting() throws InsightApplicationException;
	
	public RefVatCodeListResponse getRefVatCodeList(Integer limit,
			Integer offset, String sortBy, String sortSequence, Boolean allData) throws InsightApplicationException;
	
	public InvoiceLineItemRevisedResponse newInvoiceLineItem(InvoiceLineItemRevisedRequest req, String username) throws InsightApplicationException;

	public void updateInvoiceLineItemRevised(UpdateInvoiceLineItemRevisedRequest req, String username,
			Integer lineItemId) throws InsightApplicationException;

	public RegisterNewInvoiceResponse registerNewInvoice(String username, InvHeaderDTO dto) throws InsightApplicationException;

	public void updateInvoiceHeader(String username, InvHeaderDTO dto) throws InsightApplicationException;

	public void validateInvoiceHeader(InvHeaderDTO dto) throws InsightApplicationException;

	public CreatorListResponse getCreatorList(Integer invoiceId, String username, String loginName) throws InsightApplicationException;

	public FunctionalVerifierListResponse getFunctionalVerifierList(Integer invoiceId, String username, String loginName) throws InsightApplicationException;

	public CreditNoteVerifierListResponse getCreditNoteVerifierList(Integer invoiceId, String username, String loginName) throws InsightApplicationException;

	public PaymentProcessorListResponse getPaymentProcessorList(Integer invoiceId, String username, String loginName) throws InsightApplicationException;

	public VoucherProcessorListResponse getVoucherProcessorList(Integer invoiceId, String username, String loginName) throws InsightApplicationException;

	public CreatorListResponse getHistoricalCreatorList(Integer invoiceId, String username) throws InsightApplicationException;

	public FunctionalVerifierListResponse getHistoricalFunctionalVerifierList(Integer invoiceId, String username) throws InsightApplicationException;

	public CreditNoteVerifierListResponse getHistoricalCreditNoteVerifierList(Integer invoiceId, String username) throws InsightApplicationException;

	public PaymentProcessorListResponse getHistoricalPaymentProcessorList(Integer invoiceId, String username) throws InsightApplicationException;

	public VoucherProcessorListResponse getHistoricalVoucherProcessorList(Integer invoiceId, String username) throws InsightApplicationException;

	public LinkCostItemResponse linkCostItemToLineItem(LinkCostItemDTO dto, String username) throws InsightApplicationException;

	public void unlinkCostItemToLineItem(Integer costItemMatchingId, String username) throws InsightApplicationException;

	public void batchUpdateCostItem(BatchUpdateCostItemDTO dto, String username) throws InsightApplicationException;

	public UpdateInvoiceResponse updateInvoiceRevised(Integer invoiceId, String nextAction, String nextActionParm, String nextActionString, String username)throws InsightApplicationException;

	public void deleteLineItemRevised(Integer lineItemId, String username) throws InsightApplicationException;

	public void submitInvoiceRevised(Integer invoiceId, String username) throws InsightApplicationException;


	public void cancelInvoiceRevised(Integer invoiceId, String cancelReason, String username) throws InsightApplicationException;

	public void rejectInvoiceRevised(Integer invoiceId, String rejectReason, String username) throws InsightApplicationException;

	public void denyInvoiceRevised(Integer invoiceId, String denyReason, String username) throws InsightApplicationException;

	public void submitLineItemRevised(Integer lineItemId, String username) throws InsightApplicationException;

	public void onHoldLineItemRevised(Integer lineItemId, String onHoldReason, String username) throws InsightApplicationException;

	public void confirmInvoiceRevised(Integer invoiceId, String username) throws InsightApplicationException;

	public void finVerifyRevised(Integer invoiceId, String username)throws InsightApplicationException;

	public void denyLineItemRevised(Integer lineItemId, String denyReason, String username) throws InsightApplicationException;

	public void confirmLineItemRevised(Integer lineItemId, String username) throws InsightApplicationException;

	public void withdrawLineItemRevised(Integer lineItemId, String withdrawReason, String username) throws InsightApplicationException;

	public MatchCostItemSearchListResponse matchCostItemSearch(MatchCostItemSearchListDTO reqDTO, String username)
			throws InsightApplicationException;
	
	public MatchCiInfoSrhListResponse matchCiInfoSrh(MatchCiInfoSrhListDTO reqDTO, String username)
			throws InsightApplicationException;
	
	public CreateIsMatchCiResponse saveIsMatchCi(SaveIsMatchCiDTO reqDTO, String username)
			throws InsightApplicationException;
	
	public CreateIsMatchCiResponse createIsMatchCi(CreateIsMatchCiDTO reqDTO, String username)
			throws InsightApplicationException;
	
	public CreateIsMatchCiResponse updateIsMatchCi(UpdateIsMatchCiDTO reqDTO, String username)
			throws InsightApplicationException;
	
	public ReceivingMatchInfoSrhListResponse receivingMatchInfoSrh(ReceivingMatchInfoSrhListDTO reqDTO, String username)
			throws InsightApplicationException;
	
	public InvoiceSearchListResponse fullPaySearch(InvoiceSearchListDTO reqDTO, String username)
			throws InsightApplicationException;
	
	public EventLogEmailListSrhResponse getEventLogEmailList(EventLogEmailSrhDTO reqDTO, String username);
}
