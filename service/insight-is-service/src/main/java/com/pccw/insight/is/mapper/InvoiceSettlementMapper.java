package com.pccw.insight.is.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.pccw.insight.is.dto.*;
import com.pccw.insight.is.exchange.CRListResponse;
import com.pccw.insight.is.exchange.ExportCSVResponse;
import com.pccw.insight.is.exchange.MatchedCIResponse;
import com.pccw.insight.is.exchange.OffsetDetailsResponse;
import com.pccw.insight.is.exchange.PaymentDetailsResponse;
import com.pccw.insight.is.exchange.RequesterInfoResponse;
public interface InvoiceSettlementMapper {

	public String getSignedCompany(@Param("signedCompanyId") String signedCompanyId);

	public List<ExportCSVResponse> exportCSV(@Param("invoiceIdArray") String invoiceIdArray);

	public List<TblPCEventLogDTO> getPaymentEventLogList(@Param("referenceID") Integer referenceID);

	public BigDecimal taxPaymentAmount(@Param("invLineID") Integer invLineID);

	public String findPaymentFlagDesc(@Param("code") String code);

	public String findISTrxCodeDesc(@Param("code") String code);

	public List<String> findVoucherNum(@Param("invLineID") Integer invLineID);

	public List<String> findDMNum(@Param("invLineID") Integer invLineID);

	public List<String> findDisbNum(@Param("invLineID") Integer invLineID);

	public List<String> selectAllVoucherNum(@Param("voucherIDList") List<Integer> voucherIDList);

	public List<String> selectAllDisbNum(@Param("voucherIDList") List<Integer> voucherIDList);

	public List<Integer> getCNOffSetInvID(@Param("signedCompanyId") Integer signedCompanyId,
			@Param("vendorCode") String vendorCode, @Param("currency") String currency,
			@Param("invoiceId") Integer invoiceId, @Param("invoiceNum") String invoiceNum);

	public List<CnCostItemListDTO> getCNOffSet(@Param("signedCompanyId") Integer signedCompanyId,
			@Param("vendorCode") String vendorCode, @Param("currency") String currency,
			@Param("invoiceId") Integer invoiceId, @Param("invoiceNum") String invoiceNum,
			@Param("invId") Integer invId);

	public List<CnCostItemListDTO> getCnCostItemList(@Param("signedCompanyId") Integer signedCompanyId,
			@Param("vendorCode") String vendorCode, @Param("currency") String currency,
			@Param("invoiceId") Integer invoiceId, @Param("invoiceNum") String invoiceNum,
			@Param("vendorRef") String vendorRef, @Param("poNum") String poNum, @Param("costItemId") String costItemId,
			@Param("prId") String prId, @Param("limit") Integer limit, @Param("offset") Integer offset,
			@Param("sortBy") String sortBy, @Param("sortSequence") String sortSequence,
			@Param("allData") Boolean allData);

	public List<Integer> getVoucherIDFromTblISMatchCI(@Param("invoiceId") int invoiceId,
			@Param("costItemID") int costItemID);

	public TblISInvoiceDTO getTblISInvoiceByID(@Param("ID") Integer ID);

	public TblISInvLineDTO getTblISInvLineByID(@Param("ID") Integer ID);

	public List<TblISMatchCIDTO> getTblISMatchCIByInvLineID(@Param("invLineID") Integer invLineID);

	public String getDMNumFromTblISVoucher(@Param("invoiceId") int invoiceId);

	public String getDecriptionByCNStatusAndISStatus(@Param("currentStep") Integer currentStep);

	public List<TblISInvLineDTO> getISInvLineByInvoiceIdAndRecordType(@Param("invoiceId") int invoiceId,
			@Param("recordType") String recordType);

	public List<InvoiceLineItemStatusDTO> getInvoiceLineItemStatus(@Param("invoiceId") int invoiceId);

	public InvoiceLineItemStatusDTO getInvLineStatus(@Param("lineItemId") int lineItemId);

	public String getInvSts(@Param("invoiceId") int invoiceId);

	public Integer getGroupId(@Param("vendorCode") String vendorCode);

	public List<String> getEpicorCode(@Param("groupId") int groupId);

	public List<VoucherAndDisbDTO> getVoucherAndDisb(@Param("invoiceId") int invoiceId);

	public CheckDupInvNumDTO checkDupInvNumInISOLD(@Param("invNumClean") String invNumClean,
			@Param("vendorCode") String vendorCode, @Param("invoiceNum") String invoiceNum);

	public CheckDupInvNumDTO checkDupNormInvNumInISOLD(@Param("invNumClean") String invNumClean,
			@Param("vendorCodeList") List<String> vendorCodeList);

	public CheckDupInvNumDTO checkDupNormInvNumInIS(@Param("invNumClean") String invNumClean,
			@Param("vendorCodeList") List<String> vendorCodeList, @Param("invoiceId") Integer invoiceId);

	public CheckDupInvNumDTO checkDupInvNumInIS(@Param("invNumClean") String invNumClean,
			@Param("vendorCode") String vendorCode, @Param("invoiceNum") String invoiceNum,
			@Param("invoiceId") Integer invoiceId);

	public TblExchangeDTO getCurrencyExchange(@Param("currencyFrom") String currencyFrom,
			@Param("currencyTo") String currencyTo);

	public List<InvoiceLinkedCreditNoteDTO> getInvoiceLinkedCreditNoteList(
			@Param("originalInvoiceId") int originalInvoiceId, @Param("invoiceId") int invoiceId);

	public BigDecimal calChargeAmount(@Param("invoiceId") int invoiceId);

	public BigDecimal calCNCreditBackAmount(@Param("invoiceId") int invoiceId);

	public BigDecimal calCNRefundAmount(@Param("invoiceId") int invoiceId);

	public BigDecimal calTotalInvAmount(@Param("invoiceId") int invoiceId);

	public BigDecimal calCNOffsetAmount(@Param("invoiceId") int invoiceId);

	public void registerInvoice(TblISInvoiceDTO tblISInvoiceDTO);

	public List<ForTblPCActFlowDTO> findTblGenericCodeForInsertPCActFlow();

	public void updateTblPCEventLogForInsertISInvoice(TblPCEventLogDTO tblPCEventLogDTO);

