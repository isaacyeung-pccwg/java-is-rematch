package com.pccw.insight.is.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.dozer.Mapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.pccw.insight.is.InvSettleConstants;
import com.pccw.insight.is.dto.CNCreditBackCostItemDTO;
import com.pccw.insight.is.dto.CNCreditFilterResultDTO;
import com.pccw.insight.is.dto.CNOffsetFromInvLineDTO;
import com.pccw.insight.is.dto.CNOffsetFromMCDTO;
import com.pccw.insight.is.dto.CNOriginalInvoiceInfoDTO;
import com.pccw.insight.is.dto.CNOriginalInvoiceReceivingInfoDTO;
import com.pccw.insight.is.dto.CNOriginalInvoicesDTO;
import com.pccw.insight.is.dto.CNReceivingInfoDTO;
import com.pccw.insight.is.dto.CnCostItemListDTO;
import com.pccw.insight.is.dto.CnCostItemsRequestDTO;
import com.pccw.insight.is.dto.CostItemDTO;
import com.pccw.insight.is.dto.CostItemInfoDTO;
import com.pccw.insight.is.dto.CostItemReceivingDTO;
import com.pccw.insight.is.dto.CostItemReceivingInfoDTO;
import com.pccw.insight.is.dto.CreditNoteDetailDTO;
import com.pccw.insight.is.dto.CurrencyDTO;
import com.pccw.insight.is.dto.CurrencyDescDTO;
import com.pccw.insight.is.dto.EventLogAttachedDocumentDTO;
import com.pccw.insight.is.dto.EventLogAttachedDocumentTypeDescDTO;
import com.pccw.insight.is.dto.EventLogDTO;
import com.pccw.insight.is.dto.EventLogEmailSrhDTO;
import com.pccw.insight.is.dto.InvoiceHeaderDTO;
import com.pccw.insight.is.dto.InvoiceHeaderDetailDTO;
import com.pccw.insight.is.dto.InvoiceLineItemDTO;
import com.pccw.insight.is.dto.InvoiceLineItemStatusDTO;
import com.pccw.insight.is.dto.InvoiceSearchListDTO;
import com.pccw.insight.is.dto.InvoiceStatusDTO;
import com.pccw.insight.is.dto.LineItemRequesterDTO;
import com.pccw.insight.is.dto.MatchCiInfoSrhListDTO;
import com.pccw.insight.is.dto.MatchCostItemSearchListDTO;
import com.pccw.insight.is.dto.PaymentFlagDTO;
import com.pccw.insight.is.dto.PaymentHistoryDTO;
import com.pccw.insight.is.dto.ReceivingMatchInfoSrhListDTO;
import com.pccw.insight.is.dto.RequesterResponseDTO;
import com.pccw.insight.is.dto.RoleDTO;
import com.pccw.insight.is.dto.SearchInvoiceStatusDTO;
import com.pccw.insight.is.dto.SelectedIdDTO;
import com.pccw.insight.is.dto.TaxCodeDTO;
import com.pccw.insight.is.dto.TaxRateFromTaxCodeDTO;
import com.pccw.insight.is.dto.TblExchangeDTO;
import com.pccw.insight.is.dto.TblISInvLineDTO;
import com.pccw.insight.is.dto.TblISInvoiceDTO;
import com.pccw.insight.is.dto.TblISMatchCIDTO;
import com.pccw.insight.is.dto.TblRegisteredCoDTO;
import com.pccw.insight.is.dto.TransactionCostDTO;
import com.pccw.insight.is.dto.UsdExchangeDTO;
import com.pccw.insight.is.dto.UserDTO;
import com.pccw.insight.is.dto.VendorGroupDTO;
import com.pccw.insight.is.dto.VendorListDTO;
import com.pccw.insight.is.dto.VendorListRequestDTO;
import com.pccw.insight.is.dto.VendorTypeDTO;
import com.pccw.insight.is.exchange.CNOriginalDetailListResponse;
import com.pccw.insight.is.exchange.CNReceivingInfoListResponse;
import com.pccw.insight.is.exchange.CnCostItemListResponse;
import com.pccw.insight.is.exchange.CommonEventLogListResponse;
import com.pccw.insight.is.exchange.CommonEventLogResponse;
import com.pccw.insight.is.exchange.CostItemInfoListResponse;
import com.pccw.insight.is.exchange.CostItemReceivingListResponse;
import com.pccw.insight.is.exchange.CreatorListResponse;
import com.pccw.insight.is.exchange.CreditNoteDetailListResponse;
import com.pccw.insight.is.exchange.CreditNoteVerifierListResponse;
import com.pccw.insight.is.exchange.CurrencyListResponse;
import com.pccw.insight.is.exchange.DisputeReasonValidationListResponse;
import com.pccw.insight.is.exchange.EventLogAttachedDocumentResponse;
import com.pccw.insight.is.exchange.EventLogEmailListSrhResponse;
import com.pccw.insight.is.exchange.EventLogListResponse;
import com.pccw.insight.is.exchange.ExportCSVResponse;
import com.pccw.insight.is.exchange.FunctionalVerifierListResponse;
import com.pccw.insight.is.exchange.GenerateInvoicePDFListResponse;
import com.pccw.insight.is.exchange.GetAvaliableRequesterResponse;
import com.pccw.insight.is.exchange.ISEventLogListResponse;
import com.pccw.insight.is.exchange.InvStatusListResponse;
import com.pccw.insight.is.exchange.InvoiceLineItemResponse;
import com.pccw.insight.is.exchange.InvoiceSearchListResponse;
import com.pccw.insight.is.exchange.LineItemCNOrgInvInfoListResponse;
import com.pccw.insight.is.exchange.LineItemRequesterListResponse;
import com.pccw.insight.is.exchange.LineItemStatusListResponse;
import com.pccw.insight.is.exchange.MatchCiInfoSrhListResponse;
import com.pccw.insight.is.exchange.MatchCostItemSearchListResponse;
import com.pccw.insight.is.exchange.MatchedCIResponse;
import com.pccw.insight.is.exchange.MatchedCostItemListResponse;
import com.pccw.insight.is.exchange.OffsetDetailsResponse;
import com.pccw.insight.is.exchange.PaymentDetailsResponse;
import com.pccw.insight.is.exchange.PaymentFlagListResponse;
import com.pccw.insight.is.exchange.PaymentHistoryListResponse;
import com.pccw.insight.is.exchange.PaymentProcessorListResponse;
import com.pccw.insight.is.exchange.PaymentRequisitionDetailResponse;
import com.pccw.insight.is.exchange.ReceivingMatchInfoSrhListResponse;
import com.pccw.insight.is.exchange.RequesterInfoResponse;
import com.pccw.insight.is.exchange.SearchInvoiceStatusListResponse;
import com.pccw.insight.is.exchange.TaxCodeListResponse;
import com.pccw.insight.is.exchange.TaxRateFromTaxCodeResponse;
import com.pccw.insight.is.exchange.TransactionCostListResponse;
import com.pccw.insight.is.exchange.UpdateInvoiceLineItemListResponse;
import com.pccw.insight.is.exchange.UpdateInvoiceResponse;
import com.pccw.insight.is.exchange.UserRoleListResponse;
import com.pccw.insight.is.exchange.VendorGroupListResponse;
import com.pccw.insight.is.exchange.VendorListResponse;
import com.pccw.insight.is.exchange.VendorTypeListResponse;
import com.pccw.insight.is.exchange.VoucherProcessorListResponse;
import com.pccw.insight.is.mapper.InvoiceSettlementMapper;
import com.pccw.insight.is.util.CommonUsdExchangeRateUtil;
import com.pccw.insight.is.util.InvStatusUtil;
import com.pccw.insight.is.util.InvoiceSearchUtil;
import com.pccw.insight.is.util.UserNameUtil;
import com.pccw.insight.is.util.exception.InsightApplicationException;

@ExtendWith(MockitoExtension.class)
class InvSettleServiceImplTest {

	@Mock
	InvoiceSettlementMapper invoiceSettlementMapper;

	@Mock
	UserNameUtil userNameUtil;

	@Mock
	InvStatusUtil invStatusUtil;

	@Mock
	InvoiceSearchUtil invoiceSearchUtil;

	@Mock
	CommonUsdExchangeRateUtil commonUsdExchangeRateUtil;

	@Mock
	Mapper dozerMapper;

	@InjectMocks
	InvSettleServiceImpl isImpl;

	private int isid = 586055;
	private int signedCo = 3;
	private String vendorCode = "VN2020";
	private String curr = "HKD";
	private double invAmt = 888.88;
	private String invStat = "Fin. Verified";
	private int nextPaySeq = 1;
	private String user = "klaw";
	private Date now = new Date();
	private int invCurrentStep = 11;
	private String payCode = "CHQ";
	private int currentStep = 4;
	private String lineStat = "";
	private String staffNameFirst = "Ken";
	private String staffNameLast = "Law";
	private String staffNickname = "";
	private String compName = "PCCW Global Limited";
	private double rate = 0.1282;
	private String currDesc = "Hong Kong Dollar";
	private int islid = 2493108;
	private int cid = 850140;
	private int offset = 0;
	private int limit = 100000;
	private String sortBy = "";
	private String sortSeq = "ASC";
	private int mcid = 1234567;
	private double unitPrice = 111.11;
	private String chargeType = "Charge";
	private String role = "ISC";
	private String roleName = "Creator";
	private double recQty = 12.0;
	private double recAmt = 987.65;
	private int rid = 1873710;
	private double amount = 1234.56;
	private String docType = "STATUS";
	private String docTypeDesc = "Status Change";
	private int orgInvId = 486055;
	private int orgInvLineId = 1493108;
	private String glCode = "83102|0000|000000000";
	private int crid = 238735;
	private int vendorId = 3873;
	private String formStatus = "V";
	private int month = 12;
	private String region = "HK/TWN";
	private String taxCode = "CUST";
	private String paymentFlag = "YES";
	private String paymentFlagDesc = "Netting";
	private String recordType = "Charge";
	private String currentStepDesc = "Awaiting for Matching";
	private int voucherId = 237203;
	private String voucherNum = "PVO00010677";
	private String disbNum = "DM00000675";
	private String logType = "";
	private String invoiceNum = "invoiceNum";
	private String typeOffset = "Offset";
	private String typeRefund = "Refund";
	private int taxFlag = 1;
	private double quantity = 7.1;