	public TblRegisteredCoDTO findTblRegisteredCoById(@Param("tblRegisteredCoId") int tblPCReqHeaderId);

	public String findStatusName(@Param("invoiceId") Integer invoiceId, @Param("currentStep") Integer currentStep);

	public List<TblISVoucherDTO> findTblISVoucherByInvoiceId(@Param("invoiceId") int invoiceId);

	public List<CostItemReceivingDTO> getCostItemReceivingList(@Param("costItemId") Integer costItemId,
			@Param("offset") int offset, @Param("limit") int limit, @Param("sortBy") String sortBy,
			@Param("sortSequence") String sortSequence, @Param("allData") Boolean allData);

	public Integer getCostItemReceivingTotalCount(@Param("costItemId") Integer costItemId);

	public String getVendorTypeByCode(@Param("vendorCode") String vendorCode);

	public BigDecimal getRateByCurrency(@Param("currency") String currency);

	public BigDecimal getInvoicePaidAmt(@Param("id") int id);

	public BigDecimal getPaidAmt(@Param("id") int id);

	public BigDecimal getInvoiceMatchedAmt(@Param("id") int id);

	public BigDecimal getMatchedAmt(@Param("id") int id);

	public BigDecimal getInvoiceCnAmt(@Param("id") int id);

	public BigDecimal getCnAmt(@Param("id") int id);

	public BigDecimal getInvoiceChargedAmt(@Param("id") int id);

	public BigDecimal getChargedAmt(@Param("id") int id);

	public Integer getSignedCo(@Param("id") int id);

	public BigDecimal getRate(@Param("itemTaxCode") String itemTaxCode, @Param("signedCo") Integer signedCo);

	public String getTaxAccount(@Param("itemTaxCode") String itemTaxCode, @Param("signedCo") Integer signedCo);

	public String getNonDeductAccount(@Param("itemTaxCode") String itemTaxCode, @Param("signedCo") Integer signedCo);

	public String getReverseTaxAccount(@Param("itemTaxCode") String itemTaxCode, @Param("signedCo") Integer signedCo);

	public void insertTblPCEventLogForImage(Map<String, Object> map);

	public void updateTblISInvLinePRLineIDByID(Map<String, Object> map);

	public void inserTblPCActFlow(TblPCActFlowDTO tblPCActFlow);

	public void insertTblPCEventLog(TblPCEventLogDTO tblPCEventLog);

	public void insertTblPCReqHeader(TblPCReqHeaderDTO tblPCReqHeader);

	public void insertTblPCReqDetail(TblPCReqDetailDTO tblPCReqDetail);

	public InvoiceHeaderDTO findInvoiceHeader(@Param("invoiceId") int invoiceId);

	public TblPCReqHeaderDTO findTblPCReqHeaderById(@Param("tblPCReqHeaderId") int tblPCReqHeaderId);

	public List<InvLineDetailDTO> findInvLineDetailList(@Param("invoiceId") int invoiceId,
			@Param("requester") String requester);

	public List<String> findInvLineDetailRequesterList(@Param("invoiceId") int invoiceId);

	public List<String> findAttachmentByReferenceID(@Param("invoiceId") int invoiceId);

	public List<String> getCrRegionCodes();

	public List<String> findRecipientEmailsByLoginName(@Param("recipients") String recipients);

	public String getGpEmail(@Param("loginName") String loginName);

	public String getEmailException(@Param("groupId") String groupId, @Param("loginName") String loginName);

	public List<TblPCActFlowDTO> getActFlow(@Param("levelInd") String levelInd, @Param("referenceId") int referenceId);

	public String getVendorRef(@Param("invLineId") int invLineId);

	public String getGlCode(@Param("invLineId") int invLineId);

	public Integer findPRIDWithReqDetailID(@Param("reqDetailId") int reqDetailId);

	public String findApprover(@Param("prId") int prId, @Param("type") String type);

	public List<CostItemDTO> getMatchedCostItems(@Param("invoiceLineItemList") List<Integer> invoiceLineItemList,
			@Param("invoicePrint") boolean invoicePrint, @Param("nextpaymentseq") Integer nextpaymentseq,
			@Param("offset") int offset, @Param("limit") int limit, @Param("sortBy") String sortBy,
			@Param("sortSequence") String sortSequence, @Param("allData") Boolean allData);

	public Integer getMatchedCostItemTotalCount(@Param("invoiceLineItemId") Integer invoiceLineItemId,
			@Param("invoicePrint") boolean invoicePrint, @Param("nextpaymentseq") Integer nextpaymentseq);

	public List<CostItemInfoDTO> getCostItemInfo(@Param("costItemIdList") List<Integer> sidList);

	public List<CostItemReceivingInfoDTO> getCostItemReceivingInfo(@Param("costItemId") Integer costItemId);

	public BigDecimal getSumQuantity(@Param("costItemId") Integer costItemId);

	public Double getReceiptQty(@Param("receiptId") Integer receiptId);

	public InvoiceLineItemDTO getInvoiceLineItem(@Param("invoiceLineItemId") int invoiceLineItemId);

	public List<InvoiceStatusDTO> getInvoiceStatus();

	// public String getInvoiceStatus(@Param("invoiceId") int invoiceId);

	public List<PaymentFlagDTO> getPaymentFlag();

	public List<CurrencyDTO> getCurrency();

	public List<TransactionCostDTO> getTransactionCost();

	public List<LineItemRequesterDTO> getLineItemRequester();

	public List<TaxCodeDTO> getTaxCode(@Param("signCoId") int signCoId, @Param("chargeType") String chargeType);

	public List<PaymentHistoryDTO> getPaymentHistory(@Param("invoiceId") int invoiceId, @Param("offset") int offset,
			@Param("limit") int limit, @Param("sortBy") String sortBy, @Param("sortSequence") String sortSequence);

	public Integer getPaymentHistoryTotalCount(@Param("invoiceId") int invoiceId);

	public UserDTO getUserFullName(@Param("loginName") String loginName);

	public List<String> getActionUserList(@Param("role") String role);

	public String getIscLoginName(@Param("invoiceId") Integer invoiceId);

	public Double getTaxCeiling(@Param("invoiceId") Integer invoiceId);

	public Integer getNextISSequence(@Param("currentISSequence") Integer currentISSequence,
			@Param("codeCat") String codeCat);

	public Double getTaxRate(@Param("invoiceId") Integer invoiceId);

	public void insertLineItem(Map<String, Object> map);

	public Double getInvoiceAmount(@Param("invoiceId") Integer invoiceId);

	// added by yoelin 6.list userRole
	public List<RoleDTO> getRoleList();

	public List<String> getLoginNameList(@Param("role") String role, @Param("actionUser") String actionUser);

	public String getDescription(@Param("type") String type);

	public List<VendorGroupDTO> getVendorGroupList();

	public List<VendorTypeDTO> getVendorTypeList();
	
	
	public List<VendorListDTO> getVendorList(@Param("epicorCode") String epicorCode, @Param("id") Integer id,
			@Param("vendor_Type") List<String> vendorType, @Param("coName") String coName,
			@Param("address") String address, @Param("inclusive") Boolean inclusive, @Param("limit") Integer limit,
			@Param("offset") Integer offset, @Param("sortBy") String sortBy,
			@Param("sortSequence") String sortSequence);

	public Integer getVendorListCount(@Param("epicorCode") String epicorCode, @Param("id") Integer id,
			@Param("vendor_Type") List<String> vendorType, @Param("coName") String coName,
			@Param("address") String address,@Param("inclusive") Boolean inclusive);

	// duplicate with getRatebyCurrency
	// public Double getRate(@Param("currency") String currency);

	public List<EventLogDTO> getEventLogList(@Param("invoiceId") String invoiceId,
			@Param("lineItemId") String lineItemId, @Param("offset") int offset, @Param("limit") int limit,
			@Param("sortBy") String sortBy, @Param("sortSequence") String sortSequence);

	public List<EventLogDTO> getLineitemEventLogList(@Param("invoiceId") String invoiceId,
			@Param("lineItemId") String lineItemId, @Param("offset") int offset, @Param("limit") int limit,
			@Param("sortBy") String sortBy, @Param("sortSequence") String sortSequence,
			@Param("allData") Boolean allData);

	public Integer getLineitemEventLogTotalCount(@Param("invoiceId") String invoiceId,
			@Param("lineItemId") String lineItemId);

	public List<CommonEventLogDTO> getCommonEventLogList(@Param("refId") Integer refId, @Param("type") String type,
			@Param("levelInd") String levelInd, @Param("offset") int offset, @Param("limit") int limit,
			@Param("sortBy") String sortBy, @Param("sortSequence") String sortSequence,
			@Param("allData") Boolean allData);

	public List<UsdExchangeDTO> getUsdExchangeList();

	public List<UsdExchangeDTO> getToUsdExchangeRateList();

	public List<UsdExchangeDTO> getFromUsdExchangeRateList();

	public String getDefaultGlCode(@Param("signedCompanyId") Integer signedCompanyId);

	public String getISCLoginName(@Param("invoiceId") Integer invoiceId);

	public String findDefaultISPP(@Param("signedCompanyId") Integer signedCompanyId,
			@Param("iscLoginName") String iscLoginName);

	public String findDefaultISVP(@Param("signedCompanyId") Integer signedCompanyId);

	public Integer getEventLogTotalCount(@Param("refId") Integer refId, @Param("type") String type,
			@Param("levelInd") String levelInd);

	public InvoiceHeaderDetailDTO getInvoiceHeader(@Param("invoiceId") int invoiceId);

	public String getVIPVendor(@Param("vendorCode") String vendorCode);

	public String getdefaultIsv(@Param("vendorCode") String vendorCode);

	public String getActionUser(@Param("invoiceId") int invoiceId, @Param("sequence") int sequence);

	public String getVendorName(@Param("vendorCode") String vendorCode);

	public List<CreditNoteDetailDTO> getLinkedCreditNote(@Param("invoiceId") int invoiceId, @Param("offset") int offset,
			@Param("limit") int limit, @Param("sortBy") String sortBy, @Param("sortSequence") String sortSequence);

	public Integer getLinkedCreditNoteTotalCount(@Param("invoiceId") int invoiceId);

	public String getEpicorDbName(@Param("signedCompanyId") Integer signedCompanyId);

	public void insertInvoice(Map<String, Object> map);

	public void insertPCActFlow(Map<String, Object> map);

	public List<InvoiceLineIdDTO> getInvoiceLineId(@Param("invoiceId") int invoiceId);

	public void insertInvoiceLine(Map<String, Object> map);

	public List<MatchCIDTO> getMatchCIId(@Param("invLineId") int invLineId);

	public void insertMatchCI(Map<String, Object> map);
	
	public List<InvoiceLineItemDTO> getLineItem(@Param("invoiceId") int invoiceId,
			@Param("recordType") String recordType, @Param("lineStatus") String lineStatus,
		    @Param("vendorRef") String vendorRef, @Param("poNo") String poNo,
			@Param("sortBy") String sortBy, @Param("sortSequence") String sortSequence, @Param("limit") int limit,
			@Param("offset") int offset, @Param("allData") Boolean allData);

	public InvoiceLineItemDTO getLineItemTotalCount(@Param("invoiceId") int invoiceId,
			@Param("recordType") String recordType, @Param("lineStatus") String lineStatus,
			 @Param("vendorRef") String vendorRef, @Param("poNo") String poNo);

	public Integer getPaymentRequisitionTotalCount(@Param("status") String status, @Param("subRegion") String subRegion,
			@Param("month") Integer month, @Param("vendorId") Integer vendorId, @Param("crRef") Integer crRef,
			@Param("isMyAction") Boolean isMyAction, @Param("isMe") Boolean isMe, @Param("username") String username);

	public void cancelPaymentRequisition(@Param("id") Integer id, @Param("role") String role,
			@Param("username") String username);

	public void updateCrStatus(@Param("id") Integer id);

	public List<PaymentRequisitionDTO> getPaymentRequisition(@Param("status") String status,
			@Param("subRegion") String subRegion, @Param("month") Integer month, @Param("vendorId") Integer vendorId,
			@Param("crRef") Integer crRef, @Param("isMyAction") Boolean isMyAction, @Param("isMe") Boolean isMe,
			@Param("username") String username, @Param("offset") Integer offset, @Param("limit") Integer limit,
			@Param("sortBy") String sortBy, @Param("sortSequence") String sortSequence);