	@Test
	void export1() {
		try {
			List<Integer> inList = new ArrayList<Integer> ();
			inList.add(new Integer(586055));
			List<ExportCSVResponse> response = isImpl.export(inList);
			System.out.println("-------------------------------------------------------- export --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void export2() {
		try {
			List<Integer> inList = new ArrayList<Integer> ();
			inList.add(new Integer(550657));
			inList.add(new Integer(552455));
			List<ExportCSVResponse> response = isImpl.export(inList);
			System.out.println("-------------------------------------------------------- export --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void generateInvoicePDF() {
		sortBy = "InvoiceLine";
		try {
			Mockito.when(invoiceSettlementMapper.getInvoiceHeader(eq(isid))).thenReturn(createInvoiceHeaderDetailDTO());
			Mockito.when(invoiceSettlementMapper.getUserFullName(eq(user))).thenReturn(createUserDTO());
			Mockito.when(invoiceSettlementMapper.findTblRegisteredCoById(eq(signedCo))).thenReturn(createTblRegisteredCoDTO());
			Mockito.when(invoiceSettlementMapper.getRateByCurrency(eq(curr))).thenReturn(new BigDecimal(rate));
			Mockito.when(invoiceSettlementMapper.getCurrencyDesc(eq(curr))).thenReturn(createCurrencyDescDTO());
			Mockito.when(invoiceSettlementMapper.calTotalInvAmount(eq(isid))).thenReturn(new BigDecimal(invAmt));
			Mockito.when(invoiceSettlementMapper.getTaxMessageCutOffDate()).thenReturn("2016-07-01");
			List<InvoiceLineItemDTO> outList = new ArrayList<InvoiceLineItemDTO>();
			outList.add(createInvoiceLineItemDTO());
			Mockito.when(invoiceSettlementMapper.getLineItem(eq(isid), eq(null), eq(null), eq(null), eq(null), eq(sortBy), eq(sortSeq), eq(limit), eq(offset), eq(false))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getLineItemTotalCount(eq(isid), eq(null), eq(null), eq(null), eq(null))).thenReturn(createInvoiceLineItemDTO());
			List<TblISInvLineDTO> outList2 = new ArrayList<TblISInvLineDTO>();
			outList2.add(createTblISInvLineDTO());
			Mockito.when(invoiceSettlementMapper.getISInvLineByInvoiceIdAndRecordType(eq(isid), eq("CN"))).thenReturn(outList2);
			Mockito.when(invoiceSettlementMapper.getDecriptionByCNStatusAndISStatus(eq(new Integer(currentStep)))).thenReturn(currentStepDesc);
			Mockito.when(invoiceSettlementMapper.getDMNumFromTblISVoucher(eq(isid))).thenReturn("DMNum");
			List<TblISMatchCIDTO> outList3 = new ArrayList<TblISMatchCIDTO>();
			outList3.add(createTblISMatchCIDTO());
			Mockito.when(invoiceSettlementMapper.getTblISMatchCIByInvLineID(eq(islid))).thenReturn(outList3);
			Mockito.when(invoiceSettlementMapper.getTblISInvoiceByID(eq(isid))).thenReturn(createTblISInvoiceDTO());
			Mockito.when(invoiceSettlementMapper.getTblISInvLineByID(eq(islid))).thenReturn(createTblISInvLineDTO());
			List<Integer> outList4 = new ArrayList<Integer> ();
			outList4.add(voucherId);
			Mockito.when(invoiceSettlementMapper.getVoucherIDFromTblISMatchCI(eq(new Integer(isid)), eq(new Integer(cid)))).thenReturn(outList4);
			List<String> outList5 = new ArrayList<String> ();
			outList5.add(voucherNum);
			Mockito.when(invoiceSettlementMapper.selectAllVoucherNum(eq(outList4))).thenReturn(outList5);
			List<String> outList6 = new ArrayList<String> ();
			outList6.add(disbNum);
			Mockito.when(invoiceSettlementMapper.selectAllDisbNum(eq(outList4))).thenReturn(outList6);
			List<Integer> inList = new ArrayList<Integer> ();
			inList.add(new Integer(isid));
			GenerateInvoicePDFListResponse response = isImpl.generateInvoicePDF(inList, user);
			System.out.println("-------------------------------------------------------- generateInvoicePDF --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCostItemReceivingList() {
		sortBy = "ReceiptID";
		try {
			Mockito.when(invoiceSettlementMapper.getCostItemReceivingTotalCount(eq(cid))).thenReturn(new Integer(1));
			List<CostItemReceivingDTO> outList = new ArrayList<CostItemReceivingDTO>();
			outList.add(createCostItemReceivingDTO());
			Mockito.when(invoiceSettlementMapper.getCostItemReceivingList(eq(cid), eq(offset), eq(limit), eq(sortBy), eq(sortSeq), eq(false))).thenReturn(outList);
			CostItemReceivingListResponse response = isImpl.getCostItemReceivingList(new Integer(cid), new Integer(offset), new Integer(limit), sortBy, sortSeq, new Boolean(false));
			System.out.println("-------------------------------------------------------- getCostItemReceivingList --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void generatePR() {
		try {
			GeneratePrResponse response = isImpl.generatePR(new Integer(586055), "klaw");
			System.out.println("-------------------------------------------------------- getInvoiceLineItemStatus --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void getInvoiceLineItemStatus() {
		try {
			List<InvoiceLineItemStatusDTO> outList = new ArrayList<InvoiceLineItemStatusDTO>();
			outList.add(createInvoiceLineItemStatusDTO());
			Mockito.when(invoiceSettlementMapper.getInvoiceLineItemStatus(eq(isid))).thenReturn(outList);
			LineItemStatusListResponse response = isImpl.getInvoiceLineItemStatus(new Integer(isid));
			System.out.println("-------------------------------------------------------- getInvoiceLineItemStatus --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void validateInvoiceSubmit() {
		try {
			System.out.println("-------------------------------------------------------- validateInvoiceSubmit --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
/*
	@Test
	void sendEmailPRSaved() {
		try {
			isImpl.sendEmailPRSaved(409870, "klaw");
			System.out.println("-------------------------------------------------------- validateInvoiceSubmit --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void getCostItemList() {
		boolean invoicePrint = false;
		try {
			Mockito.when(invoiceSettlementMapper.findInvoiceHeader(eq(isid))).thenReturn(createInvoiceHeaderDTO());
			List<Integer> inList = new ArrayList<Integer>();
			inList.add(new Integer(islid));
			List<CostItemDTO> outList = new ArrayList<CostItemDTO>();
			outList.add(createCostItemDTO());
			Mockito.when(invoiceSettlementMapper.getMatchedCostItems(eq(inList), eq(invoicePrint), eq(nextPaySeq), eq(offset), eq(limit), eq(sortBy), eq(sortSeq), eq(false))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getMatchedCostItemTotalCount(eq(islid), eq(invoicePrint), eq(nextPaySeq))).thenReturn(new Integer(1));
			Mockito.when(invoiceSettlementMapper.getCostItemSettledQuantity(eq(mcid), eq(cid))).thenReturn(new BigDecimal(1));
			Mockito.when(invoiceSettlementMapper.getCurrencyExchange(eq(curr), eq("USD"))).thenReturn(createTblExchangeDTO());
			MatchedCostItemListResponse response = isImpl.getCostItemList(new Integer(isid), new Integer(islid), new Boolean("false"), new Integer(offset), new Integer(limit), sortBy, sortSeq, new Boolean("false"));
			System.out.println("-------------------------------------------------------- getCostItemList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getInvoiceLineItem() {
		try {
			Mockito.when(invoiceSettlementMapper.getInvoiceLineItem(eq(islid))).thenReturn(createInvoiceLineItemDTO());
			InvoiceLineItemResponse response = isImpl.getInvoiceLineItem(new Integer(islid));
			System.out.println("-------------------------------------------------------- getInvoiceLineItemStatus --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getInvoiceStatus() {
		try {
			List<InvoiceStatusDTO> outList = new ArrayList<InvoiceStatusDTO>();
			outList.add(createInvoiceStatusDTO());
			Mockito.when(invoiceSettlementMapper.getInvoiceStatus()).thenReturn(outList);
			InvStatusListResponse response = isImpl.getInvoiceStatus();
			System.out.println("-------------------------------------------------------- getInvoiceStatus --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getPaymentFlag() {
		try {
			List<PaymentFlagDTO> outList = new ArrayList<PaymentFlagDTO>();
			outList.add(createPaymentFlagDTO());
			Mockito.when(invoiceSettlementMapper.getPaymentFlag()).thenReturn(outList);
			PaymentFlagListResponse response = isImpl.getPaymentFlag();
			System.out.println("-------------------------------------------------------- getPaymentFlag --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCurrency() {
		try {
			List<CurrencyDTO> outList = new ArrayList<CurrencyDTO>();
			outList.add(createCurrencyDTO());
			Mockito.when(invoiceSettlementMapper.getCurrency()).thenReturn(outList);
			CurrencyListResponse response = isImpl.getCurrency();
			System.out.println("-------------------------------------------------------- getCurrency --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getTransactionCost() {
		try {
			List<TransactionCostDTO> outList = new ArrayList<TransactionCostDTO>();
			outList.add(createTransactionCostDTO());
			Mockito.when(invoiceSettlementMapper.getTransactionCost()).thenReturn(outList);
			TransactionCostListResponse response = isImpl.getTransactionCost();
			System.out.println("-------------------------------------------------------- getTransactionCost --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getLineItemRequester() {
		try {
			List<LineItemRequesterDTO> outList = new ArrayList<LineItemRequesterDTO>();
			outList.add(createLineItemRequesterDTO());
			Mockito.when(invoiceSettlementMapper.getLineItemRequester()).thenReturn(outList);
			LineItemRequesterListResponse response = isImpl.getLineItemRequester();
			System.out.println("-------------------------------------------------------- getLineItemRequester --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getTaxCode() {
		try {
			List<TaxCodeDTO> outList = new ArrayList<TaxCodeDTO>();
			outList.add(createTaxCodeDTO());
			Mockito.when(invoiceSettlementMapper.getTaxCode(eq(signedCo), eq(chargeType))).thenReturn(outList);
			TaxCodeListResponse response = isImpl.getTaxCode("" + signedCo, chargeType);
			System.out.println("-------------------------------------------------------- getTaxCode --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getPaymentHistory() {
		try {
			List<PaymentHistoryDTO> outList = new ArrayList<PaymentHistoryDTO>();
			outList.add(createPaymentHistoryDTO());
			Mockito.when(invoiceSettlementMapper.getPaymentHistory(eq(isid), eq(offset), eq(limit), eq(sortBy), eq(sortSeq))).thenReturn(outList);
			PaymentHistoryListResponse response = isImpl.getPaymentHistory("" + isid, new Integer(offset), new Integer(limit), sortBy, sortSeq);
			System.out.println("-------------------------------------------------------- getPaymentHistory --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getUserRole1() {
		try {
			List<String> outList = new ArrayList<String>();
			outList.add(user);
			Mockito.when(invoiceSettlementMapper.getActionUserList(eq(InvSettleConstants.USER_ROLE_CNVERIFIER))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getActionUserList(eq(InvSettleConstants.USER_ROLE_CREATOR))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getActionUserList(eq(InvSettleConstants.USER_ROLE_FUNCTIONALVERIFIER))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getActionUserList(eq(InvSettleConstants.USER_ROLE_PAYMENTPROCESSOR))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getActionUserList(eq(InvSettleConstants.USER_ROLE_VOUCHERPROCESSOR))).thenReturn(outList);
			UserRoleListResponse response = isImpl.getUserRole(null, user);
			System.out.println("-------------------------------------------------------- getUserRole --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getUserRole2() {
		try {
			Mockito.when(invoiceSettlementMapper.getIscLoginName(eq(isid))).thenReturn(user);
			List<RoleDTO> outList = new ArrayList<RoleDTO>();
			outList.add(createRoleDTO());
			Mockito.when(invoiceSettlementMapper.getRoleList()).thenReturn(outList);
			List<String> outList2 = new ArrayList<String>();
			outList2.add(user);
			Mockito.when(invoiceSettlementMapper.getLoginNameList(eq(role), eq(user))).thenReturn(outList2);
			UserRoleListResponse response = isImpl.getUserRole(new Integer(isid), null);
			System.out.println("-------------------------------------------------------- getUserRole --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCostItemInfo() {
		try {
			List<Integer> inList = new ArrayList<Integer> ();
			inList.add(new Integer(cid));
			List<CostItemInfoDTO> outList = new ArrayList<CostItemInfoDTO>();
			outList.add(createCostItemInfoDTO());
			Mockito.when(invoiceSettlementMapper.getCostItemInfo(eq(inList))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getRateByCurrency(eq(curr))).thenReturn(new BigDecimal(rate));
			Mockito.when(invoiceSettlementMapper.getSumQuantity(eq(cid))).thenReturn(new BigDecimal(1.0));
			List<CostItemReceivingInfoDTO> outList2 = new ArrayList<CostItemReceivingInfoDTO>();
			outList2.add(createCostItemReceivingInfoDTO());
			Mockito.when(invoiceSettlementMapper.getCostItemReceivingInfo(eq(cid))).thenReturn(outList2);
			Mockito.when(invoiceSettlementMapper.getReceiptQty(eq(rid))).thenReturn(new Double(1.0));
			CostItemInfoListResponse response = isImpl.getCostItemInfo(inList, new BigDecimal(1));
			System.out.println("-------------------------------------------------------- getCostItemInfo --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getVendorGroup() {
		try {
			List<VendorGroupDTO> outList = new ArrayList<VendorGroupDTO>();
			outList.add(createVendorGroupDTO());
			Mockito.when(invoiceSettlementMapper.getVendorGroupList()).thenReturn(outList);
			VendorGroupListResponse response = isImpl.getVendorGroup();
			System.out.println("-------------------------------------------------------- getVendorGroup --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getVendorType() {
		try {
			List<VendorTypeDTO> outList = new ArrayList<VendorTypeDTO>();
			outList.add(createVendorTypeDTO());
			Mockito.when(invoiceSettlementMapper.getVendorTypeList()).thenReturn(outList);
			VendorTypeListResponse response = isImpl.getVendorType();
			System.out.println("-------------------------------------------------------- getVendorType --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void getLineItem() {
		try {
			LineItemResponse response = isImpl.getLineItem();
			System.out.println("-------------------------------------------------------- getInvoiceStatus --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void getIsLineItemEventLog() {
		try {
			Mockito.when(invoiceSettlementMapper.getLineitemEventLogTotalCount(eq("" + isid), eq("" + islid))).thenReturn(new Integer(1));
			List<EventLogDTO> outList = new ArrayList<EventLogDTO>();
			outList.add(createEventLogDTO());
			Mockito.when(invoiceSettlementMapper.getLineitemEventLogList(eq("" + isid), eq("" + islid), eq(offset), eq(limit), eq(sortBy), eq(sortSeq), eq(new Boolean (false)))).thenReturn(outList);
			EventLogListResponse response = isImpl.getIsLineItemEventLog("" + isid, "" + islid, new Integer (offset), new Integer (limit), sortBy, sortSeq, new Boolean(false));
			System.out.println("-------------------------------------------------------- getInvoiceStatus --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void getInvoiceHeaderDetail() {
		try {
			InvoiceHeaderDetailResponse response = isImpl.getInvoiceHeaderDetail(new Integer(586055));
			System.out.println("-------------------------------------------------------- getInvoiceStatus --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void getLinkedCreditNoteDetail() {
		try {
			List<CreditNoteDetailDTO> outList = new ArrayList<CreditNoteDetailDTO>();
			outList.add(createCreditNoteDetailDTO());
			Mockito.when(invoiceSettlementMapper.getLinkedCreditNote(eq(isid), eq(offset), eq(limit), eq(sortBy), eq(sortSeq))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getLinkedCreditNoteTotalCount(eq(isid))).thenReturn(new Integer(1));
			CreditNoteDetailListResponse response = isImpl.getLinkedCreditNoteDetail(new Integer(isid), new Integer(offset), new Integer(limit), sortBy, sortSeq);
			System.out.println("-------------------------------------------------------- getInvoiceStatus --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void getPayToCode() {
		try {
			PayToListResponse response = isImpl.getPayToCode(new Integer(10), "VN2020", "klaw", new Integer(0), new Integer(100), "", "");
			System.out.println("-------------------------------------------------------- getPayToCode --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void getPaymentType() {
		try {
			PaymentTypeListResponse response = isImpl.getPaymentType(new Integer(10), "klaw");
			System.out.println("-------------------------------------------------------- getPaymentType --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void getEventLogAttachedDocument() {
		int id = 123;
		try {
			Mockito.when(invoiceSettlementMapper.getEventLogAttachedDocument(eq(id))).thenReturn(createEventLogAttachedDocumentDTO());
			Mockito.when(invoiceSettlementMapper.getEventLogAttachedDocumentTypeDesc(eq(docType))).thenReturn(createEventLogAttachedDocumentTypeDescDTO());
			EventLogAttachedDocumentResponse response = isImpl.getEventLogAttachedDocument(id, new Boolean(false));
			System.out.println("-------------------------------------------------------- getEventLogAttachedDocument --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getLineGLCode() {
		String response = isImpl.getLineGLCode(new Integer(10), "N");
		System.out.println("-------------------------------------------------------- getLineGLCode --------------------------------------------------------");
		System.out.print(response);
	}

	@Test
	void getLineItemCNOrgInvInfoList() {
		try {
			List<CNOffsetFromInvLineDTO> outList = new ArrayList<CNOffsetFromInvLineDTO>();
			outList.add(createCNOffsetFromInvLineDTO());
			Mockito.when(invoiceSettlementMapper.getCNOffsetFromInvLine(eq(new Integer(islid)), eq(sortBy), eq(sortSeq), eq(limit), eq(offset), eq(new Boolean(false)))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.findInvoiceHeader(eq(isid))).thenReturn(createInvoiceHeaderDTO());
			Mockito.when(invoiceSettlementMapper.getCurrencyExchange(eq(curr), eq("USD"))).thenReturn(createTblExchangeDTO());
			List<CNOffsetFromMCDTO> outList2 = new ArrayList<CNOffsetFromMCDTO>();
			outList2.add(createCNOffsetFromMCDTO());
			Mockito.when(invoiceSettlementMapper.getCNOffsetFromMatchCI(eq(new Integer(islid)), eq(new Integer(orgInvLineId)), eq(limit), eq(offset), eq(new Boolean(false)))).thenReturn(outList2);
			List<CNCreditBackCostItemDTO> outList3 = new ArrayList<CNCreditBackCostItemDTO>();
			outList3.add(createCNCreditBackCostItemDTO());
			Mockito.when(invoiceSettlementMapper.getCNCreditBackCostItem(eq(new Integer(islid)), eq(new Integer(isid)), eq(sortBy), eq(sortSeq), eq(limit), eq(offset), eq(new Boolean(false)))).thenReturn(outList3);
			List<CNCreditFilterResultDTO> outList4 = new ArrayList<CNCreditFilterResultDTO>();
			outList4.add(createCNCreditFilterResultDTO());
			Mockito.when(invoiceSettlementMapper.getCNCreditFilterResult(eq(new Integer(islid)))).thenReturn(outList4);
			LineItemCNOrgInvInfoListResponse response = isImpl.getLineItemCNOrgInvInfoList(new Integer(isid), new Integer(islid), new Integer(offset), new Integer(limit), sortBy, sortSeq, new Boolean(false));
			System.out.println("-------------------------------------------------------- getLineItemCNOrgInvInfoList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCNReceivingInfoList() {
		try {
			Mockito.when(invoiceSettlementMapper.getCnReceivingInfoTotalCount(eq(cid))).thenReturn(new Integer(1));
			List<CNReceivingInfoDTO> outList = new ArrayList<CNReceivingInfoDTO>();
			outList.add(createCNReceivingInfoDTO());
			Mockito.when(invoiceSettlementMapper.getCnReceivingInfoList(eq(offset), eq(limit), eq(sortBy), eq(sortSeq), eq(new Boolean(false)), eq(new Integer(cid)))).thenReturn(outList);
			CNReceivingInfoListResponse response = isImpl.getCNReceivingInfoList(new Integer(offset), new Integer(limit), sortBy, sortSeq, new Boolean(false), new Integer(cid));
			System.out.println("-------------------------------------------------------- getCNReceivingInfoList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getAvaliableRequester() {
		try {
			List<RequesterResponseDTO> outList = new ArrayList<RequesterResponseDTO>();
			outList.add(createRequesterResponseDTO());
			Mockito.when(invoiceSettlementMapper.getAvaliableRequester()).thenReturn(outList);
			GetAvaliableRequesterResponse response = isImpl.getAvaliableRequester();
			System.out.println("-------------------------------------------------------- getAvaliableRequester --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getPaymentRequisitionDetail() {
		try {
			List<RequesterInfoResponse> outList = new ArrayList<RequesterInfoResponse>();
			outList.add(createRequesterInfoResponse());
			Mockito.when(invoiceSettlementMapper.getRequesterInfo(eq(user))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.paymentRequesterDetail(eq(crid))).thenReturn(createPaymentRequesterDetailList());
			List<PaymentDetailsResponse> outList2 = new ArrayList<PaymentDetailsResponse>();
			outList2.add(createPaymentDetailsResponse());
			Mockito.when(invoiceSettlementMapper.getChargeDetails(eq(crid))).thenReturn(outList2);
			List<OffsetDetailsResponse> outList3 = new ArrayList<OffsetDetailsResponse>();
			outList3.add(createOffsetDetailsResponse());
			Mockito.when(invoiceSettlementMapper.getChequeOffset(eq(crid))).thenReturn(outList3);
			PaymentRequisitionDetailResponse response = isImpl.getPaymentRequisitionDetail(user, new Integer(crid));
			System.out.println("-------------------------------------------------------- getPaymentRequisitionDetail --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void listPaymentRequisition() {
		String regionParent = "CAP";
		try {
			List<String> outList = new ArrayList<String>();
			outList.add(region);
			Mockito.when(invoiceSettlementMapper.findSubRegion(eq(regionParent))).thenReturn(outList);
			List<CRListResponse> outList2 = new ArrayList<CRListResponse>();
			outList2.add(createCRListResponse());
			Mockito.when(invoiceSettlementMapper.listPaymentRequisition(eq(user), eq(formStatus), eq(",'" + region + "'"), eq(new Integer(month)), eq(new Integer(vendorId)), eq(new Integer(crid)), eq(new Integer(offset)), eq(new Integer(limit)), eq(new Boolean(false)), eq(new Boolean (true)), eq(sortBy), eq(sortSeq), eq(user))).thenReturn(outList2);
			ListPaymentRequisitionResponse response = isImpl.listPaymentRequisition(user, formStatus, regionParent, new Integer(month), new Integer(vendorId), new Integer(crid), new Integer(offset), new Integer(limit), new Boolean(false), new Boolean(true), sortBy, sortSeq, user);
			System.out.println("-------------------------------------------------------- listPaymentRequisition --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void countInvoiceMatchedCI() {
		MatchedCIResponse response = isImpl.countInvoiceMatchedCI(586055);
		System.out.println("-------------------------------------------------------- countInvoiceMatchedCI --------------------------------------------------------");
		System.out.print(response);
	}

	@Test
	void getTaxRateFromTaxCode() {
		try {
			Mockito.when(invoiceSettlementMapper.getTaxRateFromTaxCode(eq(taxCode), eq(new Integer(signedCo)))).thenReturn(createTaxRateFromTaxCodeDTO());
			TaxRateFromTaxCodeResponse response = isImpl.getTaxRateFromTaxCode(taxCode, new Integer(signedCo));
			System.out.println("-------------------------------------------------------- getTaxRateFromTaxCode --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void postPrepareVoucherHandshake() {
		try {
			PrepareVoucherHandshakeResponse response = isImpl.postPrepareVoucherHandshake(new Integer(586055), "klaw");
			System.out.println("-------------------------------------------------------- postPrepareVoucherHandshake --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void postPrepareDebitMemoHandshake() {
		try {
			PrepareDebitMemoHandshakeResponse response = isImpl.postPrepareDebitMemoHandshake(new Integer(586055), "klaw");
			System.out.println("-------------------------------------------------------- postPrepareDebitMemoHandshake --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void disputeReasonChecking() {
		try {
			List<InvoiceLineItemDTO> outList = new ArrayList<InvoiceLineItemDTO>();
			outList.add(createInvoiceLineItemDTO());
			Mockito.when(invoiceSettlementMapper.getLineItem(eq(isid), eq(null), eq(null), eq(null), eq(null), eq(InvSettleConstants.SASEARCH_SORTBY_DEFAULT), eq(InvSettleConstants.SORT_SEQ_DEFAULT), eq(0), eq(0), eq(true))).thenReturn(outList);
			List<EventLogDTO> outList2 = new ArrayList<EventLogDTO>();
			outList2.add(createEventLogDTO());
			Mockito.when(invoiceSettlementMapper.getLineitemEventLogList(eq("" + isid), eq("" + islid), eq(0), eq(0), eq(InvSettleConstants.SASEARCH_LINEITEM_EVENTLOG_SORTBY_DEFAULT), eq(InvSettleConstants.SORT_SEQ_DEFAULT), eq(new Boolean (true)))).thenReturn(outList2);
			DisputeReasonValidationListResponse response = isImpl.disputeReasonChecking(new Integer(isid), user);
			System.out.println("-------------------------------------------------------- disputeReasonChecking --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void getCreatorList() {
		try {
			CreatorListResponse response = isImpl.getCreatorList(new Integer(586055), "klaw", "klaw");
			System.out.println("-------------------------------------------------------- getCreatorList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void getFunctionalVerifierList() {
		try {
			FunctionalVerifierListResponse response = isImpl.getFunctionalVerifierList(new Integer(586055), "klaw", "klaw");
			System.out.println("-------------------------------------------------------- getFunctionalVerifierList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void getCreditNoteVerifierList() {
		try {
			CreditNoteVerifierListResponse response = isImpl.getCreditNoteVerifierList(new Integer(586055), "klaw", "klaw");
			System.out.println("-------------------------------------------------------- getCreditNoteVerifierList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void getPaymentProcessorList() {
		try {
			PaymentProcessorListResponse response = isImpl.getPaymentProcessorList(new Integer(586055), "klaw", "klaw");
			System.out.println("-------------------------------------------------------- getPaymentProcessorList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void getVoucherProcessorList() {
		try {
			VoucherProcessorListResponse response = isImpl.getVoucherProcessorList(new Integer(586055), "klaw", "klaw");
			System.out.println("-------------------------------------------------------- getVoucherProcessorList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void getHistoricalCreatorList() {
		try {
			CreatorListResponse response = isImpl.getHistoricalCreatorList(new Integer(isid), user);
			System.out.println("-------------------------------------------------------- getHistoricalCreatorList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getHistoricalFunctionalVerifierList() {
		try {
			FunctionalVerifierListResponse response = isImpl.getHistoricalFunctionalVerifierList(new Integer(isid), user);
			System.out.println("-------------------------------------------------------- getHistoricalFunctionalVerifierList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getHistoricalCreditNoteVerifierList() {
		try {
			CreditNoteVerifierListResponse response = isImpl.getHistoricalCreditNoteVerifierList(new Integer(isid), user);
			System.out.println("-------------------------------------------------------- getHistoricalCreditNoteVerifierList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getHistoricalPaymentProcessorList() {
		try {
			PaymentProcessorListResponse response = isImpl.getHistoricalPaymentProcessorList(new Integer(isid), user);
			System.out.println("-------------------------------------------------------- getHistoricalPaymentProcessorList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getHistoricalVoucherProcessorList() {
		try {
			VoucherProcessorListResponse response = isImpl.getHistoricalVoucherProcessorList(new Integer(isid), user);
			System.out.println("-------------------------------------------------------- getHistoricalVoucherProcessorList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void unlinkCostItemToLineItem() {
		try {
			Mockito.when(invoiceSettlementMapper.getLineItemIdByMatchCI(eq(mcid))).thenReturn(new Integer(0));
			Mockito.when(invoiceSettlementMapper.getLineItemDetailByLineItemId(eq(mcid))).thenReturn(createTblISInvLineDTO());
			List<String> outList = new ArrayList<String>();
			outList.add("ISV");
			Mockito.when(invoiceSettlementMapper.selectLoginUserCodeValue(eq(user))).thenReturn(outList);
			isImpl.unlinkCostItemToLineItem(new Integer(mcid), user);
			System.out.println("-------------------------------------------------------- unlinkCostItemToLineItem --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void updateInvoiceRevised() {
		try {
			UpdateInvoiceResponse response = isImpl.updateInvoiceRevised(new Integer(586055), "", "", "", "klaw");
			System.out.println("-------------------------------------------------------- updateInvoiceRevised --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void updateLineItemRevised() {
		try {
			UpdateInvoiceLineItemListResponse response = isImpl.updateLineItemRevised(new Integer(586055), "", "", "", "klaw");
			System.out.println("-------------------------------------------------------- updateLineItemRevised --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void deleteLineItemRevised() {
		try {
			isImpl.deleteLineItemRevised(new Integer(1234), "klaw");
			System.out.println("-------------------------------------------------------- deleteLineItemRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void submitInvoiceRevised() {
		try {
			isImpl.submitInvoiceRevised(new Integer(1234), "klaw");
			System.out.println("-------------------------------------------------------- deleteLineItemRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void cancelInvoiceRevised() {
		try {
			isImpl.cancelInvoiceRevised(new Integer(1234), "Unknown", "klaw");
			System.out.println("-------------------------------------------------------- cancelInvoiceRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void submitLineItemRevised() {
		try {
			isImpl.submitLineItemRevised(new Integer(1234), "klaw");
			System.out.println("-------------------------------------------------------- submitLineItemRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void onHoldLineItemRevised() {
		try {
			isImpl.onHoldLineItemRevised(new Integer(1234), "Unknown", "klaw");
			System.out.println("-------------------------------------------------------- onHoldLineItemRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void rejectInvoiceRevised() {
		try {
			isImpl.rejectInvoiceRevised(new Integer(1234), "Unknown", "klaw");
			System.out.println("-------------------------------------------------------- rejectInvoiceRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void denyLineItemRevised() {
		try {
			isImpl.denyLineItemRevised(new Integer(1234), "Unknown", "klaw");
			System.out.println("-------------------------------------------------------- denyLineItemRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void confirmLineItemRevised() {
		try {
			isImpl.confirmLineItemRevised(new Integer(1234), "klaw");
			System.out.println("-------------------------------------------------------- confirmLineItemRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void withdrawLineItemRevised() {
		try {
			isImpl.withdrawLineItemRevised(new Integer(1234), "Unknown", "klaw");
			System.out.println("-------------------------------------------------------- withdrawLineItemRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void denyInvoiceRevised() {
		try {
			isImpl.denyInvoiceRevised(new Integer(1234), "Unknown", "klaw");
			System.out.println("-------------------------------------------------------- withdrawLineItemRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void confirmInvoiceRevised() {
		try {
			isImpl.confirmInvoiceRevised(new Integer(1234), "klaw");
			System.out.println("-------------------------------------------------------- confirmLineItemRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*//*
	@Test
	void finVerifyRevised() {
		try {
			isImpl.finVerifyRevised(new Integer(1234), "klaw");
			System.out.println("-------------------------------------------------------- confirmLineItemRevised --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void matchCostItemSearch() {
		try {
			MatchCostItemSearchListDTO dto = createMatchCostItemSearchListDTO();
			List<MatchCostItemSearchListDTO> outList = new ArrayList<MatchCostItemSearchListDTO>();
			outList.add(dto);
			Mockito.when(invoiceSettlementMapper.getMatchCostItemSearch(eq(dto))).thenReturn(outList);
//			System.out.println(dto);
			ReceivingMatchInfoSrhListDTO dto2 = createReceivingMatchInfoSrhListDTO();
			List<ReceivingMatchInfoSrhListDTO> outList2 = new ArrayList<ReceivingMatchInfoSrhListDTO>();
			outList2.add(dto2);
//			System.out.println(dto2);
			Mockito.when(invoiceSettlementMapper.getReceivingMatchInfo(any(ReceivingMatchInfoSrhListDTO.class))).thenReturn(outList2);
			MatchCostItemSearchListResponse response = isImpl.matchCostItemSearch(dto, user);
			System.out.println("-------------------------------------------------------- matchCostItemSearch --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void matchCiInfoSrh() {
		try {
			MatchCiInfoSrhListDTO dto = createMatchCiInfoSrhListDTO();
			List<MatchCiInfoSrhListDTO> outList = new ArrayList<MatchCiInfoSrhListDTO>();
			outList.add(dto);
			Mockito.when(invoiceSettlementMapper.getMatchCiInfoSrh(eq(dto))).thenReturn(outList);
			ReceivingMatchInfoSrhListDTO dto2 = createReceivingMatchInfoSrhListDTO();
			List<ReceivingMatchInfoSrhListDTO> outList2 = new ArrayList<ReceivingMatchInfoSrhListDTO>();
			outList2.add(dto2);
			Mockito.when(invoiceSettlementMapper.getReceivingMatchInfo(any(ReceivingMatchInfoSrhListDTO.class))).thenReturn(outList2);
			MatchCiInfoSrhListResponse response = isImpl.matchCiInfoSrh(dto, user);
			System.out.println("-------------------------------------------------------- matchCiInfoSrh --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void receivingMatchInfoSrh() {
		try {
			ReceivingMatchInfoSrhListDTO dto = createReceivingMatchInfoSrhListDTO();
			List<ReceivingMatchInfoSrhListDTO> outList = new ArrayList<ReceivingMatchInfoSrhListDTO>();
			outList.add(dto);
			Mockito.when(invoiceSettlementMapper.getReceivingMatchInfo(any(ReceivingMatchInfoSrhListDTO.class))).thenReturn(outList);
			ReceivingMatchInfoSrhListResponse response = isImpl.receivingMatchInfoSrh(dto, user);
			System.out.println("-------------------------------------------------------- receivingMatchInfoSrh --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void fullPaySearch() {
		try {
			InvoiceSearchListDTO dto = createInvoiceSearchListDTO();
			List<String> outList = new ArrayList<String>();
			outList.add(role);
			Mockito.when(invoiceSettlementMapper.selectLoginUserRoles(eq(user))).thenReturn(outList);
			List<String> outList2 = new ArrayList<String>();
			outList2.add("seq");
			Mockito.when(invoiceSettlementMapper.selectAllIsSequence(any(List.class))).thenReturn(outList2);
			List<String> outList3 = new ArrayList<String>();
			outList3.add("group");
			Mockito.when(invoiceSettlementMapper.groupIdForNonViewOnlyRole(any(List.class))).thenReturn(outList3);
			List<String> outList4 = new ArrayList<String>();
			outList4.add("loginName");
			Mockito.when(invoiceSettlementMapper.loginNamesForNonViewOnlyRole(any(List.class), eq(user))).thenReturn(outList4);
			Mockito.when(invoiceSettlementMapper.selectUserFilter(eq(user))).thenReturn("filter");
			Mockito.when(invoiceSettlementMapper.getMyActionInvoiceSearchCount(eq(dto))).thenReturn(new Integer(1));
			List<InvoiceSearchListDTO> outList5 = new ArrayList<InvoiceSearchListDTO>();
			outList5.add(dto);
			Mockito.when(invoiceSettlementMapper.getMyActionFullPaySearch(eq(dto))).thenReturn(outList5);
			Mockito.when(invoiceSettlementMapper.totalPaidOrPaymentAmount(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.chargeableItemAmt(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.creditNoteItemPaidAmt(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.chargeAmt(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.totalInvAmount(eq(new Integer(isid)))).thenReturn(new Double(invAmt));
			Mockito.when(invoiceSettlementMapper.totaCNOffsetAmount(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.getISListActionUser(eq(new Integer(isid)))).thenReturn(createInvoiceSearchListDTO());
			Mockito.when(invoiceSettlementMapper.calTotalInvTaxAmount(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.calTotalInvChgTaxAmount(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.descriptionOfPaymentFlag(eq(paymentFlag))).thenReturn(paymentFlagDesc);
			Mockito.when(invoiceSettlementMapper.findSignedCoName(eq(new Integer(signedCo)))).thenReturn(compName);
			List<UsdExchangeDTO> outList6 = new ArrayList<UsdExchangeDTO>();
			outList6.add(createUsdExchangeDTO());
			Mockito.when(invoiceSettlementMapper.getToUsdExchangeRateList()).thenReturn(outList6);
			List<UsdExchangeDTO> outList7 = new ArrayList<UsdExchangeDTO>();
			outList7.add(createUsdExchangeDTO());
			Mockito.when(invoiceSettlementMapper.getFromUsdExchangeRateList()).thenReturn(outList7);
			InvoiceSearchListResponse response = isImpl.fullPaySearch(dto, user);
			System.out.println("-------------------------------------------------------- fullPaySearch --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getEventLogEmailList() {
		EventLogEmailSrhDTO dto = createEventLogEmailSrhDTO();
		List<EventLogEmailSrhDTO> outList = new ArrayList<EventLogEmailSrhDTO>();
		outList.add(dto);
		Mockito.when(invoiceSettlementMapper.getEmailGroupList(eq(dto))).thenReturn(outList);
		Mockito.when(invoiceSettlementMapper.getStaffEmailList(eq(dto))).thenReturn(outList);
		EventLogEmailListSrhResponse response = isImpl.getEventLogEmailList(dto, user);
		System.out.println("-------------------------------------------------------- getEventLogEmailList --------------------------------------------------------");
		System.out.print(response);
	}

	@Test
	void getVendorList() {
		try {
			VendorListRequestDTO dto = createVendorListRequestDTO();
			Mockito.when(invoiceSettlementMapper.getVendorListCount(eq("%" + vendorCode + "%"), eq(vendorId), eq(null), eq(null), eq(null), eq(dto.getInclusive()))).thenReturn(new Integer(1));
			List<VendorListDTO> outList = new ArrayList<VendorListDTO>();
			outList.add(createVendorListDTO());
			Mockito.when(invoiceSettlementMapper.getVendorList(eq("%" + vendorCode + "%"), eq(vendorId), eq(null), eq(null), eq(null), eq(dto.getInclusive()), eq(dto.getLimit()), eq(dto.getOffset()), eq(dto.getSortBy()), eq(dto.getSortSequence()))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getVIPVendor(eq(vendorCode))).thenReturn("Y");
			VendorListResponse response = isImpl.getVendorList(dto);
			System.out.println("-------------------------------------------------------- getVendorList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void invoiceSearch() {
		try {
			InvoiceSearchListDTO dto = createInvoiceSearchListDTO();
			List<String> outList = new ArrayList<String>();
			outList.add(role);
			Mockito.when(invoiceSettlementMapper.selectLoginUserRoles(eq(user))).thenReturn(outList);
			List<String> outList2 = new ArrayList<String>();
			outList2.add("seq");
			Mockito.when(invoiceSettlementMapper.selectAllIsSequence(any(List.class))).thenReturn(outList2);
			List<String> outList3 = new ArrayList<String>();
			outList3.add("group");
			Mockito.when(invoiceSettlementMapper.groupIdForNonViewOnlyRole(any(List.class))).thenReturn(outList3);
			List<String> outList4 = new ArrayList<String>();
			outList4.add("loginName");
			Mockito.when(invoiceSettlementMapper.loginNamesForNonViewOnlyRole(any(List.class), eq(user))).thenReturn(outList4);
			Mockito.when(invoiceSettlementMapper.selectUserFilter(eq(user))).thenReturn("filter");
			Mockito.when(invoiceSettlementMapper.getMyActionInvoiceSearchCount(eq(dto))).thenReturn(new Integer(1));
			List<InvoiceSearchListDTO> outList5 = new ArrayList<InvoiceSearchListDTO>();
			outList5.add(dto);
			Mockito.when(invoiceSettlementMapper.getMyActionInvoiceSearch(eq(dto))).thenReturn(outList5);
			Mockito.when(invoiceSettlementMapper.totalPaidOrPaymentAmount(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.chargeableItemAmt(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.creditNoteItemPaidAmt(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.chargeAmt(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.totalInvAmount(eq(new Integer(isid)))).thenReturn(new Double(invAmt));
			Mockito.when(invoiceSettlementMapper.totaCNOffsetAmount(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.getISListActionUser(eq(new Integer(isid)))).thenReturn(createInvoiceSearchListDTO());
			Mockito.when(invoiceSettlementMapper.calTotalInvTaxAmount(eq(new Integer(isid)))).thenReturn(new Double(amount));
			Mockito.when(invoiceSettlementMapper.calTotalInvChgTaxAmount(eq(new Integer(isid)))).thenReturn(new Double(amount));
			InvoiceSearchListResponse response = isImpl.invoiceSearch(dto, user);
			System.out.println("-------------------------------------------------------- invoiceSearch --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getISEventLogList() {
		try {
			Mockito.when(invoiceSettlementMapper.getDescription(eq(docType))).thenReturn(docTypeDesc);
			CommonEventLogListResponse resp = createCommonEventLogListResponse();
			ISEventLogListResponse response = isImpl.getISEventLogList(new Integer(isid), logType, resp, new Integer(offset), new Integer(limit), sortBy, sortSeq);
			System.out.println("-------------------------------------------------------- getISEventLogList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getSearchInvoiceStatus() {
		try {
			List<String> outList = new ArrayList<String>();
			outList.add(role);
			Mockito.when(invoiceSettlementMapper.selectLoginUserRoles(eq(user))).thenReturn(outList);
			List<String> outList2 = new ArrayList<String>();
			outList2.add("seq");
			Mockito.when(invoiceSettlementMapper.selectAllIsSequence(any(List.class))).thenReturn(outList2);
			List<String> outList3 = new ArrayList<String>();
			outList3.add("group");
			Mockito.when(invoiceSettlementMapper.groupIdForNonViewOnlyRole(any(List.class))).thenReturn(outList3);
			List<String> outList4 = new ArrayList<String>();
			outList4.add("loginName");
			Mockito.when(invoiceSettlementMapper.loginNamesForNonViewOnlyRole(any(List.class), eq(user))).thenReturn(outList4);
			InvoiceSearchListDTO dto = createInvoiceSearchListDTO();
			List<SearchInvoiceStatusDTO> outList5 = new ArrayList<SearchInvoiceStatusDTO>();
			outList5.add(createSearchInvoiceStatusDTO());
			Mockito.when(invoiceSettlementMapper.getMyActionSearchInvoiceStatus(eq(dto))).thenReturn(outList5);
			SearchInvoiceStatusListResponse response = isImpl.getSearchInvoiceStatus(dto, user);
			System.out.println("-------------------------------------------------------- getSearchInvoiceStatus --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCnCostItemList() {
		try {
			List<Integer> outList = new ArrayList<Integer>();
			outList.add(new Integer(isid));
			Mockito.when(invoiceSettlementMapper.getCNOffSetInvID(eq(new Integer(signedCo)), eq(vendorCode), eq(curr), eq(new Integer(isid)), eq("%" + invoiceNum.toUpperCase() + "%"))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getInvAmount(eq(new Integer(isid)))).thenReturn(new Double(invAmt));
			List<CnCostItemListDTO> outList2 = new ArrayList<CnCostItemListDTO>();
			outList2.add(createCnCostItemListDTO());
			Mockito.when(invoiceSettlementMapper.getCNOffSet(eq(new Integer(signedCo)), eq(vendorCode), eq(curr), eq(new Integer(isid)), eq("%" + invoiceNum.toUpperCase() + "%"), eq(new Integer(isid)))).thenReturn(outList2);
			Mockito.when(invoiceSettlementMapper.getCnCostItemTotalCount(eq(new Integer(signedCo)), eq(vendorCode), eq(curr), eq(new Integer(isid)), eq("%" + invoiceNum.toUpperCase() + "%"), eq(null), eq(null), eq(null), eq(null))).thenReturn(new Integer(1));
			Mockito.when(invoiceSettlementMapper.getCnCostItemList(eq(new Integer(signedCo)), eq(vendorCode), eq(curr), eq(new Integer(isid)), eq("%" + invoiceNum.toUpperCase() + "%"), eq(null), eq(null), eq(null), eq(null), eq(new Integer(limit)), eq(new Integer(offset)), eq(sortBy), eq(sortSeq), eq(new Boolean(false)))).thenReturn(outList2);
			CnCostItemsRequestDTO dto = createCnCostItemsRequestDTO();
			CnCostItemListResponse response = isImpl.getCnCostItemList(dto);
			System.out.println("-------------------------------------------------------- getCnCostItemList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCNOriginalDetailList() {
		try {
			Mockito.when(invoiceSettlementMapper.getInvAmount(eq(new Integer(isid)))).thenReturn(new Double(invAmt));
			Mockito.when(invoiceSettlementMapper.getLineItemTaxFlag(eq(new Integer(islid)))).thenReturn(createInvoiceLineItemDTO());
			Mockito.when(invoiceSettlementMapper.getISTrxCodeGLCode(eq(taxFlag), eq(new Integer(signedCo)))).thenReturn(glCode);
			List<CNOriginalInvoiceInfoDTO> outList = new ArrayList<CNOriginalInvoiceInfoDTO>();
			outList.add(createCNOriginalInvoiceInfoDTO());
			Mockito.when(invoiceSettlementMapper.getCNOffsetList(eq(new Integer(islid)), eq(new Double(invAmt)), eq(glCode), eq(new Integer(isid)))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getCNCreditBackCostItemList(eq(new Integer(islid)), any(List.class), any(List.class))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getCNMatchedCIFilter(eq(new Integer(islid)), any(List.class))).thenReturn(outList);
			Mockito.when(invoiceSettlementMapper.getRateByCurrency(eq(curr))).thenReturn(new BigDecimal(rate));
			List<CNOriginalInvoiceReceivingInfoDTO> outList2 = new ArrayList<CNOriginalInvoiceReceivingInfoDTO>();
			outList2.add(createCNOriginalInvoiceReceivingInfoDTO());
			Mockito.when(invoiceSettlementMapper.getCNmachLineList(eq(new Integer(cid)), eq(new Integer(islid)), eq(new Integer(isid)))).thenReturn(outList2);
			CNOriginalInvoicesDTO dto = createCNOriginalInvoicesDTO();
			CNOriginalDetailListResponse response = isImpl.getCNOriginalDetailList(dto);
			System.out.println("-------------------------------------------------------- getCnCostItemList --------------------------------------------------------");
			System.out.print(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void listPaymentRequisition() {
	}
	getLineItemCNOrgInvInfoList
//	findReportDataForInvoicePDF
*/
	private InvoiceHeaderDetailDTO createInvoiceHeaderDetailDTO() {
		InvoiceHeaderDetailDTO dto = new InvoiceHeaderDetailDTO();
		dto.setId(new Integer(isid));
		dto.setSignedCo(new Integer(signedCo));
		dto.setVendorCode(vendorCode);
		dto.setCurrency(curr);
		dto.setInvoiceAmount(invAmt);
		dto.setInvoiceStatus(invStat);
		dto.setNextPaymentSeq(nextPaySeq);
		dto.setCreateUser(user);
		dto.setCreateDate(now);
		dto.setLastUpdUser(user);
		dto.setLastUpdDate(now);
		dto.setInvCurrentStep(new Integer(invCurrentStep));
		dto.setPaymentCode(payCode);
		return dto;
	}

	private InvoiceLineItemStatusDTO createInvoiceLineItemStatusDTO() {
		InvoiceLineItemStatusDTO dto = new InvoiceLineItemStatusDTO();
		dto.setCurrentStep(currentStep);
		dto.setLineStatus(lineStat);
		return dto;
	}

	private UserDTO createUserDTO() {
		UserDTO dto = new UserDTO();
		dto.setStaffNameFirst(staffNameFirst);
		dto.setStaffNameLast(staffNameLast);
		dto.setStaffNickname(staffNickname);
		dto.setUserFullName(dto.getUserFullName());
		return dto;
	}

	private TblRegisteredCoDTO createTblRegisteredCoDTO() {
		TblRegisteredCoDTO dto = new TblRegisteredCoDTO();
		dto.setId(signedCo);
		dto.setConame(compName);
		return dto;
	}

	private CurrencyDescDTO createCurrencyDescDTO() {
		CurrencyDescDTO dto = new CurrencyDescDTO();
		dto.setCodeValue(curr);
		dto.setDescription(currDesc);
		return dto;
	}

	private InvoiceLineItemDTO createInvoiceLineItemDTO() {
		InvoiceLineItemDTO dto = new InvoiceLineItemDTO();
		dto.setId(islid);
		dto.setInvoiceID(isid);
		dto.setInvoiceLine(1);
		dto.setDescription("Line 1 Desc");
		dto.setRecordType(recordType);
		dto.setInvAmount(new BigDecimal(invAmt));
		dto.setTotalCount(1);
		dto.setCreateUser(user);
		dto.setLastUpdUser(user);
		dto.setTaxFlag(taxFlag);
		dto.setItemTaxCode(taxCode);
		dto.setgLCode(glCode);
		return dto;
	}

	private CostItemReceivingDTO createCostItemReceivingDTO() {
		CostItemReceivingDTO dto = new CostItemReceivingDTO();
		return dto;
	}

	private InvoiceHeaderDTO createInvoiceHeaderDTO() {
		InvoiceHeaderDTO dto = new InvoiceHeaderDTO();
		dto.setCurrency(curr);
		dto.setInvcurrentstep(invCurrentStep);
		dto.setNextpaymentseq(nextPaySeq);
		dto.setSignedCo(signedCo);
		dto.setVendorCode(vendorCode);
		return dto;
	}

	private CostItemDTO createCostItemDTO() {
		CostItemDTO dto = new CostItemDTO();
		dto.setCostItemID(new Integer(cid));
		dto.setId(mcid);
		dto.setInvLineID(islid);
		dto.setOrCurrency(curr);
		dto.setOrUnitPrice(new BigDecimal(unitPrice));
		return dto;
	}

	private TblExchangeDTO createTblExchangeDTO() {
		TblExchangeDTO dto = new TblExchangeDTO();
		dto.setRate(new BigDecimal(rate));
		return dto;
	}

	private InvoiceStatusDTO createInvoiceStatusDTO() {
		InvoiceStatusDTO dto = new InvoiceStatusDTO();
		dto.setSequence(1);
		dto.setButton("Submit");
		dto.setStatus("Saved");
		dto.setRole(role);
		dto.setRoleName(roleName);
		return dto;
	}

	private PaymentFlagDTO createPaymentFlagDTO() {
		PaymentFlagDTO dto = new PaymentFlagDTO();
		dto.setCodeValue(paymentFlag);
		dto.setDescription(paymentFlagDesc);
		return dto;
	}

	private CurrencyDTO createCurrencyDTO() {
		CurrencyDTO dto = new CurrencyDTO();
		dto.setCodeValue(curr);
		dto.setDescription(currDesc);
		return dto;
	}

	private TransactionCostDTO createTransactionCostDTO() {
		TransactionCostDTO dto = new TransactionCostDTO();
		dto.setCodeValue("1");
		dto.setDescription("Tax");
		return dto;
	}

	private LineItemRequesterDTO createLineItemRequesterDTO() {
		LineItemRequesterDTO dto = new LineItemRequesterDTO();
		dto.setLoginName(user);
		dto.setStaffNameFirst(staffNameFirst);
		dto.setStaffNameLast(staffNameLast);
		dto.setStaffNickName(staffNickname);
		return dto;
	}

	private TaxCodeDTO createTaxCodeDTO() {
		TaxCodeDTO dto = new TaxCodeDTO();
		dto.setTaxCode(taxCode);
		dto.setEnglishName("Custom Tax (Input Tax)");
		return dto;
	}

	private PaymentHistoryDTO createPaymentHistoryDTO() {
		PaymentHistoryDTO dto = new PaymentHistoryDTO();
		return dto;
	}

	private RoleDTO createRoleDTO() {
		RoleDTO dto = new RoleDTO();
		dto.setRole(role);
		dto.setRoleName(roleName);
		return dto;
	}

	private VendorGroupDTO createVendorGroupDTO() {
		VendorGroupDTO dto = new VendorGroupDTO();
		dto.setID("488");
		dto.setGroupName("Adwish Interactive Marketing");
		return dto;
	}

	private VendorTypeDTO createVendorTypeDTO() {
		VendorTypeDTO dto = new VendorTypeDTO();
		dto.setValue("EXTERNAL");
		dto.setName("External");
		return dto;
	}

	private CostItemInfoDTO createCostItemInfoDTO() {
		CostItemInfoDTO dto = new CostItemInfoDTO();
		dto.setCostItemID(new Integer(cid));
		dto.setCiId("" + cid);
		dto.setOrUnitPrice(new BigDecimal(unitPrice));
		dto.setReQuantity(new BigDecimal(recQty));
		dto.setOrCurrency(curr);
		dto.setOrAmount(new BigDecimal(recAmt));
		return dto;
	}

	private CostItemReceivingInfoDTO createCostItemReceivingInfoDTO() {
		CostItemReceivingInfoDTO dto = new CostItemReceivingInfoDTO();
		dto.setReceiptId(new Integer(rid));
		dto.setReQuantity(new Double(recQty));
		dto.setReceiveDate(new Timestamp(now.getTime()));
		dto.setConfirmDate(new Timestamp(now.getTime()));
		dto.setConfirmFlag(new Boolean(true));
		dto.setCiId("" + cid);
		dto.setCostItemId(new Integer(cid));
		return dto;
	}

	private EventLogDTO createEventLogDTO() {
		EventLogDTO dto = new EventLogDTO();
		dto.setLogUser(user);
		dto.setDocType(docType);
		return dto;
	}

	private CreditNoteDetailDTO createCreditNoteDetailDTO() {
		CreditNoteDetailDTO dto = new CreditNoteDetailDTO();
		dto.setAmount(amount);
		dto.setInvAmount(invAmt);
		dto.setCostItemId(cid);
		dto.setOriginalInvLineId(0);
		dto.setOriginalInvoiceId(0);
		dto.setInvoiceId(isid);
		dto.setId(new Integer(1234));
		dto.setInvoiceLine(new Integer(1234));
		dto.setOrgInvoiceLine(new Integer(1234));
		dto.setGcstatus("");
		dto.setLineStatus(lineStat);
		dto.setDescription("");
		dto.setCurrency(curr);
		return dto;
	}

	private EventLogAttachedDocumentDTO createEventLogAttachedDocumentDTO() {
		EventLogAttachedDocumentDTO dto = new EventLogAttachedDocumentDTO();
		dto.setDocType(docType);
		dto.setLogUser(user);
		return dto;
	}

	private EventLogAttachedDocumentTypeDescDTO createEventLogAttachedDocumentTypeDescDTO() {
		EventLogAttachedDocumentTypeDescDTO dto = new EventLogAttachedDocumentTypeDescDTO();
		dto.setDescription(docTypeDesc);
		return dto;
	}

	private CNOffsetFromInvLineDTO createCNOffsetFromInvLineDTO() {
		CNOffsetFromInvLineDTO dto = new CNOffsetFromInvLineDTO();
		dto.setOriginalInvLineID(orgInvLineId);
		dto.setOriginalInvoiceID(orgInvId);
		dto.setInvLineID(islid);
		return dto;
	}

	private CNOffsetFromMCDTO createCNOffsetFromMCDTO() {
		CNOffsetFromMCDTO dto = new CNOffsetFromMCDTO();
		dto.setId(123);
		dto.setCrAmount(amount);
		dto.setCrQuantity(new Double(12.0));
		dto.setCreateUser(user);
		dto.setCreateDate(now);
		dto.setLastUpdUser(user);
		dto.setLastUpdDate(now);
		dto.setGlCode(glCode);
		return dto;
	}

	private CNCreditBackCostItemDTO createCNCreditBackCostItemDTO() {
		CNCreditBackCostItemDTO dto = new CNCreditBackCostItemDTO();
		dto.setCostItemID(cid);
		return dto;
	}

	private CNCreditFilterResultDTO createCNCreditFilterResultDTO() {
		CNCreditFilterResultDTO dto = new CNCreditFilterResultDTO();
		return dto;
	}

	private CNReceivingInfoDTO createCNReceivingInfoDTO() {
		CNReceivingInfoDTO dto = new CNReceivingInfoDTO();
		dto.setMPaidQuantity(new Double(1.0));
		dto.setMCrQuantity(new Double(1.0));
		dto.setReDateFrom(new Timestamp(now.getTime()));
		dto.setConfirmDate(new Timestamp(now.getTime()));
		dto.setCreateUser(user);
		dto.setLastUpdUser(user);
		return dto;
	}

	private RequesterResponseDTO createRequesterResponseDTO() {
		RequesterResponseDTO dto = new RequesterResponseDTO();
		return dto;
	}

	private RequesterInfoResponse createRequesterInfoResponse() {
		RequesterInfoResponse resp = new RequesterInfoResponse();
		return resp;
	}

	private List<Map<String, Object>> createPaymentRequesterDetailList() {
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("crRef", "CR147331");
		map.put("approver1", "mraju");
		map.put("approver2", "mraju");
		map.put("approver3", "mraju");
		map.put("financeApprover", "mraju");
		map.put("cfoApprover", "");
		map.put("ceoApprover", "");
		map.put("verifier1", "yvonnek");
		map.put("verifier2", "yvonnek");
		map.put("verifier3", "yvonnek");
		map.put("processor1", "tyoung");
		map.put("processor2", "tyoung");
		map.put("invoiceAmount", "" + invAmt);
		map.put("chequeAmount", "" + amount);
		map.put("createdBy", "");
		map.put("requester", "");
		map.put("requestDate", "");
		map.put("companyEntity", "");
		map.put("regionCode", "");
		map.put("urgentReason", "");
		map.put("currency", "");
		map.put("payType", "");
		map.put("invoiceNo", "" + isid);
		map.put("invoiceDate", "");
		map.put("description", new byte[1]);
		map.put("vendorId", vendorId);
		map.put("payee", "");
		map.put("payMethod", "");
		map.put("payDescription", "");
		map.put("dueDate", "");
		map.put("attachment", "");
		map.put("attachmentLink", "");
		map.put("holdReason", "");
		list.add(map);
		return list;
	}

	private PaymentDetailsResponse createPaymentDetailsResponse() {
		PaymentDetailsResponse resp = new PaymentDetailsResponse();
		resp.setAmount(amount);
		return resp;
	}

	private OffsetDetailsResponse createOffsetDetailsResponse() {
		OffsetDetailsResponse resp = new OffsetDetailsResponse();
		return resp;
	}
/*
	private CRListResponse createCRListResponse() {
		CRListResponse resp = new CRListResponse();
		resp.setId(crid);
		return resp;
	}
*/
	private TaxRateFromTaxCodeDTO createTaxRateFromTaxCodeDTO() {
		TaxRateFromTaxCodeDTO dto = new TaxRateFromTaxCodeDTO();
		return dto;
	}

	private TblISInvLineDTO createTblISInvLineDTO() {
		TblISInvLineDTO dto = new TblISInvLineDTO();
		dto.setCurrentstep(currentStep);
		dto.setInvoiceid(isid);
		dto.setId(new Integer(islid));
		dto.setInvoiceid(new Integer(isid));
		return dto;
	}

	private MatchCostItemSearchListDTO createMatchCostItemSearchListDTO() {
		MatchCostItemSearchListDTO dto = new MatchCostItemSearchListDTO();
		dto.setId(cid);
		return dto;
	}

	private ReceivingMatchInfoSrhListDTO createReceivingMatchInfoSrhListDTO() {
		ReceivingMatchInfoSrhListDTO dto = new ReceivingMatchInfoSrhListDTO();
		dto.setCostItemId(new Long(cid));
		dto.setMatchCiId(new Long(-1));
		return dto;
	}

	private MatchCiInfoSrhListDTO createMatchCiInfoSrhListDTO() {
		MatchCiInfoSrhListDTO dto = new MatchCiInfoSrhListDTO();
		return dto;
	}

	private InvoiceSearchListDTO createInvoiceSearchListDTO() {
		InvoiceSearchListDTO dto = new InvoiceSearchListDTO();
		dto.setInvoiceID("" + isid);
		dto.setCostItemID("" + cid);
		dto.setIsMyAction(new Boolean (true));
		dto.setInvoiceIDInt(new Integer(isid));
		dto.setStatus(invStat);
		dto.setCreator(user);
		dto.setCnVerifier(user);
		dto.setFunctionalVerifier(user);
		dto.setPaymentProcessor(user);
		dto.setVoucherProcessor(user);
		dto.setCreateUser(user);
		dto.setCreateDate(new Timestamp(now.getTime()));
		dto.setLastUpdateUser(user);
		dto.setLastUpdateDate(new Timestamp(now.getTime()));
		dto.setSignedCompanyID(new Integer(signedCo));
		dto.setCurrency(curr);
		dto.setPaymentFlag(paymentFlag);
		dto.setVipVendorFlag("Y");
		dto.setPaymentDueDate(now);
		dto.setInvCurrentStep(new Integer(invCurrentStep));
		return dto;
	}

	private UsdExchangeDTO createUsdExchangeDTO() {
		UsdExchangeDTO dto = new UsdExchangeDTO();
		dto.setCurrency(curr);
		dto.setCurrencyCode(curr);
		dto.setToUsdExchangeRate(new Double(rate));
		dto.setFromUsdExchangeRate(new Double(rate));
		return dto;
	}

	private TblISMatchCIDTO createTblISMatchCIDTO() {
		TblISMatchCIDTO dto = new TblISMatchCIDTO();
		dto.setCostitemid(new Integer(cid));
		dto.setOriginalinvlineid(new Integer(islid));
		dto.setOriginalinvoiceid(new Integer(isid));
		dto.setAmount(new BigDecimal(invAmt));
		return dto;
	}

	private TblISInvoiceDTO createTblISInvoiceDTO() {
		TblISInvoiceDTO dto = new TblISInvoiceDTO();
		dto.setInvoicenum(invoiceNum);
		return dto;
	}

	private EventLogEmailSrhDTO createEventLogEmailSrhDTO() {
		EventLogEmailSrhDTO dto = new EventLogEmailSrhDTO();
		return dto;
	}

	private VendorListRequestDTO createVendorListRequestDTO() {
		VendorListRequestDTO dto = new VendorListRequestDTO();
		dto.setId(new Integer(vendorId));
		dto.setEpicorCode(vendorCode);
		dto.setInclusive(new Boolean(false));
		dto.setLimit(new Integer(limit));
		dto.setOffset(new Integer(offset));
		dto.setSortBy(sortBy);
		dto.setSortSequence(sortSeq);
		return dto;
	}

	private VendorListDTO createVendorListDTO() {
		VendorListDTO dto = new VendorListDTO();
		dto.setEpicorCode(vendorCode);
		return dto;
	}

	private CommonEventLogListResponse createCommonEventLogListResponse() {
		CommonEventLogListResponse resp = new CommonEventLogListResponse();
		resp.setTotalCount(new Integer(1));
		resp.setEventLogList(new ArrayList<CommonEventLogResponse> ());
		resp.getEventLogList().add(createCommonEventLogResponse());
		return resp;
	}

	private CommonEventLogResponse createCommonEventLogResponse() {
		CommonEventLogResponse resp = new CommonEventLogResponse();
		resp.setType(docType);
		return resp;
	}

	private SearchInvoiceStatusDTO createSearchInvoiceStatusDTO() {
		SearchInvoiceStatusDTO dto = new SearchInvoiceStatusDTO();
		dto.setCount("1");
		dto.setInvoiceStatus("hold");
		return dto;
	}

	private CnCostItemsRequestDTO createCnCostItemsRequestDTO() {
		CnCostItemsRequestDTO dto = new CnCostItemsRequestDTO();
		dto.setSignedCompanyId(new Integer(signedCo));
		dto.setVendorCode(vendorCode);
		dto.setCurrency(curr);
		dto.setInvoiceId(new Integer(isid));
		dto.setInvoiceNum(invoiceNum);
		dto.setLimit(new Integer(limit));
		dto.setOffset(new Integer(offset));
		dto.setSortBy(sortBy);
		dto.setSortSequence(sortSeq);
		dto.setAllData(new Boolean(false));
		return dto;
	}

	private CnCostItemListDTO createCnCostItemListDTO() {
		CnCostItemListDTO dto = new CnCostItemListDTO();
		dto.setRequestUser(user);
		return dto;
	}

	private CNOriginalInvoicesDTO createCNOriginalInvoicesDTO() {
		CNOriginalInvoicesDTO dto = new CNOriginalInvoicesDTO();
		dto.setSelectedIdList(new ArrayList<SelectedIdDTO>());
		dto.getSelectedIdList().add(createSelectedIdDTO1());
		dto.getSelectedIdList().add(createSelectedIdDTO2());
		dto.setSignedCompanyId(new Integer(signedCo));
		dto.setLineItemId(new Integer(islid));
		return dto;
	}

	private SelectedIdDTO createSelectedIdDTO1() {
		SelectedIdDTO dto = new SelectedIdDTO();
		dto.setType(typeOffset);
		dto.setCostItemId(new Integer(isid));
		return dto;
	}

	private SelectedIdDTO createSelectedIdDTO2() {
		SelectedIdDTO dto = new SelectedIdDTO();
		dto.setType(typeRefund);
		dto.setCostItemId(new Integer(cid));
		return dto;
	}

	private CNOriginalInvoiceInfoDTO createCNOriginalInvoiceInfoDTO() {
		CNOriginalInvoiceInfoDTO dto = new CNOriginalInvoiceInfoDTO();
		dto.setCrdQuantity(new Double(quantity));
		dto.setCrdAmount(new Double(amount));
		dto.setId2(new Integer(1));
		dto.setPaidCurrency(curr);
		dto.setPaidAmount(new Double(amount));
		dto.setCurrency(curr);
		dto.setWithholdAmount(new Double(amount));
		dto.setCostItemID(new Integer(cid));
		dto.setoInvLineID(new Integer(islid));
		dto.setOriginalInvoiceID(new Integer(isid));
		dto.setPaidQuantity(new Double(quantity));
		return dto;
	}

	private CNOriginalInvoiceReceivingInfoDTO createCNOriginalInvoiceReceivingInfoDTO() {
		CNOriginalInvoiceReceivingInfoDTO dto = new CNOriginalInvoiceReceivingInfoDTO();
		dto.setReDateFrom(new Timestamp(now.getTime()));
		dto.setConfirmDate(new Timestamp(now.getTime()));
		dto.setConfirmFlag("1");
		dto.setHandShakeFlag("0");
		return dto;
	}

}