	public List<String> getSubRegion(@Param("region") String region);

	public FullPaymentRequisitionDTO getDetailForEmail(@Param("id") int id);

	public FullPaymentRequisitionDTO getDetailForCrCostEmail(@Param("id") int id);

	public List<AttachLinkDTO> getAttachLink(@Param("roleUser") String roleUser, @Param("username") String username);

	public CrMyStatusDTO getCrMyStatus(@Param("searchType") String searchType, @Param("username") String username);

	public List<CrStatusDTO> getCrMeStatus(@Param("searchType") String searchType, @Param("crRef") String crRef,
			@Param("requester") String requester, @Param("month") Integer month, @Param("region") String region,
			@Param("vendorId") Integer vendorId, @Param("username") String username);

	public List<CrDebtorDTO> getCrDebtor(@Param("type") String type);

	public List<ChargeIdDTO> getChargeId(@Param("companyCode") String companyCode);

	public List<VerifierCheckListDTO> getVerifierChecklist();

	public String getCrUserType(@Param("username") String username);

	public List<PurchaseDetailDTO> getPurchaseDetail(@Param("crId") Integer crId);

	public List<CrDetailDTO> getCrDetail(@Param("id") int id);

	public List<CrCostDetailDTO> getCrCostDetail(@Param("id") int id);

	public List<UserCrPrivilegesDTO> getUserCrPrivileges(@Param("crList") List<Integer> crList,
			@Param("username") String username);

	public String getCrType(@Param("id") Integer id);

	public String getCrCcy(@Param("requester") String requester);

	public String getCrName(@Param("purchaseId") String purchaseId);

	public String getCrCustomerName(@Param("customerId") String customerId);

	public String getPayDescACName(@Param("customerId") Integer chargeId);

	public String getIntUseDescription(@Param("circuitId") Integer circuitId);

	public List<String> getProductId();

	public SaleDetailDTO getSaleInfo(@Param("circuitId") Integer circuitId);

	public List<Integer> getVipCount(@Param("id") Integer id);

	public List<EventLogTypeDTO> getEventLogTypeList(@Param("codeType") String codeType,
			@Param("codeCat") String codeCat, @Param("sortBy") String sortBy, @Param("dir") String dir);

	public EventLogAttachedDocumentDTO getEventLogAttachedDocument(@Param("id") int id);

	public EventLogAttachedDocumentTypeDescDTO getEventLogAttachedDocumentTypeDesc(
			@Param("codeValue") String codeValue);

	public void insertInvoiceHeader(Map<String, Object> map);

	public List<CreateInvoiceGetGenericCodeDTO> getGenericCodeForInsertPCActFlow();

	public void insertInvoiceHeaderPCActFlow(Map<String, Object> map);

	public void updateInvoiceHeader(Map<String, Object> map);

	public void insertBatchPayment(Map<String, Object> map);

	public void updateBatchPayment(Map<String, Object> map);

	public CrRequesterEmailDTO getCrRequesterEmail(@Param("crId") Integer crId);

	public void updateCrProcess(@Param("crId") Integer crId);

	public List<CrRcostDetailDTO> getCrRcostDetail(@Param("crId") Integer crId);

	public Double getCrRcostPayment(@Param("ptnrPayLogID") Integer ptnrPayLogID);

	public void updateCrRcostPayment(Map<String, Object> map);

	public PurchaseDetailDTO getCrPurchaseDetail(@Param("id") Integer id);

	public Integer getCrChargeMappingRec(@Param("company") String company, @Param("id") Integer id);

	public Integer getCrRegionCodeRec(@Param("regionCode") String regionCode);

	public Integer getCrSaleId(@Param("salesId") Integer salesId);

	public void updatePurchaseDetail(Map<String, Object> map);

	public void deleteCrPurchaseDetail(Integer crId);

	public void insertCrPurchaseDetail(Map<String, Object> map);

	public List<UpdateInvoiceGetGenericCodeDTO> getGenericCodeForUpdatePCActFlow();

	public void updateInvoiceHeaderPCActFlow(Map<String, Object> map);

	public List<String> selectLoginUserRoles(String username);

	public List<String> selectAllIsSequence(List<String> role);

	public List<String> groupIdForNonViewOnlyRole(List<String> role);

	public List<String> loginNamesForNonViewOnlyRole(@Param("groupId") List<String> groupId,
			@Param("username") String username);

	public String selectUserFilter(String username);

	public List<String> selectDistinctId(@Param("filter1List") String[] filter1List, @Param("role") List<String> role,
			@Param("loginNames") List<String> loginNames);

	public Integer getInvoiceSearchCount(InvoiceSearchListDTO reqDTO);

	public List<InvoiceSearchListDTO> getInvoiceSearch(InvoiceSearchListDTO reqDTO);

	public List<SearchInvoiceStatusDTO> getSearchInvoiceStatus(InvoiceSearchListDTO reqDTO);

	public Double totalInvAmount(Integer invoiceID);

	public Double totaCNOffsetAmount(Integer invoiceID);

	public String descriptionOfPaymentFlag(String paymentFlag);

	public Double totalPaidOrPaymentAmount(Integer invoiceID);

	public Double chargeableItemAmt(Integer invoiceID);

	public Double creditNoteItemPaidAmt(Integer invoiceID);

	public Double chargeAmt(Integer invoiceID);

	public InvoiceSearchListDTO getISListActionUser(Integer invoiceID);

	public Double calTotalInvTaxAmount(Integer invoiceID);

	public Double calTotalInvChgTaxAmount(Integer invoiceID);

	public Integer checkInvoiceId(@Param("invoiceId") int invoiceId);

	public Integer getMaxInvoiceLine(@Param("invoiceId") int invoiceId);

	public void importInvoiceLineItem(Map<String, Object> map);

	public String findSignedCoName(Integer signedCompanyID);

	public String findEpicorCompanyCode(Integer signedCompanyID);

	public String getVendorCode(Integer invoiceId);

	public InsertISLineItemEventLogDTO getinvoiceLineCurrentStep(int invoiceLineItemId);

	public List<CNOffsetFromInvLineDTO> getCNOffsetFromInvLine(@Param("invoiceLineItemId") Integer invoiceLineItemId,
			@Param("sortBy")String sortBy, @Param("sortSequence") String sortSequence, @Param("limit") int limit, @Param("offset") int offset,
			@Param("allData") Boolean allData);

	public List<CNOffsetFromMCDTO> getCNOffsetFromMatchCI(@Param("invoiceLineItemId") Integer invoiceLineItemId,
			@Param("orgInvLineId") Integer orgInvLineId, @Param("limit") int limit, @Param("offset") int offset,
			@Param("allData") Boolean allData);

	public List<CNCreditBackCostItemDTO> getCNCreditBackCostItem(@Param("invoiceLineItemId") Integer invoiceLineItemId,
			@Param("invoiceId") Integer invoiceId, @Param("sortBy")String sortBy, @Param("sortSequence") String sortSequence,
			@Param("limit") int limit, @Param("offset") int offset,
			@Param("allData") Boolean allData);

	public List<CNCreditFilterResultDTO> getCNCreditFilterResult(Integer invoiceLineItemId);

	public void updateLineItem(Map<String, Object> updateLineItemMapper);

	public Double getInvAmount(Integer invoiceId);

	public Double getSumAmountFromInvoice(Integer invoiceId);

	public Double getMatchCISumAmount(Integer invoiceId);

	public Double getInvLineSumAmount(Integer invoiceId);

	public Double getInvLineJoinSumAmount(Integer invoiceId);

	public Double getChargeSumAmount(Integer invoiceId);

	public void deleteInvoiceLineItemByInvId(Integer invoiceId);

	public String getDefaultGLCode(@Param("invLineTaxFlag") String invLineTaxFlag, @Param("signedCo") Integer signedCo);

	public List<CNReceivingInfoDTO> getCnReceivingInfoList(@Param("offset") int offset, @Param("limit") int limit,
			@Param("sortBy") String sortBy, @Param("sortSequence") String sortSequence,
			@Param("allData") Boolean allData, @Param("cnCostItemId") Integer cnCostItemId);

	public Integer getCnReceivingInfoTotalCount(@Param("cnCostItemId") Integer cnCostItemId);

	public String getPaymentFlagCode(@Param("paymentFlagDesc") String paymentFlagDesc);

	public CurrencyDescDTO getCurrencyDesc(@Param("currencyCode") String currencyCode);

	public Integer getCnCostItemTotalCount(@Param("signedCompanyId") Integer signedCompanyId,
			@Param("vendorCode") String vendorCode, @Param("currency") String currency,
			@Param("invoiceId") Integer invoiceId, @Param("invoiceNum") String invoiceNum,
			@Param("vendorRef") String vendorRef, @Param("poNum") String poNum, @Param("costItemId") String costItemId,
			@Param("prId") String prId);

	public List<RequesterResponseDTO> getAvaliableRequester();

	public List<RequesterInfoResponse> getRequesterInfo(@Param("username") String userName);

	public List<Map<String, Object>> paymentRequesterDetail(@Param("crId") Integer crId);

	public List<PaymentDetailsResponse> getChargeDetails(@Param("crId") Integer crId);

	public List<OffsetDetailsResponse> getChequeOffset(@Param("crId") Integer crId);

	public void insertPaymentRequisition(Map<String, Object> map);

	public void updatePaymentRequisition(Map<String, Object> map);

	public void deleteCrOffset(Integer crId);

	public void insertPaymentDetail(Map<String, Object> map);

	public void insertOffsetDetail(Map<String, Object> map);

	public void updateCrRefNo(Map<String, Object> map);

	public void updateCrFinVerifier(Map<String, Object> map);

	public void updateCrPaymentReference(Map<String, Object> map);

	public String getCrStaffRegionId(@Param("username") String username);

	public String getCrRegionParent(@Param("regionId") String regionId);

	public String getCrRegionType(@Param("regionId") String regionId);

	public String getCrDebtorTo(@Param("type") String type, @Param("offsetTo") String offsetTo);

	public List<CRListResponse> listPaymentRequisition(@Param("username") String userName,
			@Param("status") String status, @Param("region") String region, @Param("month") Integer month,
			@Param("vendorId") Integer vendorId, @Param("crRef") Integer crRef, @Param("offset") Integer offset,
			@Param("limit") Integer limit, @Param("isMyAction") Boolean isMyAction, @Param("isMe") Boolean isMe,
			@Param("sortBy") String sortBy, @Param("sortSeq") String sortSeq, @Param("requester") String requester);

	public List<String> findSubRegion(String regionId);

	public Integer getCrNum(@Param("username") String username);

	public ViewPaymentRequisitionDTO viewCrDetail(@Param("crId") Integer crId);

	public ViewPaymentRequisitionDTO getFinVeifierInfo(@Param("crId") Integer crId);

	public void updateVerifyState(Map<String, Object> map);

	public void updateApproveState(Map<String, Object> map);

	public void updateProcessState(Map<String, Object> map);

	public void updateCrApproveWo(Map<String, Object> map);

	public void updateCrApproveWc(Map<String, Object> map);

	public void updateCrApproveWf(Map<String, Object> map);

	public void updateCrApproveW(Map<String, Object> map);

	public void updateCrApproveWFormStatus(Map<String, Object> map);

	public void insertCrInvoiceReceipt(Map<String, Object> map);

	public void updateCrOffsetApprove(Map<String, Object> map);

	public List<ViewPaymentRequisitionDTO> HitCFOApprover(@Param("crId") Integer crId);

	public List<String> getLogisticOffcerEmail();

	public void deleteCrInvoiceReceipt(Map<String, Object> map);

	public void updateCrOffsetDeny(@Param("id") Integer id);

	public List<CrOffsetDTO> getCrOffsetInfo(@Param("crId") Integer crId);

	public String getCrDebtorType(@Param("debtorId") Integer debtorId);

	public List<ViewPaymentRequisitionDTO> getOffsetDetail(@Param("type") String type, @Param("crId") Integer crId);

	public List<ViewPaymentRequisitionDTO> getCrPaymentDetail(@Param("crId") Integer crId);

	public ViewPaymentRequisitionDTO getChargeMappings(@Param("chargeId") Integer chargeId);

	public ViewPaymentRequisitionDTO getChargeMappingsSales(@Param("salesId") Integer salesId);

	public String getChargeSubRegion(@Param("segmetn") String segment, @Param("subRegionId") String subRegionId);

	public List<ViewPaymentRequisitionDTO> getCrStatus();

	public List<ViewPaymentRequisitionDTO> getCrStaffInfo();

	public List<ViewPaymentRequisitionDTO> getCrCheckList(@Param("crId") Integer crId);

	public List<CrRequesterDTO> getCrRequester();

	public List<CrRequesterDTO> getCrVerifierInfo(@Param("type") String type);

	public List<CrApproverDTO> getCrApproverInfo(@Param("groupId") String groupId, @Param("tolUsd") Double tolUsd);

	public List<CrRequesterDTO> getCrProcessorInfo(@Param("groupId") String groupId);

	public Integer crCheckInvoice(@Param("vendorId") Integer vendorId, @Param("invoiceNo") String invoiceNo);

	public InvoiceLineItemDTO getLineItemTaxFlag(@Param("invoiceLineId") Integer invoiceLineId);

	public String getISTrxCodeGLCode(@Param("taxFlag") Integer taxFlag, @Param("signedCompId") Integer signedCompId);

	public List<CNOriginalInvoiceInfoDTO> getCNOffsetList(@Param("invoiceLineId") Integer invoiceLineId,
			@Param("invLineWithHoldAmount") Double invLineWithHoldAmount, @Param("glCode") String glCode,
			@Param("offsetLineId") Integer offsetLineId);

	public List<CNOriginalInvoiceInfoDTO> getCNCreditBackCostItemList(@Param("invoiceLineId") Integer invoiceLineId,
			@Param("creditBackOIS") List<Integer> creditBackOIS, @Param("creditBackCIID") List<Integer> creditBackCIID);

	public List<CNOriginalInvoiceInfoDTO> getCNMatchedCIFilter(@Param("invoiceLineId") Integer invoiceLineId,
			@Param("originalInvoiceId") List<Integer> originalInvoiceId);

	public List<CNOriginalInvoiceReceivingInfoDTO> getCNmachLineList(@Param("costItemId") Integer costItemId,
			@Param("oInvLineId") Integer oInvLineId, @Param("originalInvoiceId") Integer originalInvoiceId);

	public int listPaymentRequisitionTotalCount(@Param("username") String userName, @Param("status") String status,
			@Param("region") String region, @Param("month") Integer month, @Param("vendorId") Integer vendorId,
			@Param("crRef") Integer crRef, @Param("offset") Integer offset, @Param("limit") Integer limit,
			@Param("isMyAction") Boolean isMyAction, @Param("isMe") Boolean isMe, @Param("requester") String requester);

	public List<Map<String, Object>> getAttachmentUsage(@Param("username") String userName, @Param("crId") int crId,
			@Param("fileName") String fileName);

	public CrPaymentReferenceDTO getCrPaymentReference(@Param("crId") Integer crId);

	public ViewPaymentRequisitionDTO getCrVoucherChq(@Param("crId") Integer crId);

	public List<String> getLoginName(@Param("groupId") String groupId);

	public void undoCrPreprocess(@Param("crId") Integer crId);

	public void updateCrPreprocess(@Param("crIdList") List<Integer> crIdList);

	public void deleteAttachment(@Param("username") String userName, @Param("type") String attachmentType,
			@Param("filename") String fileName, @Param("crId") int crId);

	public void deleteAttachmentLink(@Param("username") String userName, @Param("type") String attachmentType,
			@Param("crId") int crId);

	public List<Map<String, Object>> getEmailInfo(@Param("username") String userName, @Param("crId") int crId);

	public void holdPaymentRequisition(@Param("crId") int crId, @Param("setStr") String setStr);

	public void setCFOApprover(@Param("crId") int crId, @Param("cfoApprover") String cfoApprover);

	public Integer getMyActionInvoiceSearchCount(InvoiceSearchListDTO reqDTO);

	public List<InvoiceSearchListDTO> getMyActionInvoiceSearch(InvoiceSearchListDTO reqDTO);

	public List<SearchInvoiceStatusDTO> getMyActionSearchInvoiceStatus(InvoiceSearchListDTO reqDTO);

	public void removeCostitemWithTaxflag(Integer invLineID);

	public TblISMatchCIDTO getCostitemWithTaxflag(Integer invLineID);

	public void updateCostitemWithTaxflag(CostItemDTO costItemDto);

	public void insertCostitemWithTaxflag(CostItemDTO costItemDto);

	public void insertMatchCostItem(MatchCIDTO matchCiDto);

	public void updateMatchCostItem(MatchCIDTO matchCiDto);

	public BigDecimal getCostItemSettledQuantity(@Param("id") Integer id, @Param("costItemId") Integer costItemId);

	public void insertMatchReceipt(MatchReceiptDTO matchReceiptDto);

	public void updateMatchReceipt(MatchReceiptDTO matchReceiptDto);

	public void removeMatchReceipt(MatchReceiptDTO matchReceiptDto);

	public void insertMatchCreditNote(MatchCIDTO matchCiDto);

	public void updateMatchCreditNote(MatchCIDTO matchCiDto);

	public void removeInvoiceItem(DeleteInvoiceItemDTO deleteInvoiceItemDto);

	public void updateIsInvLineStatus(InvoiceLineItemDTO invoiceLineItemDto);

	public Integer checkVoucherExist(Integer invoiceID);

	public Integer getPerviousISSequence(TblGenericCodeDTO genericCodeDto);

	public List<Integer> getInvLineIdList(InvoiceLineItemDTO lineItemDto);

	public int updateInvLineCurrentStep(InvoiceLineItemDTO lineItemDto);

	public int getTotalNoProcessedInvLine(Integer invoiceID);

	public Integer getMinCurrentStepOfInvLine(Integer invoiceID);

	public Integer getMinCurrentStepofProcessedInvLine(Integer invoiceID);

	public int getMaxSeqOfInvFromTblPCActFlow(Integer invoiceID);

	public Integer getMinCurrentStepOfInvLineWithoutDisputed(Integer invoiceID);

	public int getTotalNoRejectedInvLine(Integer invoiceID);

	public String getInvStatusDescforNotDisputedCancelledInvLine(Integer invoiceID);

	public String getInvStatusDescforProcessedInvLine(Integer invoiceID);

	public int updateTblInvoiceStatus(InvoiceHeaderDetailDTO invDetailDTO);

	public int getTotalNoofOnHoldInvLine(Integer invoiceID);

	public int updateMatchCIForRejected(Integer invoiceID);

	public int updateMatchCIReceiptForRejected(Integer invoiceID);

	public List<TblPCActFlowDTO> getPcActFlow(TblPCActFlowDTO pcActFlowDto);

	public List<RegisteredCoDTO> getRegisteredCoDbName();

	public void updateCopyISInsertPCFlowCreator(Map<String, Object> map);

	public int updateTblInvoiceStatusWithDynamicInvCurrentStep(InvoiceHeaderDetailDTO invDetailDTO);

	public MatchedCIResponse countInvoiceMatchedCI(@Param("invoiceId") int invoiceId);

	public List<ImportLineItemStructureDTO> getImportLineItemStructure();

	public TaxRateFromTaxCodeDTO getTaxRateFromTaxCode(@Param("taxCode") String taxCode,
			@Param("signedCo") Integer signedCo);

	public int deleteLineItemByLineItemId(@Param("lineItemId") int lineItemId);

	public int deleteMatchCIByLineItemId(@Param("lineItemId") int lineItemId);

	public List<Integer> getMatchCIIDListbyInvLineID(@Param("lineItemId") int lineItemId);

	public int deleteMatchReceiptByLineItemId(@Param("matchCIIDList") List<Integer> matchCIIDList);

	public int deleteMatchCIByMatchCIId(@Param("matchCiId") int matchCiId);

	public int deleteMatchReceiptByMatchCIId(@Param("matchCiId") int matchCiId);

	public String getCreatorFilter1(@Param("loginName") String loginName);

	public String getInvoiceCreatorLogin(@Param("invoiceId") Integer invoiceId);

	public List<SignedCompanyDTO> getSignedCompanyList(@Param("filter") String filter);

	public List<Map<String, Object>> getVeriCheckList();

	public void insertVeriCheckList(@Param("crId") int crId, @Param("checkListID") int checkListID,
			@Param("options") int checked);

	public void verifyChqReq(@Param("crid") int crid, @Param("username") String username,
			@Param("isFinVeri") boolean isFinVeri, @Param("isVeri1") boolean isVeri1, @Param("isVeri2") boolean isVeri2,
			@Param("isVeri3") boolean isVeri3, @Param("hasVeri2") boolean hasVeri2, @Param("hasVeri3") boolean hasVeri3,
			@Param("attachmentName") String attachmentName, @Param("attachmentLink") String attachmentLink,
			@Param("noDocReason") String noDocReason, @Param("verifierComment") String verifierComment,
			@Param("noOfApprover") int noOfApprover, @Param("appr1") String appr1, @Param("appr2") String appr2,
			@Param("appr3") String appr3, @Param("ceoApprover") String ceoApprover, @Param("offset") String offset,
			@Param("payMethod") int i, @Param("payDesc") String paymentDescription,
			@Param("chqAmount") Double chqAmount, @Param("paymentAfterOffset") Double paymentAfterOffset);

	public void deleteChqReqOffset(@Param("crid") int crId);

	public void insertChqReqOffset(@Param("crid") int crId, @Param("offsetAmount") Double offsetAmount,
			@Param("offsetTo") String offsetTo, @Param("debtorId") String debtorId);

	public TblISInvLineDTO getLineItemDetailByLineItemId(@Param("lineItemId") int lineItemId);

	public String getLineItemLastAction(@Param("lineItemId") int lineItemId);

	public int updateLineItemCurrentStep(InvoiceLineItemDTO invoiceLineItemDto);

	public InvoiceHeaderHandshakeDTO getInvoiceHeaderHandshake(@Param("invoiceId") Integer invoiceId);

	public String getCoNameHandshake(@Param("signedCoId") Integer signedCoId);

	public String getDateAppliedDescHandshake(@Param("currentMonth") Integer currentMonth);

	public void insertVoucherHandshakeSeqs(Map<String, Object> map);

	public List<InvoiceLineHandshakeDTO> getInvoiceLineHandshake(@Param("invoiceId") Integer invoiceId,
			@Param("type") String type);

	public TaxDetailHandShakeDTO getTaxDetailHandshake(@Param("taxCode") String taxCode,
			@Param("signedCo") Integer signedCo);

	public List<MatchedCostItemHandshakeDTO> getMatchedCostItemHandshake(@Param("invoiceLineId") String invoiceLineId);

	public void updateMatchedCostItemHandshake(Map<String, Object> map);

	public int updateIsVoucher(ISVoucherDTO iSVoucherDTO);

	public int updateIsVoucherOnlyVoucher(ISVoucherDTO iSVoucherDTO);

	public int updateIsVoucherOnlyDm(ISVoucherDTO iSVoucherDTO);

	public MatchedCostItemInfoDTO getMatchedCostItemInfo(@Param("matchedCICostItemId") Integer matchedCICostItemId);

	public String getReqDetailShipToLoc(@Param("reqDetailId") String reqDetailId);

	public int updateIsVoucherMatchCi(MatchCIDTO matchCiDto);

	public BigDecimal tblISMatchCITotalAmt(@Param("invoiceLineId") Integer invoiceLineId);

	public List<MatchedCostItemHandshakeDTO> getMatchedCostItemNextHandshake(
			@Param("invoiceLineId") String invoiceLineId);

	public List<RegisteredCompanyDTO> getSignedCompanyForTaxReporting();
	
	public String getTaxMessageCutOffDate();
	
	public List<RefVatCodeDTO> getRefVatCodeList(@Param("limit") Integer limit, @Param("offset") Integer offset,
			@Param("sortBy") String sortBy, @Param("sortSequence") String sortSequence,
			@Param("allData") Boolean allData);

	public List<String> selectLoginUserCodeValue(String username);
	
	public void updateInvoiceHeaderWithDifferenctRole(Map<Object, Object> map);
	
	public void updateActFlow(@Param("verifiedUser") String verifiedUser, @Param("invoiceId") Integer invoiceId, @Param("sequence") Integer sequence);
	
	public void insertInvoiceLineRevised(Map<String, Object> map);
	public List<String> getGroupIDList(String username);
	
	public List<Integer> getInvoiceLineSameInvoiceID(@Param("invoiceId")Integer invoiceId, @Param("invoiceLine") Integer invoiceLine, @Param("newInvoiceLineId")Integer newInvoiceLineId);
	
	public void updateTblISInvLineID(@Param("lineItemIdList")List<Integer> lineItemIdList);
	
	public List<Integer> getInvoiceLines(@Param("invoiceId")Integer invoiceId);
	
	public void updateNewInvoiceLine(@Param("invoiceLineVal")Integer invoiceLineVal, @Param("id")Integer id);
	
	public Integer getSignedCoByInoiceID(@Param("invoiceId")Integer invoiceId);
	
	public String getGLCodeByTaxFlagSignCo(@Param("taxFlag")Integer taxFlag, @Param("signedCo")Integer signedCo);
	
	public String getGLCodeByTaxFlag(@Param("taxFlag")Integer taxFlag);

	public List<ForTblPCActFlowDTO> getVerifyDataList(@Param("role") String role);
	

	public TblISInvLineInfoByIDDTO getTblInvLineInfoByLineId(Integer lineItemId);
	
	public void updateTblInvLineItemRevised(Map<String, Object> map);

	public List<UserCommonDTO> userDataList(@Param("roleCode") String roleCode, @Param("ISCLoginName") String ISCLoginName, @Param("loginName") String loginName);
	
	public List<UserCommonDTO> getDifferentRoleFullList(@Param("role") String role);

	public void insertMatchCostItemRevised(MatchCIDTO matchCiDto);

	public void insertMatchReceiptRevised(MatchReceiptDTO matchReceiptDto);

	public InvoiceHeaderDetailDTO getInvoiceHeaderByLineItemId(@Param("lineItemId") Integer lineItemId);

	public void insertMatchCreditNoteRevised(MatchCIDTO matchCiDto);
	
	public Integer getLineItemIdByMatchCI(@Param("matchCI") Integer matchCI);
	
	public void batchUpdateMatchCostItem(MatchCIDTO matchCiDto);
	
	public void batchUpdateMatchReceipt(MatchReceiptDTO matchReceiptDto);
	
	public InvoiceInfoRevisedDTO getInvoiceInfoByIdUserFull(@Param("invoiceId")Integer invoiceId, @Param("username")String username);
	
	public InvHeaderDTO getInvoiceInfoByIdUserValidate(Integer invoiceId);

	public void updateLineItemRevised(Map<String, Object> updateLineItemMapper);

	public List<LineItemInfoDTO> getLineItemStatusByInvId(Integer invoiceId);
	
	public List<PCEventLogByInvIdDTO> getPCEventLogByInvId(@Param("invoiceId") Integer invoiceId);
	
	public InoiceLineSumAmtDTO getInvLineSumByInvId(@Param("invoiceId") Integer invoiceId);
	
	public List<MatchCIIdQtyByInvIdDTO> getMatchCIIdQtyByInvId(@Param("invLineId") Integer invLineId);
		
	public BigDecimal getReceivingQtySum(@Param("matchCIId") Integer matchCIId);

	public List<PCActFlowByFVRoleDTO> getPCActFlowByFVRole(@Param("invoiceId")Integer invoiceId, @Param("username")String username);
	
	public List<PCActFlowByFVRoleDTO> getPCActFlowByCVRole(@Param("invoiceId")Integer invoiceId, @Param("username")String username);
	
	public List<PCActFlowByFVRoleDTO> getPCActFlowByPPRole(@Param("invoiceId")Integer invoiceId, @Param("username")String username);

	public TblPCActFlowDTO checkAPICaller(@Param("invoiceId") Integer invoiceId, @Param("role") String role, @Param("loginName") String loginName);
	
	public InvHeaderDTO getInvoiceInfoByIdRevised(@Param("invoiceId") Integer invoiceId);

	public Integer getMatchedCICount(@Param("invoiceId") Integer invoiceId);
	
	public void updateTblISInvLineIDMinus(@Param("lineItemIdList")List<Integer> lineItemIdList);
	
	public List<Integer> getInvoiceLineSameInvoiceIDLargerLineNum(@Param("invoiceId")Integer invoiceId, @Param("invoiceLine") Integer invoiceLine);

	public List<MatchCostItemSearchListDTO> getMatchCostItemSearch(MatchCostItemSearchListDTO reqDTO);
	
	public List<MatchCiInfoSrhListDTO> getMatchCiInfoSrh(MatchCiInfoSrhListDTO reqDTO);
	
	public void createIsMatchCi(CreateIsMatchCiDTO reqDTO);
	
	public void updateIsMatchCi(UpdateIsMatchCiDTO reqDTO);
	
	public List<ReceivingMatchInfoSrhListDTO> getReceivingMatchInfo(ReceivingMatchInfoSrhListDTO reqDTO);
	
	public void createIsMatchReceipt(IsMatchReceiptDTO reqDTO);
	
	public void updateIsMatchReceipt(IsMatchReceiptDTO reqDTO);
	
	public void deleteIsMatchCi(DeleteIsMatchCiDTO reqDTO);
	
	public void deleteIsMatchReceipt(DeleteIsMatchCiDTO reqDTO);
	
	public List<InvoiceSearchListDTO> getFullPaySearch(InvoiceSearchListDTO reqDTO);
	
	public Integer getFullPaySearchCount(InvoiceSearchListDTO reqDTO);
	
	public List<InvoiceSearchListDTO> getMyActionFullPaySearch(InvoiceSearchListDTO reqDTO);
	
	public RematchMatchCiDTO getRematchableAmt(int invLineId);
	
	public String getLineStatus(int invLineId);
	
	public String getCurrencyFromInvHeader(int invLineId);
	
	public BigDecimal getRemainingRematchAmt(int invLineId);
	
	public void updateRematchableAmt(UpdateRematchableAmtDTO dto);
	
	public void updateRematchStatus(RematchStatusUpdateDTO dto);
	
	public void updateVoucherLine(RematchStatusUpdateDTO dto);
	  
	public List<EventLogEmailSrhDTO> getEventLogEmailList(EventLogEmailSrhDTO reqDTO);
	
	public List<EventLogEmailSrhDTO> getEmailGroupList(EventLogEmailSrhDTO reqDTO);
	
	public List<EventLogEmailSrhDTO> getStaffEmailList(EventLogEmailSrhDTO reqDTO);
	
}