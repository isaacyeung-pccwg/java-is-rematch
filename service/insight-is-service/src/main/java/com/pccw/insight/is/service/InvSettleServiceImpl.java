package com.pccw.insight.is.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.pccw.insight.is.InvSettleConstants;
import com.pccw.insight.is.dto.*;
import com.pccw.insight.is.email.util.EmailContent;
import com.pccw.insight.is.email.util.EmailDeliveryUtil;
import com.pccw.insight.is.exchange.*;
import com.pccw.insight.is.mapper.InvoiceSettlementMapper;
import com.pccw.insight.is.report.bean.*;
import com.pccw.insight.is.util.*;
import com.pccw.insight.is.util.exception.InsightApplicationException;
import com.pccw.insight.is.util.request.RestRequestClientFactory;
import com.pccw.insight.is.util.velocity.VelocityFormatter;
import org.apache.commons.lang3.StringUtils;
import org.dozer.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;


@Service
public class InvSettleServiceImpl implements InvSettleSevice {

	@Autowired
	transient private InsightPropertiesUtil insightPropertiesUtil;

	@Autowired
	transient private CrServiceImpl crService;

	@Autowired
	transient private UserNameUtil userNameUtil;

	@Autowired
	transient private UserEmailUtil userEmailUtil;

	@Autowired
	transient private InvStatusUtil invStatusUtil;

	@Autowired
	transient private InvoiceSearchUtil invoiceSearchUtil;

	@Autowired
	transient private CommonUsdExchangeRateUtil commonUsdExchangeRateUtil;

	@Autowired
	transient private EmailDeliveryUtil sendEmail;

	@Autowired
	transient private InvoiceSettlementMapper invoiceSettlementMapper;

	@Autowired
	transient private InsightWsPathUtil insightWsPathUtil;

	@Autowired
	private RestRequestClientFactory restClientFactory;

	@Autowired
	private Mapper dozerMapper;

	@Autowired
	transient private ExposedResourceMessageBundleSource messageSource;

	@Autowired
	transient private UserAuthService userAuthService;

	private static final Logger LOGGER = LoggerFactory.getLogger(InvSettleServiceImpl.class);

	private static final String REPORT_PATH = "/com/pccw/insight/is/report/";
	private static final String SUB_REPORT_PATH = "com/pccw/insight/is/report/";
	// private static final String REPORT_PATH= File.separator + "com" +
	// File.separator + "pccw" + File.separator + "insight" + File.separator +
	// "is" + File.separator + "report" + File.separator;

	public List<ExportCSVResponse> export(List<Integer> invoiceIds) throws InsightApplicationException {

		String invoiceIdArray = "";
		LOGGER.debug("invoiceIds.size():" + invoiceIds.size());
		if (invoiceIds.size() > 1) {
			for (int i = 0; i < invoiceIds.size() - 1; i++) {

				invoiceIdArray += String.valueOf(invoiceIds.get(i));
				invoiceIdArray += ",";
			}
			invoiceIdArray += String.valueOf(invoiceIds.get(invoiceIds.size() - 1));
		} else {
			invoiceIdArray += String.valueOf(invoiceIds.get(0));
		}

		LOGGER.debug("invoiceIdArray:" + invoiceIdArray);

		return invoiceSettlementMapper.exportCSV(invoiceIdArray);
	}

	public GenerateInvoicePDFListResponse generateInvoicePDF(List<Integer> invoiceIds, String username)
			throws InsightApplicationException {
		LOGGER.debug("InvSettleServiceImpl.generateInvoicePDF begin");

		List<InvoicePDFVO> Obj = findReportDataForInvoicePDF(invoiceIds);
		GenerateInvoicePDFListResponse response = new GenerateInvoicePDFListResponse();
		List<GenerateInvoicePDFResponse> invoiceList = new ArrayList<GenerateInvoicePDFResponse>();
		for (int i = 0; i < Obj.size(); i++) {
			InvoicePDFVO dto = Obj.get(i);
			GenerateInvoicePDFResponse invoice = new GenerateInvoicePDFResponse();
			invoice.setGroupName(dto.getGroupName());
			invoice.setIsId(dto.getIsId());
			invoice.setVersionNo(dto.getVersionNo());
			invoice.setCreateDate(dto.getCreateDate());
			invoice.setLastUpdateDate(dto.getLastUpdateDate());
			invoice.setIsStatus(dto.getIsStatus());
			invoice.setPaymentProcessor(dto.getPaymentProcessor());
			invoice.setPaymentType(dto.getPaymentType());
			invoice.setPaymentFlag(dto.getPaymentFlag());
			invoice.setChargeToCompany(dto.getChargeToCompany());
			invoice.setVendorName(dto.getVendorName());
			invoice.setPayToAccount(dto.getPayToAccount());
			invoice.setInvoiceNo(dto.getInvoiceNo());
			invoice.setInvoiceDate(dto.getInvoiceDate());
			invoice.setDueDate(dto.getDueDate());
			invoice.setCurrency(dto.getCurrency());
			invoice.setChargeAmount(dto.getChargeAmount());
			invoice.setCreditAmount(dto.getCreditAmount());
			invoice.setInvoiceAmount(dto.getInvoiceAmount());
			invoice.setWarning1(dto.isWarning1());
			invoice.setWarning2(dto.isWarning2());
			invoice.setPaidAmount(dto.getPaidAmount());
			invoice.setWithholdAmount(dto.getWithholdAmount());
			invoice.setCnOffsetAmount(dto.getCnOffsetAmount());
			invoice.setCnRefundAmount(dto.getCnRefundAmount());
			invoice.setPaymentAmount(dto.getPaymentAmount());

			List<InvoiceChargeItemResponse> invoiceChargeItemList = new ArrayList<InvoiceChargeItemResponse>();
			for (int j = 0; j < dto.getInvoiceChargeItemList().size(); j++) {
				InvoiceChargeItem invoiceChargeItemDto = dto.getInvoiceChargeItemList().get(j);
				InvoiceChargeItemResponse invoiceChargeItem = new InvoiceChargeItemResponse();
				invoiceChargeItem.setNo(invoiceChargeItemDto.getNo());
				invoiceChargeItem.setApprover(invoiceChargeItemDto.getApprover());
				invoiceChargeItem.setPoNo(invoiceChargeItemDto.getPoNo());
				invoiceChargeItem.setCode(invoiceChargeItemDto.getCode());
				invoiceChargeItem.setDescription(invoiceChargeItemDto.getDescription());
				invoiceChargeItem.setPeriodFrom(invoiceChargeItemDto.getPeriodFrom());
				invoiceChargeItem.setPeriodTo(invoiceChargeItemDto.getPeriodTo());
				invoiceChargeItem.setChargeAmount(invoiceChargeItemDto.getChargeAmount());
				invoiceChargeItem.setChargeAmountUSD(invoiceChargeItemDto.getChargeAmountUSD());
				invoiceChargeItem.setPaidAmount(invoiceChargeItemDto.getPaidAmount());
				invoiceChargeItem.setPaidAmountUSD(invoiceChargeItemDto.getPaidAmountUSD());
				invoiceChargeItem.setWithholdAmount(invoiceChargeItemDto.getWithholdAmount());
				invoiceChargeItem.setWithholdAmountUSD(invoiceChargeItemDto.getWithholdAmountUSD());
				invoiceChargeItem.setCnOffsetAmount(invoiceChargeItemDto.getCnOffsetAmount());
				invoiceChargeItem.setCnOffsetAmountUSD(invoiceChargeItemDto.getCnOffsetAmountUSD());
				invoiceChargeItem.setPaymentAmount(invoiceChargeItemDto.getPaymentAmount());
				invoiceChargeItem.setPaymentAmountUSD(invoiceChargeItemDto.getPaymentAmountUSD());
				invoiceChargeItem.setStatus(invoiceChargeItemDto.getStatus());
				invoiceChargeItem.setVoDMNo(invoiceChargeItemDto.getVoDMNo());

				invoiceChargeItemList.add(invoiceChargeItem);
			}
			invoice.setInvoiceChargeItemList(invoiceChargeItemList);

			List<InvoiceCreditNoteResponse> invoiceCreditNoteList = new ArrayList<InvoiceCreditNoteResponse>();
			for (int j = 0; j < dto.getInvoiceCreditNoteList().size(); j++) {
				InvoiceCreditNote invoiceCreditNoteDto = dto.getInvoiceCreditNoteList().get(j);
				InvoiceCreditNoteResponse invoiceCreditNote = new InvoiceCreditNoteResponse();
				invoiceCreditNote.setNo(invoiceCreditNoteDto.getNo());
				invoiceCreditNote.setDescription(invoiceCreditNoteDto.getDescription());
				invoiceCreditNote.setPeriodFrom(invoiceCreditNoteDto.getPeriodFrom());
				invoiceCreditNote.setPeriodTo(invoiceCreditNoteDto.getPeriodTo());
				invoiceCreditNote.setCreditAmount(invoiceCreditNoteDto.getCreditAmount());
				invoiceCreditNote.setCreditAmountUSD(invoiceCreditNoteDto.getCreditAmountUSD());
				invoiceCreditNote.setForTotalCreditAmount(invoiceCreditNoteDto.getForTotalCreditAmount());
				invoiceCreditNote.setForTotalCreditAmountUSD(invoiceCreditNoteDto.getForTotalCreditAmountUSD());
				invoiceCreditNote.setStatus(invoiceCreditNoteDto.getStatus());
				invoiceCreditNote.setdBNo(invoiceCreditNoteDto.getdBNo());
				invoiceCreditNote.setCreditType(invoiceCreditNoteDto.getCreditType());
				invoiceCreditNote.setAppliedAmount(invoiceCreditNoteDto.getAppliedAmount());
				invoiceCreditNote.setAppliedAmountUSD(invoiceCreditNoteDto.getAppliedAmountUSD());
				invoiceCreditNote.setForTotalAppliedAmount(invoiceCreditNoteDto.getForTotalAppliedAmount());
				invoiceCreditNote.setForTotalAppliedAmountUSD(invoiceCreditNoteDto.getForTotalAppliedAmountUSD());
				invoiceCreditNote.setOriginalIsId(invoiceCreditNoteDto.getOriginalIsId());
				invoiceCreditNote.setOriginalInvoiceNo(invoiceCreditNoteDto.getOriginalInvoiceNo());
				invoiceCreditNote.setOriginalItemNo(invoiceCreditNoteDto.getOriginalInvoiceNo());
				invoiceCreditNote.setOriginalItemStatus(invoiceCreditNoteDto.getOriginalItemStatus());
				invoiceCreditNote.setOriginalCostItemId(invoiceCreditNoteDto.getOriginalCostItemId());
				invoiceCreditNote.setVoNo(invoiceCreditNoteDto.getVoNo());
				invoiceCreditNote.setDISBNo(invoiceCreditNoteDto.getDISBNo());

				invoiceCreditNoteList.add(invoiceCreditNote);
			}
			invoice.setInvoiceCreditNoteList(invoiceCreditNoteList);

			List<InvoicePaymentHistoryResponse> invoicePaymentHistoryList = new ArrayList<InvoicePaymentHistoryResponse>();
			for (int j = 0; j < dto.getInvoicePaymentHistoryList().size(); j++) {
				InvoicePaymentHistory invoicePaymentHistoryDto = dto.getInvoicePaymentHistoryList().get(j);
				InvoicePaymentHistoryResponse invoicePaymentHistory = new InvoicePaymentHistoryResponse();
				invoicePaymentHistory.setNo1(invoicePaymentHistoryDto.getNo1());
				invoicePaymentHistory.setCurrency1(invoicePaymentHistoryDto.getCurrency1());
				invoicePaymentHistory.setAmount1(invoicePaymentHistoryDto.getAmount1());
				invoicePaymentHistory.setNo2(invoicePaymentHistoryDto.getNo2());
				invoicePaymentHistory.setCurrency2(invoicePaymentHistoryDto.getCurrency2());
				invoicePaymentHistory.setAmount2(invoicePaymentHistoryDto.getAmount2());
				invoicePaymentHistory.setType(invoicePaymentHistoryDto.getType());
				invoicePaymentHistory.setDate(invoicePaymentHistoryDto.getDate());
				invoicePaymentHistory.setReferenceNo(invoicePaymentHistoryDto.getReferenceNo());
				invoicePaymentHistory.setBankReference(invoicePaymentHistoryDto.getBankReference());
				invoicePaymentHistory.setNo3(invoicePaymentHistoryDto.getNo3());
				invoicePaymentHistory.setCurrency3(invoicePaymentHistoryDto.getCurrency3());
				invoicePaymentHistory.setAmount3(invoicePaymentHistoryDto.getAmount3());
				invoicePaymentHistory.setCurrencyAmount3(invoicePaymentHistoryDto.getCurrencyAmount3());

				invoicePaymentHistoryList.add(invoicePaymentHistory);
			}
			invoice.setInvoicePaymentHistoryList(invoicePaymentHistoryList);

			List<InvoiceEventLogResponse> invoiceEventLogList = new ArrayList<InvoiceEventLogResponse>();
			for (int j = 0; j < dto.getInvoiceEventLogList().size(); j++) {
				InvoiceEventLog invoiceEventLogDto = dto.getInvoiceEventLogList().get(j);
				InvoiceEventLogResponse invoiceEventLog = new InvoiceEventLogResponse();
				invoiceEventLog.setNo(invoiceEventLogDto.getNo());
				invoiceEventLog.setType(invoiceEventLogDto.getType());
				invoiceEventLog.setDetails(invoiceEventLogDto.getDetails());
				invoiceEventLog.setFileAttachment(invoiceEventLogDto.getFileAttachment());
				invoiceEventLog.setEmailTo(invoiceEventLogDto.getEmailTo());
				invoiceEventLog.setCreateDate(invoiceEventLogDto.getCreateDate());
				invoiceEventLog.setCreateUser(invoiceEventLogDto.getCreateUser());

				invoiceEventLogList.add(invoiceEventLog);
			}
			invoice.setInvoiceEventLogList(invoiceEventLogList);

			List<InvoiceLinkedCreditNoteResponse> invoiceLinkedCreditNoteList = new ArrayList<InvoiceLinkedCreditNoteResponse>();
			for (int j = 0; j < dto.getInvoiceLinkedCreditNoteList().size(); j++) {
				InvoiceLinkedCreditNote invoiceLinkedCreditNoteDto = dto.getInvoiceLinkedCreditNoteList().get(j);
				InvoiceLinkedCreditNoteResponse invoiceLinkedCreditNote = new InvoiceLinkedCreditNoteResponse();
				invoiceLinkedCreditNote.setCreditType(invoiceLinkedCreditNoteDto.getCreditType());
				invoiceLinkedCreditNote.setIsId(invoiceLinkedCreditNoteDto.getIsId());
				invoiceLinkedCreditNote.setInvoiceNo(invoiceLinkedCreditNoteDto.getInvoiceNo());
				invoiceLinkedCreditNote.setItemDescription(invoiceLinkedCreditNoteDto.getItemDescription());
				invoiceLinkedCreditNote.setCurrency(invoiceLinkedCreditNoteDto.getCurrency());
				invoiceLinkedCreditNote.setCreditAmount(invoiceLinkedCreditNoteDto.getCreditAmount());
				invoiceLinkedCreditNote.setCreditAmountUSD(invoiceLinkedCreditNoteDto.getCreditAmountUSD());
				invoiceLinkedCreditNote.setStatus(invoiceLinkedCreditNoteDto.getStatus());
				invoiceLinkedCreditNote.setDbNo(invoiceLinkedCreditNoteDto.getDbNo());
				invoiceLinkedCreditNote.setOriginalIsId(invoiceLinkedCreditNoteDto.getOriginalIsId());

				invoiceLinkedCreditNoteList.add(invoiceLinkedCreditNote);
			}
			invoice.setInvoiceLinkedCreditNoteList(invoiceLinkedCreditNoteList);

			invoiceList.add(invoice);
		}
		response.setGeneratePDFList(invoiceList);
		return response;
		// byte[] bytes = null;
		// Map<String, Object> parameters = new HashMap<String, Object>();
		// InputStream inputStream = getClass().getResourceAsStream(REPORT_PATH
		// + "IS_GenPDF_Main.jasper");// jasper
		// parameters.put("SUBREPORT_DIR", SUB_REPORT_PATH);
		/*
		 * // use inputStream for package to jar // InputStream inputStream =
		 * getClass().getResourceAsStream(REPORT_PATH +
		 * "IS_GenPDF_Main.jrxml");//jrxml InputStream inputStream =
		 * getClass().getResourceAsStream(REPORT_PATH +
		 * "IS_GenPDF_Main.jasper");// jasper InputStream
		 * subInvoiceChargeItemStream = getClass()
		 * .getResourceAsStream(REPORT_PATH + "Invoice_Charge_Item.jasper");//
		 * Invoice_Charge_Item.jasper InputStream subInvoiceCreditNoteStream =
		 * getClass() .getResourceAsStream(REPORT_PATH +
		 * "Invoice_Credit_Note.jasper");// Invoice_Credit_Note.jasper
		 * InputStream subInvoiceLinkedCredit_NoteStream = getClass()
		 * .getResourceAsStream(REPORT_PATH +
		 * "Invoice_Linked_Credit_Note.jasper");//
		 * Invoice_Linked_Credit_Note.jasper InputStream
		 * subInvoicePaymentHistoryStream = getClass()
		 * .getResourceAsStream(REPORT_PATH +
		 * "Invoice_Payment_History.jasper");// Invoice_Payment_History.jasper
		 * InputStream subInvoiceEventLogStream =
		 * getClass().getResourceAsStream(REPORT_PATH +
		 * "Invoice_Event_Log.jasper");// Invoice_Event_Log.jasper
		 * parameters.put("SUBREPORT_INVOICE_CHARGE_ITEM_LIST",
		 * subInvoiceChargeItemStream);
		 * parameters.put("SUBREPORT_INVOICE_CREDIT_NOTE_LIST",
		 * subInvoiceCreditNoteStream);
		 * parameters.put("SUBREPORT_INVOICE_LINKED_CREDIT_NOTE_LIST",
		 * subInvoiceLinkedCredit_NoteStream);
		 * parameters.put("SUBREPORT_INVOICE_PAYMENT_HISTORY_LIST",
		 * subInvoicePaymentHistoryStream);
		 * parameters.put("SUBREPORT_INVOICE_EVENT_LOG_LIST",
		 * subInvoiceEventLogStream);
		 */
		// JRBeanCollectionDataSource dataSource = new
		// JRBeanCollectionDataSource(findReportDataForInvoicePDF(invoiceIds));

		// try {
		// /*
		// * For jrxml //get report file and then load into jasperDesign
		// * JasperDesign jasperDesign = JRXmlLoader.load(inputStream);
		// * //compile the jasperDesign JasperReport jasperReport =
		// * JasperCompileManager.compileReport(jasperDesign); //fill the
		// * ready report with data and parameter JasperPrint jasperPrint =
		// * JasperFillManager.fillReport(jasperReport, parameters,
		// * dataSource);
		// */
		// /*
		// * For jasper
		// */
		// // JasperReport jasperReport = (JasperReport)
		// // JRLoader.loadObject(inputStream);
		// JasperPrint jasperPrint = JasperFillManager.fillReport(inputStream,
		// parameters, dataSource);
		// // view the report using JasperViewer
		// // JasperViewer.viewReport(jasperPrint);
		// bytes = JasperExportManager.exportReportToPdf(jasperPrint);
		// } catch (JRException e) {
		// LOGGER.error("InvSettleServiceImpl.generateInvoicePDF error");
		// e.printStackTrace();
		// }
		// LOGGER.debug("InvSettleServiceImpl.generateInvoicePDF end");
		// return bytes;

	}

	@Transactional(rollbackFor = Exception.class)
	public RegisterInvoiceListResponse registerInvoices(RegisterInvoiceListRequest invoiceList, String username)
			throws InsightApplicationException {
		LOGGER.debug("InvSettleServiceImpl.registerInvoices begin");
		RegisterInvoiceListResponse registerInvoiceListResponse = new RegisterInvoiceListResponse();
		List<RegisterInvoiceResponse> registerInvoiceList = null;
		Date currentTime = new Date(System.currentTimeMillis());

		if (invoiceList != null && invoiceList.getRegisterInvoiceList() != null
				&& (invoiceList.getRegisterInvoiceList().size() > 0)) {
			registerInvoiceList = new ArrayList<RegisterInvoiceResponse>();
			for (RegisterInvoiceRequest registerInvoiceRequest : invoiceList.getRegisterInvoiceList()) {
				// 1. Insert data into table tblIsInvoice
				TblISInvoiceDTO tblISInvoiceDTO = new TblISInvoiceDTO();
				TblRegisteredCoDTO tblRegisteredCo = invoiceSettlementMapper
						.findTblRegisteredCoById(registerInvoiceRequest.getSignedCompanyId());
				tblISInvoiceDTO.setSignedco(tblRegisteredCo.getId());
				tblISInvoiceDTO.setChargecompname(tblRegisteredCo.getConame());
				tblISInvoiceDTO.setVendorcode(registerInvoiceRequest.getVendorCode());
				tblISInvoiceDTO.setInvoicenum(registerInvoiceRequest.getInvoiceNumber());
				tblISInvoiceDTO.setNormalizedinvoicenum("");
				tblISInvoiceDTO.setReceivedate(registerInvoiceRequest.getInvoiceReceiveDate());
				tblISInvoiceDTO.setInvoicedate(registerInvoiceRequest.getInvoiceDate());
				tblISInvoiceDTO.setDuedate(registerInvoiceRequest.getPaymentDueDate());
				tblISInvoiceDTO.setCurrency(registerInvoiceRequest.getCurrency());
				tblISInvoiceDTO.setInvoiceamount(registerInvoiceRequest.getInvoiceAmt());
				tblISInvoiceDTO.setInvoicestatus("Saved");
				tblISInvoiceDTO.setInvcurrentstep(1);
				tblISInvoiceDTO.setNettingflag("NO");
				tblISInvoiceDTO.setCreatedate(currentTime);
				;
				tblISInvoiceDTO.setCreateuser(username);
				;
				tblISInvoiceDTO.setLastupddate(currentTime);
				tblISInvoiceDTO.setLastupduser(username);
				invoiceSettlementMapper.registerInvoice(tblISInvoiceDTO);
				LOGGER.debug("Insert data into table tblIsInvoice success!");
				// 2. Insert date into table tblPCTActFlow
				List<ForTblPCActFlowDTO> forTblPCActFlowList = invoiceSettlementMapper
						.findTblGenericCodeForInsertPCActFlow();
				LOGGER.debug("forTblPCActFlowList size: " + forTblPCActFlowList.size());
				for (ForTblPCActFlowDTO forTblPCActFlowDTO : forTblPCActFlowList) {
					if (forTblPCActFlowDTO.getRoleName() != null) { // Column
						// 'Role'
						// cannot be
						// null in
						// tblPCActFlow
						TblPCActFlowDTO tblPCActFlow = new TblPCActFlowDTO();
						tblPCActFlow.setLevelInd("IS");
						tblPCActFlow.setReferenceID(tblISInvoiceDTO.getId());
						tblPCActFlow.setSequence(forTblPCActFlowDTO.getSequence());
						if (0 == forTblPCActFlowDTO.getSequence()) {
							tblPCActFlow.setActionUser(username);
						} else {
							tblPCActFlow.setActionUser("");
						}
						tblPCActFlow.setRole(forTblPCActFlowDTO.getRoleName());
						tblPCActFlow.setStatusName(forTblPCActFlowDTO.getStatus());
						invoiceSettlementMapper.inserTblPCActFlow(tblPCActFlow);
						LOGGER.debug("insert tblPCActFlow success");
					}
				}
				// 3. Save uploaded file content on server
				if (registerInvoiceRequest.getFile() != null && registerInvoiceRequest.getFileName() != null) {
					String realAttachmentDir = insightPropertiesUtil.getEventLogImageFileDestPath();
					try {
						InvSettlementUtil.saveFile(registerInvoiceRequest.getFile(), realAttachmentDir,
								registerInvoiceRequest.getFileName());
						LOGGER.debug("Save uploaded file content on server success");
					} catch (Exception e) {
						LOGGER.error("InvSettleServiceImpl.registerInvoices ISUtils.saveFile Exception");
					}
				}

				// 4. Insert date into table tblPCEventLog
				/*
				 * TblPCEventLogDTO tblPCEventLogDTO = new TblPCEventLogDTO();
				 * tblPCEventLogDTO.setLevelInd("ISInv");
				 * tblPCEventLogDTO.setReferenceID(tblISInvoiceDTO.getId());
				 * tblPCEventLogDTO.setLogUser(username);
				 * tblPCEventLogDTO.setDocType("INVOICE");
				 * tblPCEventLogDTO.setDescription("'Scanned invoice image");
				 * tblPCEventLogDTO.setId(id);
				 * invoiceSettlementMapper.updateTblPCEventLogForInsertISInvoice
				 * (tblPCEventLogDTO);
				 */
				// 5. Return newly added invoice id as response
				RegisterInvoiceResponse registerInvoiceResponse = new RegisterInvoiceResponse();
				registerInvoiceResponse.setId(tblISInvoiceDTO.getId());
				registerInvoiceResponse.setVendorCode(tblISInvoiceDTO.getVendorcode());
				registerInvoiceResponse.setInvoiceNumber(tblISInvoiceDTO.getInvoicenum());
				registerInvoiceList.add(registerInvoiceResponse);
			}
		}
		registerInvoiceListResponse.setRegisterInvoiceList(registerInvoiceList);
		LOGGER.debug("InvSettleServiceImpl.registerInvoices end");
		return registerInvoiceListResponse;
	}

	public CostItemReceivingListResponse getCostItemReceivingList(Integer costItemId, Integer offset,
			Integer limit, String sortBy, String sortSequence, Boolean allData) throws InsightApplicationException {

		LOGGER.debug("InvSettleServiceImpl.getCostItemReceivingList begin");

		List<CostItemReceivingResponse> costItemReceivingList = new ArrayList<CostItemReceivingResponse>();
		CostItemReceivingListResponse costItemReceivingListResponse = new CostItemReceivingListResponse();

		CostItemReceivingResponse response = null;
		Integer totalCount = invoiceSettlementMapper.getCostItemReceivingTotalCount(costItemId);

		if (costItemId != null) {

			List<CostItemReceivingDTO> costItemReceivingDTOList = invoiceSettlementMapper
					.getCostItemReceivingList(costItemId, offset, limit, sortBy, sortSequence, allData);

			for (CostItemReceivingDTO dto : costItemReceivingDTOList) {
				response = new CostItemReceivingResponse();

				response.setCiMatchReceiptID(dto.getId());
				response.setCiMatchID(dto.getCiMatchID());
				response.setReceiptID(dto.getReceiptID());
				response.setPayQuantity(InvSettlementUtil.bigdecimalNullToZero(dto.getPaQuantity()));
				response.setCreateDate(dto.getCreateDate());
				response.setCreateUser(getUserFullName(dto.getCreateUser()));
				response.setLastUpdateDate(dto.getLastUpdDate());
				response.setLastUpdateUser(getUserFullName(dto.getLastUpdUser()));
				response.setCostItemID(dto.getCostItemID());
				response.setReceiveDate(dto.getReceiveDate());
				response.setQuantity(InvSettlementUtil.bigdecimalNullToZero(dto.getReQuantity()));
				response.setConfirmDate(dto.getConfirmDate());
				response.setDateFrom(dto.getReDateFrom());
				response.setDateTo(dto.getReDateTo());
				response.setConfirmFlag(dto.getConfirmFlag());
				response.setHandshakeFlag(dto.getHandshakeFlag());
				response.setEpicorReceiptID(dto.getEpicorReceiptID());
				response.setSettledQuantity(InvSettlementUtil.bigdecimalNullToZero(dto.getSeQuantity()));

				BigDecimal seQuantity = response.getSettledQuantity().subtract(response.getPayQuantity());
				BigDecimal seRemainingQuantity = response.getQuantity().subtract(seQuantity);
				if (seRemainingQuantity.compareTo(new BigDecimal(0)) < 0) {
					seRemainingQuantity = new BigDecimal(0);
				}

				if (seQuantity.compareTo(new BigDecimal(0)) < 0) {
					seQuantity = new BigDecimal(0);
				}

				response.setSettledRemainingQuantity(seRemainingQuantity);
				response.setSettledQuantity(seQuantity);

				costItemReceivingList.add(response);
			}

			costItemReceivingListResponse.setCostItemReceivingList(costItemReceivingList);
		}
		LOGGER.debug("InvSettleServiceImpl.getCostItemReceivingList end");
		costItemReceivingListResponse.setOffset(offset);
		costItemReceivingListResponse.setLimit(limit);
		costItemReceivingListResponse.setCount(costItemReceivingList.size());
		costItemReceivingListResponse.setTotalCount(totalCount);
		return costItemReceivingListResponse;

	}

	// do not show confirm receive date if DateFrom is valid (i.e. not null and
	// >= 1900-01-01).
	private Timestamp returnConfirmDate(Timestamp dateFrom, Timestamp confirmDate) {
		Calendar compDate = Calendar.getInstance();
		compDate.set(1900, 1, 1);
		Timestamp ts = new Timestamp(compDate.getTimeInMillis());
		if (dateFrom != null && dateFrom.after(ts)) {
			return null;
		} else {
			return confirmDate;
		}

	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public GeneratePrResponse generatePR(Integer invoiceId, String username) throws InsightApplicationException {
		LOGGER.debug("InvSettleServiceImpl.generatePR begin");

		SimpleDateFormat sy = new SimpleDateFormat("yyyy");
		SimpleDateFormat sm = new SimpleDateFormat("MM");
		String levelInd = "PRReq";
		Timestamp currentTime = new Timestamp(System.currentTimeMillis());
		String yearStr = sy.format(currentTime);
		String monthStr = sm.format(currentTime);

		GeneratePrResponse response = new GeneratePrResponse();

		InvoiceHeaderDTO invoiceHeader = invoiceSettlementMapper.findInvoiceHeader(invoiceId);
		List<String> requesterList = invoiceSettlementMapper.findInvLineDetailRequesterList(invoiceId);
		// loop for requester
		List<Integer> headerIdList = new ArrayList<Integer>();
		if (invoiceHeader != null && requesterList != null) {
			for (String requester : requesterList) {
				TblPCReqHeaderDTO tblPCReqHeader = new TblPCReqHeaderDTO();
				tblPCReqHeader.setSignedCo(invoiceHeader.getSignedCo());
				tblPCReqHeader.setVendorCode(invoiceHeader.getVendorCode());
				tblPCReqHeader.setCurrency(invoiceHeader.getCurrency());

				tblPCReqHeader.setpOFlag(0);
				tblPCReqHeader.setUrgentFlag(1);
				tblPCReqHeader.setCurrentStep(1);

				tblPCReqHeader.setCreateDate(currentTime);
				tblPCReqHeader.setCreateUser(username);
				tblPCReqHeader.setDescription("Post-transaction PR from " + InvSettlementUtil.getISId(invoiceId));
				tblPCReqHeader.setExRateUSD(invoiceSettlementMapper.getRateByCurrency(invoiceHeader.getCurrency()));

				tblPCReqHeader.setLastUpdDate(currentTime);
				tblPCReqHeader.setLastUpdUser(username);

				tblPCReqHeader
						.setVendorType(invoiceSettlementMapper.getVendorTypeByCode(invoiceHeader.getVendorCode()));

				tblPCReqHeader.setCreateSource("IS");
				tblPCReqHeader.setAfterTheFactFlag(1);
				tblPCReqHeader.setSourceID(invoiceId);

				invoiceSettlementMapper.insertTblPCReqHeader(tblPCReqHeader);
				Integer tblPCReqHeaderId = tblPCReqHeader.getId();
				headerIdList.add(tblPCReqHeaderId);
				LOGGER.debug("tblPCReqHeaderId" + tblPCReqHeaderId);

				TblPCActFlowDTO tblPCActFlow1 = new TblPCActFlowDTO();
				tblPCActFlow1.setLevelInd(levelInd);
				tblPCActFlow1.setReferenceID(tblPCReqHeaderId);
				tblPCActFlow1.setSequence(1);
				tblPCActFlow1.setRole("Requester");
				tblPCActFlow1.setActionUser(requester);
				tblPCActFlow1.setStatusName("Saved");
				invoiceSettlementMapper.inserTblPCActFlow(tblPCActFlow1);
				LOGGER.debug("tblPCActFlow1");

				TblPCActFlowDTO tblPCActFlow2 = new TblPCActFlowDTO();
				tblPCActFlow2.setLevelInd(levelInd);
				tblPCActFlow2.setReferenceID(tblPCReqHeaderId);
				tblPCActFlow2.setSequence(2);
				tblPCActFlow2.setRole("Buyer");
				tblPCActFlow2.setActionUser(username);
				tblPCActFlow2.setStatusName("Awaiting Verification");
				invoiceSettlementMapper.inserTblPCActFlow(tblPCActFlow2);
				LOGGER.debug("tblPCActFlow2");

				TblPCActFlowDTO tblPCActFlow3 = new TblPCActFlowDTO();
				tblPCActFlow3.setLevelInd(levelInd);
				tblPCActFlow3.setReferenceID(tblPCReqHeaderId);
				tblPCActFlow3.setSequence(3);
				tblPCActFlow3.setRole("Approver");
				tblPCActFlow3.setActionUser("");
				tblPCActFlow3.setStatusName("Awaiting Approval");
				invoiceSettlementMapper.inserTblPCActFlow(tblPCActFlow3);
				LOGGER.debug("tblPCActFlow3");

				TblPCActFlowDTO tblPCActFlow4 = new TblPCActFlowDTO();
				tblPCActFlow4.setLevelInd(levelInd);
				tblPCActFlow4.setReferenceID(tblPCReqHeaderId);
				tblPCActFlow4.setSequence(4);
				tblPCActFlow4.setRole("Buyer");
				tblPCActFlow4.setActionUser(username);
				tblPCActFlow4.setStatusName("Awaiting Processing");
				invoiceSettlementMapper.inserTblPCActFlow(tblPCActFlow4);
				LOGGER.debug("tblPCActFlow4");

				TblPCActFlowDTO tblPCActFlow5 = new TblPCActFlowDTO();
				tblPCActFlow5.setLevelInd(levelInd);
				tblPCActFlow5.setReferenceID(tblPCReqHeaderId);
				tblPCActFlow5.setSequence(5);
				tblPCActFlow5.setRole("");
				tblPCActFlow5.setActionUser("");
				tblPCActFlow5.setStatusName("Processed");
				invoiceSettlementMapper.inserTblPCActFlow(tblPCActFlow5);
				LOGGER.debug("tblPCActFlow5");

				TblPCActFlowDTO tblPCActFlow6 = new TblPCActFlowDTO();
				tblPCActFlow6.setLevelInd(levelInd);
				tblPCActFlow6.setReferenceID(tblPCReqHeaderId);
				tblPCActFlow6.setSequence(6);
				tblPCActFlow6.setRole("Buyer2");
				tblPCActFlow6.setActionUser("");
				tblPCActFlow6.setStatusName("Awaiting 2nd Processor Verification");
				invoiceSettlementMapper.inserTblPCActFlow(tblPCActFlow6);
				LOGGER.debug("tblPCActFlow6");

				TblPCEventLogDTO tblPCEventLog = new TblPCEventLogDTO();
				tblPCEventLog.setLevelInd("ReqHeader");
				tblPCEventLog.setReferenceID(tblPCReqHeaderId);
				tblPCEventLog.setLogDate(currentTime);
				tblPCEventLog.setLogUser(username);
				tblPCEventLog.setDocType("STATUS");
				tblPCEventLog.setAction("Save");
				tblPCEventLog.setDescription("Newly Create");
				tblPCEventLog.setAttachment(null);
				invoiceSettlementMapper.insertTblPCEventLog(tblPCEventLog);
				LOGGER.debug("insertTblPCEventLog");

				// iSUtil.getImagePath();
				String attachmentDir = "uploadDoc" + File.separator + yearStr + File.separator + monthStr;
				LOGGER.debug("attachmentDir : " + attachmentDir);
				Map<String, Object> insertTblPCEventLogForImageMap = new HashMap<String, Object>();
				insertTblPCEventLogForImageMap.put("referenceID", tblPCReqHeaderId);
				insertTblPCEventLogForImageMap.put("currenDate", currentTime);
				insertTblPCEventLogForImageMap.put("user", username);
				insertTblPCEventLogForImageMap.put("description", "Scanned invoice image copied from " + invoiceId);
				insertTblPCEventLogForImageMap.put("attachmentDir", attachmentDir);
				insertTblPCEventLogForImageMap.put("invoiceId", invoiceId);
				invoiceSettlementMapper.insertTblPCEventLogForImage(insertTblPCEventLogForImageMap);

				try {
					// copy IS File To PR;
					String realAttachmentDir = insightPropertiesUtil.getEventLogImageFileDestPath();
					realAttachmentDir = realAttachmentDir + File.separator + yearStr + File.separator + monthStr;
					if (InvSettlementUtil.createDir(realAttachmentDir)) {
						copyISFileToPR(invoiceId, realAttachmentDir); // copy
																		// file
						// need to
						// Test(path)
					}
				} catch (Exception ex) {
					Object[] arguments = { requester };
					throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
							messageSource.getMessage("IS.IS.E0505", arguments, null));
				}

				List<InvLineDetailDTO> invLineDetailList = invoiceSettlementMapper.findInvLineDetailList(invoiceId,
						requester);

				int lineNum = 1;
				for (InvLineDetailDTO invLineDetailDTO : invLineDetailList) {
					TblPCReqDetailDTO tblPCReqDetail = new TblPCReqDetailDTO();
					BigDecimal unitCost = invLineDetailDTO.getInvAmount();
					BigDecimal quantity;
					if (invLineDetailDTO.getChargeQty() != null
							&& invLineDetailDTO.getChargeQty().compareTo(new BigDecimal(1)) > 0) {
						quantity = invLineDetailDTO.getChargeQty();
					} else {
						quantity = new BigDecimal(1);
					}
					tblPCReqDetail.setReqID(tblPCReqHeaderId);
					tblPCReqDetail.setLineNum(lineNum);
					tblPCReqDetail.setDescription(invLineDetailDTO.getDescription());
					tblPCReqDetail.setUnitCost(unitCost);
					tblPCReqDetail.setQuantity(quantity);
					tblPCReqDetail.setStartDate(invLineDetailDTO.getPeriodFrom());
					tblPCReqDetail.setEndDate(invLineDetailDTO.getPeriodTo());
					tblPCReqDetail.setVendorDate(currentTime);
					invoiceSettlementMapper.insertTblPCReqDetail(tblPCReqDetail);
					Map<String, Object> updateTblISInvLinePRLineMap = new HashMap<String, Object>();
					LOGGER.debug("debug generate pr ");
					LOGGER.debug(Integer.toString(tblPCReqDetail.getId()));
					LOGGER.debug(Integer.toString(invLineDetailDTO.getId()));

					updateTblISInvLinePRLineMap.put("pRLineID", tblPCReqDetail.getId());
					updateTblISInvLinePRLineMap.put("id", invLineDetailDTO.getId());
					invoiceSettlementMapper.updateTblISInvLinePRLineIDByID(updateTblISInvLinePRLineMap);
					lineNum++;
				}

				try {
					sendEmailPRSaved(tblPCReqHeaderId, username); // send email
																	// need
					// to Test
				} catch (Exception ex) {
					LOGGER.error("Exception thrown when sending PR email", ex);
					// throw new
					// InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					// "Fail to send email when pr requester is " + requester
					// +".");
					response.setSendEmailResult(false);
				}

			}
		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0506", null, null));
		}
		LOGGER.debug("InvSettleServiceImpl.generatePR end");
		// GeneratePrResponse response = new GeneratePrResponse();
		response.setPrLineIdList(headerIdList);
		return response;
	}

	public void copyISFileToPR(Integer invoiceId, String realAttachmentDir) {
		LOGGER.debug("InvSettleServiceImpl.copyISFileToPR start");
		List<String> attachmentList = invoiceSettlementMapper.findAttachmentByReferenceID(invoiceId);
		for (String attachment : attachmentList) {
			String target = attachment.substring(8);
			File source = new File(
					insightPropertiesUtil.getEventLogImageFileSourcePath() + File.separator + attachment);
			File dest = new File(realAttachmentDir + File.separator + target);
			try {
				InvSettlementUtil.copyFiles(source, dest);
			} catch (IOException e) {
				LOGGER.error("InvSettleServiceImpl.copyISFileToPR copyFiles exception!!!");
			}
		}
		LOGGER.debug("InvSettleServiceImpl.copyISFileToPR end");
	}

	@Override
	public LineItemStatusListResponse getInvoiceLineItemStatus(Integer invoiceId) throws InsightApplicationException {
		LOGGER.debug("InvSettleServiceImpl.getInvoiceLineItemStatus begin");
		LineItemStatusListResponse response = new LineItemStatusListResponse();
		List<LineItemStatusResponse> lineItemStatusList = new ArrayList<LineItemStatusResponse>();
		List<InvoiceLineItemStatusDTO> invoiceLineItemStatusList = invoiceSettlementMapper
				.getInvoiceLineItemStatus(invoiceId);
		if (invoiceLineItemStatusList != null && invoiceLineItemStatusList.size() > 0) {
			List<String> statusArray = new ArrayList<String>();
			for (InvoiceLineItemStatusDTO lineItemStatusDTO : invoiceLineItemStatusList) {
				String lineStatus = lineItemStatusDTO.getLineStatus();
				lineStatus = nullToEmptyString(lineStatus);
				lineStatus = lineStatus.trim();
				LineItemStatusResponse lineItemStatus = new LineItemStatusResponse();
				lineItemStatus.setStatus(lineStatus);
				lineItemStatus.setCurrentStep(lineItemStatusDTO.getCurrentStep());
				String statusDesc = getStatusDescBySeq(lineItemStatusDTO.getCurrentStep());
				statusDesc = nullToEmptyString(statusDesc);
				if (!lineStatus.equals("")) {
					lineItemStatus.setLineStatus(statusDesc + "(" + lineStatus + ")");
				} else {
					lineItemStatus.setLineStatus(statusDesc);
				}
				if (!statusArray.contains(lineItemStatus.getLineStatus())
						&& !lineItemStatus.getLineStatus().equals("")) {
					lineItemStatusList.add(lineItemStatus);
					statusArray.add(lineItemStatus.getLineStatus());
				}
			}
		}
		response.setLineItemStatusList(lineItemStatusList);
		LOGGER.debug("InvSettleServiceImpl.getInvoiceLineItemStatus end");
		return response;

	}

	@Override
	public void validateInvoiceSubmit(Integer invoiceId, String invoiceStatus, String vendorCode, String invoiceNum,
			List<ValidateInvoiceSubmitDTO> dtoList, Boolean documentChecking) throws InsightApplicationException {

		Boolean error = false;

		String updateInvSts = invoiceSettlementMapper.getInvSts(invoiceId);

		LOGGER.debug("updateInvSts : " + updateInvSts);
		LOGGER.debug("invoiceStatus : " + invoiceStatus);

		if (!invoiceStatus.equals(updateInvSts)) {
			LOGGER.debug("Invoice Status not equal");
			error = true;
		}
		InvoiceLineItemStatusDTO requestDto = new InvoiceLineItemStatusDTO();
		InvoiceLineItemStatusDTO lineItemStatusDto = new InvoiceLineItemStatusDTO();

		for (ValidateInvoiceSubmitDTO dto : dtoList) {

			requestDto.setCurrentStep(dto.getLineItemCurStep());
			requestDto.setLineStatus(dto.getLineItemStatus());
			lineItemStatusDto = invoiceSettlementMapper.getInvLineStatus(dto.getLineItemId());

			LOGGER.debug("requestDto : " + requestDto.toString());
			LOGGER.debug("lineItemStatusDto : " + lineItemStatusDto.toString());

			if (!requestDto.equals(lineItemStatusDto)) {
				LOGGER.debug("line item startus not equal");
				error = true;
			}

		}

		if (error == true) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0507", null, null));

		}
		String invNumClean = invoiceNum.replaceAll("/[^A-Za-z0-9]/", "").toUpperCase();
		Integer groupId = invoiceSettlementMapper.getGroupId(vendorCode);
		List<String> vendorCodeList = new ArrayList<String>();
		if (groupId == null) {
			vendorCodeList.add(vendorCode);
		} else {
			vendorCodeList = invoiceSettlementMapper.getEpicorCode(groupId);
		}
		// Hashtable<Object, Object> invLineItemStsTable = new Hashtable<Object,
		// Object>();
		CheckDupInvNumDTO checkDupInvNumInISOLD = invoiceSettlementMapper.checkDupInvNumInISOLD(invNumClean, vendorCode,
				invoiceNum);

		if (checkDupInvNumInISOLD != null) {
			Object[] arguments = { invoiceNum };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0508", arguments, null));
		}
		CheckDupInvNumDTO checkDupInvNumInIS = invoiceSettlementMapper.checkDupInvNumInIS(invNumClean, vendorCode,
				invoiceNum, invoiceId);
		if (checkDupInvNumInIS != null) {
			Object[] arguments = { invoiceNum, checkDupInvNumInIS.getId(), checkDupInvNumInIS.getVendorCode(),
					checkDupInvNumInIS.getSignedCo() };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0509", arguments, null));
		}
		CheckDupInvNumDTO checkDupNormInvNumInISOLD = invoiceSettlementMapper.checkDupNormInvNumInISOLD(invNumClean,
				vendorCodeList);
		if (checkDupNormInvNumInISOLD != null) {
			Object[] arguments = { invNumClean };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_WARNING,
					messageSource.getMessage("IS.IS.W0501", arguments, null));
		}

		CheckDupInvNumDTO checkDupNormInvNumInIS = invoiceSettlementMapper.checkDupNormInvNumInIS(invNumClean,
				vendorCodeList, invoiceId);
		if (checkDupNormInvNumInIS != null) {
			Object[] arguments = { invNumClean, checkDupNormInvNumInIS.getId(), checkDupNormInvNumInIS.getVendorCode(),
					checkDupNormInvNumInIS.getSignedCo() };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_WARNING,
					messageSource.getMessage("IS.IS.W0502", arguments, null));
		}

		if (documentChecking == true) {
			List<CommonEventLogDTO> logDTOList = invoiceSettlementMapper.getCommonEventLogList(invoiceId, null, "ISInv",
					0, 0, InvSettleConstants.SASEARCH_SORTBY_DEFAULT, null, true);

			Boolean validDocument = false;
			for (CommonEventLogDTO dto : logDTOList) {
				if (dto.getDocType().equals("INVOICE")) {
					if (dto.getAttachment() != null) {
						validDocument = true;
						break;
					}
				}
			}
			if (validDocument == false) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0510", null, null));
			}
		}

	}

	public void sendEmailPRSaved(int tblPCReqHeaderId, String userName) throws InsightApplicationException {
		LOGGER.debug("InvSettleServiceImpl.sendEmailPRSaved start");

		TblPCReqHeaderDTO reqInfo = invoiceSettlementMapper.findTblPCReqHeaderById(tblPCReqHeaderId);
		String levelInd = "PRReq";
		List<TblPCActFlowDTO> role = invoiceSettlementMapper.getActFlow(levelInd, tblPCReqHeaderId);
		String urgentFlag = "";
		if (reqInfo.getUrgentFlag() > 0) {
			if (1 == reqInfo.getUrgentFlag()) {
				urgentFlag = "(URGENT)";
			}
			if (2 == reqInfo.getUrgentFlag()) {
				urgentFlag = "(Fast Track)";
			}
		}
		String subject = "Post-transaction Purchase Request : " + tblPCReqHeaderId + urgentFlag;
		String toId = null;
		String toEmail = null;
		String ccEmail = null;
		String processor = null;
		String approver = null;
		for (TblPCActFlowDTO tblPCActFlow : role) {
			if (tblPCActFlow.getSequence() == 1) {
				toId = tblPCActFlow.getActionUser();

				toEmail = getEmail(toId);

			}
			if (tblPCActFlow.getSequence() == 2) {
				processor = tblPCActFlow.getActionUser();
			}
			if (tblPCActFlow.getSequence() == 3) {
				approver = tblPCActFlow.getActionUser();
			}
		}
		// List<String> ccEmailList =
		// invoiceSettlementMapper.findRecipientEmailsByLoginName(reqInfo.getCreateUser());

		EmailContent dto = new EmailContent();
		dto.setToEmail(toEmail);
		dto.setFromEmail(insightPropertiesUtil.getSmSenderEmail());

		dto.setSubject(subject);
		String content = "";

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tblPCReqHeaderId", tblPCReqHeaderId);
		params.put("userFullName", userName);
		params.put("requester", getUserFullName(toId));
		params.put("requestDate", reqInfo.getRequestdate());
		params.put("createDate", reqInfo.getCreateDate());
		params.put("signedCo", reqInfo.getSignedCo());
		params.put("costType", reqInfo.getCosttype());
		params.put("vendorCode", reqInfo.getVendorCode());
		params.put("description", reqInfo.getDescription());
		params.put("currency", reqInfo.getCurrency());
		params.put("totalAmt", reqInfo.getTotalamt());
		params.put("totalAmtUSD", reqInfo.getTotalamtUsd());
		params.put("pONum", reqInfo.getPonum());
		params.put("processor", getUserFullName(processor));
		params.put("approver", getUserFullName(approver));
		params.put("OldSmBasePath", insightPropertiesUtil.getOldSmBasePath());
		content = VelocityFormatter.mapString(params, "/com/pccw/insight/is/service/emailPRAssignToUser.vm");
		dto.setContent(content);

		sendEmail.send(userName, dto);// need to confirm the URL is pass
		// ???????????
		LOGGER.debug("InvSettleServiceImpl.sendEmailPRSaved end");
	}

	@Override
	public MatchedCostItemListResponse getCostItemList(Integer invoiceId, Integer invoiceLineItemId,
			Boolean invoicePrint, Integer offset, Integer limit, String sortBy, String sortSequence, Boolean allData)
			throws InsightApplicationException {
		LOGGER.debug("InvSettleServiceImpl.getCostItemList begin");
		LOGGER.debug("invoiceId " + invoiceId);
		LOGGER.debug("invoiceLineItemId " + invoiceLineItemId);
		LOGGER.debug("invoicePrint " + invoicePrint);
		if (invoiceId == null || invoiceLineItemId == null) {
			return null;
		}
		MatchedCostItemListResponse response = new MatchedCostItemListResponse();
		List<CostItemResponse> costItemResponseList = new ArrayList<CostItemResponse>();
		CostItemResponse costItem = null;
		Integer nextpaymentseq = null;
		InvoiceHeaderDTO invoiceHeader = invoiceSettlementMapper.findInvoiceHeader(invoiceId);

		if (invoiceHeader != null) {
			Integer currentstep = invoiceHeader.getInvcurrentstep();
			if (currentstep.compareTo(13) != 0) {
				nextpaymentseq = invoiceHeader.getNextpaymentseq();
			}
		}
		LOGGER.debug("invoiceId " + invoiceId);
		LOGGER.debug("invoiceLineItemId " + invoiceLineItemId);
		LOGGER.debug("invoicePrint " + invoicePrint);
		List<Integer> invoiceLineItemIdList = new ArrayList<Integer>();
		invoiceLineItemIdList.add(invoiceLineItemId);
		List<CostItemDTO> costItemList = invoiceSettlementMapper.getMatchedCostItems(invoiceLineItemIdList,
				invoicePrint, nextpaymentseq, offset, limit, sortBy, sortSequence, allData);
		Integer totalCount = invoiceSettlementMapper.getMatchedCostItemTotalCount(invoiceLineItemId, invoicePrint,
				nextpaymentseq);
		for (CostItemDTO costItemDTO : costItemList) {
			costItem = new CostItemResponse();
			costItem.setCostItemID(costItemDTO.getCostItemID());
			costItem.setCostType(costItemDTO.getCostType());
			costItem.setCreateDate(costItemDTO.getCreateDate());
			costItem.setCreateUser(getUserFullName(costItemDTO.getCreateUser()));
			costItem.setCostItemMatchingId(costItemDTO.getId());
			costItem.setLastUpdDate(costItemDTO.getLastUpdDate());
			costItem.setLastUpdUser(getUserFullName(costItemDTO.getLastUpdUser()));
			costItem.setOrAmount(costItemDTO.getOrAmount());
			costItem.setOrAmountUSD(costItemDTO.getOrAmountUSD());
			costItem.setOrCurrency(costItemDTO.getOrCurrency());
			costItem.setOrQuantity(costItemDTO.getOrQuantity());
			costItem.setOrUnitPrice(costItemDTO.getOrUnitPrice());
			costItem.setVendorRefNo(costItemDTO.getVendorRefNo());
			costItem.setVendorCircuitID(costItemDTO.getVendorCircuitID());
			costItem.setReQuantity(costItemDTO.getReQuantity());
			costItem.setReAmountUSD(costItemDTO.getReAmountUSD());
			costItem.setReAmount(costItemDTO.getReAmount());
			costItem.setpONumber(costItemDTO.getPoNumber());
			costItem.setpOLineNum(costItemDTO.getPoLineNum() != null ? costItemDTO.getPoLineNum() : 0);
			costItem.setPaQuantity(costItemDTO.getPaQuantity());
			costItem.setPaAmountUSD(costItemDTO.getPaAmountUSD());
			costItem.setPaAmount(costItemDTO.getPaAmount());
			costItem.setGlCode(costItemDTO.getGlCode());

			LOGGER.debug("GlCode : " + costItemDTO.getGlCode());

			BigDecimal settledQuantity = invoiceSettlementMapper.getCostItemSettledQuantity(costItemDTO.getId(),
					costItemDTO.getCostItemID());
			settledQuantity = InvSettlementUtil.bigdecimalNullToZero(settledQuantity);
			LOGGER.debug("settledQuantity: " + settledQuantity);
			costItem.setSettledQuantity(settledQuantity);
			BigDecimal settledAmount = settledQuantity.multiply(costItemDTO.getOrUnitPrice());
			costItem.setSettledAmount(settledAmount);
			TblExchangeDTO exchangeToUSDDTO = invoiceSettlementMapper.getCurrencyExchange(costItemDTO.getOrCurrency(),
					"USD");// rate_to_usd
			costItem.setSettledAmountUSD(settledAmount.multiply(exchangeToUSDDTO.getRate()));
			costItem.setSignedCo(costItemDTO.getSignedCo());
			costItem.setVendorCode(costItemDTO.getVendorCode());

			costItemResponseList.add(costItem);

		}
		response.setOffset(offset);
		response.setLimit(limit);
		response.setCount(costItemResponseList.size());
		response.setTotalCount(totalCount);
		response.setCostItemList(costItemResponseList);

		LOGGER.debug("InvSettleServiceImpl.getCostItemList end");
		return response;
	}

	@Override
	public InvoiceLineItemResponse getInvoiceLineItem(Integer invoiceLineItemId) throws InsightApplicationException {
		LOGGER.debug("InvSettleServiceImpl.getInvoiceLineItem begin");
		InvoiceLineItemResponse response = new InvoiceLineItemResponse();
		if (invoiceLineItemId != null) {
			InvoiceLineItemDTO invoiceLineItemDTO = invoiceSettlementMapper.getInvoiceLineItem(invoiceLineItemId);
			if (invoiceLineItemDTO != null) {
				response.setChargeQty(invoiceLineItemDTO.getChargeQty());
				response.setcNOffSetAmount(invoiceLineItemDTO.getcNOffSetAmount());
				response.setCreateDate(invoiceLineItemDTO.getCreateDate());
				response.setCreateUser(getUserFullName(invoiceLineItemDTO.getCreateUser()));
				response.setCurrentStep(invoiceLineItemDTO.getCurrentStep());
				response.setDescription(invoiceLineItemDTO.getDescription());
				response.setDisputeAmount(invoiceLineItemDTO.getDisputeAmount());
				response.setgLCode(invoiceLineItemDTO.getgLCode());
				response.setId(invoiceLineItemDTO.getId());
				response.setInvAmount(invoiceLineItemDTO.getInvAmount());
				response.setInvoiceID(invoiceLineItemDTO.getInvoiceID());
				response.setInvoiceLine(invoiceLineItemDTO.getInvoiceLine());
				response.setItemTaxAmt(invoiceLineItemDTO.getItemTaxAmt());
				response.setItemTaxCode(invoiceLineItemDTO.getItemTaxCode());
				response.setLastUpdDate(invoiceLineItemDTO.getLastUpdDate());
				response.setLastUpdUser(getUserFullName(invoiceLineItemDTO.getLastUpdUser()));
				response.setLineStatus(invoiceLineItemDTO.getLineStatus());
				response.setPaymentFlag(invoiceLineItemDTO.getNettingFlag());
				response.setPeriodFrom(invoiceLineItemDTO.getPeriodFrom());
				response.setPeriodTo(invoiceLineItemDTO.getPeriodTo());
				response.setpONum(invoiceLineItemDTO.getpONum());
				response.setpRID(invoiceLineItemDTO.getpRID());
				response.setpRLineID(invoiceLineItemDTO.getpRLineID());
				response.setpRRequester(invoiceLineItemDTO.getpRRequester());
				response.setRecordType(invoiceLineItemDTO.getRecordType());
				response.setTaxFlag(invoiceLineItemDTO.getTaxFlag());
				response.setVendorRef(invoiceLineItemDTO.getVendorRef());
				response.setVoucherNo(invoiceLineItemDTO.getVoucherNo());
			}
		}
		LOGGER.debug("InvSettleServiceImpl.getInvoiceLineItem end");
		return response;

	}

	@Override
	public InvStatusListResponse getInvoiceStatus() throws InsightApplicationException {
		// System.out.println("InvStatusListImp");
		LOGGER.debug("InvStatusListImp");
		InvStatusListResponse response = new InvStatusListResponse();

		List<InvStatusResponse> statusList = new ArrayList<InvStatusResponse>();
		List<String> tmpStatusList = new ArrayList<String>();

		List<String> invStatusList = invStatusUtil.getInvStatusList();
		if (invStatusList != null && invStatusList.size() > 0) {
			LOGGER.debug("invStatusList singleton " + invStatusList.size());
			tmpStatusList = invStatusList;
		} else {
			// Query invoice status from database
			List<InvoiceStatusDTO> statusDTOList = invoiceSettlementMapper.getInvoiceStatus();

			if (statusDTOList != null) {
				LOGGER.debug("statusDTOList length : " + statusDTOList.size());
			

			for (int i = 0; i < statusDTOList.size(); i++) {
				tmpStatusList.add(statusDTOList.get(i).getStatus());
			}
			

			for (int j = 0; j < statusDTOList.size(); j++) {
				if (!InvSettleConstants.INV_STATUS_PRE_PROCESSED.equals(statusDTOList.get(j).getStatus())
						) {
					tmpStatusList.add(statusDTOList.get(j).getStatus() + " ("
							+ InvSettleConstants.INV_STATUS_SUFFIX_ON_HOLD + ")");
				}
			}

			}
			// Add "Cancelled","Disputed","Rejected" status

			String[] extraItems = { InvSettleConstants.INV_STATUS_CANCELLED, InvSettleConstants.INV_STATUS_DISPUTED,
					InvSettleConstants.INV_STATUS_REJECTED };

			for (int n = 0; n < extraItems.length; n++) {
				tmpStatusList.add(extraItems[n]);
			}
			invStatusUtil.setInvStatusList(tmpStatusList);
		}
		// Transform dto into response object

		for (int m = 0; m < tmpStatusList.size(); m++) {
			// rspObj-response objects in the response list
			InvStatusResponse rspObj = new InvStatusResponse();
			rspObj.setInvoiceStatusDesc(tmpStatusList.get(m));
			statusList.add(rspObj);
		}

		response.setInvStatusList(statusList);

		return response;
	}

	@Override
	public PaymentFlagListResponse getPaymentFlag() throws InsightApplicationException {

		PaymentFlagListResponse response = new PaymentFlagListResponse();

		List<PaymentFlagResponse> flagList = new ArrayList<PaymentFlagResponse>();

		List<PaymentFlagDTO> flagDTOList = invoiceSettlementMapper.getPaymentFlag();

		// Query payment flag from database
		if (flagDTOList != null) {
			LOGGER.debug("flagDTOList length : " + flagDTOList.size());
		

		for (int i = 0; i < flagDTOList.size(); i++) {

			PaymentFlagDTO dto = flagDTOList.get(i);

			// rspObj-response objects in the response list
			PaymentFlagResponse rspObj = new PaymentFlagResponse();
			rspObj.setPaymentFlagDesc(dto.getDescription());
			rspObj.setPaymentFlag(dto.getCodeValue());
			flagList.add(rspObj);

		}
		}
		response.setPaymentFlagList(flagList);

		return response;
	}

	@Override
	public CurrencyListResponse getCurrency() throws InsightApplicationException {

		CurrencyListResponse response = new CurrencyListResponse();

		List<CurrencyResponse> currencyList = new ArrayList<CurrencyResponse>();

		List<CurrencyDTO> currencyDTOList = invoiceSettlementMapper.getCurrency();

		if (currencyDTOList != null) {
			LOGGER.debug("currencyDTOList length : " + currencyDTOList.size());
		
		// Query payment flag from database

		for (int i = 0; i < currencyDTOList.size(); i++) {

			CurrencyDTO dto = currencyDTOList.get(i);

			// rspObj-response objects in the response list
			CurrencyResponse rspObj = new CurrencyResponse();
			rspObj.setCode(dto.getCodeValue());
			rspObj.setDesc(dto.getDescription());
			currencyList.add(rspObj);
		}
		}
		response.setCurrencyList(currencyList);
		return response;
	}

	@Override
	public TransactionCostListResponse getTransactionCost() throws InsightApplicationException {

		TransactionCostListResponse response = new TransactionCostListResponse();

		List<TransactionCostResponse> costList = new ArrayList<TransactionCostResponse>();

		List<TransactionCostDTO> costDTOList = invoiceSettlementMapper.getTransactionCost();

		// Query payment flag from database
		if (costDTOList != null) {
			LOGGER.debug("costDTOList length : " + costDTOList.size());
		

		for (int i = 0; i < costDTOList.size(); i++) {

			TransactionCostDTO dto = costDTOList.get(i);

			// rspObj-response objects in the response list
			TransactionCostResponse rspObj = new TransactionCostResponse();
			rspObj.setCode(dto.getCodeValue());
			rspObj.setDesc(dto.getDescription());
			costList.add(rspObj);

		}
		}

		response.setTransactionCostList(costList);

		return response;
	}

	@Override
	public LineItemRequesterListResponse getLineItemRequester() throws InsightApplicationException {

		LineItemRequesterListResponse response = new LineItemRequesterListResponse();

		List<LineItemRequesterResponse> requesterList = new ArrayList<LineItemRequesterResponse>();

		List<LineItemRequesterDTO> requesterDTOList = invoiceSettlementMapper.getLineItemRequester();

		// Query payment flag from database
		if (requesterDTOList != null) {

			LOGGER.debug("requesterDTOList length" + requesterDTOList.size());
		

		for (int i = 0; i < requesterDTOList.size(); i++) {

			LineItemRequesterDTO dto = requesterDTOList.get(i);

			// rspObj-response objects in the response list
			LineItemRequesterResponse rspObj = new LineItemRequesterResponse();
			rspObj.setLogin(dto.getLoginName());
			rspObj.setLastName(dto.getStaffNameLast());
			rspObj.setFirstName(dto.getStaffNameFirst());
			rspObj.setNickname(dto.getStaffNickName());
			requesterList.add(rspObj);
		}
		}
		response.setLineItemRequesterList(requesterList);

		return response;
	}

	@Override
	public TaxCodeListResponse getTaxCode(String signCoId, String chargeType) throws InsightApplicationException {

		int intSignCoId;
		try {
			intSignCoId = Integer.parseInt(signCoId);
		} catch (NumberFormatException ex) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0502", null, null));
		}

		TaxCodeListResponse response = new TaxCodeListResponse();

		List<TaxCodeResponse> codeList = new ArrayList<TaxCodeResponse>();

		List<TaxCodeDTO> codeDTOList = invoiceSettlementMapper.getTaxCode(intSignCoId, chargeType);

		// Query payment flag from database
		if (codeDTOList != null) {

			LOGGER.debug("codeDTOList length" + codeDTOList.size());
		

		for (int i = 0; i < codeDTOList.size(); i++) {

			TaxCodeDTO dto = codeDTOList.get(i);

			// rspObj-response objects in the response list
			TaxCodeResponse rspObj = new TaxCodeResponse();
			rspObj.setCode(dto.getTaxCode());
			rspObj.setDesc(dto.getEnglishName());
			codeList.add(rspObj);
		}
		}
		response.setTaxCodeList(codeList);
		return response;
	}

	@Override
	public PaymentHistoryListResponse getPaymentHistory(String invoiceId, Integer offset, Integer limit, String sortBy,
			String sortSequence) throws InsightApplicationException {

		int intInvoiceId;
		try {
			intInvoiceId = Integer.parseInt(invoiceId);
		} catch (NumberFormatException ex) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0502", null, null));
		}

		PaymentHistoryListResponse response = new PaymentHistoryListResponse();

		try {

			List<PaymentHistoryResponse> historyList = new ArrayList<PaymentHistoryResponse>();
			List<PaymentHistoryDTO> historyDTOList = invoiceSettlementMapper.getPaymentHistory(intInvoiceId, offset,
					limit, sortBy, sortSequence);
			Integer totalCount = invoiceSettlementMapper.getPaymentHistoryTotalCount(intInvoiceId);
			// Query payment history from database
			if (historyDTOList != null) {

				LOGGER.debug("historyDTOList length" + historyDTOList.size());
			}

			PaymentHistoryDTO dto = null;
			PaymentHistoryResponse rspObj = null;

			if (historyDTOList != null) {
			for (int i = 0; i < historyDTOList.size(); i++) {

				dto = historyDTOList.get(i);
				rspObj = new PaymentHistoryResponse();
				rspObj.setPaymentDate(dto.getPaymentDate());
				rspObj.setDisbNum(nullToEmptyString(dto.getDisbNum()));
				rspObj.setCurrency(nullToEmptyString(dto.getCurrency()));
				rspObj.setAmount(dto.getAmount());
				rspObj.setPaymentRef(nullToEmptyString(dto.getPaymentReference()));
				rspObj.setBankRef(nullToEmptyString(dto.getBankReference()));
				rspObj.setVoucherNum(nullToEmptyString(dto.getVoucherNum()));
				rspObj.setDmNum(nullToEmptyString(dto.getDmNum()));
				rspObj.setSettledAmount(dto.getVoucherAmount());

				LOGGER.debug("create user login name " + dto.getCreateUser());
				rspObj.setCreateUser(getUserFullName(dto.getCreateUser()));
				rspObj.setCreateDate(dto.getCreateDate());

				LOGGER.debug("last update user login name " + dto.getLastUpdUser());
				rspObj.setLastUpdateUser(getUserFullName(dto.getLastUpdUser()));
				rspObj.setLastUpdateDate(dto.getLastUpdDate());
				historyList.add(rspObj);
			}
			}

			response.setPaymentHistoryList(historyList);
			response.setOffset(offset);
			response.setLimit(limit);
			response.setCount(historyList.size());
			response.setTotalCount(totalCount);
		} catch (Exception ex) {
			LOGGER.error("Exception thrown when getPaymentHistory", ex);
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0502", null, null));
		}

		return response;
	}

	// list userRole added by yoelin
	public UserRoleListResponse getUserRole(Integer invoiceId, String username) throws InsightApplicationException {

		UserRoleListResponse response = new UserRoleListResponse();

		List<UserRoleResponse> roleList = new ArrayList<UserRoleResponse>();

		UserRoleResponse responseCNVerifier = new UserRoleResponse();

		List<UserResponse> usersListCNVerifier = new ArrayList<UserResponse>();
		UserRoleResponse responseCreator = new UserRoleResponse();

		List<UserResponse> usersListCreator = new ArrayList<UserResponse>();
		UserRoleResponse responseFunctionalVerifier = new UserRoleResponse();

		List<UserResponse> usersListFunctionalVerifier = new ArrayList<UserResponse>();
		UserRoleResponse responsePaymentProcessor = new UserRoleResponse();

		List<UserResponse> usersListPaymentProcessor = new ArrayList<UserResponse>();
		UserRoleResponse responseVoucherProcessor = new UserRoleResponse();

		List<UserResponse> usersListVoucherProcessor = new ArrayList<UserResponse>();
		// Query payment flag from database
		if (invoiceId == null) {
			List<String> roleDTOList = invoiceSettlementMapper
					.getActionUserList(InvSettleConstants.USER_ROLE_CNVERIFIER);

			responseCNVerifier.setUserRole(InvSettleConstants.USER_ROLE_CNVERIFIER);
			String roleDTO = null;
			for (int i = 0; i < roleDTOList.size(); i++) {
				roleDTO = roleDTOList.get(i);
				// rspObj-response objects in the response list
				UserResponse rspObj = new UserResponse();
				rspObj.setUserLogin(roleDTO);
				rspObj.setUserName(getUserFullName(roleDTO));
				usersListCNVerifier.add(rspObj);
			}
			responseCNVerifier.setUserList(usersListCNVerifier);
			roleList.add(responseCNVerifier);
			response.setUserRoleList(roleList);
			List<String> roleDTOListCreator = invoiceSettlementMapper
					.getActionUserList(InvSettleConstants.USER_ROLE_CREATOR);
			String roleDTOCreator = null;
			responseCreator.setUserRole(InvSettleConstants.USER_ROLE_CREATOR);
			for (int i = 0; i < roleDTOListCreator.size(); i++) {
				roleDTOCreator = roleDTOListCreator.get(i);
				// rspObj-response objects in the response list
				UserResponse rspObj = new UserResponse();
				rspObj.setUserLogin(roleDTOCreator);
				rspObj.setUserName(getUserFullName(roleDTOCreator));
				usersListCreator.add(rspObj);
			}
			responseCreator.setUserList(usersListCreator);
			roleList.add(responseCreator);
			response.setUserRoleList(roleList);
			List<String> roleDTOListFunctionalVerifier = invoiceSettlementMapper
					.getActionUserList(InvSettleConstants.USER_ROLE_FUNCTIONALVERIFIER);
			String roleDTOFunctionalVerifier = null;
			responseFunctionalVerifier.setUserRole(InvSettleConstants.USER_ROLE_FUNCTIONALVERIFIER);
			for (int i = 0; i < roleDTOListFunctionalVerifier.size(); i++) {
				roleDTOFunctionalVerifier = roleDTOListFunctionalVerifier.get(i);
				// rspObj-response objects in the response list
				UserResponse rspObj = new UserResponse();
				rspObj.setUserLogin(roleDTOFunctionalVerifier);
				rspObj.setUserName(getUserFullName(roleDTOFunctionalVerifier));
				usersListFunctionalVerifier.add(rspObj);
			}
			responseFunctionalVerifier.setUserList(usersListFunctionalVerifier);
			roleList.add(responseFunctionalVerifier);
			response.setUserRoleList(roleList);

			List<String> roleDTOListPaymentProcessor = invoiceSettlementMapper
					.getActionUserList(InvSettleConstants.USER_ROLE_PAYMENTPROCESSOR);
			String roleDTOPaymentProcessor = null;
			responsePaymentProcessor.setUserRole(InvSettleConstants.USER_ROLE_PAYMENTPROCESSOR);
			for (int i = 0; i < roleDTOListPaymentProcessor.size(); i++) {
				roleDTOPaymentProcessor = roleDTOListPaymentProcessor.get(i);
				// rspObj-response objects in the response list
				UserResponse rspObj = new UserResponse();
				rspObj.setUserLogin(roleDTOPaymentProcessor);
				rspObj.setUserName(getUserFullName(roleDTOPaymentProcessor));
				usersListPaymentProcessor.add(rspObj);
			}
			responsePaymentProcessor.setUserList(usersListPaymentProcessor);
			roleList.add(responsePaymentProcessor);
			response.setUserRoleList(roleList);

			List<String> roleDTOListVoucherProcessor = invoiceSettlementMapper
					.getActionUserList(InvSettleConstants.USER_ROLE_VOUCHERPROCESSOR);
			String roleDTOVoucherProcessor = null;
			responseVoucherProcessor.setUserRole(InvSettleConstants.USER_ROLE_VOUCHERPROCESSOR);
			for (int i = 0; i < roleDTOListVoucherProcessor.size(); i++) {
				roleDTOVoucherProcessor = roleDTOListVoucherProcessor.get(i);
				// rspObj-response objects in the response list
				UserResponse rspObj = new UserResponse();
				rspObj.setUserLogin(roleDTOVoucherProcessor);
				rspObj.setUserName(getUserFullName(roleDTOVoucherProcessor));
				usersListVoucherProcessor.add(rspObj);
			}
			responseVoucherProcessor.setUserList(usersListVoucherProcessor);
			roleList.add(responseVoucherProcessor);
			response.setUserRoleList(roleList);
		} else {
			String iscLoginNameDTO = "";
			if (invoiceId == 0) {
				iscLoginNameDTO = username;
			} else {
				iscLoginNameDTO = invoiceSettlementMapper.getIscLoginName(invoiceId);
			}
			List<RoleDTO> roleDTOList = invoiceSettlementMapper.getRoleList();
			RoleDTO dto = null;
			String loginNameDTO = null;
			for (int i = 0; i < roleDTOList.size(); i++) {
				UserRoleResponse respObj = new UserRoleResponse();
				List<UserResponse> usersList = new ArrayList<UserResponse>();
				dto = roleDTOList.get(i);
				respObj.setUserRole(dto.getRoleName());
				List<String> loginNameDTOList = invoiceSettlementMapper.getLoginNameList(dto.getRole(),
						iscLoginNameDTO);
				for (int p = 0; p < loginNameDTOList.size(); p++) {
					UserResponse rspObj = new UserResponse();
					loginNameDTO = loginNameDTOList.get(p);
					rspObj.setUserLogin(loginNameDTO);
					rspObj.setUserName(getUserFullName(loginNameDTO));
					usersList.add(rspObj);
				}
				respObj.setUserList(usersList);
				roleList.add(respObj);

			}

			response.setUserRoleList(roleList);

		}

		return response;
	}

	@Override
	public CostItemInfoListResponse getCostItemInfo(List<Integer> sidList, BigDecimal periodQuantity)
			throws InsightApplicationException {

		CostItemInfoListResponse response = new CostItemInfoListResponse();

		List<CostItemInfoResponse> ciList = new ArrayList<CostItemInfoResponse>();
		// List<CostItemReceivingInfoResponse> ciReceivingInfoList = new
		// ArrayList<CostItemReceivingInfoResponse>();

		List<CostItemInfoDTO> ciDTOList = invoiceSettlementMapper.getCostItemInfo(sidList);
		for (CostItemInfoDTO dto : ciDTOList) {
			List<CostItemReceivingInfoResponse> ciReceivingInfoList = new ArrayList<CostItemReceivingInfoResponse>();
			CostItemInfoResponse ciInfo = new CostItemInfoResponse();
			Integer costItemId = dto.getCostItemID();
			String ciId = InvSettlementUtil.getCIId(costItemId);
			BigDecimal reAmount = InvSettlementUtil.bigdecimalNullToZero(dto.getOrUnitPrice()).multiply(InvSettlementUtil.bigdecimalNullToZero(dto.getReQuantity()));
			BigDecimal rate = InvSettlementUtil
					.bigdecimalNullToZero(invoiceSettlementMapper.getRateByCurrency(dto.getOrCurrency()));
			BigDecimal reAmtUsd = rate.multiply(reAmount) ;
			BigDecimal orAmtUsd = InvSettlementUtil.bigdecimalNullToZero(dto.getOrAmount()).multiply(rate);
			BigDecimal quantity = InvSettlementUtil.bigdecimalNullToZero(invoiceSettlementMapper.getSumQuantity(costItemId));
			BigDecimal seAmount = InvSettlementUtil.bigdecimalNullToZero(dto.getOrUnitPrice()).multiply(quantity) ;
			BigDecimal seAmtUsd = seAmount.multiply(rate);
			BigDecimal maxQty = InvSettlementUtil.bigdecimalNullToZero(dto.getReQuantity()).subtract(quantity);
			BigDecimal paQuantity = null;
			BigDecimal paAmount = null;
			BigDecimal paAmtUsd = null;
			if (maxQty.compareTo(periodQuantity) > 0 && (periodQuantity.compareTo(BigDecimal.ZERO) != 0)) {
				paQuantity = periodQuantity;
				paAmount = InvSettlementUtil.bigdecimalNullToZero(dto.getOrUnitPrice()).multiply(periodQuantity);
				paAmtUsd = paAmount.multiply(rate);
			}
			ciInfo.setCostItemId(costItemId);
			ciInfo.setCiId(ciId);
			ciInfo.setVendorCircuitId(dto.getVendorCircuitID());
			ciInfo.setPoNum(dto.getpONumber());
			ciInfo.setOrderCurrency(dto.getOrCurrency());
			ciInfo.setVendorRefNo(dto.getVendorRefNo());
			ciInfo.setpOLineNum(dto.getpOLineNum());
			ciInfo.setOrderUnitPrice(dto.getOrUnitPrice());
			ciInfo.setOrQuantity(dto.getOrQuantity());
			ciInfo.setOrAmount(dto.getOrAmount());
			ciInfo.setOrAmountUSD(orAmtUsd);
			ciInfo.setSignedCompanyId(dto.getSignedCo());
			ciInfo.setVendorCode(dto.getVendorCode());
			ciInfo.setReQuantity(dto.getReQuantity());
			ciInfo.setReAmount(reAmount);
			ciInfo.setReAmountUSD(reAmtUsd);
			ciInfo.setCostType(dto.getCostType());
			ciInfo.setReqDetailId(dto.getReqDetailId());
			ciInfo.setTermReqId(dto.getTermReqId());
			ciInfo.setWoNum(dto.getWoNum());
			ciInfo.setGlCode(dto.getGlCode());
			ciInfo.setSeAmount(seAmount);
			ciInfo.setSeQuantity(quantity);
			ciInfo.setSeAmountUsd(seAmtUsd);
			ciInfo.setPaQuantity(paQuantity);
			ciInfo.setPaAmount(paAmount);
			ciInfo.setPaAmountUSD(paAmtUsd);
			List<CostItemReceivingInfoDTO> ciReceivingInfoDTOList = invoiceSettlementMapper
					.getCostItemReceivingInfo(costItemId);
			for (CostItemReceivingInfoDTO infoDto : ciReceivingInfoDTOList) {
				CostItemReceivingInfoResponse obj = new CostItemReceivingInfoResponse();
				Integer receiptId = infoDto.getReceiptId();
				Double qty = InvSettlementUtil.doubleNullToZero(invoiceSettlementMapper.getReceiptQty(receiptId));
				Double seQty = qty;
				Double seRemainingQty = InvSettlementUtil.doubleNullToZero(infoDto.getReQuantity()) - qty;
				
				if (seQty.equals((double) 0)) {
					seQty = (double) 0;
				}
				if (seRemainingQty <= (double) 0) {
					seRemainingQty = (double) 0;
				}
				Timestamp confirmDate = returnConfirmDate(infoDto.getReDateFrom(), infoDto.getConfirmDate());
				obj.setCostItemId(costItemId);
				obj.setCiId(ciId);
				obj.setReceiptId(receiptId);
				obj.setReceiveDate(infoDto.getReceiveDate());
				obj.setReceiptQuantity(infoDto.getReQuantity());
				obj.setConfirmDate(confirmDate);
				obj.setDateFrom(infoDto.getReDateFrom());
				obj.setDateTo(infoDto.getReDateTo());
				//obj.setConfirmFlag(infoDto.getConfirmFlag().equals("0") ? false : true);
				obj.setConfirmFlag(infoDto.getConfirmFlag().booleanValue()==false ? false : true);
				obj.setSettledQuantity(seQty);
				obj.setSettledRemainingQuantity(seRemainingQty);
				LOGGER.debug("costItemId " + costItemId);
				LOGGER.debug("infoDto.getCostItemId() " + infoDto.getCostItemId());
				if (infoDto.getCostItemId().compareTo(costItemId) == 0) {
					LOGGER.debug("compareTo");
					ciReceivingInfoList.add(obj);
				}
			}

			ciInfo.setCiReceivingInfoList(ciReceivingInfoList);
			ciList.add(ciInfo);
		}

		response.setCiList(ciList);

		return response;
	}

	@Override
	public VendorGroupListResponse getVendorGroup() throws InsightApplicationException {

		VendorGroupListResponse response = new VendorGroupListResponse();

		List<VendorGroupResponse> groupList = new ArrayList<VendorGroupResponse>();

		List<VendorGroupDTO> groupDTOList = invoiceSettlementMapper.getVendorGroupList();

		// Query payment flag from database
		if (groupDTOList != null) {
			LOGGER.debug("groupDTOList length : " + groupDTOList.size());
		}
		VendorGroupDTO dto = null;
		if (groupDTOList != null) {
		for (int i = 0; i < groupDTOList.size(); i++) {

			dto = groupDTOList.get(i);

			// rspObj-response objects in the response list
			VendorGroupResponse rspObj = new VendorGroupResponse();
			rspObj.setVendorGroupName(dto.getGroupName());
			rspObj.setVendorGroupId(dto.getID());
			groupList.add(rspObj);

		}}

		response.setVendorGroupList(groupList);

		return response;
	}

	@Override
	public VendorTypeListResponse getVendorType() throws InsightApplicationException {

		VendorTypeListResponse response = new VendorTypeListResponse();

		List<VendorTypeResponse> typeList = new ArrayList<VendorTypeResponse>();

		List<VendorTypeDTO> typeDTOList = invoiceSettlementMapper.getVendorTypeList();

		// Query payment flag from database
		if (typeDTOList != null) {
			LOGGER.debug("TypeDTOList length : " + typeDTOList.size());
		
		VendorTypeDTO dto = null;
		for (int i = 0; i < typeDTOList.size(); i++) {

			dto = typeDTOList.get(i);

			// rspObj-response objects in the response list
			VendorTypeResponse rspObj = new VendorTypeResponse();
			rspObj.setVendorTypeName(dto.getName());
			rspObj.setVendorTypeCode(dto.getValue());
			typeList.add(rspObj);

		}
		}

		response.setVendorTypeList(typeList);

		return response;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public CopyISResponse copyIS(CopyISRequestDTO reqDTO) throws InsightApplicationException {
		// new copy response
		Integer newInvoiceId = null;
		CopyISResponse response = new CopyISResponse();

		// 1.Create an new invoice based on the information of old invoice

		Map<String, Object> insertInvoiceMapper = new HashMap<String, Object>();
		insertInvoiceMapper.put("id", reqDTO.getInvoiceId());
		insertInvoiceMapper.put("username", reqDTO.getUserName());
		invoiceSettlementMapper.insertInvoice(insertInvoiceMapper);
		newInvoiceId = Integer.valueOf(String.valueOf(insertInvoiceMapper.get("returnedId")));
		LOGGER.debug("invoiceId: " + String.valueOf(newInvoiceId));

		// 2.Create a new set of workflow records based on the information of
		// old invoice

		Map<String, Object> insertFlowMapper = new HashMap<String, Object>();
		insertFlowMapper.put("newId", newInvoiceId);
		insertFlowMapper.put("invoiceId", reqDTO.getInvoiceId());
		insertFlowMapper.put("username", reqDTO.getUserName());
		invoiceSettlementMapper.insertPCActFlow(insertFlowMapper);

		// update creator user name as login user name
		Map<String, Object> updateFlowMapper = new HashMap<String, Object>();
		updateFlowMapper.put("newId", newInvoiceId);
		updateFlowMapper.put("username", reqDTO.getUserName());
		LOGGER.debug("Before update");
		invoiceSettlementMapper.updateCopyISInsertPCFlowCreator(updateFlowMapper);

		// 3.Create a new set of invoice line item records based on the
		// information of old invoice

		List<InvoiceLineIdDTO> lineDTOList = invoiceSettlementMapper.getInvoiceLineId(reqDTO.getInvoiceId());
		LOGGER.debug("lineId " + lineDTOList.isEmpty());

		if (!lineDTOList.isEmpty()) {

			for (InvoiceLineIdDTO lineId : lineDTOList) {

				Integer newInvoiceLineId = null;
				LOGGER.debug("lineId.getId() " + lineId.getId());
				Map<String, Object> insertInvoiceLineMapper = new HashMap<String, Object>();

				insertInvoiceLineMapper.put("newId", newInvoiceId);
				insertInvoiceLineMapper.put("username", reqDTO.getUserName());
				if (reqDTO.getPeriodFrom() == null || reqDTO.getPeriodTo() == null) {
					insertInvoiceLineMapper.put("periodFrom", null);
					insertInvoiceLineMapper.put("periodTo", null);
				} else {
					insertInvoiceLineMapper.put("periodFrom", reqDTO.getPeriodFrom());
					insertInvoiceLineMapper.put("periodTo", reqDTO.getPeriodTo());
				}

				insertInvoiceLineMapper.put("lineId", lineId.getId());
				invoiceSettlementMapper.insertInvoiceLine(insertInvoiceLineMapper);

				newInvoiceLineId = Integer.valueOf(String.valueOf(insertInvoiceLineMapper.get("returnedId")));
				LOGGER.debug("newInvoiceLineId " + newInvoiceLineId);

				List<MatchCIDTO> matchCIDTOList = invoiceSettlementMapper.getMatchCIId(lineId.getId());

				// 4.Create new set of matched Item records based on the
				// information of old invoice
				if (!matchCIDTOList.isEmpty()) {

					for (MatchCIDTO matchCIId : matchCIDTOList) {

						Map<String, Object> insertMatchCIMapper = new HashMap<String, Object>();

						insertMatchCIMapper.put("newLineId", newInvoiceLineId);
						insertMatchCIMapper.put("username", reqDTO.getUserName());
						insertMatchCIMapper.put("matchCIId", matchCIId.getId());
						invoiceSettlementMapper.insertMatchCI(insertMatchCIMapper);
					}
				}
			}
		}

		response.setInvoiceId(newInvoiceId);

		// response.setIsId(InvSettlementUtil.getISId(newInvoiceId));

		response.setIsId(InvSettlementUtil.getISId(newInvoiceId));

		return response;
	}

	private String composeCostItemDetail(List<CostItemDTO> costItemList, Integer id, String type) {
		String poCounter = "";
		Integer reqDetailIdCounter = null;
		Integer termReqIdCounter = null;
		String result = "";
		List<String> val = new ArrayList<String>();
		String woNumCounter = "";
		String vendorRefCounter = "";
		String glCodeCounter = "";
		for (CostItemDTO costItem : costItemList) {
			if (id != null && id.equals(costItem.getInvLineID())) {
				switch (type) {
				case "PRCT":
					Integer reqDetailId = costItem.getReqDetailID();
					Integer termReqId = costItem.getTermReqID();
					if (reqDetailId != null && !reqDetailId.equals(reqDetailIdCounter)) {
						Integer prId = invoiceSettlementMapper.findPRIDWithReqDetailID(reqDetailId);
						String approver = null;
						if (prId != null)
							approver = invoiceSettlementMapper.findApprover(prId, "PRReq");
						if (prId != null && approver != null) {
							val.add(InvSettlementUtil.getPRId(prId) + " (" + approver + ")");
						}
						reqDetailIdCounter = reqDetailId;
					} else if (termReqId != null && !termReqId.equals(termReqIdCounter)) {
						String approver = invoiceSettlementMapper.findApprover(termReqId, "TRReq");
						if (approver != null) {
							val.add(InvSettlementUtil.getTRId(termReqId) + " (" + approver + ")");
						}
						termReqIdCounter = termReqId;
					}
					break;
				case "PO":
					String poNum = costItem.getPoNumber();
					if (poNum != null && !poNum.equals(poCounter)) {
						val.add(poNum);
						poCounter = poNum;
					}
					break;
				case "WOGL":
					String woNum = costItem.getWoNum();
					String costItemGlCode = costItem.getGlCode();
					if (woNum != null && !woNum.equals(woNumCounter)) {
						val.add(woNum);
						woNumCounter = woNum;
					} else if (costItemGlCode != null && !costItemGlCode.equals(glCodeCounter)) {
						val.add(costItemGlCode.substring(0, 9));
						glCodeCounter = costItemGlCode;
					}
					break;
				case "VR":
					String vendorRef = invoiceSettlementMapper.getVendorRef(costItem.getInvLineID());
					if (vendorRef != null && !vendorRef.equals(vendorRefCounter)) {
						val.add(vendorRef);
						vendorRefCounter = vendorRef;
					}
					break;
				}
			}
		}
		if (val != null && val.size() > 0) {
			result = StringUtils.join(val, ",");
		}
		return result;

	}

	private String composeCostItemDetailNew(List<CostItemDTO> costItemList, Integer id, String type) {

		String poCounter = "";
		Integer reqDetailIdCounter = null;
		Integer termReqIdCounter = null;
		String result = "";
		List<String> val = new ArrayList<String>();
		String woNumCounter = "";
		String vendorRefCounter = "";
		String glCodeCounter = "";

		for (CostItemDTO costItem : costItemList) {
			if (id != null && id.equals(costItem.getInvLineID())) {
				Integer invLineId = costItem.getInvLineID();
				String glCode = invoiceSettlementMapper.getGlCode(invLineId);
				if (glCode != null && !glCode.equals("")) {
					glCode = glCode.substring(0, 9);
				}
				switch (type) {
				case "PRCT":
					Integer reqDetailId = costItem.getReqDetailID();
					Integer termReqId = costItem.getTermReqID();
					if (reqDetailId != null && !reqDetailId.equals(reqDetailIdCounter)) {
						Integer prId = invoiceSettlementMapper.findPRIDWithReqDetailID(reqDetailId);
						String approver = null;
						if (prId != null)
							approver = invoiceSettlementMapper.findApprover(prId, "PRReq");
						if (prId != null && approver != null) {
							val.add(InvSettlementUtil.getPRId(prId) + " (" + approver + ") " + glCode);
						}
						reqDetailIdCounter = reqDetailId;
					} else if (termReqId != null && !termReqId.equals(termReqIdCounter)) {
						String approver = invoiceSettlementMapper.findApprover(termReqId, "TRReq");
						if (approver != null) {
							val.add(InvSettlementUtil.getTRId(termReqId) + " (" + approver + ") " + glCode);
						}
						termReqIdCounter = termReqId;
					}
					break;
				case "PO":
					String poNum = costItem.getPoNumber();
					if (poNum != null && !poNum.equals(poCounter)) {
						val.add(poNum + " " + glCode);
						poCounter = poNum;
					}
					break;
				case "WOGL":
					String woNum = costItem.getWoNum();

					String costItemGlCode = costItem.getGlCode();
					LOGGER.debug("wonum: " + woNum);
					LOGGER.debug("costItemGlCode: " + costItemGlCode);
					if (woNum != null && !woNum.equals(woNumCounter)) {
						val.add(woNum);
						woNumCounter = woNum;
					} else if (costItemGlCode != null && !costItemGlCode.equals(glCodeCounter)) {
						val.add(costItemGlCode.substring(0, 9));
						glCodeCounter = costItemGlCode;
					}
					break;
				case "VR":
					// Integer lineId = costItem.getInvLineID();
					String vendorRef = invoiceSettlementMapper.getVendorRef(costItem.getInvLineID());
					if (vendorRef != null && !vendorRef.equals(vendorRefCounter)) {
						val.add(vendorRef + " " + glCode);
						vendorRefCounter = vendorRef;
					}
					break;
				}
			}
		}
		if (val != null && val.size() > 0) {
			result = StringUtils.join(val, ",");
		}
		return result;

	}

	private String getUserFullName(String userLogin) {

		String fullName = "";
		UserDTO userDTO = null;

		if (userLogin != null && !"".equals(userLogin)) {
			String ufName = userNameUtil.getUserFullname(userLogin);

			if (ufName != null) {
				LOGGER.debug("singleton username " + ufName);
				fullName = ufName;
			} else {
				userDTO = invoiceSettlementMapper.getUserFullName(userLogin);
				LOGGER.debug("userDTO " + userDTO);

				if (userDTO != null) {
					LOGGER.debug("userDTO.getUserFullName() " + userDTO.getUserFullName());
					fullName = userDTO.getUserFullName();
					userNameUtil.setUserFullName(userLogin, fullName);
				}
			}
		}

		return fullName;
	}

	private Double getRateCurrency(String currency) {

		Double rate = new Double(0);

		List<UsdExchangeResponse> currencyList = new ArrayList<UsdExchangeResponse>();
		List<String> currencyCodeList = commonUsdExchangeRateUtil.getCurrencyList();

		if (currencyCodeList != null && currencyCodeList.size() > 0
				&& commonUsdExchangeRateUtil.getToUsdExchangeRateTable().size() > 0
				&& commonUsdExchangeRateUtil.getFromUsdExchangeRateTable().size() > 0) {
			rate = commonUsdExchangeRateUtil.getToUsdExchangeRate(currency);
		} else {

			List<UsdExchangeDTO> toRateDTOList = invoiceSettlementMapper.getToUsdExchangeRateList();
			List<UsdExchangeDTO> fromRateDTOList = invoiceSettlementMapper.getFromUsdExchangeRateList();

			UsdExchangeDTO dto = null;
			Hashtable<Object, Object> toUsdExchangeRateTable = new Hashtable<Object, Object>();
			for (int i = 0; i < toRateDTOList.size(); i++) {

				dto = toRateDTOList.get(i);
				// UsdExchangeResponse rspObj = new UsdExchangeResponse();
				toUsdExchangeRateTable.put(dto.getCurrencyCode(), new Double(dto.getToUsdExchangeRate()));
				currencyCodeList.add(dto.getCurrencyCode());
				commonUsdExchangeRateUtil.setToUsdExchangeRate(dto.getCurrencyCode(), dto.getToUsdExchangeRate());
			}
			if (fromRateDTOList != null) {
				LOGGER.debug("fromRateDTOList length : " + fromRateDTOList.size());
			}

			Hashtable<Object, Object> fromUsdExchangeRateTable = new Hashtable<Object, Object>();
			
			if (fromRateDTOList != null) {
			for (int i = 0; i < fromRateDTOList.size(); i++) {

				dto = fromRateDTOList.get(i);
				// UsdExchangeResponse rspObj = new UsdExchangeResponse();
				fromUsdExchangeRateTable.put(dto.getCurrency(), new Double(dto.getFromUsdExchangeRate()));
				if (!currencyCodeList.contains(dto.getCurrency())) {
					currencyCodeList.add(dto.getCurrency());
				}
				commonUsdExchangeRateUtil.setFromUsdExchangeRate(dto.getCurrency(), dto.getFromUsdExchangeRate());
			}
			}

			if(currencyCodeList!=null){
			Collections.sort(currencyCodeList);
			for (int i = 0; i < currencyCodeList.size(); i++) {
				UsdExchangeResponse rspObj = new UsdExchangeResponse();
				rspObj.setCurrencyCode(currencyCodeList.get(i));
				rspObj.setToUsdExchangeRate((Double) toUsdExchangeRateTable.get(currencyCodeList.get(i)));
				rspObj.setFromUsdExchangeRate((Double) fromUsdExchangeRateTable.get(currencyCodeList.get(i)));
				currencyList.add(rspObj);
			}
			}

			commonUsdExchangeRateUtil.setCurrencyList(currencyCodeList);

			rate = commonUsdExchangeRateUtil.getToUsdExchangeRate(currency);
		}

		return rate;
	}

	private BigDecimal calWithholdAmount(Integer invoiceId, String paymentType) {

		BigDecimal invAmount = invoiceSettlementMapper.calTotalInvAmount(invoiceId);
		if (invAmount == null) {
			invAmount = new BigDecimal(0);
		}
		BigDecimal paidAmt = this.calPaidOrPaymentAmount(invoiceId, "Paid");
		BigDecimal paymentAmt = this.calPaidOrPaymentAmount(invoiceId, paymentType);

		return invAmount.subtract(paidAmt).subtract(paymentAmt);
	}

	private BigDecimal calPaidOrPaymentAmount(Integer id, String type) {
		return calPaidOrPaymentAmount(id, type, "il");
	}

	private Double calTotalInvTaxAmount(Integer invoiceId) {
		Double rtnAmount = invoiceSettlementMapper.calTotalInvTaxAmount(invoiceId);

		if (rtnAmount == null) {
			rtnAmount = new Double(0);
		}

		return rtnAmount;
	}

	private Double calTotalInvChgTaxAmount(Integer invoiceId) {
		Double rtnAmount = invoiceSettlementMapper.calTotalInvChgTaxAmount(invoiceId);

		if (rtnAmount == null) {
			rtnAmount = new Double(0);
		}

		return rtnAmount;
	}

	private BigDecimal calCNOffsetAmount(Integer invoiceId) {
		BigDecimal cnOffsetAmount = null;
		cnOffsetAmount = invoiceSettlementMapper.calCNOffsetAmount(invoiceId);

		if (cnOffsetAmount == null) {
			cnOffsetAmount = new BigDecimal(0);
		}

		return cnOffsetAmount;
	}

	private BigDecimal calPaidOrPaymentAmount(Integer id, String type, String level) {
		BigDecimal chItemAmt = null;

		if ("h".equals(level)) {
			chItemAmt = invoiceSettlementMapper.getInvoicePaidAmt(id);
		} else {
			chItemAmt = invoiceSettlementMapper.getPaidAmt(id);
		}

		if (chItemAmt == null) {
			chItemAmt = new BigDecimal("0");
		}

		LOGGER.debug("chItemAmt : " + chItemAmt);

		BigDecimal sumAmt = null;
		if (type == "Payment") {
			BigDecimal matchedAmt = null;

			if ("h".equals(level)) {
				matchedAmt = invoiceSettlementMapper.getInvoiceMatchedAmt(id);
			} else {
				matchedAmt = invoiceSettlementMapper.getMatchedAmt(id);
			}

			LOGGER.debug("matchedAmt : " + matchedAmt);

			if (matchedAmt != null) {
				chItemAmt = matchedAmt.subtract(chItemAmt);
			}
			BigDecimal cnAmt = null;

			if ("h".equals(level)) {
				cnAmt = invoiceSettlementMapper.getInvoiceCnAmt(id);
			} else {
				cnAmt = invoiceSettlementMapper.getCnAmt(id);
			}

			LOGGER.debug("cnAmt : " + cnAmt);

			if (cnAmt == null) {
				cnAmt = new BigDecimal("0");
			}
			BigDecimal chargedAmt = null;

			if ("h".equals(level)) {
				chargedAmt = invoiceSettlementMapper.getInvoiceChargedAmt(id);
			} else {
				chargedAmt = invoiceSettlementMapper.getChargedAmt(id);
			}

			LOGGER.debug("chargedAmt : " + chargedAmt);

			if (chargedAmt != null) {
				cnAmt = chargedAmt.subtract(cnAmt);
			}
			if (cnAmt != null && chItemAmt != null) {
				sumAmt = cnAmt.add(chItemAmt);
			}
		} else {
			sumAmt = chItemAmt;
		}

		if (sumAmt == null) {
			sumAmt = new BigDecimal("0");
		}

		return sumAmt;

	}

	private String getEmail(String userLogin) {

		String email = "";
		List<String> emailList = null;

		if (userLogin != null && !"".equals(userLogin)) {
			email = userEmailUtil.getEmail(userLogin);

			if (email != null) {
				LOGGER.debug("singleton email " + email);

			} else {
				emailList = invoiceSettlementMapper.findRecipientEmailsByLoginName(userLogin);
				//LOGGER.debug("emailList " + emailList);
				//LOGGER.debug("emailList != null : " + (emailList != null));
				//LOGGER.debug("emailList.size() : " + emailList.size());

				if ( emailList.size() > 0) {
					LOGGER.debug("emailList.get(0) : " + emailList.get(0));
					email = emailList.get(0);
					LOGGER.debug("email : " + email);
					userEmailUtil.setEmail(userLogin, email);
				}
			}
		}

		LOGGER.debug("return email : " + email);

		return email;
	}

	private String getSignedCoName(Integer signedCompanyID) {

		String signedCoName = "";

		if (signedCompanyID != null) {
			signedCoName = invoiceSearchUtil.getSignedCoName(signedCompanyID);

			if (signedCoName != null) {
				LOGGER.debug("singleton signedCoName " + signedCoName);

			} else {
				signedCoName = invoiceSettlementMapper.findSignedCoName(signedCompanyID);
				LOGGER.debug("signedCoName " + signedCoName);

				if (signedCoName != null) {

					invoiceSearchUtil.setSignedCoName(signedCompanyID, signedCoName);
				}
			}
		}

		return signedCoName;
	}

	private String getDescriptionOfPaymentFlag(String paymentFlag) {

		String descriptionOfPaymentFlag = "";

		if (paymentFlag != null) {
			descriptionOfPaymentFlag = invoiceSearchUtil.getDescriptionOfPaymentFlag(paymentFlag);

			if (descriptionOfPaymentFlag != null) {
				LOGGER.debug("singleton descriptionOfPaymentFlag " + descriptionOfPaymentFlag);

			} else {
				descriptionOfPaymentFlag = invoiceSettlementMapper.descriptionOfPaymentFlag(paymentFlag);
				LOGGER.debug("descriptionOfPaymentFlag " + descriptionOfPaymentFlag);

				if (descriptionOfPaymentFlag != null) {

					invoiceSearchUtil.setDescriptionOfPaymentFlag(paymentFlag, descriptionOfPaymentFlag);
				}
			}
		}

		return descriptionOfPaymentFlag;
	}

	private Integer getNextISSequence(Integer currentISSequence, String recordType) {
		String CodeCat = null;
		if (recordType.equals("Charge")) {
			CodeCat = "Status";
		} else if (recordType.equals("CN")) {
			CodeCat = "CNStatus";
		}
		Integer NextISSequence = invoiceSettlementMapper.getNextISSequence(currentISSequence, CodeCat);
		if (NextISSequence == null) {
			NextISSequence = currentISSequence;
		}
		return NextISSequence;
	}

	private String nullToEmptyString(String input) {

		String emptyString = "";

		if (input != null && !"".equals(input)) {
			emptyString = input;
		}

		return emptyString;
	}

	@Override
	public LineItemResponse getLineItem(int invoiceId, String recordType, String lineItemStatus, String vendorRef,
			String poNo, int offset, int limit, String sortBy, String sortSequence, Boolean allData)
			throws InsightApplicationException {

		LineItemResponse response = new LineItemResponse();
		List<InvoiceLineItemResponse> lineItemList = new ArrayList<InvoiceLineItemResponse>();
		LOGGER.debug("getLineItem start");
		List<InvoiceLineItemDTO> lineItemDTOList = invoiceSettlementMapper.getLineItem(invoiceId, recordType,
				lineItemStatus, vendorRef, poNo, sortBy, sortSequence, limit, offset, allData);
		LOGGER.debug("getLineItem end");
		LOGGER.debug("getLineItemTotalCount start");
		InvoiceLineItemDTO lineItemDTO = invoiceSettlementMapper.getLineItemTotalCount(invoiceId, recordType,
				lineItemStatus, vendorRef, poNo);
		LOGGER.debug("getLineItemTotalCount end");

		if (!lineItemDTOList.isEmpty()) {

			LOGGER.debug("lineItemDTOList length" + lineItemDTOList.size());
			// System.out.println("lineItemDTOList length" +
			// lineItemDTOList.size());
		}

		for (int i = 0; i < lineItemDTOList.size(); i++) {

			InvoiceLineItemDTO dto = lineItemDTOList.get(i);

			InvoiceLineItemResponse rspObj = new InvoiceLineItemResponse();
			rspObj.setId(dto.getId());
			rspObj.setInvoiceID(dto.getInvoiceID());
			rspObj.setInvoiceLine(dto.getInvoiceLine());
			rspObj.setDescription(nullToEmptyString(dto.getDescription()));
			rspObj.setPeriodFrom(dto.getPeriodFrom());
			rspObj.setPeriodTo(dto.getPeriodTo());
			rspObj.setChargeQty(dto.getChargeQty());
			rspObj.setVendorRef(nullToEmptyString(dto.getVendorRef()));
			rspObj.setpONum(nullToEmptyString(dto.getpONum()));
			rspObj.setInvAmount(InvSettlementUtil.bigdecimalNullToZero(dto.getInvAmount()));
			rspObj.setDisputeAmount(InvSettlementUtil.bigdecimalNullToZero(dto.getDisputeAmount()));
			String lineStatus = nullToEmptyString(dto.getLineStatus());
			rspObj.setLineStatusInDb(lineStatus);
			String lineCurrentStep = this.getStatusDescBySeq(dto.getCurrentStep());
			lineCurrentStep = nullToEmptyString(lineCurrentStep);
			if (!"".equals(lineStatus.trim())) {
				lineCurrentStep = lineCurrentStep + "(" + lineStatus + ")";
			}
			rspObj.setLineStatus(lineCurrentStep);
			rspObj.setCurrentStep(dto.getCurrentStep());
			rspObj.setpRRequester(nullToEmptyString(dto.getpRRequester()));
			rspObj.setpRLineID(dto.getpRLineID());
			rspObj.setPaymentFlag(nullToEmptyString(dto.getNettingFlag()));
			rspObj.setTaxFlag(dto.getTaxFlag());
			rspObj.setTransactionCost(dto.getTransactionCost());
			rspObj.setRecordType(nullToEmptyString(dto.getRecordType()));
			if (dto.getRecordType().equals("Charge")) {
				rspObj.setRecordTypeDesc("Charged");
			} else if (dto.getRecordType().equals("CN")) {
				rspObj.setRecordTypeDesc("Credit");
			}
			rspObj.setCreateUser(getUserFullName(dto.getCreateUser()));
			rspObj.setCreateDate(dto.getCreateDate());
			rspObj.setLastUpdUser(getUserFullName(dto.getLastUpdUser()));
			rspObj.setLastUpdDate(dto.getLastUpdDate());
			rspObj.setgLCode(nullToEmptyString(dto.getgLCode()));
			rspObj.setpRID(dto.getpRID());
			rspObj.setcNOffSetAmount(InvSettlementUtil.bigdecimalNullToZero(dto.getcNOffSetAmount()));
			rspObj.setVoucherNo(nullToEmptyString(dto.getVoucherNo()));
			rspObj.setItemTaxCode(nullToEmptyString(dto.getItemTaxCode()));
			rspObj.setItemTaxAmt(InvSettlementUtil.bigdecimalNullToZero(dto.getItemTaxAmt()));
			BigDecimal cnOffsetAmt = dto.getcNOffSetAmount();
			BigDecimal disputeAmt = dto.getDisputeAmount();

			BigDecimal invAmt = dto.getInvAmount();
			BigDecimal paidAmt = calPaidOrPaymentAmount(dto.getId(), "Paid");
			BigDecimal paymentAmt = calPaidOrPaymentAmount(dto.getId(), "Payment");
			BigDecimal withHoldAmt = invAmt;
			
			RematchMatchCiDTO remDTO =  invoiceSettlementMapper.getRematchableAmt(dto.getId());
			
			BigDecimal rematchableAmt = remDTO==null ? null : remDTO.getRematchableAmt();
			
			BigDecimal remainingRematchAmt = invoiceSettlementMapper.getRemainingRematchAmt(dto.getId());
			
			if (paidAmt != null && withHoldAmt != null) {
				withHoldAmt = withHoldAmt.subtract(paidAmt);
			}
			if (paymentAmt != null && withHoldAmt != null) {
				withHoldAmt = withHoldAmt.subtract(paymentAmt);
			}
			rspObj.setPaidAmt(InvSettlementUtil.bigdecimalNullToZero(paidAmt));
			rspObj.setPaymentAmt(InvSettlementUtil.bigdecimalNullToZero(paymentAmt));
			rspObj.setWithHoldAmt(InvSettlementUtil.bigdecimalNullToZero(withHoldAmt));
			
			rspObj.setRematchableAmt(InvSettlementUtil.bigdecimalNullToZero(rematchableAmt));
			rspObj.setRemainingRematchAmt(InvSettlementUtil.bigdecimalNullToZero(remainingRematchAmt));
			
			InvoiceHeaderDetailDTO invoiceHeader = invoiceSettlementMapper.getInvoiceHeader(invoiceId);

			BigDecimal rateByCurrency = null;
			if (invoiceHeader != null) {
				rateByCurrency = invoiceSettlementMapper.getRateByCurrency(invoiceHeader.getCurrency());
			}
			LOGGER.debug("rate by currency:" + rateByCurrency);
			BigDecimal paidAmtUsd = null;
			BigDecimal paymentAmtUsd = null;
			BigDecimal withHoldAmtUsd = null;
			BigDecimal invAmtUsd = null;
			BigDecimal cnOffsetAmtUsd = null;
			BigDecimal disputeAmtUsd = null;
			
			BigDecimal rematchableAmtUsd=null;
			BigDecimal remainingRematchAmtUsd=null;
			
			if (rateByCurrency != null) {
				if (invAmt != null) {
					invAmtUsd = invAmt.multiply(rateByCurrency);
				}
				if (paidAmt != null) {
					paidAmtUsd = paidAmt.multiply(rateByCurrency);
				}
				if (paymentAmt != null) {
					paymentAmtUsd = paymentAmt.multiply(rateByCurrency);
				}
				if (withHoldAmt != null) {
					withHoldAmtUsd = withHoldAmt.multiply(rateByCurrency);
				}
				if (cnOffsetAmt != null) {
					cnOffsetAmtUsd = cnOffsetAmt.multiply(rateByCurrency);
				}
				if (disputeAmt != null) {
					disputeAmtUsd = disputeAmt.multiply(rateByCurrency);
				}
				
				if (rematchableAmt!=null) {
					rematchableAmtUsd = rematchableAmt.multiply(rateByCurrency);
					//rematchableAmtUsd = rematchableAmt;
			    }
				
				if(remainingRematchAmt!=null){
					remainingRematchAmtUsd = remainingRematchAmt.multiply(rateByCurrency);
				}
			}
			rspObj.setInvoiceAmtUsd(InvSettlementUtil.bigdecimalNullToZero(invAmtUsd));
			rspObj.setCnOffsetAmtUsd(InvSettlementUtil.bigdecimalNullToZero(cnOffsetAmtUsd));
			rspObj.setDisputedAmtUsd(InvSettlementUtil.bigdecimalNullToZero(disputeAmtUsd));
			rspObj.setPaidAmtUsd(InvSettlementUtil.bigdecimalNullToZero(paidAmtUsd));
			rspObj.setPaymentAmtUsd(InvSettlementUtil.bigdecimalNullToZero(paymentAmtUsd));
			rspObj.setWithHoldAmtUsd(InvSettlementUtil.bigdecimalNullToZero(withHoldAmtUsd));
			rspObj.setRematchableAmtUsd(InvSettlementUtil.bigdecimalNullToZero(rematchableAmtUsd));
			rspObj.setRemainingRematchAmtUsd(InvSettlementUtil.bigdecimalNullToZero(remainingRematchAmtUsd));
			
			Integer taxFlag = rspObj.getTaxFlag();
			String itemTaxCode = rspObj.getItemTaxCode();
			if (itemTaxCode != null && !taxFlag.equals(1)) {

				BigDecimal invLineTaxAmt = new BigDecimal("0");
				BigDecimal taxRate = new BigDecimal("0");
				Integer signedCo = invoiceSettlementMapper.getSignedCo(invoiceId);
				BigDecimal rate = invoiceSettlementMapper.getRate(itemTaxCode, signedCo);
				BigDecimal reverseTaxAmt = null;
				String taxAccount = invoiceSettlementMapper.getTaxAccount(itemTaxCode, signedCo);
				String reverseTaxAccount = invoiceSettlementMapper.getReverseTaxAccount(itemTaxCode, signedCo);
				String nonDeductAccount = invoiceSettlementMapper.getNonDeductAccount(itemTaxCode, signedCo);

				if (rate != null && rate.intValue() > 0) {
					BigDecimal divide = new BigDecimal("100");
					taxRate = rate.divide(divide);

				}
				invLineTaxAmt = invAmt.multiply(taxRate);
				rspObj.setItemTaxAmt((invLineTaxAmt == null) ? BigDecimal.ZERO : invLineTaxAmt);
				if (reverseTaxAccount != null && !reverseTaxAccount.equals("")) {
					reverseTaxAmt = (new BigDecimal("0")).subtract(invLineTaxAmt);
				}
				rspObj.setRate(rate);
				rspObj.setReverseTaxAccount(reverseTaxAccount);
				rspObj.setNonDeductAccount(nonDeductAccount);
				rspObj.setReverseTaxAmt((reverseTaxAmt == null) ? BigDecimal.ZERO : reverseTaxAmt);
			}

			// rspObj.setStatus(nullToEmptyString(dto.getLineStatus()));
			rspObj.setStatus(this.getStatusDescBySeq(dto.getCurrentStep()));
			lineItemList.add(rspObj);
		}

		response.setInvoiceLineItemList(lineItemList);
		response.setOffset(offset);
		response.setLimit(limit);
		if (lineItemDTOList.size() < limit) {
			response.setCount(lineItemDTOList.size());
		} else {
			response.setCount(limit);
		}
		response.setTotalCount(lineItemDTO.getTotalCount());

		return response;
	}

	@Override
	public EventLogListResponse getIsLineItemEventLog(String invoiceId, String lineItemId, Integer offset,
			Integer limit, String sortBy, String sortSequence, Boolean allData) throws InsightApplicationException {

		EventLogListResponse response = new EventLogListResponse();

		List<EventLogResponse> logList = new ArrayList<EventLogResponse>();

		Integer totalCount = invoiceSettlementMapper.getLineitemEventLogTotalCount(invoiceId, lineItemId);

		List<EventLogDTO> logDTOList = invoiceSettlementMapper.getLineitemEventLogList(invoiceId, lineItemId, offset,
				limit, sortBy, sortSequence, allData);

		// Query log from database
		if (logDTOList != null) {
			LOGGER.debug("logDTOList length : " + logDTOList.size());
		}
		EventLogDTO dto = null;
		
		if (logDTOList != null) {
		for (int i = 0; i < logDTOList.size(); i++) {

			dto = logDTOList.get(i);

			// rspObj-response objects in the response list
			EventLogResponse rspObj = new EventLogResponse();
			rspObj.setEventId(dto.getId());
			rspObj.setRefId(dto.getReferenceID());
			rspObj.setEventName(dto.getDocTypeDesc());
			rspObj.setEventType(dto.getDocType());
			rspObj.setEventDetail(dto.getDescription());
			rspObj.setOriginalFile(dto.getOriginalFile());
			rspObj.setFileAttachmenName(dto.getAttachment());
			rspObj.setCreateDate(dto.getLogDate());
			rspObj.setCreateUser(getUserFullName(dto.getLogUser()));
			rspObj.setEmailAddress(dto.getAction());
			logList.add(rspObj);

		}
		}

		response.setEventLogList(logList);
		response.setTotalCount(totalCount);
		response.setOffset(offset);
		response.setLimit(limit);
		response.setCount(logList.size());

		return response;
	}

	@Override
	public VendorListResponse getVendorList(VendorListRequestDTO reqDTO) throws InsightApplicationException {

		VendorListResponse response = new VendorListResponse();

		List<VendorResponse> vendorList = new ArrayList<VendorResponse>();
		String epicorCode = null;
		String coName = null;
		String address = null;

		if (reqDTO.getEpicorCode() != null && !"".equalsIgnoreCase(reqDTO.getEpicorCode())) {
			epicorCode = "%" + reqDTO.getEpicorCode() + "%";
		}

		if (reqDTO.getCoName() != null && !"".equalsIgnoreCase(reqDTO.getCoName())) {
			coName = "%" + reqDTO.getCoName() + "%";
		}

		if (reqDTO.getAddress() != null && !"".equalsIgnoreCase(reqDTO.getAddress())) {
			address = "%" + reqDTO.getAddress() + "%";
		}

		Integer totalCount = invoiceSettlementMapper.getVendorListCount(epicorCode, reqDTO.getId(), 
				(reqDTO.getType()!=null && reqDTO.getType().size()>0) ?  reqDTO.getType() : null
				,coName, address, reqDTO.getInclusive());

		LOGGER.debug(epicorCode);
		List<VendorListDTO> vendorDTOList = invoiceSettlementMapper.getVendorList(epicorCode, reqDTO.getId(),
				(reqDTO.getType()!=null && reqDTO.getType().size()>0) ?  reqDTO.getType() : null
				, coName, address, reqDTO.getInclusive(), reqDTO.getLimit(), reqDTO.getOffset(),
				reqDTO.getSortBy(), reqDTO.getSortSequence());

		if (vendorDTOList != null) {
			LOGGER.debug("vendorDTOList length : " + vendorDTOList.size());
		}
		VendorListDTO dto = null;
		if (vendorDTOList != null) {
		for (int i = 0; i < vendorDTOList.size(); i++) {

			dto = vendorDTOList.get(i);

			Boolean vendorVIP = false;
			String vendorVIPString = invoiceSettlementMapper.getVIPVendor(dto.getEpicorCode());
			if ("Y".equals(vendorVIPString)) {
				vendorVIP = true;
			}
			// rspObj-response objects in the response list
			VendorResponse rspObj = new VendorResponse();
			rspObj.setEpicorVendorCode(dto.getEpicorCode());
			rspObj.setVendorName(dto.getCoName());
			rspObj.setVendorAddr(dto.getAddress());
			rspObj.setVendorGroupName(dto.getGroupName());
			rspObj.setVendorGroupId(dto.getId());
			rspObj.setVendorType(dto.getType());
			rspObj.setVendorVIP(vendorVIP);
			rspObj.setPaymentGroupName(dto.getPaymentGroupName());
			rspObj.setPaymentGroupId(dto.getPaymentGroup());

			vendorList.add(rspObj);

		}
		}

		response.setVendorList(vendorList);
		response.setTotalCnt(totalCount);
		response.setCount(vendorList.size());
		response.setLimit(reqDTO.getLimit());
		response.setOffset(reqDTO.getOffset());

		return response;
	}

	@Override
	public InvoiceHeaderDetailResponse getInvoiceHeaderDetail(Integer invoiceId)
			throws InsightApplicationException {

	
		InvoiceHeaderDetailResponse respObj = new InvoiceHeaderDetailResponse();

		InvoiceHeaderDetailDTO dto = invoiceSettlementMapper.getInvoiceHeader(invoiceId);

		if (dto == null) {
			LOGGER.debug("Invoice not found");

			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0511", null, null));
		}

			// List<CreditNoteDetailResponse> creditNoteDetailList = new
			// ArrayList<CreditNoteDetailResponse>();
			String v = invoiceSettlementMapper.getVIPVendor(dto.getVendorCode());
			LOGGER.debug(v);

			// if (v == "Y") {
			if ("Y".equals(v)) {
				respObj.setVipVendorTag(true);
			} else {
				respObj.setVipVendorTag(false);
			}
			respObj.setVendorName(invoiceSettlementMapper.getVendorName(dto.getVendorCode()));

			if (invoiceSettlementMapper.getVendorName(dto.getVendorCode()) != null && !"".equals(dto.getVendorCode())) {
				respObj.setVendorNameText(
						invoiceSettlementMapper.getVendorName(dto.getVendorCode()) + "(" + dto.getVendorCode() + ")");
			} else {
				respObj.setVendorNameText("");
			}

			respObj.setInvoiceId(dto.getId());
			respObj.setInvoiceFullId(nullToEmptyString(InvSettlementUtil.getISId(dto.getId())));
			respObj.setStatus(nullToEmptyString(dto.getInvoiceStatus()));
			respObj.setCreator(nullToEmptyString(invoiceSettlementMapper.getActionUser(invoiceId, 1)));
			respObj.setCreatorFullname(getUserFullName(respObj.getCreator()));
			respObj.setCnVerifier(nullToEmptyString(invoiceSettlementMapper.getActionUser(invoiceId, 3)));
			respObj.setCnVerifierFullname(getUserFullName(respObj.getCnVerifier()));
			respObj.setFuncVerifier(nullToEmptyString(invoiceSettlementMapper.getActionUser(invoiceId, 4)));
			respObj.setFuncVerifierFullname(getUserFullName(respObj.getFuncVerifier()));
			respObj.setPaymentProcessor(nullToEmptyString(invoiceSettlementMapper.getActionUser(invoiceId, 10)));
			respObj.setPaymentProcessorFullname(nullToEmptyString(getUserFullName(respObj.getPaymentProcessor())));
			respObj.setVoucherProcessor(nullToEmptyString(invoiceSettlementMapper.getActionUser(invoiceId, 11)));
			respObj.setVoucherProcessorFullname(getUserFullName(respObj.getVoucherProcessor()));
			respObj.setCreatedBy(nullToEmptyString(dto.getCreateUser()));
			respObj.setCreatedByFullName(getUserFullName(dto.getCreateUser()));
			respObj.setCreatedAt(dto.getCreateDate());
			respObj.setLastUpdatedBy(nullToEmptyString(dto.getLastUpdUser()));
			respObj.setLastUpdatedByFullName(getUserFullName(dto.getLastUpdUser()));
			respObj.setLastUpdatedAt(dto.getLastUpdDate());
			if (dto.getSignedCo() == null) {
				respObj.setSignedCoId(0);
			} else {
				respObj.setSignedCoId(dto.getSignedCo());
			}
			respObj.setVendorCode(nullToEmptyString(dto.getVendorCode()));
			respObj.setPayToCode(nullToEmptyString(dto.getPaytoCode()));
			respObj.setPaymentCode(nullToEmptyString(dto.getPaymentCode()));
			respObj.setInvoiceNo(dto.getInvoiceNum());
			respObj.setNormalizedInvoiceNo(nullToEmptyString(dto.getNormalizedInvoiceNum()));
			respObj.setInvoiceReceivedDate(dto.getReceiveDate());
			respObj.setInvoiceDate(dto.getInvoiceDate());
			respObj.setPaymentDueDate(dto.getDueDate());
			respObj.setCurrencyCode(nullToEmptyString(dto.getCurrency()));
			respObj.setInvoiceAmt(dto.getInvoiceAmount());
			respObj.setInvoiceCurStep(dto.getInvCurrentStep());

			if (dto.getSignedCo() == null || dto.getSignedCo() == 0) {
				respObj.setChargeCompanyName(nullToEmptyString(dto.getChargeCompName()));
			} else {

				TblRegisteredCoDTO signedCo = invoiceSettlementMapper
						.findTblRegisteredCoById(dto.getSignedCo().intValue());

				if (StringUtils.isEmpty(signedCo.getBranch())) {
					respObj.setChargeCompanyName(signedCo.getConame());
				} else {
					respObj.setChargeCompanyName(signedCo.getConame() + " - " + signedCo.getBranch());
				}

				// set default GL code
				String defaultGlCode = invoiceSettlementMapper.getDefaultGlCode(dto.getSignedCo());
				LOGGER.debug("Default GL Code : " + defaultGlCode);

				respObj.setDefaultGlCode(defaultGlCode);

			}

			String paymentFlag = invoiceSettlementMapper.findPaymentFlagDesc(dto.getNettingFlag());
			respObj.setPaymentFlag(nullToEmptyString(paymentFlag));
			BigDecimal rateBigDecimal = invoiceSettlementMapper.getRateByCurrency(dto.getCurrency());
			if (rateBigDecimal != null) {
				respObj.setInvoiceAmtUsd(rateBigDecimal.doubleValue() * dto.getInvoiceAmount());
			}
			String paymentFlagCode = invoiceSettlementMapper.getPaymentFlagCode(paymentFlag);
			respObj.setPaymentFlagCode(nullToEmptyString(paymentFlagCode));

			CurrencyDescDTO cdto = invoiceSettlementMapper.getCurrencyDesc(dto.getCurrency());

			if (cdto != null) {

				respObj.setCurrencyDesc(nullToEmptyString(cdto.getDescription()));
			}

			respObj.setTotalPaidAmount(this.calPaidOrPaymentAmount(respObj.getInvoiceId(), "Paid", "h"));
			respObj.setTotalPaymentAmount(this.calPaidOrPaymentAmount(respObj.getInvoiceId(), "Payment", "h"));
			respObj.setTotalCnOffsetAmount(this.calCNOffsetAmount(respObj.getInvoiceId()));

			BigDecimal invAmount = invoiceSettlementMapper.calTotalInvAmount(respObj.getInvoiceId());
			if (invAmount == null) {
				invAmount = new BigDecimal(0);
			}
			respObj.setTotalWithholdAmount(
					invAmount.subtract(respObj.getTotalPaidAmount()).subtract(respObj.getTotalPaymentAmount()));
			respObj.setTotalChargedTaxAmount(this.calTotalInvChgTaxAmount(respObj.getInvoiceId()));
			respObj.setTotalCalculatedTaxAmount(this.calTotalInvTaxAmount(respObj.getInvoiceId()));

			String taxMsgCutOffDateStr = invoiceSettlementMapper.getTaxMessageCutOffDate();
			SimpleDateFormat taxMsgCutOffDateSdf = new SimpleDateFormat("yyyy-MM-dd");
			try {
				Date taxMsgCutOffDate = taxMsgCutOffDateSdf.parse(taxMsgCutOffDateStr);

				if (respObj.getCreatedAt().after(taxMsgCutOffDate)) {
					respObj.setIsAfterTaxMsgCutOff(new Boolean(true));
				} else {
					respObj.setIsAfterTaxMsgCutOff(new Boolean(false));
				}
			} catch (ParseException e) {
				LOGGER.error("Exception thrown when parse tax message cut off date", e);
				respObj.setIsAfterTaxMsgCutOff(new Boolean(false));
			}
            
			Integer matchedCount = invoiceSettlementMapper.getMatchedCICount(invoiceId);
			if(matchedCount == null){
				matchedCount = 0;
			}
			respObj.setMatchedCount(matchedCount);
			/*
			 * List<CreditNoteDetailDTO> creditNoteDetailDTOList =
			 * invoiceSettlementMapper.getCreditNote(invoiceId); for (int p = 0;
			 * p < creditNoteDetailDTOList.size(); p++) {
			 * CreditNoteDetailResponse rspObj = new CreditNoteDetailResponse();
			 * rspObj.setInvoiceLine(creditNoteDetailDTOList.get(p).
			 * getInvoiceLine());
			 * rspObj.setOriginalInvoiceId(creditNoteDetailDTOList.get(p).
			 * getOriginalInvoiceId());
			 * rspObj.setOriginalLineItemId(creditNoteDetailDTOList.get(p).
			 * getOriginalInvLineId());
			 * rspObj.setOriginalInvoiceLine(creditNoteDetailDTOList.get(p).
			 * getOrgInvoiceLine());
			 * rspObj.setInvoiceId(creditNoteDetailDTOList.get(p).getInvoiceId()
			 * );
			 * rspObj.setGcStatus(creditNoteDetailDTOList.get(p).getGcstatus());
			 * rspObj.setLineStatus(creditNoteDetailDTOList.get(p).getLineStatus
			 * ());
			 * 
			 * if (creditNoteDetailDTOList.get(p).getLineStatus() == null) {
			 * rspObj.setStatus(creditNoteDetailDTOList.get(p).getGcstatus()); }
			 * else { if
			 * (creditNoteDetailDTOList.get(p).getLineStatus().equals("")) {
			 * rspObj.setStatus(creditNoteDetailDTOList.get(p).getGcstatus()); }
			 * else {
			 * rspObj.setStatus(creditNoteDetailDTOList.get(p).getGcstatus() +
			 * "(" + creditNoteDetailDTOList.get(p).getLineStatus() + ")"); } }
			 * rspObj.setDesc(creditNoteDetailDTOList.get(p).getDescription());
			 * rspObj.setCurrency(creditNoteDetailDTOList.get(p).getCurrency());
			 * rspObj.setLineAmt(creditNoteDetailDTOList.get(p).getInvAmount());
			 * DecimalFormat df2 = new DecimalFormat("#,###,###.00"); double amt
			 * = creditNoteDetailDTOList.get(p).getAmount(); String amtnum =
			 * df2.format(amt);// new // Double(df2.format(amt)).doubleValue();
			 * rspObj.setCostItemId(creditNoteDetailDTOList.get(p).getCostItemId
			 * ()); if (creditNoteDetailDTOList.get(p).getCostItemId() > 0) {
			 * rspObj.setRefundAmt(amtnum); rspObj.setOffsetAmt(" "); } else if
			 * (creditNoteDetailDTOList.get(p).getOriginalInvLineId() > 0) {
			 * rspObj.setOffsetAmt(amtnum); rspObj.setRefundAmt(" "); } else {
			 * rspObj.setRefundAmt(" "); rspObj.setOffsetAmt(" "); }
			 * creditNoteDetailList.add(rspObj); }
			 * respObj.setCreditNoteList(creditNoteDetailList);
			 */
			
		return respObj;
	}

	@Override
	public CreditNoteDetailListResponse getLinkedCreditNoteDetail(Integer invoiceId, Integer offset, Integer limit,
			String sortBy, String sortSequence) throws InsightApplicationException {

		CreditNoteDetailListResponse response = new CreditNoteDetailListResponse();
		List<CreditNoteDetailResponse> creditNoteDetailList = new ArrayList<CreditNoteDetailResponse>();
		List<CreditNoteDetailDTO> creditNoteDetailDTOList = invoiceSettlementMapper.getLinkedCreditNote(invoiceId,
				offset, limit, sortBy, sortSequence);

		CreditNoteDetailDTO tmpCNDetailDTO = null;

		for (int p = 0; p < creditNoteDetailDTOList.size(); p++) {
			CreditNoteDetailResponse rspObj = new CreditNoteDetailResponse();
			DecimalFormat df2 = new DecimalFormat("#,###,###.00");

			tmpCNDetailDTO = creditNoteDetailDTOList.get(p);
			rspObj.setInvoiceLineItemId(tmpCNDetailDTO.getId());
			rspObj.setInvoiceLine(tmpCNDetailDTO.getInvoiceLine());
			rspObj.setOriginalInvoiceId(tmpCNDetailDTO.getOriginalInvoiceId());
			rspObj.setOriginalLineItemId(tmpCNDetailDTO.getOriginalInvLineId());
			rspObj.setOriginalInvoiceLine(tmpCNDetailDTO.getOrgInvoiceLine());
			rspObj.setInvoiceId(tmpCNDetailDTO.getInvoiceId());
			rspObj.setInvoiceFullId(InvSettlementUtil.getISId(tmpCNDetailDTO.getInvoiceId()));
			rspObj.setGcStatus(tmpCNDetailDTO.getGcstatus());
			rspObj.setLineStatus(tmpCNDetailDTO.getLineStatus());

			if (tmpCNDetailDTO.getLineStatus() == null) {
				rspObj.setStatus(tmpCNDetailDTO.getGcstatus());
			} else {
				if (tmpCNDetailDTO.getLineStatus().equals("")) {
					rspObj.setStatus(tmpCNDetailDTO.getGcstatus());
				} else {
					rspObj.setStatus(tmpCNDetailDTO.getGcstatus() + "(" + tmpCNDetailDTO.getLineStatus() + ")");
				}
			}
			rspObj.setDesc(tmpCNDetailDTO.getDescription());
			rspObj.setCurrency(tmpCNDetailDTO.getCurrency());

			// rspObj.setLineAmt(tmpCNDetailDTO.getInvAmount());

			double amt = tmpCNDetailDTO.getAmount();
			double lineAmt = tmpCNDetailDTO.getInvAmount();
			String amtnum = df2.format(amt);// new
			String lineAmtNum = df2.format(lineAmt);

			// double testDn = 0.00;
			// String testDnNum = df2.format(testDn);
			// System.out.println(testDn == 0); ---result true
			// System.out.println(df2.format(testDn));

			// Double(df2.format(amt)).doubleValue();
			if (lineAmt == 0) {

				rspObj.setLineAmt("");

			} else {

				rspObj.setLineAmt(lineAmtNum);
			}

			if (".00".equals(amtnum)) {

				amtnum = "";
			}

			rspObj.setCostItemId(intZeroToEmpty(tmpCNDetailDTO.getCostItemId()));
			if (tmpCNDetailDTO.getCostItemId() > 0) {
				rspObj.setRefundAmt(amtnum);
				rspObj.setOffsetAmt("");
			} else if (tmpCNDetailDTO.getOriginalInvLineId() > 0) {
				rspObj.setOffsetAmt(amtnum);
				rspObj.setRefundAmt("");
			} else {
				rspObj.setRefundAmt("");
				rspObj.setOffsetAmt("");
			}
			creditNoteDetailList.add(rspObj);
		}
		response.setCreditNoteList(creditNoteDetailList);
		response.setTotalCount(invoiceSettlementMapper.getLinkedCreditNoteTotalCount(invoiceId));
		response.setOffset(offset);
		response.setLimit(limit);

		response.setCount(creditNoteDetailList.size());

		return response;
	}

	@Override
	public PayToListResponse getPayToCode(Integer signedCompanyId, String vendorCode, String username, Integer offset,
			Integer limit, String sortBy, String sortSequence) throws InsightApplicationException {
		String dbName = invoiceSettlementMapper.getEpicorDbName(signedCompanyId);
		LOGGER.debug("" + offset);
		LOGGER.debug("" + limit);
		if (dbName == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0512", null, null));
		} else {
			dbName = InvSettleConstants.EPICOR_DB_PREFIX + dbName;
			UriComponentsBuilder builder = UriComponentsBuilder
					.fromHttpUrl(insightWsPathUtil.getEpicorPayToListWsUrl());
			builder.queryParam("db_name", dbName);
			builder.queryParam("vendor_code", vendorCode);

			builder.queryParam("offset", offset);
			builder.queryParam("limit", limit);
			builder.queryParam("sort_by", sortBy);
			if (sortSequence != null) {
				builder.queryParam("sort_sequence", sortSequence);
			}
			PayToListResponse rtnResponse = this.restClientFactory.get(username, builder.toUriString(), null,
					new TypeReference<PayToListResponse>() {
					});

			return rtnResponse;
		}
	}

	@Override
	public PaymentTypeListResponse getPaymentType(Integer signedCompanyId, String username)
			throws InsightApplicationException {
		String dbName = invoiceSettlementMapper.getEpicorDbName(signedCompanyId);

		if (dbName == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0512", null, null));
		} else {
			dbName = InvSettleConstants.EPICOR_DB_PREFIX + dbName;
			UriComponentsBuilder builder = UriComponentsBuilder
					.fromHttpUrl(insightWsPathUtil.getEpicorPaymentTypeListWsUrl());
			builder.queryParam("db_name", dbName);

			PaymentTypeListResponse rtnResponse = this.restClientFactory.get(username, builder.toUriString(), null,
					new TypeReference<PaymentTypeListResponse>() {
					});

			return rtnResponse;
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public CreateLineItemListResponse createLineItem(Integer invoiceId, List<LineItemListRequestDTO> lineItemList,
			String username) throws InsightApplicationException {
		CreateLineItemListResponse response = new CreateLineItemListResponse();
		Double taxRate = invoiceSettlementMapper.getTaxCeiling(invoiceId);
		if (taxRate == null) {
			taxRate = invoiceSettlementMapper.getTaxRate(invoiceId);
			if (taxRate == null) {
				taxRate = (double) 0;
			}
		}

		Double invoiceAmt = invoiceSettlementMapper.getInvoiceAmount(invoiceId);
		List<CreateLineItemResponse> lineList = new ArrayList<CreateLineItemResponse>();
		LineItemListRequestDTO dto = null;
		for (int i = 0; i < lineItemList.size(); i++) {
			dto = lineItemList.get(i);
			Map<String, Object> insertLineItemMapper = new HashMap<String, Object>();
			insertLineItemMapper.put("invoiceId", invoiceId);
			insertLineItemMapper.put("lastUpdateUser", username);
			insertLineItemMapper.put("invoiceLine", dto.getInvoiceLine());
			insertLineItemMapper.put("description", dto.getDescription().replaceAll("[\'\"]", ""));
			insertLineItemMapper.put("periodFrom", dto.getPeriodFrom());
			insertLineItemMapper.put("periodTo", dto.getPeriodTo());
			insertLineItemMapper.put("chargeQty", dto.getChargeQty());
			insertLineItemMapper.put("vendorRef", dto.getVendorRef());
			insertLineItemMapper.put("poNum", dto.getPoNum());
			insertLineItemMapper.put("invoiceAmt", dto.getInvoiceAmt());
			insertLineItemMapper.put("disputeAmount", dto.getDisputeAmt());
			if (dto.getNettingFlag() != null) {
				insertLineItemMapper.put("nettingFlag", dto.getNettingFlag());

			}

			Integer taxFlag;
			if (dto.getTaxFlag() == null) {
				insertLineItemMapper.put("taxFlag", 0);
				taxFlag = 0;

			} else {
				insertLineItemMapper.put("taxFlag", dto.getTaxFlag());
				taxFlag = dto.getTaxFlag();

			}

			insertLineItemMapper.put("glCode", dto.getGlCode().replaceAll("[,]", ""));

			insertLineItemMapper.put("taxCode", dto.getTaxCode());
			if (dto.getItemTaxAmt() == null) {
				LOGGER.debug(String.valueOf(dto.getItemTaxAmt()));
			}
			if (dto.getItemReverseTaxAmt() == null) {
				LOGGER.debug(String.valueOf(dto.getItemReverseTaxAmt()));
			}
			Double taxAmt = dto.getItemTaxAmt();
			Double reverseAmt = dto.getItemReverseTaxAmt();
			Double itemTaxAmt = taxAmt + reverseAmt;
			if (dto.getTaxFlag().equals(1)) {
				insertLineItemMapper.put("taxAmount", itemTaxAmt);
			} else {
				insertLineItemMapper.put("taxAmount", 0.0000);
			}

			insertLineItemMapper.put("prRequester", dto.getPrRequester());
			Double invAmount = dto.getInvoiceAmt();
			String recordType = null;
			if (invAmount >= 0) {
				insertLineItemMapper.put("recordType", "Charge");
				recordType = "Charge";
			} else if (invAmount < 0) {
				insertLineItemMapper.put("recordType", "CN");
				recordType = "CN";
			}
			int dataid = 0;
			Double matchSum;
			if (taxFlag > 0 && dataid > 0 && recordType.equals("Charge")) {
				matchSum = (double) 0;
			} // wait until we got the update on UI
			Boolean disputed = Integer.valueOf(dto.getLineStatus().indexOf("Disputed", 0)).equals(-1);
			if (dto.getDisputeAmt() > 0 && dto.getPaymentAmt().equals(0.0000) && dto
					.getDisputeAmt() >= Math.round((invAmount - dto.getPaidAmt() + dto.getCnOffsetAmt()) * 10000.0)
							/ 10000.0) {
				insertLineItemMapper.put("lineStatus", "Disputed");

			} else if (Boolean.valueOf(disputed).equals(true)) {
				insertLineItemMapper.put("lineStatus", "");
			}
			Integer currentStep = null;
			if (dto.getCurrentStep() == null || dto.getCurrentStep().toString().equals("undefined")) {
				currentStep = 1;
				dto.setCurrentStep(currentStep);
			}
			if (dto.getInvCurrentStep().equals(0)) {
				insertLineItemMapper.put("lineStatus", dto.getInvoiceStatus());
				currentStep = dto.getInvCurrentStep();
				dto.setCurrentStep(currentStep);
			}
			Integer nextStepValue = null;
			if (invAmount >= 0) {
				LOGGER.debug("CurrentStep: " + String.valueOf(dto.getCurrentStep()));
				if (dto.getCurrentStep().equals(1)) {
					Double WithHoldAmount = (double) Math.round(
							(invAmount - dto.getPaidAmt() - dto.getPaymentAmt() + dto.getCnOffsetAmt()) * 10000.0)
							/ 10000;

					if (invAmount.equals(0.0000)) {
						nextStepValue = getNextISSequence(12, recordType);
					} else if ((WithHoldAmount.equals(0.0000) && taxFlag.equals(0))
							|| (taxFlag > 0 && taxRate >= (invAmount / invoiceAmt))) {
						nextStepValue = getNextISSequence(4, recordType);
					} else {
						nextStepValue = getNextISSequence(dto.getCurrentStep(), recordType);
					}
					LOGGER.debug("NextStepValue: " + String.valueOf(nextStepValue));
					insertLineItemMapper.put("lineStatus", "");
					insertLineItemMapper.put("currentStep", nextStepValue);
				} else {
					if (dto.getPaymentAmt().equals(0.0000)) {
						if (dto.getDisputeAmt().equals(0.0000)) {
							nextStepValue = getNextISSequence(12, recordType);
							LOGGER.debug("NextStepValue: " + String.valueOf(nextStepValue));
							insertLineItemMapper.put("lineStatus", "");
							insertLineItemMapper.put("currentStep", nextStepValue);
						}
					}
				}
			} else if (invAmount < 0) {
				if (dto.getCurrentStep().equals(10)) {
					// wait UI update
				}
			}
			// Add event log in each item when status changed
			if (dto.getCurrentStep().equals(nextStepValue)) {
				insertLineItemMapper.put("currentStep", dto.getCurrentStep());
			}
			insertLineItemMapper.put("createUser", username);

			invoiceSettlementMapper.insertLineItem(insertLineItemMapper);
			String newInvLnId = String.valueOf(insertLineItemMapper.get("returnedId"));
			CreateLineItemResponse lineItem = new CreateLineItemResponse();
			lineItem.setLineItemId(newInvLnId);
			lineItem.setInvoiceLine(dto.getInvoiceLine());
			lineList.add(lineItem);

		}
		response.setLineItemList(lineList);
		return response;

	}

	@Override
	public EventLogAttachedDocumentResponse getEventLogAttachedDocument(int id, Boolean withAttachment)
			throws InsightApplicationException {

		EventLogAttachedDocumentResponse response = new EventLogAttachedDocumentResponse();

		// 1.Query InSight database for event detail
		EventLogAttachedDocumentDTO docDTO = invoiceSettlementMapper.getEventLogAttachedDocument(id);
		// 2.Query for type_desc
		EventLogAttachedDocumentTypeDescDTO typeDescDTO = invoiceSettlementMapper
				.getEventLogAttachedDocumentTypeDesc(docDTO.getDocType());
		response.setId(id);
		response.setType(nullToEmptyString(docDTO.getDocType()));
		// type_desc = query:
		// invoiceSettlementMapper.getEventLogAttachedDocumentTypeDesc
		if (typeDescDTO != null && !"".equals(typeDescDTO.getDescription())) {
			response.setTypeDesc(nullToEmptyString(typeDescDTO.getDescription()));
		} else {
			response.setTypeDesc("");
		}
		response.setDetail(nullToEmptyString(docDTO.getDescription()));
		response.setAttachmentFilename(nullToEmptyString(docDTO.getAttachment()));

		// attachment_content = Base64 encoded file content
		if (docDTO.getAttachment() != null && !"".equals(docDTO.getAttachment())) {

			// new file object
			File source = new File(
					insightPropertiesUtil.getEventLogImageFileSourcePath() + File.separator + docDTO.getAttachment());
			// File source = new
			// File(insightPropertiesUtil.getEventLogImageFileSourcePath() +
			// File.separator + "test_v1726.pdf");
			try {

				response.setAttachmentContent(InvSettlementUtil.getFileByteString(source));

			} catch (IOException e) {
				LOGGER.error("InvSettleServiceImpl.convertFileToString exception!!!", e);
				response.setAttachmentContent("");
			} catch (Exception e) {
				LOGGER.error("InvSettleServiceImpl.convertFileToString exception!!!", e);
				response.setAttachmentContent("");
			}
		} else {
			response.setAttachmentContent("");
		}

		// response.getAttachmentContent();
		response.setCreateDate(docDTO.getLogDate());
		response.setCreatedBy(nullToEmptyString(docDTO.getLogUser()));

		response.setCreatedByFullName(getUserFullName(docDTO.getLogUser()));
		// if (docDTO.getAction() != null && (docDTO.getAction()).indexOf("@")
		// != -1) {
		// response.setEmail(docDTO.getAction());
		// } else {
		// response.setEmail("");
		// }
		String[] actionCollection;
		if (docDTO.getAction() == null || "".equals(docDTO.getAction())) {
			actionCollection = null;
		} else {
			actionCollection = docDTO.getAction().split(";");
		}

		response.setEmail(actionCollection);
		return response;
	}

	private String convertFileToString(File file) throws IOException {

		byte[] tmpByteArr = Files.readAllBytes(file.toPath());
		// return new String(Base64.getEncoder().encode(bytes));
		return Base64.getEncoder().encodeToString(tmpByteArr);

	}

	// private String convertFileToString(File file) throws IOException {
	//
	// byte[] tmpByteArr = Files.readAllBytes(file.toPath());
	// //return new String(Base64.getEncoder().encode(bytes));
	// return new String(Base64.encodeBytes(tmpByteArr));
	//
	// }

	@Override
	@Transactional(rollbackFor = Exception.class)
	public CreateInvoiceResponse createInvoice(CreateInvoiceRequestDTO reqDTO) throws InsightApplicationException {

		Integer newInvoiceId = null;
		CreateInvoiceResponse response = new CreateInvoiceResponse();
		// 1.Insert data into table tblIsInvoice
		Map<String, Object> insertInvoiceHeaderMapper = new HashMap<String, Object>();
		insertInvoiceHeaderMapper.put("signedCompanyId", reqDTO.getSignedCompanyId());
		insertInvoiceHeaderMapper.put("vendorCode", reqDTO.getVendorCode());
		if (reqDTO.getInvoiceNo() != null) {
			insertInvoiceHeaderMapper.put("invoiceNum", reqDTO.getInvoiceNo().trim());
			insertInvoiceHeaderMapper.put("normalizedInvoiceNum", reqDTO.getNormalizedInvoiceNo());
		} else {
			insertInvoiceHeaderMapper.put("invoiceNum", "");
			insertInvoiceHeaderMapper.put("normalizedInvoiceNum", "");
		}
		insertInvoiceHeaderMapper.put("receiveDate", reqDTO.getReceiveDate());
		insertInvoiceHeaderMapper.put("invoiceDate", reqDTO.getInvoiceDate());
		insertInvoiceHeaderMapper.put("paymentDueDate", reqDTO.getPaymentDueDate());
		insertInvoiceHeaderMapper.put("currency", reqDTO.getCurrency());
		insertInvoiceHeaderMapper.put("invoiceAmount", reqDTO.getInvoiceAmt());
		insertInvoiceHeaderMapper.put("otherSignedCompany", reqDTO.getOtherSignedCompany());
		insertInvoiceHeaderMapper.put("payToCode", reqDTO.getPayToCode());
		insertInvoiceHeaderMapper.put("paymentCode", reqDTO.getPaymentCode());
		insertInvoiceHeaderMapper.put("nettingFlag", reqDTO.getNettingFlag());
		insertInvoiceHeaderMapper.put("lastUpdateUser", reqDTO.getUsername());
		insertInvoiceHeaderMapper.put("createUser", reqDTO.getUsername());
		insertInvoiceHeaderMapper.put("username", reqDTO.getUsername());
		insertInvoiceHeaderMapper.put("invoiceStatus", reqDTO.getInvoiceStatus());  //Added by Alan Ko

		invoiceSettlementMapper.insertInvoiceHeader(insertInvoiceHeaderMapper);
		newInvoiceId = Integer.valueOf(String.valueOf(insertInvoiceHeaderMapper.get("returnedId")));
		LOGGER.debug("invoiceId: " + String.valueOf(newInvoiceId));
		// 2.Insert data into table tblPCTActFlow
		List<CreateInvoiceGetGenericCodeDTO> flowDTO = invoiceSettlementMapper.getGenericCodeForInsertPCActFlow();

		/*
		 * cn_verifier - Verified_3 functional_verifier - Verified_4
		 * payment_processor - Verified_10 voucher_processor - Verified_11
		 */

		for (int i = 0; i < flowDTO.size(); i++) {

			CreateInvoiceGetGenericCodeDTO dto = flowDTO.get(i);
			Map<String, Object> insertInvoiceHeaderPCActFlowMapper = new HashMap<String, Object>();
			insertInvoiceHeaderPCActFlowMapper.put("newInvoiceId", newInvoiceId);
			insertInvoiceHeaderPCActFlowMapper.put("sequence", dto.getSequence());
			// Role field of table tblPCTActFlow can not be null(error
			// occurred)
			insertInvoiceHeaderPCActFlowMapper.put("roleName", nullToEmptyString(dto.getRoleName()));
			insertInvoiceHeaderPCActFlowMapper.put("status", nullToEmptyString(dto.getStatus()));
			if (i == 0) {
				insertInvoiceHeaderPCActFlowMapper.put("username", reqDTO.getUsername());
			} else {
				if (dto.getSequence() == 3) {
					insertInvoiceHeaderPCActFlowMapper.put("username", nullToEmptyString(reqDTO.getCnVerifier()));
				} else if (dto.getSequence() == 4) {
					insertInvoiceHeaderPCActFlowMapper.put("username",
							nullToEmptyString(reqDTO.getFunctionalVerifier()));
				} else if (dto.getSequence() == 10) {
					insertInvoiceHeaderPCActFlowMapper.put("username", nullToEmptyString(reqDTO.getPaymentProcesor()));
				} else if (dto.getSequence() == 11) {
					insertInvoiceHeaderPCActFlowMapper.put("username", nullToEmptyString(reqDTO.getVoucherProcessor()));
				} else {
					insertInvoiceHeaderPCActFlowMapper.put("username", "");
				}
			}
			invoiceSettlementMapper.insertInvoiceHeaderPCActFlow(insertInvoiceHeaderPCActFlowMapper);
		}
		response.setInvoiceId(newInvoiceId);
		return response;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public UpdateInvoiceResponse updateInvoice(UpdateInvoiceRequestDTO reqDTO,
			List<InsertISEventLogRequest> eventLogList, List<DeleteInvoiceItemDTO> delItemList,
			List<UpdateInvoiceLineItemDTO> lineItemList, String nextAction, String nextActionParm,
			String nextActionObjStep, String invoiceStatusValue, Integer invCurrentStep, Boolean saveLineItemOnly,
			Integer saveLineItemLineNumber, String username) throws InsightApplicationException {

		UpdateInvoiceResponse response = new UpdateInvoiceResponse();

		// remove the checking first
		saveLineItemOnly = new Boolean(false);

		try {
			// 1.update data into table tblIsInvoice
			Map<String, Object> updateInvoiceHeaderMapper = new HashMap<String, Object>();
			updateInvoiceHeaderMapper.put("signedCompanyId", reqDTO.getSignedCompanyId());
			updateInvoiceHeaderMapper.put("vendorCode", reqDTO.getVendorCode());
			if (reqDTO.getInvoiceNo() != null) {
				updateInvoiceHeaderMapper.put("invoiceNum", reqDTO.getInvoiceNo().trim());
				updateInvoiceHeaderMapper.put("normalizedInviceNum", reqDTO.getNormalizedInvoiceNo());
			} else {
				updateInvoiceHeaderMapper.put("invoiceNum", "");
				updateInvoiceHeaderMapper.put("normalizedInviceNum", "");
			}
			// updateInvoiceHeaderMapper.put("normalizedInviceNum",
			// reqDTO.getNormalizedInvoiceNo());
			updateInvoiceHeaderMapper.put("receiveDate", reqDTO.getReceiveDate());
			updateInvoiceHeaderMapper.put("invoiceDate", reqDTO.getInvoiceDate());
			updateInvoiceHeaderMapper.put("paymentDueDate", reqDTO.getPaymentDueDate());
			updateInvoiceHeaderMapper.put("currency", reqDTO.getCurrency());
			updateInvoiceHeaderMapper.put("invoiceAmount", reqDTO.getInvoiceAmt());
			updateInvoiceHeaderMapper.put("otherSignedCompany", reqDTO.getOtherSignedCompany());
			updateInvoiceHeaderMapper.put("payToCode", reqDTO.getPayToCode());
			updateInvoiceHeaderMapper.put("paymentCode", reqDTO.getPaymentCode());
			updateInvoiceHeaderMapper.put("nettingFlag", reqDTO.getNettingFlag());
			updateInvoiceHeaderMapper.put("username", reqDTO.getUsername());
			updateInvoiceHeaderMapper.put("invoiceId", reqDTO.getInvoiceId());
			// updateInvoiceHeaderMapper.put("createUser",reqDTO.getUsername());
			invoiceSettlementMapper.updateInvoiceHeader(updateInvoiceHeaderMapper);

			// 2.update data into table tblPCTActFlow
			List<UpdateInvoiceGetGenericCodeDTO> sequenceDTO = invoiceSettlementMapper
					.getGenericCodeForUpdatePCActFlow();

			for (int i = 0; i < sequenceDTO.size(); i++) {
				UpdateInvoiceGetGenericCodeDTO dto = sequenceDTO.get(i);

				Map<String, Object> updateInvoiceHeaderPCActFlowMapper = new HashMap<String, Object>();
				updateInvoiceHeaderPCActFlowMapper.put("invoiceId", reqDTO.getInvoiceId());
				updateInvoiceHeaderPCActFlowMapper.put("sequence", dto.getSequence());

				// cn_verifier - Verified_3; functional_verifier -
				// Verified_4;payment_processor - Verified_10 or
				// Verified_12;voucher_processor - Verified_11
				// Verified_n = Verified_ + sequence
				if (dto.getSequence() == 12 || dto.getSequence() == 10) {
					updateInvoiceHeaderPCActFlowMapper.put("verifiedUser", reqDTO.getPaymentProcesor());
					invoiceSettlementMapper.updateInvoiceHeaderPCActFlow(updateInvoiceHeaderPCActFlowMapper);
				} else if (dto.getSequence() == 3) {
					updateInvoiceHeaderPCActFlowMapper.put("verifiedUser", reqDTO.getCnVerifier());
					invoiceSettlementMapper.updateInvoiceHeaderPCActFlow(updateInvoiceHeaderPCActFlowMapper);
				} else if (dto.getSequence() == 4) {
					updateInvoiceHeaderPCActFlowMapper.put("verifiedUser", reqDTO.getFunctionalVerifier());
					invoiceSettlementMapper.updateInvoiceHeaderPCActFlow(updateInvoiceHeaderPCActFlowMapper);
				} else if (dto.getSequence() == 11) {
					updateInvoiceHeaderPCActFlowMapper.put("verifiedUser", reqDTO.getVoucherProcessor());
					invoiceSettlementMapper.updateInvoiceHeaderPCActFlow(updateInvoiceHeaderPCActFlowMapper);
				}
			}

			// insert invoice header event log
			InsertISEventLogRequest eventLogRequest = null;
			InsertISEventLogResponse eventLogResponse;
			if (eventLogList != null && eventLogList.size() > 0) {
				for (int i = 0; i < eventLogList.size(); i++) {
					eventLogRequest = eventLogList.get(i);
					InsertISEventLogDTO reqEventLogDTO = new InsertISEventLogDTO();
					reqEventLogDTO.setInvoiceId(reqDTO.getInvoiceId());
					reqEventLogDTO.setEventType(eventLogRequest.getEventType());
					reqEventLogDTO.setEventDetail(eventLogRequest.getEventDetail());
					reqEventLogDTO.setAttachmentFilename(eventLogRequest.getAttachmentFilename());
					reqEventLogDTO.setAttachmentUploadContent(eventLogRequest.getAttachmentUploadContent());
					reqEventLogDTO.setEmailAddress(eventLogRequest.getEmailAddress());

					eventLogResponse = insertISEventLog(reqEventLogDTO, username);

					if (!eventLogResponse.getSendEmailResult()) {
						response.setSendEmailResult(false);
					}

					LOGGER.debug("Event Log Inserted");
				}
			}

			// update LineItem and related action
			UpdateInvoiceLineItemListResponse lineItemResponse = this.updateLineItem(reqDTO.getInvoiceId(),
					reqDTO.getSignedCompanyId(), delItemList, lineItemList, nextAction, nextActionParm,
					nextActionObjStep, invoiceStatusValue, invCurrentStep, saveLineItemOnly, saveLineItemLineNumber,
					username);

			if (!lineItemResponse.getSendEmailResult()) {
				response.setSendEmailResult(false);
			}

		} catch (InsightApplicationException inAppEx) {
			LOGGER.error("Exception thrown when updating invoice", inAppEx);

		} catch (Exception ex) {
			LOGGER.error("Exception thrown when updating invoice", ex);
			throw new InsightApplicationException(messageSource.getMessage("IS.IS.E0513", null, null), ex);
		}

		/*
		 * LOGGER.debug("Success, manually roll back"); throw new
		 * InsightApplicationException(InsightApplicationException.
		 * CUSTOM_EXCEPTION, "Manually roll back for testing");
		 */

		response.setInvoiceId(reqDTO.getInvoiceId());
		return response;
	}

	@Override
	public InvoiceSearchListResponse invoiceSearch(InvoiceSearchListDTO reqDTO, String username)
			throws InsightApplicationException {

		LOGGER.debug("point 1");

		if (reqDTO.getInvoiceID() != null && !reqDTO.getInvoiceID().equals("")) {
			List<Integer> idArray = InvSettlementUtil.idArray(reqDTO.getInvoiceID());
			LOGGER.debug("idArray: " + idArray);
			reqDTO.setIdArray(idArray);
		}

		if (reqDTO.getCostItemID() != null && !reqDTO.getCostItemID().equals("")) {
			reqDTO.setCostItemID(InvSettlementUtil.costItemId(reqDTO.getCostItemID()));
		}

		LOGGER.debug("point 2");

		List<InvoiceSearchResponse> list = new ArrayList<InvoiceSearchResponse>();
		List<String> role = (invoiceSettlementMapper.selectLoginUserRoles(username));

		if (reqDTO.getIsMyAction()) {
			reqDTO.setSequence(invoiceSettlementMapper.selectAllIsSequence(role));
		}

		LOGGER.debug("point 3");

		List<String> groupId = invoiceSettlementMapper.groupIdForNonViewOnlyRole(role);
		List<String> loginNames = invoiceSettlementMapper.loginNamesForNonViewOnlyRole(groupId, username);
		String filter1 = invoiceSettlementMapper.selectUserFilter(username);
		String[] filter1List = {};
		if (filter1 != null) {
			if (!("ALL").equalsIgnoreCase(filter1)) {
				filter1List = filter1.split(",", -1);
			}
		}

		LOGGER.debug("point 4");

		reqDTO.setFilter1List(filter1List);
		reqDTO.setLoginNames(loginNames);
		reqDTO.setRole(role);

		// List<String> idList =
		// invoiceSettlementMapper.selectDistinctId(filter1List, role,
		// loginNames);
		// if (idList.size() == 0) {
		// throw new
		// InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
		// messageSource.getMessage("IS.IS.E0514", null, null));
		// } else {
		// reqDTO.setIdList(idList);
		// }

		LOGGER.debug("point 5");

		if (reqDTO.getIsMyAction()) {
			reqDTO.setTotalCount(invoiceSettlementMapper.getMyActionInvoiceSearchCount(reqDTO));
		} else {
			reqDTO.setTotalCount(invoiceSettlementMapper.getInvoiceSearchCount(reqDTO));
		}

		LOGGER.debug("point 6");

		List<InvoiceSearchListDTO> invoiceSearchList = null;
		// if (!reqDTO.getCountOnly()) {
		if (reqDTO.getIsMyAction()) {
			invoiceSearchList = invoiceSettlementMapper.getMyActionInvoiceSearch(reqDTO);
		} else {
			invoiceSearchList = invoiceSettlementMapper.getInvoiceSearch(reqDTO);
		}

		LOGGER.debug("point 7");

		for (InvoiceSearchListDTO invoiceSearchDto : invoiceSearchList) {
			InvoiceSearchResponse obj = new InvoiceSearchResponse();

			LOGGER.debug("point 7.1");

			Double totalPaidOrPaymentAmount = invoiceSettlementMapper
					.totalPaidOrPaymentAmount(invoiceSearchDto.getInvoiceIDInt());
			totalPaidOrPaymentAmount = (totalPaidOrPaymentAmount != null) ? totalPaidOrPaymentAmount : 0;

			LOGGER.debug("point 7.2");
			Double totalPaidAmount = totalPaidOrPaymentAmount;

			Double chargeableItemAmt = invoiceSettlementMapper.chargeableItemAmt(invoiceSearchDto.getInvoiceIDInt());
			chargeableItemAmt = (chargeableItemAmt != null) ? chargeableItemAmt : 0;

			LOGGER.debug("point 7.3");
			Double creditNoteItemPaidAmt = invoiceSettlementMapper
					.creditNoteItemPaidAmt(invoiceSearchDto.getInvoiceIDInt());
			creditNoteItemPaidAmt = (creditNoteItemPaidAmt != null) ? creditNoteItemPaidAmt : 0;

			Double chargeAmt = invoiceSettlementMapper.chargeAmt(invoiceSearchDto.getInvoiceIDInt());
			chargeAmt = (chargeAmt != null) ? chargeAmt : 0;

			Double totalPaymentAmount = chargeableItemAmt + chargeAmt - creditNoteItemPaidAmt;

			Double totalInvAmount = invoiceSettlementMapper.totalInvAmount(invoiceSearchDto.getInvoiceIDInt());
			totalInvAmount = (totalInvAmount != null) ? totalInvAmount : 0;

			Double totaCNOffsetAmount = invoiceSettlementMapper.totaCNOffsetAmount(invoiceSearchDto.getInvoiceIDInt());
			totaCNOffsetAmount = (totaCNOffsetAmount != null) ? totaCNOffsetAmount : 0;

			Double totalWithholdAmount = totalInvAmount - totalPaidAmount - totalPaymentAmount;

			LOGGER.debug("point 7.4");

			obj.setInvoiceID(invoiceSearchDto.getInvoiceIDInt());
			obj.setInvoiceDisplayID(InvSettlementUtil.getISId(invoiceSearchDto.getInvoiceIDInt()));
			obj.setStatus(invoiceSearchDto.getStatus());

			InvoiceSearchListDTO actionUser = invoiceSettlementMapper
					.getISListActionUser(invoiceSearchDto.getInvoiceIDInt());
			if (actionUser != null) {
				obj.setCreator(getUserFullName(actionUser.getCreator()));
				obj.setCreatorLogin(actionUser.getCreator());
				obj.setCnVerifier(getUserFullName(actionUser.getCnVerifier()));
				obj.setCnVerifierLogin(actionUser.getCnVerifier());
				obj.setFunctionalVerifier(getUserFullName(actionUser.getFunctionalVerifier()));
				obj.setFunctionalVerifierLogin(actionUser.getFunctionalVerifier());
				obj.setPaymentProcessor(getUserFullName(actionUser.getPaymentProcessor()));
				obj.setPaymentProcessorLogin(actionUser.getPaymentProcessor());
				obj.setVoucherProcessor(getUserFullName(actionUser.getVoucherProcessor()));
				obj.setVoucherProcessorLogin(actionUser.getVoucherProcessor());
			}

			LOGGER.debug("point 7.5");

			obj.setCreateUser(getUserFullName(invoiceSearchDto.getCreateUser()));
			obj.setCreateDate(invoiceSearchDto.getCreateDate());
			obj.setLastUpdateUser(getUserFullName(invoiceSearchDto.getLastUpdateUser()));
			obj.setLastUpdateDate(invoiceSearchDto.getLastUpdateDate());
			obj.setSignedCompanyID(invoiceSearchDto.getSignedCompanyID());
			obj.setChargeToCompany(invoiceSearchDto.getChargeToCompany());
			if (obj.getSignedCompanyID() != null && obj.getSignedCompanyID().equals(0)) {
				obj.setSignedCompanyName(invoiceSearchDto.getChargeToCompany());
				obj.setChargeToCompany(invoiceSearchDto.getChargeToCompany());
			} else {
				String chargeToCompanyName = getSignedCoName(obj.getSignedCompanyID());
				obj.setSignedCompanyName(chargeToCompanyName);
				obj.setChargeToCompany(chargeToCompanyName);
			}

			LOGGER.debug("point 7.6");

			obj.setVendor(invoiceSearchDto.getVendorName());
			obj.setPayTo(invoiceSearchDto.getPayToCode());
			obj.setPaymentType(invoiceSearchDto.getPaymentType());
			obj.setInvoiceNumber(invoiceSearchDto.getInvoiceNo());
			obj.setInvoiceReceiveDate(invoiceSearchDto.getInvoiceReceivedDate());
			obj.setInvoiceDate(invoiceSearchDto.getInvoiceDate());
			obj.setPaymentDueDate(invoiceSearchDto.getPaymentDueDate());
			obj.setCurrency(invoiceSearchDto.getCurrency());
			obj.setInvoicedAmount(invoiceSearchDto.getInvAmount());

			if (obj.getCurrency() != null && !obj.getCurrency().equals("")) {
				Double rateCurrency = getRateCurrency(obj.getCurrency());
				if (rateCurrency != null) {
					obj.setInvoicedAmountUsd(invoiceSearchDto.getInvAmount() * rateCurrency);
				}
			}

			// if (obj.getCurrency() != null && !obj.getCurrency().equals("")
			// &&
			// invoiceSettlementMapper.getRateByCurrency(invoiceSearchDto.getCurrency())
			// != null) {
			// obj.setInvoicedAmountUsd(invoiceSearchDto.getInvAmount()
			// *
			// invoiceSettlementMapper.getRateByCurrency(invoiceSearchDto.getCurrency()).doubleValue());
			// }

			obj.setTotalPaidAmount(totalPaidAmount);
			obj.setTotalPaymentAmount(totalPaymentAmount);
			obj.setTotalCreditNoteOffsetAmount(totaCNOffsetAmount);
			obj.setTotalWithholdAmount(totalWithholdAmount);
			obj.setTotalChargedTaxAmount(
					invoiceSettlementMapper.calTotalInvTaxAmount(invoiceSearchDto.getInvoiceIDInt()));
			obj.setTotalCalculatedTaxAmount(
					invoiceSettlementMapper.calTotalInvChgTaxAmount(invoiceSearchDto.getInvoiceIDInt()));
			obj.setPaymentFlag(getDescriptionOfPaymentFlag(invoiceSearchDto.getPaymentFlag()));
			if (invoiceSearchDto.getVipVendorFlag() != null && invoiceSearchDto.getVipVendorFlag().equals("Y")) {
				obj.setVipVendor(true);
			} else {
				obj.setVipVendor(false);
			}

			LOGGER.debug("point 7.7");
			// obj.setRole(role);

			// $ListData[$j]["DueDate"] <= date("Y-m-d") &&
			// $ListData[$j]["DueDate"]!=""
			// && $ListData[$j]["InvCurrentStep"] >0 &&
			// $ListData[$j]["InvCurrentStep"] <=10

			obj.setOverDue(false);
			if (invoiceSearchDto.getPaymentDueDate() != null) {
				Date dueDate = invoiceSearchDto.getPaymentDueDate();
				Date today = Calendar.getInstance().getTime();

				if (dueDate.getTime() <= today.getTime()) {

					if (invoiceSearchDto.getInvCurrentStep() != null) {
						int invCurrentStep = invoiceSearchDto.getInvCurrentStep().intValue();
						LOGGER.debug("invCurrentStep : " + invCurrentStep);
						if ((invCurrentStep > 0) && (invCurrentStep <= 10)) {
							obj.setOverDue(true);
						}
					}
				}
			}

			LOGGER.debug("point 7.8");

			obj.setCrFiltered(invoiceSearchDto.getCrFiltered());
			obj.setCurrentStep(invoiceSearchDto.getInvCurrentStep());
			obj.setCreatorRegion(invoiceSearchDto.getCreatorRegion());

			list.add(obj);
		}

		LOGGER.debug("point 8");
		// } else {
		// invoiceSearchList = new ArrayList<InvoiceSearchListDTO>();
		// }

		LOGGER.debug("point 9");
		InvoiceSearchListResponse response = new InvoiceSearchListResponse();
		response.setCount(invoiceSearchList.size());
		response.setTotalCount(reqDTO.getTotalCount());
		response.setLimit(reqDTO.getLimit());
		response.setOffset(reqDTO.getOffset());
		response.setInvStatusList(list);
		return response;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void importLineItems(int invoiceId, List<ImportLineItemDatabaseValueDTO> importDataDTO, String username)
			throws InsightApplicationException {

		// 1.Check whether input invoice id exists
		// Integer checkInvoiceId = null;
		// checkInvoiceId =
		// invoiceSettlementMapper.checkInvoiceId(reqDTO.getInvoiceId());
		// System.out.println(checkInvoiceId);
		//
		// if (checkInvoiceId == null) {
		// throw new
		// InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
		// "System Error");
		// }
		//
		// // 2.Extract data from uploaded csv file
		// // decode Base64 csv content
		// // byte[] bytes =
		// // Base64.getDecoder().decode(reqDTO.getImportLineItemsContent());
		// byte[] tmpBytesArr = null;
		// String fileContent =
		// reqDTO.getImportLineItemsContent().split(",")[1];
		// try {
		// tmpBytesArr = Base64.decode(fileContent);
		// } catch (Exception ex) {
		// LOGGER.error("Exception thrown when try to decode line items
		// content");
		// throw new
		// InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
		// "System Error");
		// }
		//
		// // bytes to string and convert string content to two dimensional
		// array
		// String content = new String(tmpBytesArr);
		// System.out.println(content);
		// String[] noEnterContentArray = content.split("\n");
		// List<String[]> contentArray = new ArrayList<String[]>();
		//
		// for (int i = 0; i < noEnterContentArray.length; i++) {
		//
		// String[] contentFields = noEnterContentArray[i].split(",");
		//
		// contentArray.add(contentFields);
		//
		// }
		//
		// String[][] data = new String[contentArray.size()][];
		// contentArray.toArray(data);
		//
		// for (int i = 0; i < data.length; ++i) {
		// for (int j = 0; j < data[i].length; ++j) {
		// // System.out.print(data[i][j] + " ");
		// System.out.println("data[" + i + "][" + j + "] : " + data[i][j]);
		// if ("\r".equals(data[i][j])) {
		// data[i][j] = "";
		// }
		// }
		// System.out.println();
		// }

		// 3.Retrieve max invoice line (InvoiceLine) from table
		// with provided invoice_id
		Integer maxInvoiceLine = 1;
		// maxInvoiceLine =
		// invoiceSettlementMapper.getMaxInvoiceLine(checkInvoiceId);
		// if (maxInvoiceLine == null) {
		// maxInvoiceLine = 0;
		// }

		// 3.5 Delete all existing line item
		invoiceSettlementMapper.deleteInvoiceLineItemByInvId(invoiceId);

		Integer signedCoId = invoiceSettlementMapper.getSignedCo(invoiceId);
		// System.out.println("signedCoId : " + signedCoId);

		// 4.Insert records into table
		for (int i = 0; i < importDataDTO.size(); i++) {

			ImportLineItemDatabaseValueDTO dto = importDataDTO.get(i);
			Map<String, Object> importInvoiceLineMapper = new HashMap<String, Object>();

			importInvoiceLineMapper.put("invoiceId", invoiceId);
			importInvoiceLineMapper.put("maxInvoiceId", maxInvoiceLine + i);
			importInvoiceLineMapper.put("description", dto.getDesc());
			importInvoiceLineMapper.put("periodFrom", parseStringToSimpleDateFormat(dto.getStartDate()));
			importInvoiceLineMapper.put("periodTo", parseStringToSimpleDateFormat(dto.getEndDate()));
			importInvoiceLineMapper.put("chargeQty", tryIntegerParse(dto.getQty()));
			importInvoiceLineMapper.put("vendorRef", dto.getVendorRef());
			importInvoiceLineMapper.put("poNum", dto.getPoNumber());
			importInvoiceLineMapper.put("invoiceAmount", tryDoubleParse(dto.getInvoiceAmount()));
			importInvoiceLineMapper.put("disputeAmount", tryDoubleParse(dto.getDisputedAmount()));
			importInvoiceLineMapper.put("prRequester", dto.getPrRequester());
			if (tryDoubleParse(dto.getInvoiceAmount()) != null && tryDoubleParse(dto.getInvoiceAmount()) > 0) {
				importInvoiceLineMapper.put("recordType", InvSettleConstants.INV_RECORD_TYPE_CHARGE);
			} else {
				importInvoiceLineMapper.put("recordType", InvSettleConstants.INV_RECORD_TYPE_CN);
			}
			importInvoiceLineMapper.put("taxFlag", tryIntegerParse(dto.getTaxInfo()));
			importInvoiceLineMapper.put("glCode", dto.getGlCode());
			importInvoiceLineMapper.put("createUser", username);
			importInvoiceLineMapper.put("LastUpdateUser", username);
			invoiceSettlementMapper.importInvoiceLineItem(importInvoiceLineMapper);
			// if (StringUtils.isEmpty(data[i][9])) {
			// importInvoiceLineMapper.put("taxFlag", new Integer(0));
			// } else {
			// importInvoiceLineMapper.put("taxFlag",
			// tryIntegerParse(dto.getTaxInfo()));
			// }

			// System.out.println("data[i][10] : " + data[i][10]);
			// if (StringUtils.isEmpty(data[i][10])) {
			// System.out.println("GL Code is missing");
			// System.out.println("signedCoId : " + signedCoId);
			// System.out.println("data[i][9] : " + data[i][9]);
			// String defaultGLCode = getLineGLCode(signedCoId, data[i][9]);
			// System.out.println("defaultGLCode : " + defaultGLCode);
			// importInvoiceLineMapper.put("glCode", defaultGLCode);
			// } else {
			// importInvoiceLineMapper.put("glCode", data[i][10]);
			// }

		}

	}

	public String getLineGLCode(Integer signedCo, String taxFlag) {

		// Get GLCode in IS Line Item

		String invLineGLCode = "";
		String invLineTaxFlag = taxFlag;

		if (signedCo != null) {

			invLineTaxFlag = taxFlag;
			invLineGLCode = invoiceSettlementMapper.getDefaultGLCode(invLineTaxFlag, signedCo);

			if (StringUtils.isEmpty(invLineGLCode)) {
				invLineGLCode = invoiceSettlementMapper.getDefaultGLCode(invLineTaxFlag, new Integer(0));
			}
		}

		return invLineGLCode;
	}

	public static Integer tryIntegerParse(String text) {
		try {
			return Integer.parseInt(text);
		} catch (NumberFormatException e) {
			return null;
		}
	}

	public static Double tryDoubleParse(String text) {
		try {
			return Double.parseDouble(text);
		} catch (NumberFormatException e) {
			return null;
		}
	}

	public static java.util.Date parseStringToSimpleDateFormat(String text) {

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

		try {

			java.util.Date date = formatter.parse(text);

			return date;
		} catch (ParseException e) {
			return null;
		}
	}

	@Transactional(rollbackFor = Exception.class)
	public InsertISEventLogResponse insertISEventLog(InsertISEventLogDTO reqDTO, String username)
			throws InsightApplicationException {

		InsertISEventLogResponse response = new InsertISEventLogResponse();

		String toId = null;
		String toEmail = null;
		List<String> toEmailFullList = new ArrayList<String>();
		if (reqDTO.getEmailAddress() != null) {
			// toEmailFullList = StringUtils.join(reqDTO.getEmailAddress(),
			// ",");// String.join(",",
			toEmailFullList.addAll(reqDTO.getEmailAddress());
		}
		// reqDTO.getEmailAddress());
		if (reqDTO.getEventType() != null && "DENY".equals(reqDTO.getEventType())) {
			InvoiceHeaderDetailDTO invoiceHeaderDetailDTO = invoiceSettlementMapper
					.getInvoiceHeader(reqDTO.getInvoiceId());
			List<TblPCActFlowDTO> actFlowList = invoiceSettlementMapper.getActFlow("IS", reqDTO.getInvoiceId());
			Map<String, String> actFlowMap = new HashMap<String, String>();
			for (TblPCActFlowDTO TblPCActFlowDTO : actFlowList) {
				actFlowMap.put(Integer.toString(TblPCActFlowDTO.getSequence()), TblPCActFlowDTO.getActionUser());
			}
			toId = actFlowMap.get(Integer.toString(invoiceHeaderDetailDTO.getInvCurrentStep()));
			String toEmailList = getEmail(toId);
			if (toEmailList != null) {
				/*
				 * if (toEmailFullList != "") { toEmailFullList += ","; }
				 * toEmailFullList += toEmailList;
				 */
				toEmailFullList.add(toEmailList);
			}
		}
		String realAttachmentDir = insightPropertiesUtil.getEventLogImageFileDestPath();
		LOGGER.debug("realAttachmentDir = {}, reqDTO.getAttachmentUploadContent() = {}, reqDTO.getAttachmentFilename() = {}",
				realAttachmentDir, reqDTO.getAttachmentUploadContent(), reqDTO.getAttachmentFilename());
		if (reqDTO.getAttachmentUploadContent() != null && reqDTO.getAttachmentFilename() != null) {
			try {
				String fileContent = reqDTO.getAttachmentUploadContent().split(",")[1];
				reqDTO.setAttachmentFilename(
						InvSettlementUtil.saveFile(fileContent, realAttachmentDir, reqDTO.getAttachmentFilename()));
				LOGGER.debug("Save uploaded file content on server success");
				LOGGER.debug("reqDTO.getAttachmentFilename() = {}", reqDTO.getAttachmentFilename());
			} catch (Exception e) {
				LOGGER.debug(reqDTO.getAttachmentUploadContent());
				LOGGER.error("InsertISEventLogResponse.saveFile Exception", e);
			}
		}

		TblPCEventLogDTO tblPCEventLog = new TblPCEventLogDTO();
		tblPCEventLog.setLevelInd("ISInv");
		tblPCEventLog.setReferenceID(reqDTO.getInvoiceId());
		tblPCEventLog.setLogDate(new Timestamp(System.currentTimeMillis()));

		LOGGER.debug("currrentTime:" + new Timestamp(System.currentTimeMillis()));
		tblPCEventLog.setLogUser(username);
		tblPCEventLog.setDocType(reqDTO.getEventType());
		tblPCEventLog.setDescription(reqDTO.getEventDetail());
		if (reqDTO.getAttachmentUploadContent() != null && reqDTO.getAttachmentFilename() != null) {
			tblPCEventLog.setAttachment(reqDTO.getAttachmentFilename());
		}
		// tblPCEventLog.setAction(toEmailFullList);
		tblPCEventLog.setAction(StringUtils.join(toEmailFullList, ","));
		
		//Added  by Alan Ko
		tblPCEventLog.setFilter1(reqDTO.getFilter1());
		tblPCEventLog.setOriginalFile(reqDTO.getOriginalFile());
		
		invoiceSettlementMapper.insertTblPCEventLog(tblPCEventLog);
		LOGGER.debug("To email: " + tblPCEventLog.getAction());

		// if (toEmailFullList != "") {
		if (toEmailFullList.size() > 0) {
			EmailContent dto = new EmailContent();
			String ccEmail = getEmail(username);
			//String ccEmail = "akwko@pccwglobal.com";
			/*
			 * if (ccEmail != null) { toEmailFullList += ","; toEmailFullList +=
			 * ccEmail; }
			 */
			// dto.setToEmail(toEmailFullList);

			if (toEmailFullList.size() == 1) {
				dto.setToEmail(toEmailFullList.get(0));
			} else {
				dto.setToEmailList(toEmailFullList);
			}

			List<String> ccEmailList = new ArrayList<String>();
			ccEmailList.add(ccEmail);
			dto.setCcEmailList(ccEmailList);

			dto.setFromEmail(insightPropertiesUtil.getSmSenderEmail());
			String subject = InvSettlementUtil.getISId(reqDTO.getInvoiceId());
			if (invoiceSettlementMapper
					.getVendorName(invoiceSettlementMapper.getVendorCode(reqDTO.getInvoiceId())) != null) {
				subject += "-" + invoiceSettlementMapper
						.getVendorName(invoiceSettlementMapper.getVendorCode(reqDTO.getInvoiceId()));
			}
			dto.setSubject("IS Event Log : " + subject);
			LOGGER.debug("subject : " + dto.getSubject());
			String content = "";
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("invoiceId", reqDTO.getInvoiceId());
			params.put("invoiceLongId", InvSettlementUtil.getISId(reqDTO.getInvoiceId()));
			params.put("eventTypeDescription", (invoiceSettlementMapper.getDescription(reqDTO.getEventType()) != null)
					? invoiceSettlementMapper.getDescription(reqDTO.getEventType()) : "");
			params.put("eventDetail", reqDTO.getEventDetail());
			params.put("invoiceIdPath", insightPropertiesUtil.getOldISWebUrl());
			if (reqDTO.getAttachmentUploadContent() != null && reqDTO.getAttachmentFilename() != null) {
				params.put("attachment", tblPCEventLog.getOriginalFile());
			}
			params.put("ISItemURL", "");
			params.put("ISItem", "");
			content = VelocityFormatter.mapString(params, "/com/pccw/insight/is/service/emailEventLogToUser.vm");
			dto.setContent(content);
			try {
				sendEmail.send(username, dto);
			} catch (Exception e) {
				LOGGER.error("Exception thrown when sending email", e);
				/*
				 * throw new
				 * InsightApplicationException(InsightApplicationException.
				 * CUSTOM_EXCEPTION, "Eventlog inserted with id: " +
				 * tblPCEventLog.getId() + " but fail to send emails.");
				 */
				response.setSendEmailResult(false);
			}
		}

		response.setEventLogId(tblPCEventLog.getId());
		return response;
	}

	@Transactional(rollbackFor = Exception.class)
	public InsertISEventLogResponse insertISLineItemEventLog(InsertISLineItemEventLogDTO reqDTO, String username)
			throws InsightApplicationException {

		InsertISEventLogResponse response = new InsertISEventLogResponse();
		
		String toId = null;
		int currentStep = 0;
		int invoiceId = 0;
		int invoiceLine = 0;
		// String toEmailFullList = "";
		List<String> toEmailFullList = new ArrayList<String>();
		if (reqDTO.getEmailAddress() != null) {
			// toEmailFullList = StringUtils.join(reqDTO.getEmailAddress(),
			// ","); // String.join(",",
			toEmailFullList.addAll(reqDTO.getEmailAddress());
		}
		// reqDTO.getEmailAddress());

		InsertISLineItemEventLogDTO LogDTO = invoiceSettlementMapper
				.getinvoiceLineCurrentStep(reqDTO.getInvoiceLineItemId());

		if (LogDTO != null) {
			currentStep = LogDTO.getCurrentStep();
			invoiceId = LogDTO.getInvoiceId();
			invoiceLine = LogDTO.getInvoiceLine();
		}

		if (reqDTO.getEventType() != null && reqDTO.getEventType().equals("DENY")) {
			List<TblPCActFlowDTO> actFlowList = invoiceSettlementMapper.getActFlow("IS", invoiceId);
			Map<String, String> actFlowMap = new HashMap<String, String>();
			for (TblPCActFlowDTO TblPCActFlowDTO : actFlowList) {
				actFlowMap.put(Integer.toString(TblPCActFlowDTO.getSequence()), TblPCActFlowDTO.getActionUser());
			}
			toId = actFlowMap.get(Integer.toString(currentStep));
			String toEmailList = getEmail(toId);
			toEmailFullList.add(toEmailList);
			/*
			 * if (toEmailList != null) { if (toEmailFullList != "") {
			 * toEmailFullList += ","; } toEmailFullList += toEmailList; }
			 */
		}
			
		String realAttachmentDir = insightPropertiesUtil.getEventLogImageFileDestPath();
		if (reqDTO.getAttachmentUploadContent() != null && reqDTO.getAttachmentFilename() != null) {
			try {
				String fileContent = reqDTO.getAttachmentUploadContent().split(",")[1];
				reqDTO.setAttachmentFilename(
						InvSettlementUtil.saveFile(fileContent, realAttachmentDir, reqDTO.getAttachmentFilename()));
				LOGGER.debug("Save uploaded file content on server success");
			} catch (Exception e) {
				LOGGER.error("InsertISLineItemEventLogResponse.saveFile Exception", e);
			}
		}
		
		String ISItem = "";
		String ISItemURL = "";
		ISItem = "(Item" + invoiceLine + ")";
		ISItemURL = "&InvoiceLine=" + invoiceLine;

		TblPCEventLogDTO tblPCEventLog = new TblPCEventLogDTO();
		tblPCEventLog.setLevelInd("ISInvLine");
		tblPCEventLog.setReferenceID(reqDTO.getInvoiceLineItemId());
		tblPCEventLog.setLogDate(new Timestamp(System.currentTimeMillis()));
		tblPCEventLog.setLogUser(username);
		tblPCEventLog.setDocType(reqDTO.getEventType());
		tblPCEventLog.setOriginalFile(reqDTO.getOriginalFile());
		tblPCEventLog.setDescription(reqDTO.getEventDetail());
		if (reqDTO.getAttachmentUploadContent() != null && reqDTO.getAttachmentFilename() != null) {
			tblPCEventLog.setAttachment(reqDTO.getAttachmentFilename());
		}

		// tblPCEventLog.setAction(toEmailFullList);
		tblPCEventLog.setAction(StringUtils.join(toEmailFullList, ","));

		printDebug("tblPCEventLog : " + tblPCEventLog.toString());

		invoiceSettlementMapper.insertTblPCEventLog(tblPCEventLog);
		LOGGER.debug("To email: " + tblPCEventLog.getAction());

		// if (toEmailFullList != "") {
		if (toEmailFullList.size() > 0) {
			EmailContent dto = new EmailContent();
			String ccEmail = getEmail(username);
			/*
			 * if (ccEmail != null) { toEmailFullList += ","; toEmailFullList +=
			 * ccEmail; }
			 */
			List<String> ccEmailList = new ArrayList<String>();
			ccEmailList.add(ccEmail);

			dto.setCcEmailList(ccEmailList);
			dto.setToEmailList(toEmailFullList);

			dto.setFromEmail(insightPropertiesUtil.getSmSenderEmail());
			String subject = InvSettlementUtil.getISId(reqDTO.getInvoiceLineItemId());
			subject += ISItem;
			if (invoiceSettlementMapper
					.getVendorName(invoiceSettlementMapper.getVendorCode(reqDTO.getInvoiceLineItemId())) != null) {
				subject += "-" + invoiceSettlementMapper
						.getVendorName(invoiceSettlementMapper.getVendorCode(reqDTO.getInvoiceLineItemId()));
			}
			dto.setSubject("IS Event Log : " + subject);
			LOGGER.debug("subject : " + dto.getSubject());
			String content = "";
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("invoiceId", reqDTO.getInvoiceLineItemId());
			params.put("invoiceLongId", InvSettlementUtil.getISId(reqDTO.getInvoiceLineItemId()));
			params.put("eventTypeDescription", (invoiceSettlementMapper.getDescription(reqDTO.getEventType()) != null)
					? invoiceSettlementMapper.getDescription(reqDTO.getEventType()) : "");
			params.put("eventDetail", reqDTO.getEventDetail());
			params.put("invoiceIdPath", insightPropertiesUtil.getOldISWebUrl());
			if (reqDTO.getAttachmentUploadContent() != null && reqDTO.getAttachmentFilename() != null) {
				params.put("attachment", tblPCEventLog.getAttachment());
			}
			params.put("ISItemURL", ISItemURL);
			params.put("ISItem", ISItem);
			content = VelocityFormatter.mapString(params, "/com/pccw/insight/is/service/emailEventLogToUser.vm");
			dto.setContent(content);
			LOGGER.debug(content);
			try {
				sendEmail.send(username, dto);
			} catch (Exception e) {
				// throw new
				// InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
				// "Eventlog inserted with id: " + tblPCEventLog.getId() + " but
				// fail to send emails.");
				LOGGER.error("Exception thrown when sending emil", e);
				response.setSendEmailResult(false);
			}
		}

		response.setEventLogId(tblPCEventLog.getId());
		return response;
	}

	@Override
	public ISEventLogListResponse getISEventLogList(Integer invoiceId, String type,
			CommonEventLogListResponse commonResponse, Integer offset, Integer limit, String sortBy,
			String sortSequence) throws InsightApplicationException {

		LOGGER.debug("getISEventLogList");
		ISEventLogListResponse response = new ISEventLogListResponse();
		List<ISEventLogResponse> logList = new ArrayList<ISEventLogResponse>();
		// Integer totalCount =
		// invoiceSettlementMapper.getEventLogTotalCount(invoiceId, type,
		// "ISInv");
		Integer totalCount = commonResponse.getTotalCount();
		int commonResponseSize = commonResponse.getEventLogList().size();

		for (int i = 0; i < commonResponseSize; i++) {

			CommonEventLogResponse commonItems = commonResponse.getEventLogList().get(i);
			ISEventLogResponse rspObj = new ISEventLogResponse();

			rspObj.setId(commonItems.getId());
			rspObj.setType(commonItems.getType());
			if (commonItems.getType() != null) {
				rspObj.setTypeDesc(invoiceSettlementMapper.getDescription(commonItems.getType()));
			} else {
				rspObj.setTypeDesc("");
			}
			rspObj.setDetail(commonItems.getDetail());
			rspObj.setAttachmentFilename(commonItems.getAttachmentFilename());
			rspObj.setOriginalFile(commonItems.getOriginalFile());
			LOGGER.debug("setAttachmentContent begin");

			/*
			if (commonItems.getAttachmentFilename() != null && !"".equals(commonItems.getAttachmentFilename())) {

				File source = new File(insightPropertiesUtil.getEventLogImageFileSourcePath() + File.separator
						+ commonItems.getAttachmentFilename());

				try {
					rspObj.setAttachmentContent(InvSettlementUtil.getFileByteString(source));
				} catch (IOException e) {
					LOGGER.error("InvSettleServiceImpl.convertFileToString exception!!!", e);
					e.printStackTrace();
					rspObj.setAttachmentContent("");

				} catch (Exception e) {
					LOGGER.error("InvSettleServiceImpl.convertFileToString exception!!!", e);
					e.printStackTrace();
					rspObj.setAttachmentContent("");
				}
			} else {
				rspObj.setAttachmentContent("");
			}

			LOGGER.debug("setAttachmentContent");
			*/
			LOGGER.debug("commonItems.getCreateDate() " + commonItems.getCreateDate());
			rspObj.setCreateDate(commonItems.getCreateDate());
			rspObj.setCreatedBy(commonItems.getCreatedBy());
			rspObj.setCreatedByFullname(commonItems.getCreatedByFullname());
			rspObj.setAction(commonItems.getAction());
			logList.add(rspObj);
		}

		response.setEventLogList(logList);
		response.setOffset(offset);
		response.setLimit(limit);
		response.setCount(commonResponseSize);
		response.setTotalCount(totalCount);
		return response;
	}

	@Override
	public SearchInvoiceStatusListResponse getSearchInvoiceStatus(InvoiceSearchListDTO reqDTO, String username)
			throws InsightApplicationException {

		LOGGER.debug("point 1");

		List<SearchInvoiceStatusResponse> list = new ArrayList<SearchInvoiceStatusResponse>();

		if (reqDTO.getInvoiceID() != null && !reqDTO.getInvoiceID().equals("")) {
			List<Integer> idArray = InvSettlementUtil.idArray(reqDTO.getInvoiceID());
			reqDTO.setIdArray(idArray);
		}

		if (reqDTO.getCostItemID() != null && !reqDTO.getCostItemID().equals("")) {
			reqDTO.setCostItemID(InvSettlementUtil.costItemId(reqDTO.getCostItemID()));
		}

		List<String> role = invoiceSettlementMapper.selectLoginUserRoles(username);

		LOGGER.debug("point 2");

		if (reqDTO.getIsMyAction()) {
			reqDTO.setSequence(invoiceSettlementMapper.selectAllIsSequence(role));
		}

		List<String> groupId = invoiceSettlementMapper.groupIdForNonViewOnlyRole(role);
		List<String> loginNames = invoiceSettlementMapper.loginNamesForNonViewOnlyRole(groupId, username);
		String filter1 = invoiceSettlementMapper.selectUserFilter(username);
		String[] filter1List = {};
		if (filter1 != null) {
			if (!("ALL").equalsIgnoreCase(filter1)) {
				filter1List = filter1.split(",", -1);
			}
		}
		reqDTO.setFilter1List(filter1List);
		reqDTO.setLoginNames(loginNames);
		reqDTO.setRole(role);

		// List<String> idList =
		// invoiceSettlementMapper.selectDistinctId(filter1List, role,
		// loginNames);
		// if (idList.size() == 0) {
		// throw new
		// InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
		// messageSource.getMessage("IS.IS.E0514", null, null));
		// } else {
		// reqDTO.setIdList(idList);
		// }

		LOGGER.debug("point 3");

		List<SearchInvoiceStatusDTO> invoiceStatusList = null;

		if (reqDTO.getIsMyAction()) {
			invoiceStatusList = invoiceSettlementMapper.getMyActionSearchInvoiceStatus(reqDTO);
		} else {
			invoiceStatusList = invoiceSettlementMapper.getSearchInvoiceStatus(reqDTO);
		}

		LOGGER.debug("point 4");

		int onHoldCount = 0;
		for (SearchInvoiceStatusDTO searchInvoiceStatusDTO : invoiceStatusList) {
			if (StringUtils.isEmpty(searchInvoiceStatusDTO.getInvoiceStatus())) {
				continue;
			}
			if (searchInvoiceStatusDTO.getInvoiceStatus().contains("hold")) {
				onHoldCount += Integer.parseInt(searchInvoiceStatusDTO.getCount());
				continue;
			}

			SearchInvoiceStatusResponse obj = new SearchInvoiceStatusResponse();

			obj.setStatus(searchInvoiceStatusDTO.getInvoiceStatus());
			obj.setCount(searchInvoiceStatusDTO.getCount());
			// obj.setSequence(searchInvoiceStatusDTO.getSequence());

			list.add(obj);
		}

		LOGGER.debug("point 5");
		// obj.setSequence(searchInvoiceStatusDTO.getSequence());
		if (onHoldCount > 0) {
			SearchInvoiceStatusResponse obj = new SearchInvoiceStatusResponse();
			obj.setStatus("On-hold");
			obj.setCount(Integer.toString(onHoldCount));
			list.add(obj);
		}

		LOGGER.debug("point 6");
		SearchInvoiceStatusListResponse response = new SearchInvoiceStatusListResponse();
		response.setSearchInvoiceStatusList(list);
		return response;

	}

	@Override
	public LineItemCNOrgInvInfoListResponse getLineItemCNOrgInvInfoList(Integer invoiceId, Integer invoiceLineItemId,
			int offset, int limit, String sortBy, String sortSequence, Boolean allData)
			throws InsightApplicationException {

		LineItemCNOrgInvInfoListResponse response = new LineItemCNOrgInvInfoListResponse();

		List<LineItemCNOrgInvInfoResponse> lineItemCNOrgInvInfoResponseList = new ArrayList<LineItemCNOrgInvInfoResponse>();

		List<CNOffsetFromInvLineDTO> cnOffsetInvLineList = invoiceSettlementMapper
				.getCNOffsetFromInvLine(invoiceLineItemId, sortBy, sortSequence, limit, offset, allData);

		InvoiceHeaderDTO invoiceheaderDto = invoiceSettlementMapper.findInvoiceHeader(invoiceId);
		Double exchangeRate = invoiceSettlementMapper.getCurrencyExchange(invoiceheaderDto.getCurrency(), "USD")
				.getRate().doubleValue();// rate_to_usd

		if (cnOffsetInvLineList != null && cnOffsetInvLineList.size() > 0) {

			for (int i = 0; i < cnOffsetInvLineList.size(); i++) {

				CNOffsetFromInvLineDTO cnOffsetInvLineDTO = cnOffsetInvLineList.get(i);
				List<CNOffsetFromMCDTO> cnOffsetMCList = invoiceSettlementMapper.getCNOffsetFromMatchCI(
						invoiceLineItemId, cnOffsetInvLineDTO.getOriginalInvLineID(), limit, offset, allData);

				if (cnOffsetMCList != null && cnOffsetMCList.size() > 0) {// shd
																			// be
																			// return
																			// 1
																			// line
																			// only
					for (int j = 0; j < cnOffsetMCList.size(); j++) {

						CNOffsetFromMCDTO cnOffsetMCDTO = cnOffsetMCList.get(j);
						cnOffsetInvLineDTO.setId(cnOffsetMCDTO.getId());
						cnOffsetInvLineDTO.setCrAmount(cnOffsetMCDTO.getCrAmount());
						cnOffsetInvLineDTO.setCrQuantity(cnOffsetMCDTO.getCrQuantity());
						cnOffsetInvLineDTO.setCreateUser(cnOffsetMCDTO.getCreateUser());
						cnOffsetInvLineDTO.setCreateDate(cnOffsetMCDTO.getCreateDate());
						cnOffsetInvLineDTO.setLastUpdateUser(cnOffsetMCDTO.getLastUpdUser());
						cnOffsetInvLineDTO.setLastUpdateUser(cnOffsetMCDTO.getLastUpdUser());
						cnOffsetInvLineDTO.setLastUpdateDate(cnOffsetMCDTO.getLastUpdDate());
						cnOffsetInvLineDTO.setGlCode(cnOffsetMCDTO.getGlCode());
					}

					LineItemCNOrgInvInfoResponse rspObj = new LineItemCNOrgInvInfoResponse();

					rspObj.setInvoiceLineItemId(cnOffsetInvLineDTO.getInvLineID());
					rspObj.setOrgInvLineId(cnOffsetInvLineDTO.getOriginalInvLineID());
					rspObj.setOrgInvLine(cnOffsetInvLineDTO.getOriginalInvLine());
					rspObj.setOrgInvoiceId(cnOffsetInvLineDTO.getOriginalInvoiceID());
					rspObj.setWithHoldAmount(InvSettlementUtil
							.doubleNullToZero(getInvLineWithholdAmount(cnOffsetInvLineDTO.getOriginalInvLineID())));
					rspObj.setWithHoldAmountUsd(InvSettlementUtil.doubleNullToZero(
							getInvLineWithholdAmount(cnOffsetInvLineDTO.getOriginalInvLineID())) * exchangeRate);
					rspObj.setIsMatchCIId(cnOffsetInvLineDTO.getId());
					rspObj.setCrAmt(InvSettlementUtil.doubleNullToZero(cnOffsetInvLineDTO.getCrAmount()));
					rspObj.setCrAmtUsd(InvSettlementUtil.doubleNullToZero(rspObj.getCrAmt()) * exchangeRate);
					rspObj.setCrQuantity(InvSettlementUtil.doubleNullToZero(cnOffsetInvLineDTO.getCrQuantity()));
					rspObj.setCreaeUser(cnOffsetInvLineDTO.getCreateUser());
					rspObj.setCreateUserName(getUserFullName(cnOffsetInvLineDTO.getCreateUser()));
					rspObj.setCreateDate(cnOffsetInvLineDTO.getCreateDate());
					rspObj.setLastUpdateUser(cnOffsetInvLineDTO.getLastUpdateUser());
					rspObj.setLastUpdateUserName(getUserFullName(cnOffsetInvLineDTO.getLastUpdateUser()));
					rspObj.setLastUpdatDate(cnOffsetInvLineDTO.getLastUpdateDate());
					rspObj.setGlCode(cnOffsetInvLineDTO.getGlCode());
					rspObj.setCostItemId(null);
					rspObj.setVendorCircuitId(null);
					rspObj.setPoNum(null);
					rspObj.setPaidCurrency(null);
					rspObj.setVendorRefNo(null);
					rspObj.setSignedCompanyId(null);
					rspObj.setVendorCode(null);
					rspObj.setReqDetailId(null);
					rspObj.setTermReqId(null);
					rspObj.setWoNum(null);
					rspObj.setPaidQuantity(null);
					rspObj.setPaidAmt(null);
					rspObj.setDebitMenoNo(null);
					rspObj.setCostType(null);
					rspObj.setCrdQuantity(null);
					rspObj.setCrdAmt(null);
					rspObj.setCnType(null);
					rspObj.setPaidAmtUd(null);
					rspObj.setCrdAmountUsd(null);
					rspObj.setCnType(InvSettleConstants.CN_ORG_INFO_CN_TYPE_OFFSET);

					lineItemCNOrgInvInfoResponseList.add(rspObj);
				}

			}

		}

		List<CNCreditBackCostItemDTO> cnCreditBackCostItemList = invoiceSettlementMapper
				.getCNCreditBackCostItem(invoiceLineItemId, invoiceId, sortBy, sortSequence, limit, offset, allData);
		List<CNCreditFilterResultDTO> cnCreditFilterResultList = invoiceSettlementMapper
				.getCNCreditFilterResult(invoiceLineItemId);
		if (cnCreditBackCostItemList != null && cnCreditBackCostItemList.size() > 0) {

			for (int i = 0; i < cnCreditBackCostItemList.size(); i++) {

				CNCreditBackCostItemDTO cnCreditBackCostItemDTO = cnCreditBackCostItemList.get(i);

				if (cnCreditFilterResultList != null && cnCreditFilterResultList.size() > 0) {
					for (int j = 0; j < cnCreditFilterResultList.size(); j++) {

						CNCreditFilterResultDTO cnCreditFilterResultDTO = cnCreditFilterResultList.get(j);

						if (cnCreditBackCostItemDTO.getCostItemID().equals(cnCreditFilterResultDTO.getCostItemId())
								&& cnCreditBackCostItemDTO.getOriginalInvoiceID()
										.equals(cnCreditFilterResultDTO.getOriginalInvoiceId())) {

							// System.out.println("costItem and invoiceid ");
							cnCreditBackCostItemDTO.setId(cnCreditFilterResultDTO.getId());
							cnCreditBackCostItemDTO.setCrdQuantity(cnCreditFilterResultDTO.getCrdQuantity());
							cnCreditBackCostItemDTO.setCrdAmount(cnCreditFilterResultDTO.getCrdAmount());
							cnCreditBackCostItemDTO.setCrQuantity(cnCreditFilterResultDTO.getCrQuantity());
							cnCreditBackCostItemDTO.setCrAmount(cnCreditFilterResultDTO.getCrAmount());
							cnCreditBackCostItemDTO.setCreateUser(cnCreditFilterResultDTO.getCreateUser());
							cnCreditBackCostItemDTO.setCreateDate(cnCreditFilterResultDTO.getCreateDate());
							cnCreditBackCostItemDTO.setLastUpdUser(cnCreditFilterResultDTO.getLastUpdUser());
							cnCreditBackCostItemDTO.setLastUpdDate(cnCreditFilterResultDTO.getLastUpdDate());

							LineItemCNOrgInvInfoResponse rspObj = new LineItemCNOrgInvInfoResponse();
							rspObj.setInvoiceLineItemId(invoiceLineItemId);
							rspObj.setOrgInvLineId(null);
							rspObj.setOrgInvLine(null);
							rspObj.setOrgInvoiceId(cnCreditBackCostItemDTO.getOriginalInvoiceID());
							rspObj.setWithHoldAmount(null);
							rspObj.setWithHoldAmountUsd(null);
							rspObj.setIsMatchCIId(cnCreditFilterResultDTO.getId());
							rspObj.setCrAmt(InvSettlementUtil.doubleNullToZero(cnCreditBackCostItemDTO.getCrAmount()));
							rspObj.setCrQuantity(
									InvSettlementUtil.doubleNullToZero(cnCreditBackCostItemDTO.getCrQuantity()));
							rspObj.setCreaeUser(cnCreditBackCostItemDTO.getCreateUser());
							rspObj.setCreateUserName(getUserFullName(cnCreditBackCostItemDTO.getCreateUser()));
							rspObj.setCreateDate(cnCreditBackCostItemDTO.getCreateDate());
							rspObj.setLastUpdateUser(cnCreditBackCostItemDTO.getLastUpdUser());
							rspObj.setLastUpdateUserName(getUserFullName(cnCreditBackCostItemDTO.getLastUpdUser()));
							rspObj.setLastUpdatDate(cnCreditBackCostItemDTO.getLastUpdDate());
							rspObj.setGlCode(cnCreditBackCostItemDTO.getGlCode());
							rspObj.setCostItemId(cnCreditBackCostItemDTO.getCostItemID());
							rspObj.setVendorCircuitId(cnCreditBackCostItemDTO.getVendorCircuitID());
							rspObj.setPoNum(cnCreditBackCostItemDTO.getPoNumber());
							rspObj.setPaidCurrency(cnCreditBackCostItemDTO.getPaidCurrency());
							rspObj.setVendorRefNo(cnCreditBackCostItemDTO.getVendorRefNo());
							rspObj.setPoLineNum(cnCreditBackCostItemDTO.getpOLineNum());
							rspObj.setSignedCompanyId(cnCreditBackCostItemDTO.getSignedCo());
							rspObj.setVendorCode(cnCreditBackCostItemDTO.getVendorCode());
							rspObj.setReqDetailId(cnCreditBackCostItemDTO.getReqDetailID());
							rspObj.setTermReqId(cnCreditBackCostItemDTO.getTermReqID());
							rspObj.setWoNum(cnCreditBackCostItemDTO.getWoNum());
							rspObj.setPaidUnitPrice(
									InvSettlementUtil.doubleNullToZero(cnCreditBackCostItemDTO.getPaidUnitPrice()));
							rspObj.setPaidQuantity(
									InvSettlementUtil.doubleNullToZero(cnCreditBackCostItemDTO.getPaidQuantity()));
							rspObj.setPaidAmt(
									InvSettlementUtil.doubleNullToZero(cnCreditBackCostItemDTO.getPaidAmount()));
							rspObj.setDebitMenoNo(cnCreditBackCostItemDTO.getDebitMemoNo());
							rspObj.setCostType(cnCreditBackCostItemDTO.getCostType());
							rspObj.setCrdQuantity(
									InvSettlementUtil.doubleNullToZero(cnCreditBackCostItemDTO.getCrdQuantity()));
							rspObj.setCrdAmt(
									InvSettlementUtil.doubleNullToZero(cnCreditBackCostItemDTO.getCrdAmount()));
							if (cnCreditBackCostItemDTO.getCostItemID() > 0) {
								rspObj.setCnType(InvSettleConstants.CN_ORG_INFO_CN_TYPE_REFUND);
							} else {
								rspObj.setCnType(InvSettleConstants.CN_ORG_INFO_CN_TYPE_OFFSET);
							}
							rspObj.setCrAmtUsd(InvSettlementUtil.doubleNullToZero(cnCreditBackCostItemDTO.getCrAmount())
									* exchangeRate);
							rspObj.setPaidAmtUd(
									InvSettlementUtil.doubleNullToZero(cnCreditBackCostItemDTO.getPaidAmount())
											* exchangeRate);
							rspObj.setCrdAmountUsd(
									InvSettlementUtil.doubleNullToZero(cnCreditBackCostItemDTO.getCrdAmount())
											* exchangeRate);
							lineItemCNOrgInvInfoResponseList.add(rspObj);
						}

					}
				}

			}

		}
		Integer totalCount = lineItemCNOrgInvInfoResponseList.size();
		if (allData == false) {
			List<CNOffsetFromInvLineDTO> offsetList = invoiceSettlementMapper.getCNOffsetFromInvLine(invoiceLineItemId,
					sortBy, sortSequence, 0, 0, true);
			List<CNCreditBackCostItemDTO> refundList = invoiceSettlementMapper
					.getCNCreditBackCostItem(invoiceLineItemId, invoiceId, sortBy, sortSequence, 0, 0, true);
			totalCount = (offsetList == null ? 0 : offsetList.size()) + (refundList == null ? 0 : refundList.size());
		}
		response.setTotalCount(totalCount);
		response.setLimit(limit);
		response.setOffset(offset);
		response.setCount(lineItemCNOrgInvInfoResponseList.size());
		response.setCnOrgInvList(lineItemCNOrgInvInfoResponseList);

		return response;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public UpdateInvoiceLineItemListResponse updateLineItem(Integer invoiceId, Integer signedCompId,
			List<DeleteInvoiceItemDTO> delItemList, List<UpdateInvoiceLineItemDTO> dtoList, String nextAction,
			String nextActionParm, String nextActionObjStep, String invoiceStatusValue, Integer invCurrentStep,
			Boolean saveLineItemOnly, Integer saveLineItemLineNumber, String username)
			throws InsightApplicationException {

		UpdateInvoiceLineItemListResponse updateInvoiceLineItemListResponse = new UpdateInvoiceLineItemListResponse();
		List<UpdateInvoiceLineItemResponse> updateInvoiceLineItemResponse = new ArrayList<UpdateInvoiceLineItemResponse>();

		boolean nextStep = false;
		if ("NextStep".equals(nextAction)) {
			nextStep = true;
		}

		// remove the checking first
		saveLineItemOnly = new Boolean(false);

		try {
			Double taxRate = invoiceSettlementMapper.getTaxCeiling(invoiceId);
			if (taxRate == null) {
				taxRate = invoiceSettlementMapper.getTaxRate(invoiceId);
				if (taxRate == null) {
					taxRate = 0.0;
				}
			}
			Double invoiceAmt = invoiceSettlementMapper.getInvoiceAmount(invoiceId);
			List<InvoiceStatusDTO> statusDTOList = invoiceSettlementMapper.getInvoiceStatus();

			Calendar now = Calendar.getInstance();
			long nowTs = now.getTimeInMillis();

			LOGGER.debug("saveLineItemOnly : " + saveLineItemOnly);
			LOGGER.debug("saveLineItemLineNumber : " + saveLineItemLineNumber);

			if (dtoList != null) {
				for (UpdateInvoiceLineItemDTO lineItemDTO : dtoList) {

					if (saveLineItemOnly) {
						Integer invLine = lineItemDTO.getInvoiceLine();
						LOGGER.debug("invLine : " + invLine);

						if (!invLine.equals(saveLineItemLineNumber)) {
							continue;
						}
					}

					Double matchAmount = 0.0;

					Map<String, Object> updateLineItemMapper = new HashMap<String, Object>();
					updateLineItemMapper.put("invoiceId", invoiceId);
					updateLineItemMapper.put("lineItemId", lineItemDTO.getLineItemId());
					updateLineItemMapper.put("invoiceLine", lineItemDTO.getInvoiceLine());
					updateLineItemMapper.put("description", lineItemDTO.getDescription());
					updateLineItemMapper.put("periodFrom", lineItemDTO.getPeriodFrom());
					updateLineItemMapper.put("periodTo", lineItemDTO.getPeriodTo());
					updateLineItemMapper.put("chargeQty", lineItemDTO.getChargeQty());
					updateLineItemMapper.put("vendorRef", lineItemDTO.getVendorRef());
					updateLineItemMapper.put("poNum", lineItemDTO.getPoNum());
					updateLineItemMapper.put("invoiceAmt", lineItemDTO.getInvoiceAmt());

					if (lineItemDTO.getDisputeAmt() == null) {
						updateLineItemMapper.put("disputeAmt", new Double(0.0000));
					} else {
						updateLineItemMapper.put("disputeAmt", lineItemDTO.getDisputeAmt());
					}

					updateLineItemMapper.put("lineStatus", lineItemDTO.getLineStatus());
					if (lineItemDTO.getNettingFlag() != null) {
						updateLineItemMapper.put("nettingFlag", lineItemDTO.getNettingFlag());
					}
					Integer taxFlagValue = 0;
					if (lineItemDTO.getTaxFlag() == null) {
						updateLineItemMapper.put("taxFlag", 0);
					} else {
						taxFlagValue = lineItemDTO.getTaxFlag();
						updateLineItemMapper.put("taxFlag", lineItemDTO.getTaxFlag());
					}
					if (lineItemDTO.getGlCode() != null) {
						updateLineItemMapper.put("glCode", lineItemDTO.getGlCode().replaceAll("/[^A-Za-z0-9]/", ""));
					}
					updateLineItemMapper.put("taxCode", lineItemDTO.getTaxCode());

					if (lineItemDTO.getInvoiceAmt() > 0 || lineItemDTO.getInvoiceAmt().equals(0.0000)) {
						lineItemDTO.setRecordType("Charge");
						updateLineItemMapper.put("recordType", "Charge");
					} else {
						lineItemDTO.setRecordType("CN");
						updateLineItemMapper.put("recordType", "CN");
					}
					Double itemTaxAmt = lineItemDTO.getItemTaxAmt() + lineItemDTO.getReverseTaxAmt();
					if (taxFlagValue != '1') {
						updateLineItemMapper.put("taxAmt", itemTaxAmt);
					} else {
						updateLineItemMapper.put("taxAmt", 0.0000);
					}

					if (taxFlagValue > 0 && lineItemDTO.getLineItemId() > 0
							&& lineItemDTO.getRecordType().equals("Charge")) {
						Double matchSum = 0.0;
						List<CostItemDTO> costItemDtoList = lineItemDTO.getCostItemDtoList();

						if (lineItemDTO.getInvoiceLine().equals(saveLineItemLineNumber)) {
							if (costItemDtoList != null) {
								for (int i = 0; i < costItemDtoList.size(); i++) {
									CostItemDTO costItemDto = costItemDtoList.get(i);

									matchSum += InvSettlementUtil.bigdecimalNullToZero(costItemDto.getPaAmount())
											.doubleValue();
								}
							}
						} else {// no costItemDtoList fetch cost item list from
								// db
							MatchedCostItemListResponse costItemListFromWs = getCostItemList(invoiceId,
									lineItemDTO.getLineItemId(), false,
									Integer.parseInt(InvSettleConstants.OFFSET_DEFAULT),
									Integer.parseInt(InvSettleConstants.LIMIT_DEFAULT),
									InvSettleConstants.SASEARCH_MATCHED_COSTITEM_SORTBY_DEFAULT,
									InvSettleConstants.SORT_SEQ_DEFAULT, true);
							List<CostItemResponse> costItemResponseList = costItemListFromWs.getCostItemList();
							for (int i = 0; i < costItemResponseList.size(); i++) {
								CostItemResponse CostItemResponse = costItemResponseList.get(i);
								matchSum += InvSettlementUtil.bigdecimalNullToZero(CostItemResponse.getPaAmount())
										.doubleValue();
							}

						}

						LOGGER.debug("matchSum : " + matchSum);

						matchAmount = Math
								.round((lineItemDTO.getInvoiceAmt() - lineItemDTO.getPaidAmt() - matchSum
										- lineItemDTO.getDisputeAmt() + lineItemDTO.getCnOffsetAmt()) * 10000.0)
								/ 10000.0;

						lineItemDTO.setPaymentAmt(Math.round((matchSum + matchAmount) * 10000.0) / 10000.0);
					}
					if (lineItemDTO.getDisputeAmt() > 0
							&& lineItemDTO
									.getPaymentAmt().equals(
											0.0000)
							&& lineItemDTO.getDisputeAmt() >= Math.round((lineItemDTO.getInvoiceAmt()
									- lineItemDTO.getPaidAmt() + lineItemDTO.getCnOffsetAmt()) * 10000.0) / 10000.0) {
						updateLineItemMapper.put("lineStatus", "Disputed");
					} else if (lineItemDTO.getLineStatus() != null) {
						if (lineItemDTO.getLineStatus().indexOf("Disputed") > -1) {
							updateLineItemMapper.put("lineStatus", "");
						}
					}

					updateLineItemMapper.put("prRequester", lineItemDTO.getPrRequester());
					updateLineItemMapper.put("lastUpdateUser", username);
					updateLineItemMapper.put("lastUpdDate", new Timestamp(nowTs));

					printDebug("lineItemDTO.getCurrentStep() == null : " + (lineItemDTO.getCurrentStep() == null));
					printDebug(
							"lineItemDTO.getCurrentStep().intValue() : " + (lineItemDTO.getCurrentStep().intValue()));
					if (lineItemDTO.getCurrentStep() == null || lineItemDTO.getCurrentStep().intValue() == 0) {
						lineItemDTO.setCurrentStep(1);
					}

					if (invCurrentStep != null && invCurrentStep.intValue() == 0) {
						updateLineItemMapper.put("lineStatus", invoiceStatusValue);
						lineItemDTO.setCurrentStep(invCurrentStep);
					}

					Integer invLineID = lineItemDTO.getLineItemId();
					Integer currentStep = lineItemDTO.getCurrentStep();
					String nextStepParm = nextActionParm;
					String objStep = nextActionObjStep;

					if (invLineID == null) {
						invLineID = new Integer(0);
					}

					if (currentStep == null) {
						currentStep = new Integer(0);
					}

					printDebug("nextStep : " + nextStep);
					printDebug("invLineID : " + invLineID);
					printDebug("nextStepParm : " + nextStepParm);
					printDebug("currentStep : " + currentStep);
					printDebug("objStep : " + objStep);
					printDebug("lineItemDTO.getInvoiceAmt() : " + lineItemDTO.getInvoiceAmt());

					if (nextStep && (String.valueOf(invLineID).equals(nextStepParm)
							|| "ALL".equals(nextStepParm) && (String.valueOf(currentStep).equals(objStep)))) {

						Double withHoldAmount = null;
						Integer nextStepValue = null;
						if (lineItemDTO.getInvoiceAmt() > 0 || lineItemDTO.getInvoiceAmt().equals(0.0000)) {
							if (lineItemDTO.getCurrentStep().equals(1)) {
								withHoldAmount = (double) (Math
										.round((lineItemDTO.getInvoiceAmt() - lineItemDTO.getPaidAmt()
												- lineItemDTO.getPaymentAmt() + lineItemDTO.getCnOffsetAmt()) * 10000.0)
										/ 10000);

								if (lineItemDTO.getInvoiceAmt().equals(0.0000)) {
									nextStepValue = getNextISSequence(12, lineItemDTO.getRecordType());
								} else if ((withHoldAmount.equals(0.0000) && taxFlagValue.equals(0))
										|| (taxFlagValue > 0
												&& taxRate >= (lineItemDTO.getInvoiceAmt() / invoiceAmt))) {
									nextStepValue = getNextISSequence(4, lineItemDTO.getRecordType());
								} else {
									nextStepValue = getNextISSequence(lineItemDTO.getCurrentStep(),
											lineItemDTO.getRecordType());
								}
								updateLineItemMapper.put("lineStatus", "");
								updateLineItemMapper.put("currentStep", nextStepValue);
							} else {
								if (lineItemDTO.getPaymentAmt().equals(0.0000)) {
									if (lineItemDTO.getDisputeAmt().equals(0.0000)) {
										nextStepValue = getNextISSequence(12, lineItemDTO.getRecordType());
										updateLineItemMapper.put("lineStatus", "");
										updateLineItemMapper.put("currentStep", nextStepValue);
									} else {
										updateLineItemMapper.put("lineStatus", "Disputed");
										updateLineItemMapper.put("currentStep", 4);
									}
								} else {
									nextStepValue = getNextISSequence(lineItemDTO.getCurrentStep(),
											lineItemDTO.getRecordType());
									updateLineItemMapper.put("lineStatus", "");
									updateLineItemMapper.put("currentStep", nextStepValue);
								}
							}
						} else if (lineItemDTO.getInvoiceAmt() < 0) {
							// if (lineItemDTO.getCurrentStep().equals(10)) {

							nextStepValue = getNextISSequence(lineItemDTO.getCurrentStep(),
									lineItemDTO.getRecordType());

							/*
							 * List<CNOriginalInvoiceInfoDTO> cnOrgDetailDtolist
							 * = lineItemDTO.getCnOrgDetailDtoList(); double
							 * offsetAmount = 0.0; boolean refundFlag = false;
							 * 
							 * if (cnOrgDetailDtolist != null &&
							 * cnOrgDetailDtolist.size() > 0) { nextStepValue =
							 * getNextISSequence(lineItemDTO.getCurrentStep(),
							 * lineItemDTO.getRecordType()); } else {
							 * nextStepValue =
							 * getNextISSequence(lineItemDTO.getCurrentStep(),
							 * lineItemDTO.getRecordType()); }
							 */

							// Tony [26-Aug-2016]: below is the originial source
							// code from PHP. after eval refundFlag and
							// offsetAmount:
							// Both cases are going to the same results :
							// $NextStepValue =
							// getNextISSequence($currentstep,$RecordType);
							// So just direct go to the result without eval
							// refundFlag and offsetAmount
							/*
							 * if($data_level3a_temp) {
							 * foreach($data_level3a_temp as $row4 ) {
							 * $rowdataCN_temp = parse_data_row($row4);
							 * $data_arr3a_temp[] = $rowdataCN_temp; }
							 * 
							 * foreach($data_arr3a_temp as $m=>$row5) {
							 * if($InvLineID == $row5['parentdataid']){
							 * if($row5['OriginalInvLineID']==""){ $RefundFlag =
							 * true; break; }
							 * elseif(intval($row5['OriginalInvLineID'])>0){
							 * $offsetAmount +=
							 * floatval(unformatAmount($row5['CrAmount'])); } }
							 * }
							 * 
							 * if (abs($offsetAmount-$rowInvAmount) < 0.00001 &&
							 * !$RefundFlag){ //[20150811:Remove:Ken] Because of
							 * new handshake logic, the credit note item will
							 * handshake to Epicor also. //$NextStepValue = 13;
							 * 
							 * $NextStepValue =
							 * getNextISSequence($currentstep,$RecordType); }
							 * else { $NextStepValue =
							 * getNextISSequence($currentstep,$RecordType); }
							 * 
							 * }
							 */
							//////////////////////////////////////////////////
							/*
							 * } else { nextStepValue =
							 * getNextISSequence(lineItemDTO.getCurrentStep(),
							 * lineItemDTO.getRecordType()); }
							 */
							updateLineItemMapper.put("lineStatus", "");
							updateLineItemMapper.put("currentStep", nextStepValue);
						}

						if (!lineItemDTO.getCurrentStep().equals(nextStepValue)) {
							String invCurrentStatus = null;
							String invNextStepStatus = null;
							String role = null;
							String action = null;
							String description = null;
							for (InvoiceStatusDTO statusDTO : statusDTOList) {
								if ( statusDTO.getSequence() !=null && statusDTO.getSequence().intValue() == lineItemDTO.getCurrentStep().intValue()) {
									invCurrentStatus = statusDTO.getStatus();
									role = statusDTO.getRoleName();
									action = statusDTO.getButton();
									LOGGER.debug("invCurrentStatus: " + invCurrentStatus);
									LOGGER.debug("role: " + role);
									LOGGER.debug("action: " + action);
								}
								if ( statusDTO.getSequence() !=null && statusDTO.getSequence().intValue() == nextStepValue.intValue()) {
									invNextStepStatus = statusDTO.getStatus();
									LOGGER.debug("invNextStepStatus: " + invNextStepStatus);
								}
							}

							if (username == "" || username == "insight") {
								role = getUserFullName("insight");
							}

							description = "status changed from " + invCurrentStatus + " to " + invNextStepStatus
									+ " by " + role;
							LOGGER.debug("description : " + description);
							TblPCEventLogDTO eventlog = new TblPCEventLogDTO();
							eventlog.setLevelInd("ISInvLine");
							eventlog.setReferenceID(lineItemDTO.getLineItemId());
							eventlog.setLogDate(new Timestamp(System.currentTimeMillis()));
							eventlog.setLogUser(username);
							eventlog.setDocType("STATUS");
							eventlog.setAction(action);
							eventlog.setDescription(description);
							invoiceSettlementMapper.insertTblPCEventLog(eventlog);

						}

					} else {
						printDebug("after else lineItemDTO.getCurrentStep() : " + lineItemDTO.getCurrentStep());
						updateLineItemMapper.put("currentStep", lineItemDTO.getCurrentStep());
					}

					if ("Charge".equals(lineItemDTO.getRecordType())) {
						String defaultGlCode = this.getInvLineGLCode(lineItemDTO.getGlCode(), lineItemDTO.getTaxFlag(),
								lineItemDTO.getTaxCode(), signedCompId);
						updateLineItemMapper.put("glCode", defaultGlCode.replaceAll("/[^A-Za-z0-9]/", ""));
					}

					if (lineItemDTO.getLineItemId() != null && lineItemDTO.getLineItemId() == 0) {
						updateLineItemMapper.put("createUser", username);
						invoiceSettlementMapper.insertLineItem(updateLineItemMapper);
						Integer newLineItemId = Integer.valueOf(String.valueOf(updateLineItemMapper.get("returnedId")));
						lineItemDTO.setLineItemId(newLineItemId);
					} else {
						invoiceSettlementMapper.updateLineItem(updateLineItemMapper);
					}

					UpdateInvoiceLineItemResponse obj = new UpdateInvoiceLineItemResponse();
					obj.setLineItemId(lineItemDTO.getLineItemId().toString());
					updateInvoiceLineItemResponse.add(obj);
					LOGGER.debug("line Item current step : " + lineItemDTO.getCurrentStep().toString());

					// insert line item event log
					List<InsertISLineItemEventLogDTO> eventLogList = lineItemDTO.getEventLogDtoList();
					if (eventLogList != null) {
						printDebug("eventLogList : " + eventLogList.size());
					

					for (InsertISLineItemEventLogDTO eventLogDto : eventLogList) {
						printDebug(eventLogDto != null ?  eventLogDto.toString() : "");
						if(eventLogDto != null){
						 insertISLineItemEventLog(eventLogDto, username);
						}
					}
					}

					printDebug("end of event Log List");

					// Prepare a cost item record for tax
					// if ($row['TaxFlag']>0 && $newid !='' &&
					// $RecordType=="Charge" && $currentstep<10){
					LOGGER.debug("taxFlagValue : " + taxFlagValue);
					LOGGER.debug("lineItemDTO.getLineItemId() : " + lineItemDTO.getLineItemId());
					LOGGER.debug("lineItemDTO.getRecordType() : " + lineItemDTO.getRecordType());
					LOGGER.debug("lineItemDTO.getCurrentStep() : " + lineItemDTO.getCurrentStep());

					if (taxFlagValue.compareTo(new Integer(0)) > 0 && lineItemDTO.getLineItemId() != null
							&& "Charge".equals(lineItemDTO.getRecordType())
							&& lineItemDTO.getCurrentStep().compareTo(new Integer(10)) < 0) {

						LOGGER.debug("!!!match Amount: " + matchAmount);

						if (matchAmount > 0) {

							TblISMatchCIDTO matchCiDto = invoiceSettlementMapper
									.getCostitemWithTaxflag(lineItemDTO.getLineItemId());
							String glCode = getInvLineGLCode(lineItemDTO.getLineItemId(), signedCompId);
							LOGGER.debug("glCode: " + glCode);

							CostItemDTO costItemDto = new CostItemDTO();
							costItemDto.setPaAmount(new BigDecimal(matchAmount));
							costItemDto.setGlCode(glCode);
							costItemDto.setLastUpdUser(username);
							costItemDto.setLastUpdDate(new Timestamp(nowTs));
							costItemDto.setCreateUser(username);
							costItemDto.setCreateDate(new Timestamp(nowTs));
							costItemDto.setInvLineID(lineItemDTO.getLineItemId());
							costItemDto.setVoucherId(new Integer(0));

							if (matchCiDto != null && matchCiDto.getId() != null
									&& (matchCiDto.getId().compareTo(new Integer(0)) != 0)) {
								costItemDto.setId(matchCiDto.getId());
								// update cost item
								invoiceSettlementMapper.updateCostitemWithTaxflag(costItemDto);

							} else {
								// insert cost item
								invoiceSettlementMapper.insertCostitemWithTaxflag(costItemDto);
							}

						} else {
							invoiceSettlementMapper.removeCostitemWithTaxflag(lineItemDTO.getLineItemId());
						}

					}

					if (taxFlagValue.compareTo(new Integer(0)) == 0 && lineItemDTO.getLineItemId() != null
							&& "Charge".equals(lineItemDTO.getRecordType())) {

						invoiceSettlementMapper.removeCostitemWithTaxflag(lineItemDTO.getLineItemId());
					}

					// Prepare matched cost item information
					List<CostItemDTO> costItemList = lineItemDTO.getCostItemDtoList();
					updateLineItemMatchedCostItem(costItemList, lineItemDTO, taxFlagValue, signedCompId, nowTs,
							username);

					// Prepare matched credit note information
					List<CNOriginalInvoiceInfoDTO> creditNoteList = lineItemDTO.getCnOrgDetailDtoList();
					updateLineItemMatchedCreditNote(creditNoteList, lineItemDTO, signedCompId, nowTs, username);

				}
			}

			// Remove deleted records from front-end
			RemoveDeleteItem(delItemList);

			try {
				// Update Invoice Status
				updateInvoiceStatus(invoiceId, nextAction, nextActionParm, nextActionObjStep, username,
						invoiceStatusValue, invCurrentStep);
			} catch (InsightApplicationException insightAppEx) {
				LOGGER.error("Exception thrown when updating line item", insightAppEx);

				if (insightAppEx.getErrorCode() == InsightApplicationException.CUSTOM_EMAIL_SEND_EXCEPTION) {
					updateInvoiceLineItemListResponse.setSendEmailResult(false);
				} else {
					throw insightAppEx;
				}
			}

		} catch (InsightApplicationException insightAppEx) {
			LOGGER.error("Exception thrown when updating line item", insightAppEx);

			throw insightAppEx;
		} catch (Exception ex) {
			LOGGER.error("Exception thrown when updating line item", ex);
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0515", null, null));
		}

		updateInvoiceLineItemListResponse.setLineItemList(updateInvoiceLineItemResponse);
		return updateInvoiceLineItemListResponse;

	}

	private void printDebug(String str) {
		LOGGER.debug("");
		LOGGER.debug(str);
		LOGGER.debug("");
	}

	private void updateInvoiceStatus(Integer invoiceId, String postNextAction, String postNextActionPara,
			String postNextActionObjStep, String username, String invoiceStatusValue, Integer inputInvCurrentStep)
			throws Exception {

		if (invoiceId != null && invoiceId > 0) {
			InvoiceHeaderDetailDTO invoiceHeaderList = invoiceSettlementMapper.getInvoiceHeader(invoiceId);
			if (invoiceHeaderList != null) {
				InvoiceHeaderDetailDTO invoiceHeader = invoiceHeaderList;
				String invoiceStatus = invoiceHeader.getInvoiceStatus();
				String nextAction = invoiceStatus;
				int invCurrentStep = invoiceHeader.getInvCurrentStep();

				printDebug("invCurrentStep : " + invCurrentStep);

				if (!StringUtils.isEmpty(postNextAction) && !StringUtils.isEmpty(postNextActionPara)) {
					if (!"NextStep".equals(postNextAction)) {
						if (postNextActionObjStep == null || "".equals(postNextActionObjStep)) {
							postNextActionObjStep = "0";
						}
						updateIsLineStatus(postNextAction, postNextActionPara, Integer.parseInt(postNextActionObjStep),
								invoiceId, username);
						nextAction = postNextAction;
					} else {
						List<InvoiceStatusDTO> invoiceStatusList = invoiceSettlementMapper.getInvoiceStatus();
						for (InvoiceStatusDTO invoiceStatusObj : invoiceStatusList) {
							if (invoiceStatusObj.getSequence() == invCurrentStep) {
								nextAction = invoiceStatusObj.getButton();
								break;
							}
						}
					}
				}

				updateInvStatusByInvId(invoiceId, invoiceStatus, nextAction, invCurrentStep, username,
						invoiceStatusValue, inputInvCurrentStep);
			}
		}
	}

	private String updateInvStatusByInvId(Integer invoiceId, String invoiceStatusOrg, String action,
			int invCurrentStepOrg, String username, String invoiceStatusValue, Integer inputInvCurrentStep)
			throws Exception {

		LOGGER.debug("updateInvStatusByInvId");

		int invCurrentStep = 0;

		int count = invoiceSettlementMapper.getTotalNoProcessedInvLine(invoiceId);

		LOGGER.debug("count : " + count);

		Integer result = null;
		if (count == 0) {
			result = invoiceSettlementMapper.getMinCurrentStepOfInvLine(invoiceId);
		} else {
			result = invoiceSettlementMapper.getMinCurrentStepofProcessedInvLine(invoiceId);
		}

		if (result != null) {
			invCurrentStep = result.intValue();
		}

		LOGGER.debug("invCurrentStep : " + invCurrentStep);

		int maxSequence = invoiceSettlementMapper.getMaxSeqOfInvFromTblPCActFlow(invoiceId);

		LOGGER.debug("maxSequence : " + maxSequence);

		String invStatus;

		if (invCurrentStep == 0 || invCurrentStep == maxSequence) {

			result = invoiceSettlementMapper.getMinCurrentStepOfInvLineWithoutDisputed(invoiceId);

			if (result != null) {
				invCurrentStep = result.intValue();
			}

			LOGGER.debug("invCurrentStep : " + invCurrentStep);

			if (invCurrentStep == 0) {
				int rejectedCount = invoiceSettlementMapper.getTotalNoRejectedInvLine(invoiceId);

				LOGGER.debug("rejectedCount : " + rejectedCount);

				if (rejectedCount > 0) {
					invStatus = "Rejected";
				} else {

					List<InvoiceLineIdDTO> invLineIdList = invoiceSettlementMapper.getInvoiceLineId(invoiceId);
					if (invLineIdList == null) {
						if (!StringUtils.isEmpty(invoiceStatusValue)) {
							invStatus = invoiceStatusValue;
							invCurrentStep = inputInvCurrentStep.intValue();
						} else {
							invStatus = "Saved";
							invCurrentStep = 1;
						}
					} else if (invLineIdList != null && invLineIdList.size() == 0) {
						if (!StringUtils.isEmpty(invoiceStatusValue)) {
							invStatus = invoiceStatusValue;
							invCurrentStep = inputInvCurrentStep.intValue();
						} else {
							invStatus = "Saved";
							invCurrentStep = 1;
						}
					} else {
						invStatus = "Cancelled";
					}
				}

			} else if (invCurrentStep == maxSequence) {
				invStatus = "Processed";
			} else {
				invStatus = "Disputed";
			}

		} else {
			// $inv_status = getInvStatusFromInvLines($inv_id,$count);
			invStatus = getInvStatusFromInvLines(invoiceId, count);
		}

		LOGGER.debug("invStatus : " + invStatus);

		if (StringUtils.isEmpty(invStatus)) {
			return "";
		}

		InvoiceHeaderDetailDTO invDetailDTO = new InvoiceHeaderDetailDTO();

		int rowAffected = 0;

		if ("Rejected".equals(invStatus) || "Cancelled".equals(invStatus)) {

			invDetailDTO.setInvoiceStatus(invStatus);
			invDetailDTO.setInvCurrentStep(0);
			invDetailDTO.setId(invoiceId);

			rowAffected = invoiceSettlementMapper.updateTblInvoiceStatus(invDetailDTO);

		} else if ("Disputed".equals(invStatus)) {

			invDetailDTO.setInvoiceStatus(invStatus);
			invDetailDTO.setInvCurrentStep(invCurrentStep);
			invDetailDTO.setId(invoiceId);

			rowAffected = invoiceSettlementMapper.updateTblInvoiceStatus(invDetailDTO);

		} else {
			String onHoldMsg = "";
			int onHoldCount = invoiceSettlementMapper.getTotalNoofOnHoldInvLine(invoiceId);
			if (onHoldCount > 0) {
				onHoldMsg = " (On-hold)";
			}

			invDetailDTO.setNewInvoiceStatus(invStatus + onHoldMsg);
			invDetailDTO.setInvoiceStatus(invStatus);
			invDetailDTO.setId(invoiceId);

			rowAffected = invoiceSettlementMapper.updateTblInvoiceStatusWithDynamicInvCurrentStep(invDetailDTO);
		}

		if (rowAffected > 0) {
			if ("Rejected".equals(invStatus) || "Cancelled".equals(invStatus)) {
				invoiceSettlementMapper.updateMatchCIForRejected(invoiceId);

				invoiceSettlementMapper.updateMatchCIReceiptForRejected(invoiceId);
			}

			LOGGER.debug("invCurrentStepOrg : " + invCurrentStepOrg);
			LOGGER.debug("invCurrentStep : " + invCurrentStep);

			if (invCurrentStepOrg != invCurrentStep) {

				createStatusChangeEventLog(invoiceId, invoiceStatusOrg, invStatus, action, invCurrentStepOrg, username);

				sendEmailStatusChange(invoiceId, username);
			}

			return invStatus;
		}

		return invStatus;
	}

	private void sendEmailStatusChange(Integer invoiceId, String username) throws InsightApplicationException {

		DecimalFormat df2 = new DecimalFormat("#,###,###.00");
		DecimalFormat df = new DecimalFormat("#,###,###");

		String invIdLong = InvSettlementUtil.getISId(invoiceId);
		InvoiceHeaderDetailDTO invoiceHeaderList = invoiceSettlementMapper.getInvoiceHeader(invoiceId);
		InvoiceHeaderDetailDTO invoiceHeaderDTO = null;
		if (invoiceHeaderList != null) {
			invoiceHeaderDTO = invoiceHeaderList;
		}

		Hashtable<Integer, String> actFlowArr = getActFlow(invoiceId, "is");
		if (actFlowArr == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0516", null, null));
		}

		if (StringUtils.isEmpty(username)) {
			username = "insight";
		}

		LOGGER.debug("username : " + username);
		LOGGER.debug("invoiceHeaderDTO : " + invoiceHeaderDTO.toString());
		LOGGER.debug("invoiceHeaderDTO.getInvCurrentStep() : " + invoiceHeaderDTO.getInvCurrentStep());

		String toUserLogin = (String) actFlowArr.get(new Integer(invoiceHeaderDTO.getInvCurrentStep()));

		LOGGER.debug("toUserLogin : " + toUserLogin);

		String toUserEmail = getEmail(toUserLogin);
		LOGGER.debug("toUserEmail : " + toUserEmail);

		if (StringUtils.isEmpty(toUserEmail)) {
			toUserEmail = getEmail("insight");

			LOGGER.debug("Email not found. Change to insight system email");
			LOGGER.debug("toUserEmail : " + toUserEmail);
		}

		String subject = "Invoice Settlement : " + invIdLong;

		EmailContent dto = new EmailContent();
		dto.setToEmail(toUserEmail);
		dto.setFromEmail(insightPropertiesUtil.getSmSenderEmail());

		VendorListRequestDTO vendorRequestDTO = new VendorListRequestDTO();
		vendorRequestDTO.setEpicorCode(invoiceHeaderDTO.getVendorCode());
		vendorRequestDTO.setInclusive(new Boolean(true));
		vendorRequestDTO.setOffset(0);
		vendorRequestDTO.setLimit(1);

		String vendorName = "";

		VendorListResponse vendorListResponse = this.getVendorList(vendorRequestDTO);
		if (vendorListResponse.getVendorList() != null && vendorListResponse.getVendorList().size() > 0) {
			VendorResponse vendor = vendorListResponse.getVendorList().get(0);
			vendorName = vendor.getVendorName();
		}

		String signedCompanyName = this.getSignedCoName(invoiceHeaderDTO.getSignedCo());

		String invoiceStatus = invoiceSettlementMapper.findStatusName(invoiceId, invoiceHeaderDTO.getInvCurrentStep());

		dto.setSubject(subject);
		String content = "";

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("invoiceLongId", invIdLong);
		params.put("updateUserFullName", this.getUserFullName(username));
		params.put("newInvoiceStatus", invoiceStatus);
		params.put("createFullName", this.getUserFullName(invoiceHeaderDTO.getCreateUser()));
		params.put("functionalVerifierFullName", this.getUserFullName((String) actFlowArr.get(2)));
		params.put("paymentProcessorFullName", this.getUserFullName((String) actFlowArr.get(10)));
		params.put("voucherProcessorFullName", this.getUserFullName((String) actFlowArr.get(11)));
		params.put("invoiceCreateDate", invoiceHeaderDTO.getCreateDate().toString());
		params.put("chargeToCompanyName", signedCompanyName);
		params.put("vendorName", vendorName);
		params.put("currency", invoiceHeaderDTO.getCurrency());
		if ("JPY".equals(invoiceHeaderDTO.getCurrency()) || "KRW".equals(invoiceHeaderDTO.getCurrency())) {
			params.put("invoiceAmount", df.format(invoiceHeaderDTO.getInvoiceAmount()));
		} else {
			params.put("invoiceAmount", df2.format(invoiceHeaderDTO.getInvoiceAmount()));
		}
		params.put("toUserFullName", this.getUserFullName(toUserLogin));

		content = VelocityFormatter.mapString(params, "/com/pccw/insight/is/service/emailInvoiceStatusChange.vm");
		dto.setContent(content);

		try {
			if ("insight".equals(username)) {
				// send email
				sendEmail.send(username, dto);
			} else {
				String ccEmail = getEmail(username);
				// toUserEmail = toUserEmail + "," + ccEmail;

				List<String> ccEmailList = new ArrayList<String>();
				ccEmailList.add(ccEmail);
				dto.setCcEmailList(ccEmailList);

				sendEmail.send(username, dto);
			}
		} catch (Exception ex) {
			LOGGER.error("Exception thrown when sending email", ex);
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EMAIL_SEND_EXCEPTION,
					messageSource.getMessage("IS.IS.E0517", null, null));
		}

	}

	private Hashtable<Integer, String> getActFlow(Integer id, String type) {

		String levelInd = "";
		if ("pr".equals(type)) {
			levelInd = "PRReq";
		} else if ("is".equals(type)) {
			levelInd = "IS";
		} else {
			return null;
		}

		TblPCActFlowDTO pcActFlowDTO = new TblPCActFlowDTO();
		pcActFlowDTO.setLevelInd(levelInd);
		pcActFlowDTO.setReferenceID(id);

		List<TblPCActFlowDTO> actFlowList = invoiceSettlementMapper.getPcActFlow(pcActFlowDTO);
		Hashtable<Integer, String> actFlowArr = new Hashtable<Integer, String>();

		if (actFlowList != null && actFlowList.size() > 0) {
			for (TblPCActFlowDTO actFlowDTO : actFlowList) {
				LOGGER.debug("new Integer(actFlowDTO.getSequence()) : " + new Integer(actFlowDTO.getSequence()));
				LOGGER.debug("actFlowDTO.getActionUser() : " + actFlowDTO.getActionUser());
				if (actFlowDTO.getActionUser() != null) {
					actFlowArr.put(new Integer(actFlowDTO.getSequence()), actFlowDTO.getActionUser());
				}
			}
		}

		return actFlowArr;
	}

	private void createStatusChangeEventLog(Integer evlRefId, String invoiceStatusOrg, String invStatus, String action,
			int invCurrentStepOrg, String username) {

		List<InvoiceStatusDTO> invoiceStatusList = invoiceSettlementMapper.getInvoiceStatus();

		HashMap roleNameArr = new HashMap();

		for (int i = 0; i < invoiceStatusList.size(); i++) {
			InvoiceStatusDTO statusDto = invoiceStatusList.get(i);
			roleNameArr.put(statusDto.getSequence(), statusDto.getRoleName());
		}

		String role = "";

		if ("".equals(username) || "insight".equals(username)) {
			role = this.getUserFullName("insight");
		} else {
			role = (String) roleNameArr.get(invCurrentStepOrg);
		}

		String description = "status changed from " + invoiceStatusOrg + " to " + invStatus + " by " + role;

		TblPCEventLogDTO eventLogDto = new TblPCEventLogDTO();
		eventLogDto.setLevelInd("ISInv");
		eventLogDto.setReferenceID(evlRefId);
		eventLogDto.setLogDate(new Timestamp(Calendar.getInstance().getTimeInMillis()));
		eventLogDto.setLogUser(username);
		eventLogDto.setDocType("STATUS");
		eventLogDto.setAction(action);
		eventLogDto.setDescription(description);

		invoiceSettlementMapper.insertTblPCEventLog(eventLogDto);
	}

	private String getInvStatusFromInvLines(Integer invoiceId, int count) {
		String invStatus;

		if (count == 0) {
			invStatus = invoiceSettlementMapper.getInvStatusDescforNotDisputedCancelledInvLine(invoiceId);
		} else {
			invStatus = invoiceSettlementMapper.getInvStatusDescforProcessedInvLine(invoiceId);
		}

		return invStatus;
	}

	private void updateIsLineStatus(String status, String invLineId, int objStep, Integer invoiceId, String username)
			throws InsightApplicationException {

		if (!StringUtils.isEmpty(invLineId)) {
			if ("Deny".equals(status) || "Withdraw".equals(status)) {

				if ("ALL".equals(invLineId) && objStep > 1) {
					boolean voucherExist = checkVoucherExist(invoiceId);

					int chargePerviousStep = 0;
					int cnPerviousStep = 0;

					if (voucherExist) {
						chargePerviousStep = getPerviousISSequence(objStep, "Charge");
						cnPerviousStep = getPerviousISSequence(objStep, "CN");

						if (chargePerviousStep == 1 || cnPerviousStep == 1) {
							return;
						}

					} else {
						chargePerviousStep = 1;
						cnPerviousStep = 1;
					}

					InvoiceLineItemDTO lineItemDTO = new InvoiceLineItemDTO();
					lineItemDTO.setRecordType("Charge");
					lineItemDTO.setInvoiceID(invoiceId);
					lineItemDTO.setCurrentStep(objStep);

					List<Integer> invLineChargeArr = invoiceSettlementMapper.getInvLineIdList(lineItemDTO);

					lineItemDTO.setRecordType("CN");
					List<Integer> invLineCNArr = invoiceSettlementMapper.getInvLineIdList(lineItemDTO);

					lineItemDTO.setRecordType("Charge");
					lineItemDTO.setNewCurrentStep(chargePerviousStep);
					lineItemDTO.setLineStatus(status);

					int chargeAffected = invoiceSettlementMapper.updateInvLineCurrentStep(lineItemDTO);

					lineItemDTO.setRecordType("CN");
					lineItemDTO.setNewCurrentStep(cnPerviousStep);

					int cnAffected = invoiceSettlementMapper.updateInvLineCurrentStep(lineItemDTO);

					if (chargeAffected > 0) {
						createInvLineStatusChangeEventLog(invLineChargeArr, objStep, chargePerviousStep, status,
								username);
					}

					if (cnAffected > 0) {
						createInvLineStatusChangeEventLog(invLineCNArr, objStep, cnPerviousStep, status, username);
					}
				} else if (Integer.parseInt(invLineId) > 0) {
					TblISInvLineDTO lineItemDetail = invoiceSettlementMapper
							.getLineItemDetailByLineItemId(Integer.parseInt(invLineId));
					if (lineItemDetail == null) {
						Object[] arguments = { invLineId };
						LOGGER.error("Fails to find Invoice Line Item with ID, " + invLineId);
						throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
								messageSource.getMessage("IS.IS.E0518", arguments, null));
					} else {
						Integer currentStep = lineItemDetail.getCurrentstep();

						if (currentStep > 1 && currentStep == objStep) {
							int previousStep = -1;
							String lastAction = invoiceSettlementMapper
									.getLineItemLastAction(Integer.parseInt(invLineId));

							boolean voucherExist = checkVoucherExist(invoiceId);
							String recordType = lineItemDetail.getRecordtype();

							if ("Submit".equals(lastAction)) {
								BigDecimal disputeAmount = InvSettlementUtil
										.bigdecimalNullToZero(lineItemDetail.getDisputeamount());

								if (voucherExist || (disputeAmount.compareTo(BigDecimal.ZERO) == 1)) {
									previousStep = getPerviousISSequence(objStep, recordType);
								} else {
									previousStep = 1;
								}
							} else {
								previousStep = getPerviousISSequence(objStep, recordType);
							}

							// Not allow back to Saved if VoucherExist
							if (voucherExist && previousStep == 1) {
								return;
							}

							InvoiceLineItemDTO lineItemDTO = new InvoiceLineItemDTO();

							lineItemDTO.setNewCurrentStep(previousStep);
							lineItemDTO.setLineStatus(status);
							lineItemDTO.setId(Integer.parseInt(invLineId));
							lineItemDTO.setCurrentStep(objStep);

							invoiceSettlementMapper.updateLineItemCurrentStep(lineItemDTO);

							// Add event log in each item when status changed
							if (currentStep != previousStep) {
								List<Integer> invLineIdArr = new ArrayList<Integer>();
								invLineIdArr.add(new Integer(Integer.parseInt(invLineId)));
								this.createInvLineStatusChangeEventLog(invLineIdArr, currentStep, previousStep, status,
										username);
							}
						}
					}
				}

			} else if ("On-hold".equals(status)) {
				// $update_sql = "UPDATE tblISInvLine SET
				// LineStatus='".$Status."' WHERE ID='".$InvLineID."'";
				InvoiceLineItemDTO dto = new InvoiceLineItemDTO();
				dto.setId(Integer.valueOf(invLineId));
				dto.setLineStatus(status);

				invoiceSettlementMapper.updateIsInvLineStatus(dto);
			}
		}
	}

	private void createInvLineStatusChangeEventLog(List<Integer> invLineIdArr, int currentStep, int nextStepValue,
			String action, String username) {

		int flowLength = 0;
		if (invLineIdArr != null && invLineIdArr.size() > 0) {
			flowLength = invLineIdArr.size();
		} else {
			return;
		}

		List<InvoiceStatusDTO> invoiceStatusList = invoiceSettlementMapper.getInvoiceStatus();

		HashMap statusDataArr = new HashMap();
		HashMap buttonArr = new HashMap();
		HashMap roleNameArr = new HashMap();

		for (int i = 0; i < invoiceStatusList.size(); i++) {
			InvoiceStatusDTO statusDto = invoiceStatusList.get(i);
			statusDataArr.put(statusDto.getSequence(), statusDto.getStatus());
			buttonArr.put(statusDto.getSequence(), statusDto.getButton());
			roleNameArr.put(statusDto.getSequence(), statusDto.getRoleName());
		}

		String invStatusOrg = (String) statusDataArr.get(currentStep);
		String invStatus = (String) statusDataArr.get(nextStepValue);
		String role = "";

		if ("".equals(username) || "insight".equals(username)) {
			role = this.getUserFullName("insight");
		} else {
			role = (String) roleNameArr.get(currentStep);
		}

		LOGGER.debug("action : " + action);
		if (action == null || "".equals(action)) {
			action = (String) buttonArr.get(currentStep);
		}

		String description = "status changed from " + invStatusOrg + " to " + invStatus + " by " + role;

		for (int i = 0; i < flowLength; i++) {
			TblPCEventLogDTO eventLogDto = new TblPCEventLogDTO();
			eventLogDto.setLevelInd("ISInvLine");
			eventLogDto.setReferenceID(invLineIdArr.get(i));
			eventLogDto.setLogDate(new Timestamp(Calendar.getInstance().getTimeInMillis()));
			eventLogDto.setLogUser(username);
			eventLogDto.setDocType("STATUS");
			eventLogDto.setAction(action);
			eventLogDto.setDescription(description);

			invoiceSettlementMapper.insertTblPCEventLog(eventLogDto);
		}
	}

	private int getPerviousISSequence(int objStep, String lineItemType) {

		TblGenericCodeDTO dto = new TblGenericCodeDTO();
		if ("Charge".equals(lineItemType)) {
			dto.setCodeCat("Status");
		} else if ("CN".equals(lineItemType)) {
			dto.setCodeCat("CNStatus");
		}
		dto.setSequence(objStep);

		Integer perviousIsSequence = invoiceSettlementMapper.getPerviousISSequence(dto);
		if (perviousIsSequence == null || perviousIsSequence == 0) {
			return objStep;
		} else {
			return perviousIsSequence.intValue();
		}

	}

	private boolean checkVoucherExist(Integer invoiceId) {
		boolean isExist = false;

		Integer voucherCount = invoiceSettlementMapper.checkVoucherExist(invoiceId);
		if (voucherCount != null && voucherCount > 1) {
			isExist = true;
		} else {
			isExist = false;
		}

		return isExist;
	}

	private void RemoveDeleteItem(List<DeleteInvoiceItemDTO> delItemList) throws Exception {

		if (delItemList != null) {
			if (delItemList.size() > 0) {
				for (DeleteInvoiceItemDTO dto : delItemList) {
					if ("tblISInvLine".equals(dto.getItemType())) {

						List<Integer> matchCIIDList = invoiceSettlementMapper
								.getMatchCIIDListbyInvLineID(dto.getItemId().intValue());

						invoiceSettlementMapper.deleteLineItemByLineItemId(dto.getItemId().intValue());

						invoiceSettlementMapper.deleteMatchCIByLineItemId(dto.getItemId().intValue());

						if (matchCIIDList.size() > 0) {
							invoiceSettlementMapper.deleteMatchReceiptByLineItemId(matchCIIDList);
						}

					} else if ("tblISMatchCI".equals(dto.getItemType())) {

						invoiceSettlementMapper.deleteMatchCIByMatchCIId(dto.getItemId().intValue());

						invoiceSettlementMapper.deleteMatchReceiptByMatchCIId(dto.getItemId().intValue());

					}
				}
			}
		}

		// throw new Exception("testing rollback");
	}

	private void updateLineItemMatchedCreditNote(List<CNOriginalInvoiceInfoDTO> creditNoteList,
			UpdateInvoiceLineItemDTO lineItemDTO, Integer signedCompId, long nowTs, String username) {

		if (creditNoteList != null && creditNoteList.size() > 0) {
			for (CNOriginalInvoiceInfoDTO cnDto : creditNoteList) {

				MatchCIDTO dto = new MatchCIDTO();

				dto.setInvLineId(lineItemDTO.getLineItemId());
				dto.setQuantity(new BigDecimal(InvSettlementUtil.doubleNullToZero(cnDto.getCrdQuantity())));
				dto.setAmount(new BigDecimal(InvSettlementUtil.doubleNullToZero(cnDto.getCrdAmount())));
				LOGGER.debug("cnDto.getGlCode(): " + cnDto.getGlCode());
				dto.setGlCode(cnDto.getGlCode());
				dto.setLastUpdUser(username);
				dto.setLastUpdDate(new Timestamp(nowTs));

				if (cnDto.getIsMatchCiId() == null) {

					/*
					 * if (cnDto.getOriginalInvLineID() != null &&
					 * cnDto.getOriginalInvLineID() > 0) {
					 * dto.setOriginalInvLineID(cnDto.getOriginalInvLineID());
					 * dto.setCostItemId(new Integer(0)); } else {
					 * dto.setOriginalInvLineID(null);
					 * dto.setCostItemId(cnDto.getCostItemID()); }
					 */

					dto.setOriginalInvoiceID(cnDto.getOriginalInvoiceID());

					if (cnDto.getCostItemID() != null) {
						dto.setCostItemId(cnDto.getCostItemID());
						dto.setOriginalInvLineID(null);
					} else {
						dto.setOriginalInvLineID(cnDto.getOriginalInvLineID());
						dto.setCostItemId(new Integer(0));
					}

					dto.setCreateUser(username);
					dto.setCreateDate(new Timestamp(nowTs));
					dto.setVoucherId(new Integer(0));

					invoiceSettlementMapper.insertMatchCreditNote(dto);

					LOGGER.debug("new match ci Id : " + dto.getId());

					cnDto.setIsMatchCiId(dto.getId());

				} else {

					dto.setId(cnDto.getIsMatchCiId());

					invoiceSettlementMapper.updateMatchCreditNote(dto);
				}

				// Prepare Credit Note reciving information
				List<CNOriginalInvoiceReceivingInfoDTO> cnRecivingList = cnDto.getCnReceivingInfoList();

				if (cnRecivingList != null && cnRecivingList.size() > 0) {
					for (CNOriginalInvoiceReceivingInfoDTO receivingDto : cnRecivingList) {

						MatchReceiptDTO receiptDto = new MatchReceiptDTO();

						if (receivingDto.getCiMatchID() != null) {
							receiptDto.setId(receivingDto.getCiMatchID());
						} else {
							receiptDto.setId(0);
						}
						receiptDto.setCiMatchId(receivingDto.getCiMatchID());
						receiptDto.setReceiptId(receivingDto.getReceiptID());
						receiptDto.setMatchQty(
								new BigDecimal(InvSettlementUtil.doubleNullToZero(receivingDto.getmCrdQuantity())));

						receiptDto.setCreateUser(username);
						receiptDto.setCreateDate(new Timestamp(nowTs));
						receiptDto.setLastUpdUser(username);
						receiptDto.setLastUpdDate(new Timestamp(nowTs));

						if (receiptDto.getId() != 0) {
							invoiceSettlementMapper.updateMatchReceipt(receiptDto);
						} else {
							invoiceSettlementMapper.insertMatchReceipt(receiptDto);
							LOGGER.debug("new match Receipt ID : " + receiptDto.getId());
						}

					}
				}
			}
		}

	}

	private void updateLineItemMatchedCostItem(List<CostItemDTO> costItemList, UpdateInvoiceLineItemDTO lineItemDTO,
			Integer taxFlagValue, Integer signedCompId, long nowTs, String username) {
		if (costItemList != null && costItemList.size() > 0) {
			for (CostItemDTO costItemDto : costItemList) {

				MatchCIDTO dto = new MatchCIDTO();
				dto.setId(costItemDto.getId());
				dto.setInvLineId(lineItemDTO.getLineItemId());
				dto.setCostItemId(costItemDto.getCostItemID());
				dto.setQuantity(costItemDto.getPaQuantity());
				dto.setAmount(costItemDto.getPaAmount());
				dto.setVoucherId(new Integer(0));
				if (taxFlagValue.compareTo(new Integer(0)) > 0 && costItemDto.getCostItemID() == 0) {
					String glCode = getInvLineGLCode(lineItemDTO.getLineItemId(), signedCompId);
					dto.setGlCode(glCode.replaceAll("/[^A-Za-z0-9]/", ""));
				} else {
					if (costItemDto.getGlCode() != null) {
						dto.setGlCode(costItemDto.getGlCode().replaceAll("/[^A-Za-z0-9]/", ""));
					} else {
						dto.setGlCode("");
					}

				}
				dto.setCreateUser(username);
				dto.setCreateDate(new Timestamp(nowTs));
				dto.setLastUpdUser(username);
				dto.setLastUpdDate(new Timestamp(nowTs));

				if (dto.getId() != 0) {
					invoiceSettlementMapper.updateMatchCostItem(dto);
				} else {
					invoiceSettlementMapper.insertMatchCostItem(dto);

					costItemDto.setId(dto.getId());

					LOGGER.debug("new match CI ID : " + dto.getId());
				}

				// prepare cost item receiving info
				List<CostItemReceivingDTO> receivingList = costItemDto.getReceivingList();
				if (receivingList != null && receivingList.size() > 0) {
					LOGGER.debug("receivingDto size : " + receivingList.size());

					for (CostItemReceivingDTO receivingDto : receivingList) {

						MatchReceiptDTO receiptDto = new MatchReceiptDTO();

						if (receivingDto.getCiMatchReceiptID() != null) {
							receiptDto.setId(receivingDto.getCiMatchReceiptID());
						}

						if (receivingDto.getCiMatchID() != null) {
							receiptDto.setCiMatchId(receivingDto.getCiMatchID());
						} else {
							receiptDto.setCiMatchId(costItemDto.getId());
						}
						receiptDto.setReceiptId(receivingDto.getReceiptID());
						receiptDto.setMatchQty(InvSettlementUtil.bigdecimalNullToZero(receivingDto.getPaQuantity()));

						receiptDto.setCreateUser(username);
						receiptDto.setCreateDate(new Timestamp(nowTs));
						receiptDto.setLastUpdUser(username);
						receiptDto.setLastUpdDate(new Timestamp(nowTs));

						if (receiptDto.getMatchQty().compareTo(new BigDecimal(0)) > 0) {

							if (receiptDto.getId() != 0) {
								invoiceSettlementMapper.updateMatchReceipt(receiptDto);
							} else {
								invoiceSettlementMapper.insertMatchReceipt(receiptDto);
								LOGGER.debug("new match Receipt ID : " + receiptDto.getId());
							}

						} else {
							if (receiptDto.getId() != 0) {
								invoiceSettlementMapper.removeMatchReceipt(receiptDto);
							}
						}

					}
				}
			}
		}
	}

	public Double getAmountUsd(Double amount) {

		Double amountUsd = 0.0000;
		Double currency = invoiceSettlementMapper.getRateByCurrency("HKD").doubleValue();

		if (amount != null && !"".equals(amount.toString())) {

			amountUsd = currency * amount;

		}

		return amountUsd;

	}

	public Double getInvLineWithholdAmount(Integer invoiceId) {

		Double invAmount = getInvAmount(invoiceId);
		LOGGER.debug("invAmount " + invAmount);
		return invAmount;

	}

	public Double getInvAmount(Integer invoiceId) {

		Double invAmount = 0.0000;
		Double amountPaid = 0.0000;
		Double amountPayment = 0.0000;

		Double fetchInvAmount = invoiceSettlementMapper.getInvAmount(invoiceId);

		if (fetchInvAmount != null && !"".equals(fetchInvAmount.toString())) {

			invAmount = fetchInvAmount;
		}
		LOGGER.debug("invAmount " + invAmount);
		amountPaid = getPaidOrPaymentAmount(invoiceId, "Paid");

		LOGGER.debug("amountPaid " + amountPaid);
		amountPayment = getPaidOrPaymentAmount(invoiceId, "Payment");
		LOGGER.debug("amountPayment " + amountPayment);

		return (invAmount - amountPaid - amountPayment);

	}

	public Double getPaidOrPaymentAmount(Integer invoiceId, String type) {

		Double sumAmount = 0.0000;
		Double chItemAmount = 0.0000;

		Double fetchChItemAmount = invoiceSettlementMapper.getMatchCISumAmount(invoiceId);

		if (fetchChItemAmount != null && !"".equals(fetchChItemAmount.toString())) {

			chItemAmount = fetchChItemAmount;
		}

		if ("Paid".equals(type)) {

			LOGGER.debug("get into Paid");
			sumAmount = chItemAmount;
		}

		if ("Payment".equals(type)) {

			LOGGER.debug("get into Payment");
			Double cnItemAmount;
			Double chargeAmount;
			chItemAmount = (invoiceSettlementMapper.getInvLineSumAmount(invoiceId) != null)
					? (invoiceSettlementMapper.getInvLineSumAmount(invoiceId) - chItemAmount) : 0.0000;
			LOGGER.debug("chItemAmount " + chItemAmount);
			cnItemAmount = (invoiceSettlementMapper.getInvLineJoinSumAmount(invoiceId) != null)
					? invoiceSettlementMapper.getInvLineJoinSumAmount(invoiceId) : 0.0000;
			LOGGER.debug("cnItemAmount " + cnItemAmount);
			chargeAmount = (invoiceSettlementMapper.getChargeSumAmount(invoiceId) != null)
					? invoiceSettlementMapper.getChargeSumAmount(invoiceId) : 0.0000;
			LOGGER.debug("chargeAmount " + chargeAmount);
			cnItemAmount = chargeAmount - cnItemAmount;
			sumAmount = chItemAmount + cnItemAmount;
			LOGGER.debug("sumAmount " + sumAmount);
		}

		return sumAmount;
	}

	private BigDecimal calCNRefundAmount(InvoiceHeaderDetailResponse invoiceHeaderDetail, BigDecimal totalCredit) {
		BigDecimal refundAmount = new BigDecimal(0);
		if (invoiceHeaderDetail != null
				&& (1 == invoiceHeaderDetail.getNextPaymentSeq() || 13 == invoiceHeaderDetail.getInvoiceCurStep())) {
			BigDecimal totalOffset = invoiceSettlementMapper.calCNRefundAmount(invoiceHeaderDetail.getInvoiceId());
			if (totalCredit != null)
				refundAmount = refundAmount.add(totalCredit);
			if (totalOffset != null)
				refundAmount = refundAmount.subtract(totalOffset);
		}
		return refundAmount;
	}

	private String findISHdrDocTypeDesc(String docType) {
		String docTypeDesc = null;
		if ("STATUS".equals(docType)) {
			docTypeDesc = "Status Change";
		} else {
			docTypeDesc = invoiceSettlementMapper.getDescription(docType);
		}
		return docTypeDesc;
	}

	private List<InvoicePDFVO> findReportDataForInvoicePDF(List<Integer> invoiceIds)
			throws InsightApplicationException {
		LOGGER.debug("InvSettleServiceImpl.findReportDataForInvoicePDF begin");
		List<InvoicePDFVO> bean = new ArrayList<InvoicePDFVO>();

		for (Integer invoiceId : invoiceIds) {
			LOGGER.debug("findReportDataForInvoicePDF invoiceId :" + invoiceId);
			InvoicePDFVO invoicePDFVO = new InvoicePDFVO();
			// Invoice_Header call InvSettleServiceImpl.getInvoiceHeaderDetail
			InvoiceHeaderDetailResponse invoiceHeaderDetailResponse = getInvoiceHeaderDetail(invoiceId);
		
			// List<InvoiceHeaderDetailDTO> invoiceHeaderDetailList =
			// invoiceSettlementMapper.getInvoiceHeader(invoiceId);
			// InvoiceHeaderDetailDTO invoiceHeaderDetail =
			// (invoiceHeaderDetailList != null &&
			// invoiceHeaderDetailList.size() > 0) ?
			// invoiceSettlementMapper.getInvoiceHeader(invoiceId).get(0) :
			// null;
			if (invoiceHeaderDetailResponse != null) {
				TblExchangeDTO exchangeToUSDDTO = invoiceSettlementMapper
						.getCurrencyExchange(invoiceHeaderDetailResponse.getCurrencyCode(), "USD");// rate_to_usd
				String displayInvoiceIdString = InvSettlementUtil.getISId(invoiceId);

				invoicePDFVO.setGroupName(
						displayInvoiceIdString + " - v" + invoiceHeaderDetailResponse.getNextPaymentSeq());
				invoicePDFVO.setIsId(displayInvoiceIdString);
				invoicePDFVO.setVersionNo("" + invoiceHeaderDetailResponse.getNextPaymentSeq());
				invoicePDFVO.setCreateDate(invoiceHeaderDetailResponse.getCreatedAt());
				invoicePDFVO.setLastUpdateDate(invoiceHeaderDetailResponse.getLastUpdatedAt());
				invoicePDFVO.setIsStatus(invoiceHeaderDetailResponse.getStatus());
				invoicePDFVO.setPaymentProcessor(invoiceHeaderDetailResponse.getPaymentProcessorFullname());
				invoicePDFVO.setPaymentType(invoiceHeaderDetailResponse.getPaymentCode());
				invoicePDFVO.setPaymentFlag(invoiceHeaderDetailResponse.getPaymentFlag());
				String chargeToCompany = null;
				chargeToCompany = invoiceSettlementMapper.findSignedCoName(invoiceHeaderDetailResponse.getSignedCoId());
				if (chargeToCompany != null)
					chargeToCompany = chargeToCompany + " ( "
							+ invoiceSettlementMapper.findEpicorCompanyCode(invoiceHeaderDetailResponse.getSignedCoId())
							+ " ) ";
				invoicePDFVO.setChargeToCompany(chargeToCompany);
				invoicePDFVO.setVendorName((invoiceHeaderDetailResponse.isVipVendorTag() ? "[VIP] " : "")
						+ invoiceHeaderDetailResponse.getVendorNameText());
				invoicePDFVO.setPayToAccount(invoiceHeaderDetailResponse.getPayToCode());
				invoicePDFVO.setInvoiceNo(invoiceHeaderDetailResponse.getInvoiceNo());
				invoicePDFVO.setInvoiceDate(invoiceHeaderDetailResponse.getInvoiceDate());
				invoicePDFVO.setDueDate(invoiceHeaderDetailResponse.getPaymentDueDate());
				invoicePDFVO.setCurrency(invoiceHeaderDetailResponse.getCurrencyCode());
				BigDecimal chargeAmount = invoiceSettlementMapper.calChargeAmount(invoiceId);
				invoicePDFVO.setChargeAmount(chargeAmount != null ? chargeAmount.doubleValue() : Double.valueOf(0));//// charge_amt
				BigDecimal creditAmount = invoiceSettlementMapper.calCNCreditBackAmount(invoiceId);
				invoicePDFVO.setCreditAmount(creditAmount != null ? creditAmount.doubleValue() : Double.valueOf(0));//// cn_amt
				BigDecimal invoiceAmount = new BigDecimal(0);
				if (chargeAmount != null)
					invoiceAmount = invoiceAmount.add(chargeAmount);
				if (creditAmount != null)
					invoiceAmount = invoiceAmount.add(creditAmount);// InvoiceAmount
				// =
				// chargeAmount
				// +
				// creditAmount
				invoicePDFVO.setInvoiceAmount(invoiceAmount.doubleValue());//// inv_amt
				if (exchangeToUSDDTO != null && exchangeToUSDDTO.getRate() != null) {
					BigDecimal invoiceAmountUSD = exchangeToUSDDTO.getRate().multiply(invoiceAmount);
					if (invoiceAmountUSD.doubleValue() > 100000 && invoiceAmountUSD.doubleValue() < 1000000) {
						invoicePDFVO.setWarning1(true);
					}
					if (invoiceAmountUSD.doubleValue() > 1000000 && invoiceAmountUSD.doubleValue() < 10000000) {
						invoicePDFVO.setWarning2(true);
					}
				}
				BigDecimal paidAmount = new BigDecimal(0);//// paid_amt
				BigDecimal withholdAmount = new BigDecimal(0);//// withhold_amt
				BigDecimal cnoffsetAmount = new BigDecimal(0);//// cn_offset_amt
				BigDecimal paymentAmount = new BigDecimal(0);//// matched_amt
				BigDecimal cnRefundAmount = calCNRefundAmount(invoiceHeaderDetailResponse, creditAmount);
				invoicePDFVO.setCnRefundAmount(cnRefundAmount.doubleValue());//// cn_refund_amt

				// Invoice_Charge_Item call InvSettleServiceImpl.getLineItem
				// (Invoice Line Item(s))
				LOGGER.debug("Invoice_Charge_Item section");
				List<InvoiceChargeItem> invoiceChargeItemList = new ArrayList<InvoiceChargeItem>();
				LineItemResponse lineItemResponse = getLineItem(invoiceId, null, null, null, null, 0, 100000,
						"InvoiceLine", "ASC", false);

				if (lineItemResponse != null && lineItemResponse.getInvoiceLineItemList() != null) {
					for (InvoiceLineItemResponse invoiceLineItemResponse : lineItemResponse.getInvoiceLineItemList()) {
						if ("Charge".equals(invoiceLineItemResponse.getRecordType())) {
							String strVoNum = null;
							String strDmNum = null;
							String vonum = "";

							String prCtNum = null;
							String poNum = null;
							String woNumGl = null;

							String tranCode = "";
							if (invoiceLineItemResponse.getTaxFlag() > 0) {
								tranCode = invoiceSettlementMapper
										.findISTrxCodeDesc(String.valueOf(invoiceLineItemResponse.getTaxFlag()));
								BigDecimal taxPaymentAmount = invoiceSettlementMapper
										.taxPaymentAmount(invoiceLineItemResponse.getId());
								if (taxPaymentAmount != null)
									tranCode = tranCode + "(" + taxPaymentAmount.toString() + ")";
							}
							LOGGER.debug("invoiceHeaderDetailResponse.getInvoiceCurStep() :"
									+ invoiceHeaderDetailResponse.getInvoiceCurStep());
							LOGGER.debug("invoiceLineItemResponse.getCurrentStep() :"
									+ invoiceLineItemResponse.getCurrentStep());
							if (invoiceHeaderDetailResponse.getInvoiceCurStep() > invoiceLineItemResponse
									.getCurrentStep()) {
								invoiceLineItemResponse.setPaymentAmt(new BigDecimal(0));
								strVoNum = "";
								strDmNum = "";
								prCtNum = "";
								poNum = "";
								woNumGl = "";
							} else {
								List<String> voNumList = invoiceSettlementMapper
										.findVoucherNum(invoiceLineItemResponse.getId());
								if (voNumList != null && voNumList.size() > 0) {
									strVoNum = StringUtils.join(voNumList, ", ");
									vonum = vonum + strVoNum;
								}
								List<String> dmNumList = invoiceSettlementMapper
										.findDMNum(invoiceLineItemResponse.getId());
								if (dmNumList != null && dmNumList.size() > 0) {
									strDmNum = StringUtils.join(dmNumList, ", ");
									if (vonum.length() > 0) {
										vonum = vonum + "-" + strDmNum;
									} else {
										vonum = vonum + strDmNum;
									}
								}

								Integer nextpaymentseq = null;
								Integer currentstep = invoiceHeaderDetailResponse.getInvoiceCurStep();
								if (currentstep.compareTo(13) != 0) {
									nextpaymentseq = invoiceHeaderDetailResponse.getNextPaymentSeq();
								}
								List<Integer> invoiceLineItemIdList = new ArrayList<Integer>();
								for (InvoiceLineItemResponse invoiceLineItem : lineItemResponse
										.getInvoiceLineItemList()) {
									invoiceLineItemIdList.add(invoiceLineItem.getId());
								}
								List<CostItemDTO> costItemList = null;

								LOGGER.debug("nextpaymentseq : " + nextpaymentseq);
								if (invoiceLineItemIdList != null && invoiceLineItemIdList.size() > 0)
									costItemList = invoiceSettlementMapper.getMatchedCostItems(invoiceLineItemIdList,
											true, nextpaymentseq, 0, 100000, "ID", null, true);
								if (costItemList != null && costItemList.size() > 0) {
									LOGGER.debug("costItemList : " + costItemList.size());
									prCtNum = composeCostItemDetail(costItemList, invoiceLineItemResponse.getId(),
											"PRCT");// composeCostItemDetail($VchLineData,
									// $line["ID"], "PRCT")
									poNum = tranCode + composeCostItemDetail(costItemList,
											invoiceLineItemResponse.getId(), "PO");// $Tran_code.composeCostItemDetail($VchLineData,
									// $line["ID"],
									// "PO");
									woNumGl = composeCostItemDetailNew(costItemList, invoiceLineItemResponse.getId(),
											"WOGL");// composeCostItemDetail_new_1($VchLineData,
									// $line["ID"], "WOGL");
								}
							}

							InvoiceChargeItem invoiceChargeItem = new InvoiceChargeItem();
							invoiceChargeItem.setNo("" + invoiceLineItemResponse.getInvoiceLine());//// inv_line_num
							invoiceChargeItem.setApprover(prCtNum); //// pr_ct_num
							invoiceChargeItem.setPoNo(poNum);//// po_num
							invoiceChargeItem.setCode(woNumGl);//// wo_num_gl

							invoiceChargeItem.setDescription(invoiceLineItemResponse.getDescription());//// vendor_ref
							invoiceChargeItem.setPeriodFrom(invoiceLineItemResponse.getPeriodFrom());//// period_fr
							invoiceChargeItem.setPeriodTo(invoiceLineItemResponse.getPeriodTo()); //// period_to
							invoiceChargeItem.setChargeAmount(invoiceLineItemResponse.getInvAmount() != null
									? invoiceLineItemResponse.getInvAmount().doubleValue() : 0);//// inv_amt
							invoiceChargeItem.setChargeAmountUSD(invoiceLineItemResponse.getInvoiceAmtUsd() != null
									? invoiceLineItemResponse.getInvoiceAmtUsd().doubleValue() : 0);

							invoiceChargeItem.setPaidAmount(invoiceLineItemResponse.getPaidAmt() != null
									? invoiceLineItemResponse.getPaidAmt().doubleValue() : 0);//// paid_amt
							invoiceChargeItem.setPaidAmountUSD(invoiceLineItemResponse.getPaidAmtUsd() != null
									? invoiceLineItemResponse.getPaidAmtUsd().doubleValue() : 0);
							paidAmount = paidAmount.add(new BigDecimal(invoiceChargeItem.getPaidAmount()));

							invoiceChargeItem.setWithholdAmount(invoiceLineItemResponse.getWithHoldAmt() != null
									? invoiceLineItemResponse.getWithHoldAmt().doubleValue() : 0);//// withhold_amt
							invoiceChargeItem.setWithholdAmountUSD(invoiceLineItemResponse.getWithHoldAmtUsd() != null
									? invoiceLineItemResponse.getWithHoldAmtUsd().doubleValue() : 0);
							withholdAmount = withholdAmount.add(new BigDecimal(invoiceChargeItem.getWithholdAmount()));

							invoiceChargeItem.setCnOffsetAmount(invoiceLineItemResponse.getcNOffSetAmount() != null
									? invoiceLineItemResponse.getcNOffSetAmount().doubleValue() : 0);// cn_offset_amt
							invoiceChargeItem.setCnOffsetAmountUSD(invoiceLineItemResponse.getCnOffsetAmtUsd() != null
									? invoiceLineItemResponse.getCnOffsetAmtUsd().doubleValue() : 0);
							cnoffsetAmount = cnoffsetAmount.add(new BigDecimal(invoiceChargeItem.getCnOffsetAmount()));

							invoiceChargeItem.setPaymentAmount(invoiceLineItemResponse.getPaymentAmt() != null
									? invoiceLineItemResponse.getPaymentAmt().doubleValue() : 0);//// payment_amt
							invoiceChargeItem.setPaymentAmountUSD(invoiceLineItemResponse.getPaymentAmtUsd() != null
									? invoiceLineItemResponse.getPaymentAmtUsd().doubleValue() : 0);
							paymentAmount = paymentAmount.add(new BigDecimal(invoiceChargeItem.getPaymentAmount()));

							List<InvoiceStatusDTO> invoiceStatusList = invoiceSettlementMapper.getInvoiceStatus();
							String processStatus = null;
							for (InvoiceStatusDTO invoiceStatusDTO : invoiceStatusList) {
								if (invoiceStatusDTO.getSequence() == invoiceLineItemResponse.getCurrentStep()) {
									processStatus = invoiceStatusDTO.getStatus();
								}
							}
							//// item_status
							if (invoiceLineItemResponse.getLineStatus() != null
									&& !"".equals(invoiceLineItemResponse.getLineStatus().trim())) {
								invoiceChargeItem
										.setStatus(/* processStatus + "(" + */invoiceLineItemResponse
												.getLineStatus() /* + ")" */);
							} else {
								invoiceChargeItem.setStatus(processStatus);
							}
							// invoiceChargeItem.setStatus(invoiceLineItemResponse.getLineStatus());
							invoiceChargeItem.setVoDMNo(vonum);///// vo_num
							invoiceChargeItemList.add(invoiceChargeItem);
						}
					}
					invoicePDFVO.setInvoiceChargeItemList(invoiceChargeItemList);
				}

				//////////////////////////////////////// For
				//////////////////////////////////////// Invoice_Header/////////////////////////////////////
				invoicePDFVO.setPaidAmount(paidAmount.doubleValue());//// paid_amt
				invoicePDFVO.setWithholdAmount(withholdAmount.doubleValue());//// withhold_amt
				invoicePDFVO.setCnOffsetAmount(cnoffsetAmount.doubleValue());//// cn_offset_amt
				//// $level2_payment_amount = $level2_payment_amount +
				//// cnRefundAmount;
				invoicePDFVO.setPaymentAmount(paymentAmount.add(cnRefundAmount).doubleValue());//// matched_amt
				////////////////////////////////////////////////////////////////////////////////////////////////

				// Credit Note Item(s)
				// Invoice_Credit_Note call
				// InvSettleServiceImpl.getLineItemCNOrgInvInfoList but it can't
				// used for the section
				LOGGER.debug("Invoice_Credit_Note section");
				List<InvoiceCreditNote> invoiceCreditNoteList = new ArrayList<InvoiceCreditNote>();
				// LineItemCNOrgInvInfoListResponse
				// lineItemCNOrgInvInfoListResponse =
				// getLineItemCNOrgInvInfoList(invoiceId, offset, limit, sortBy,
				// sortSequence);
				// if(lineItemCNOrgInvInfoListResponse != null &&
				// lineItemCNOrgInvInfoListResponse.getCnOrgInvList() != null) {
				// List<LineItemCNOrgInvInfoResponse> tblISInvLineDTOList =
				// lineItemCNOrgInvInfoListResponse.getCnOrgInvList();
				List<TblISInvLineDTO> tblISInvLineDTOList = invoiceSettlementMapper
						.getISInvLineByInvoiceIdAndRecordType(invoiceId, "CN");
				if (tblISInvLineDTOList != null) {
					for (TblISInvLineDTO tblISInvLineDTO : tblISInvLineDTOList) {
						Integer invLineID = tblISInvLineDTO.getId();
						Integer invoiceID = tblISInvLineDTO.getInvoiceid();
						Integer invLine = tblISInvLineDTO.getInvoiceline();
						String discription = tblISInvLineDTO.getDescription();
						Date periodForm = tblISInvLineDTO.getPeriodfrom();
						Date periodTo = tblISInvLineDTO.getPeriodto();
						BigDecimal invAmount = tblISInvLineDTO.getInvamount();
						Integer currentStep = tblISInvLineDTO.getCurrentstep();
						String lineStatus = tblISInvLineDTO.getLinestatus();

						String lineCurrentStep = invoiceSettlementMapper
								.getDecriptionByCNStatusAndISStatus(currentStep);
						if (lineStatus != null && !"".equals(lineStatus.trim())) {
							// fix itemStatus null
							if (lineCurrentStep != null) {
								lineCurrentStep = lineCurrentStep + "(" + lineStatus + ")";
							} else {
								lineCurrentStep = "(" + lineStatus + ")";
							}
						}
						String DMNum = invoiceSettlementMapper.getDMNumFromTblISVoucher(invoiceID);

						BigDecimal remainCNAmount = (invAmount != null ? invAmount : new BigDecimal(0));
						String invoiceNum = null;
						List<TblISMatchCIDTO> tblISMatchCIDTOList = invoiceSettlementMapper
								.getTblISMatchCIByInvLineID(invLineID);
						int tblISMatchCIDTOListSize = 0;
						for (TblISMatchCIDTO tblISMatchCIDTO : tblISMatchCIDTOList) {
							// Integer mCIID = tblISMatchCIDTO.getId();
							// Integer mCIInvLineID =
							// tblISMatchCIDTO.getInvlineid();
							Integer mCICostItemID = tblISMatchCIDTO.getCostitemid();
							Integer mCIOriginalInvoiceID = tblISMatchCIDTO.getOriginalinvoiceid();
							Integer mCIOriginalInvLineID = tblISMatchCIDTO.getOriginalinvlineid();
							LOGGER.debug("mCICostItemID :" + mCICostItemID);
							LOGGER.debug("mCIOriginalInvoiceID :" + mCIOriginalInvoiceID);
							LOGGER.debug("mCIOriginalInvLineID :" + mCIOriginalInvLineID);
							BigDecimal mCIAmount = tblISMatchCIDTO.getAmount() != null ? tblISMatchCIDTO.getAmount()
									: new BigDecimal(0);
							remainCNAmount = remainCNAmount.subtract(mCIAmount);

							TblISInvoiceDTO tblISInvoiceDTO = invoiceSettlementMapper
									.getTblISInvoiceByID(mCIOriginalInvoiceID);
							invoiceNum = tblISInvoiceDTO.getInvoicenum();

							TblISInvLineDTO tblISInvLine = invoiceSettlementMapper
									.getTblISInvLineByID(mCIOriginalInvLineID);

							Integer InvoiceLine = null;
							String originalItemStatus = null;
							String voucherNumSequence = null;
							String disbNumSequence = null;
							if (tblISInvLine != null)
								InvoiceLine = tblISInvLine.getInvoiceline();
							if (tblISInvLine != null && tblISInvLine.getCurrentstep() != null) {
								originalItemStatus = invoiceSettlementMapper
										.getDecriptionByCNStatusAndISStatus(tblISInvLine.getCurrentstep());
							}
							if (mCICostItemID != null) {
								List<Integer> voucherIDList = invoiceSettlementMapper
										.getVoucherIDFromTblISMatchCI(mCIOriginalInvoiceID, mCICostItemID);
								if (voucherIDList != null && voucherIDList.size() > 0) {
									List<String> voucherNumList = invoiceSettlementMapper
											.selectAllVoucherNum(voucherIDList);
									if (voucherNumList != null)
										voucherNumSequence = StringUtils.join(voucherNumList, " ");
									List<String> disbNumList = invoiceSettlementMapper.selectAllDisbNum(voucherIDList);
									if (disbNumList != null)
										disbNumSequence = StringUtils.join(disbNumList, " ");
								}
							}
							String cnType = null;
							String mCICostItemIDStr = null;
							if (mCICostItemID != null && mCICostItemID > 0) {
								cnType = "Refund";
								mCICostItemIDStr = InvSettlementUtil.getCIId(mCICostItemID);
							} else {
								cnType = "Offset";
								mCICostItemIDStr = "";
							}
							if (tblISMatchCIDTOListSize > 0) {
								discription = null;
								periodForm = null;
								periodTo = null;
								invAmount = null;
								lineCurrentStep = null;
								DMNum = null;
							}

							InvoiceCreditNote invoiceCreditNote = new InvoiceCreditNote();
							invoiceCreditNote.setNo("" + invLine);//// inv_line_num
							invoiceCreditNote.setDescription(discription);//// Item_Description
							invoiceCreditNote.setPeriodFrom(periodForm);//// period_fr
							invoiceCreditNote.setPeriodTo(periodTo); //// period_to
							if (invAmount != null) {//// CN_amt
								invoiceCreditNote.setCreditAmount(invAmount.doubleValue());
								invoiceCreditNote.setForTotalCreditAmount(invAmount.doubleValue());
								if (exchangeToUSDDTO != null) {
									BigDecimal creditAmountUSD = invAmount.multiply(exchangeToUSDDTO.getRate());
									invoiceCreditNote.setCreditAmountUSD(creditAmountUSD.doubleValue());
									invoiceCreditNote.setForTotalCreditAmountUSD(creditAmountUSD.doubleValue());
								}
							} else {
								invoiceCreditNote.setCreditAmount(Double.valueOf(0));
								invoiceCreditNote.setCreditAmountUSD(Double.valueOf(0));
								invoiceCreditNote.setForTotalCreditAmount(Double.valueOf(0));
								invoiceCreditNote.setForTotalCreditAmountUSD(Double.valueOf(0));
							}
							invoiceCreditNote.setStatus(lineCurrentStep);//// CN_Status
							invoiceCreditNote.setdBNo(DMNum);//// DB_No
							invoiceCreditNote.setCreditType(cnType);//// CN_Type
							//if (mCIAmount != null) {//// CN_Amt

								invoiceCreditNote.setAppliedAmount(mCIAmount.doubleValue());
								invoiceCreditNote.setForTotalAppliedAmount(mCIAmount.doubleValue());
								if (exchangeToUSDDTO != null) {
									BigDecimal appliedAmountUSD = mCIAmount.multiply(exchangeToUSDDTO.getRate());
									invoiceCreditNote.setAppliedAmountUSD(appliedAmountUSD.doubleValue());
									invoiceCreditNote.setForTotalAppliedAmountUSD(appliedAmountUSD.doubleValue());
								}
							//} 
							/*
							else {
								invoiceCreditNote.setAppliedAmount(Double.valueOf(0));
								invoiceCreditNote.setAppliedAmountUSD(Double.valueOf(0));
								invoiceCreditNote.setForTotalAppliedAmount(Double.valueOf(0));
								invoiceCreditNote.setForTotalAppliedAmountUSD(Double.valueOf(0));
							}
							*/
							invoiceCreditNote.setOriginalIsId("" + mCIOriginalInvoiceID);//// IS_ID
							invoiceCreditNote.setOriginalInvoiceNo(invoiceNum);//// Inv_No
							if (InvoiceLine == null) {
								invoiceCreditNote.setOriginalItemNo(null);//// Line_Item_No
							} else {
								invoiceCreditNote.setOriginalItemNo(InvoiceLine.toString());
							}
							// invoiceCreditNote.setOriginalItemNo("" +
							// InvoiceLine);//// Line_Item_No
							invoiceCreditNote.setOriginalItemStatus(originalItemStatus);//// Item_Status
							invoiceCreditNote.setOriginalCostItemId(mCICostItemIDStr);//// Cost
							//// Item
							//// ID
							invoiceCreditNote.setVoNo(voucherNumSequence);//// vo_num
							invoiceCreditNote.setDISBNo(disbNumSequence);//// disb_num
							invoiceCreditNoteList.add(invoiceCreditNote);
							tblISMatchCIDTOListSize++;
						}

						if (remainCNAmount.compareTo(new BigDecimal(0)) < 0) {
							InvoiceCreditNote invoiceCreditNote = new InvoiceCreditNote();
							invoiceCreditNote = new InvoiceCreditNote();
							invoiceCreditNote.setNo("" + invLine);//// inv_line_num
							invoiceCreditNote.setDescription(null);//// Item_Description
							invoiceCreditNote.setPeriodFrom(null);//// period_fr
							invoiceCreditNote.setPeriodTo(null); //// period_to
							invoiceCreditNote.setCreditAmount(null);//// CN_amt
							invoiceCreditNote.setStatus(null);//// CN_Status
							invoiceCreditNote.setdBNo(null);//// DB_No
							invoiceCreditNote.setCreditType("Refund");//// CN_Type
							//if (remainCNAmount != null) {//// CN_Amt

								invoiceCreditNote.setAppliedAmount(remainCNAmount.doubleValue());
								invoiceCreditNote.setForTotalAppliedAmount(remainCNAmount.doubleValue());
								if (exchangeToUSDDTO != null) {
									BigDecimal appliedAmountUSD = remainCNAmount.multiply(exchangeToUSDDTO.getRate());
									invoiceCreditNote.setAppliedAmountUSD(appliedAmountUSD.doubleValue());
									invoiceCreditNote.setForTotalAppliedAmountUSD(appliedAmountUSD.doubleValue());
								}
							//}
							// invoiceCreditNote.setAppliedAmount(remainCNAmount
							// != null ? remainCNAmount.doubleValue() :
							// Double.valueOf(0));////CN_Amt
							invoiceCreditNote.setOriginalIsId(null);//// IS_ID
							invoiceCreditNote.setOriginalInvoiceNo(null);//// Inv_No
							invoiceCreditNote.setOriginalItemNo(null);//// Line_Item_No
							invoiceCreditNote.setOriginalItemStatus(null);//// Item_Status
							invoiceCreditNote.setOriginalCostItemId(null);//// Cost
							//// Item
							//// ID
							invoiceCreditNote.setVoNo(null);//// vo_num
							invoiceCreditNote.setDISBNo(null);//// disb_num
							invoiceCreditNoteList.add(invoiceCreditNote);
						}

						if (tblISMatchCIDTOListSize == 0) {
							InvoiceCreditNote invoiceCreditNote = new InvoiceCreditNote();
							invoiceCreditNote = new InvoiceCreditNote();
							invoiceCreditNote.setNo("" + invLine);//// inv_line_num
							invoiceCreditNote.setDescription(discription);//// Item_Description
							invoiceCreditNote.setPeriodFrom(periodForm);//// period_fr
							invoiceCreditNote.setPeriodTo(periodTo); //// period_to
							if (invAmount != null) {//// CN_amt
								invoiceCreditNote.setCreditAmount(invAmount.doubleValue());
								invoiceCreditNote.setForTotalCreditAmount(invAmount.doubleValue());
								if (exchangeToUSDDTO != null) {
									BigDecimal creditAmountUSD = invAmount.multiply(exchangeToUSDDTO.getRate());
									invoiceCreditNote.setCreditAmountUSD(creditAmountUSD.doubleValue());
									invoiceCreditNote.setForTotalCreditAmountUSD(creditAmountUSD.doubleValue());
								}
							} else {
								invoiceCreditNote.setCreditAmount(Double.valueOf(0));
								invoiceCreditNote.setCreditAmountUSD(Double.valueOf(0));
								invoiceCreditNote.setForTotalCreditAmount(Double.valueOf(0));
								invoiceCreditNote.setForTotalCreditAmountUSD(Double.valueOf(0));
							}
							// invoiceCreditNote.setCreditAmount(invAmount !=
							// null ? invAmount.doubleValue() :
							// Double.valueOf(0));////CN_amt
							invoiceCreditNote.setStatus(lineCurrentStep);//// CN_Status
							invoiceCreditNote.setdBNo(DMNum);//// DB_No
							invoiceCreditNote.setCreditType(null);//// CN_Type
							invoiceCreditNote.setAppliedAmount(null);//// CN_Amt
							invoiceCreditNote.setOriginalIsId(null);//// IS_ID
							invoiceCreditNote.setOriginalInvoiceNo(null);//// Inv_No
							invoiceCreditNote.setOriginalItemNo(null);//// Line_Item_No
							invoiceCreditNote.setOriginalItemStatus(null);//// Item_Status
							invoiceCreditNote.setOriginalCostItemId(null);//// Cost
							//// Item
							//// ID
							invoiceCreditNote.setVoNo(null);//// vo_num
							invoiceCreditNote.setDISBNo(null);//// disb_num
							invoiceCreditNoteList.add(invoiceCreditNote);
						}

					}
					invoicePDFVO.setInvoiceCreditNoteList(invoiceCreditNoteList);
				}
				// }

				// Invoice_Linked_Credit_Note call
				// InvSettleServiceImpl.getCreditNoteDetail (Credit From Other
				// IS(s) To Offset / Settle This Invoice)
				LOGGER.debug("Invoice_Linked_Credit_Note section");
				List<InvoiceLinkedCreditNote> invoiceLinkedCreditNoteList = new ArrayList<InvoiceLinkedCreditNote>();
				List<InvoiceLinkedCreditNoteDTO> invoiceLinkedCreditNoteDTOList = invoiceSettlementMapper
						.getInvoiceLinkedCreditNoteList(invoiceId, invoiceId);
				for (InvoiceLinkedCreditNoteDTO invoiceLinkedCreditNoteDTO : invoiceLinkedCreditNoteDTOList) {
					InvoiceLinkedCreditNote invoiceLinkedCreditNote = new InvoiceLinkedCreditNote();
					// BigDecimal creditAmt =
					// invoiceSettlementMapper.getTblISMatchCIAmount(invoiceId,
					// invoiceId);
                    InvoiceHeaderDetailDTO invoiceDetail = invoiceSettlementMapper
							.getInvoiceHeader(invoiceLinkedCreditNoteDTO.getInvoiceId());					
					String invoiceNum = null;
					String currency = null;
					TblExchangeDTO exchangeToUSD = null;
					if (invoiceDetail != null) {						
						invoiceNum = invoiceDetail.getInvoiceNum();
						currency = invoiceDetail.getCurrency();
						exchangeToUSD = invoiceSettlementMapper.getCurrencyExchange(currency, "USD");// rate_to_usd_special
					}
					invoiceLinkedCreditNote.setCreditType("Offset");//// type_of_credit
					invoiceLinkedCreditNote.setIsId(invoiceLinkedCreditNoteDTO.getInvoiceId() + "");//// is_id
					invoiceLinkedCreditNote.setInvoiceNo(invoiceNum);//// invoice_num
					invoiceLinkedCreditNote.setItemDescription(invoiceLinkedCreditNoteDTO.getDescription());//// item_desc
					invoiceLinkedCreditNote.setCurrency(currency);//// curr
					invoiceLinkedCreditNote.setCreditAmount(invoiceLinkedCreditNoteDTO.getAmount());//// credit_amt
					invoiceLinkedCreditNote.setCreditAmountUSD(exchangeToUSD != null ? exchangeToUSD.getRate()
							.multiply(new BigDecimal(invoiceLinkedCreditNoteDTO.getAmount())).doubleValue() : null);
					invoiceLinkedCreditNote.setStatus(invoiceSettlementMapper.findStatusName(
							invoiceLinkedCreditNoteDTO.getInvoiceId(), invoiceLinkedCreditNoteDTO.getCurrentStep()));//// item_status
					List<TblISVoucherDTO> tblISVoucherDTOList = invoiceSettlementMapper
							.findTblISVoucherByInvoiceId(invoiceLinkedCreditNoteDTO.getInvoiceId());
					String dmnum = null;
					if ((tblISVoucherDTOList != null) && tblISVoucherDTOList.size() > 0) {
						TblISVoucherDTO tblISVoucher = tblISVoucherDTOList.get(0);
						dmnum = tblISVoucher != null ? tblISVoucher.getDmnum() : null;
					}
					invoiceLinkedCreditNote.setDbNo(dmnum);//// db_num
					invoiceLinkedCreditNote.setOriginalIsId(invoiceId + "");//// orig_is_id
					invoiceLinkedCreditNoteList.add(invoiceLinkedCreditNote);
				}
				invoicePDFVO.setInvoiceLinkedCreditNoteList(invoiceLinkedCreditNoteList);

				// Invoice_Payment_History call
				// InvSettleServiceImpl.getPaymentHistory but it can't used for
				// the section (Payment History)
				LOGGER.debug("Invoice_Payment_History section");
				List<InvoicePaymentHistory> invoicePaymentHistoryList = new ArrayList<InvoicePaymentHistory>();
				List<VoucherAndDisbDTO> voucherAndDisbDTOList = invoiceSettlementMapper.getVoucherAndDisb(invoiceId);
				if (voucherAndDisbDTOList != null) {
					List<String> uniqueVoucherNoList = new ArrayList<String>();
					List<String> uniqueDmNoList = new ArrayList<String>();
					for (VoucherAndDisbDTO voucherAndDisbDTO : voucherAndDisbDTOList) {
						InvoicePaymentHistory invoicePaymentHistory = new InvoicePaymentHistory();
						invoicePaymentHistory.setNo1(voucherAndDisbDTO.getVoucherNum());//// voucher_num
						if (!uniqueVoucherNoList.contains(voucherAndDisbDTO.getVoucherNum())) {
							uniqueVoucherNoList.add(voucherAndDisbDTO.getVoucherNum());
							invoicePaymentHistory.setAmount1(voucherAndDisbDTO.getVoucherAmount() != null
									? voucherAndDisbDTO.getVoucherAmount().doubleValue() : Double.valueOf(0));//// voucher_amt
						} else {
							invoicePaymentHistory.setAmount1(Double.valueOf(0));// same
																				// voucher_num
						}

						invoicePaymentHistory.setCurrency1(voucherAndDisbDTO.getVoucherCurr());//// voucher_curr
						invoicePaymentHistory.setNo2(voucherAndDisbDTO.getdMNum());//// dm_num
						if (!uniqueDmNoList.contains(voucherAndDisbDTO.getdMNum())) {
							uniqueDmNoList.add(voucherAndDisbDTO.getdMNum());
							invoicePaymentHistory.setAmount2(voucherAndDisbDTO.getdMAmt() != null
									? voucherAndDisbDTO.getdMAmt().doubleValue() : Double.valueOf(0));//// dm_amt
						} else {
							invoicePaymentHistory.setAmount2(Double.valueOf(0));// same
																				// dm_num
						}
						invoicePaymentHistory.setCurrency2(voucherAndDisbDTO.getVoucherCurr());//// dm_curr
						invoicePaymentHistory.setType(
								"DBMEMO".equals(voucherAndDisbDTO.getPaymentMethod()) ? "Settlement" : "Payment");//// payment_type
						invoicePaymentHistory.setDate(voucherAndDisbDTO.getPaymentDate());//// payment_date
						invoicePaymentHistory.setReferenceNo(voucherAndDisbDTO.getPaymentReference());//// payment_ref
						invoicePaymentHistory.setBankReference(voucherAndDisbDTO.getBankReference());//// bank_ref
						invoicePaymentHistory.setNo3(voucherAndDisbDTO.getDisbNum());//// disb_num
						invoicePaymentHistory.setCurrency3(voucherAndDisbDTO.getDisbCurr());//// disb_curr
						invoicePaymentHistory.setAmount3(voucherAndDisbDTO.getDisbAmt() != null
								? voucherAndDisbDTO.getDisbAmt().doubleValue() : Double.valueOf(0));//// disb_amt
						invoicePaymentHistory.setCurrencyAmount3(voucherAndDisbDTO.getPayVouAmt() != null
								? voucherAndDisbDTO.getPayVouAmt().doubleValue() : Double.valueOf(0));//// disb_InvCurramt
						invoicePaymentHistoryList.add(invoicePaymentHistory);
					}
					invoicePDFVO.setInvoicePaymentHistoryList(invoicePaymentHistoryList);
				}

				// Invoice_Event_Log call InvSettleServiceImpl.getEventLog
				// (Event Log)
				LOGGER.debug("Invoice_Event_Log section");
				List<InvoiceEventLog> invoiceEventLogList = new ArrayList<InvoiceEventLog>();
				List<TblPCEventLogDTO> tblPCEventLogDTOList = invoiceSettlementMapper.getPaymentEventLogList(invoiceId);
				int no = 1;
				for (TblPCEventLogDTO eventLog : tblPCEventLogDTOList) {
					InvoiceEventLog invoiceEventLog = new InvoiceEventLog();
					invoiceEventLog.setNo("" + no);//// log_num
					no++;
					invoiceEventLog.setType(findISHdrDocTypeDesc(eventLog.getDocType()));//// doc_type
					invoiceEventLog.setDetails(eventLog.getDescription());//// doc_details
					invoiceEventLog.setFileAttachment(eventLog.getAttachment());//// file_attach
					invoiceEventLog
							.setEmailTo(InvSettlementUtil.emailCheck(eventLog.getAction()) ? eventLog.getAction() : "");//// email_to
					invoiceEventLog.setCreateDate(eventLog.getLogDate());///// create_date
					invoiceEventLog.setCreateUser(getUserFullName(eventLog.getLogUser()));//// create_user
					invoiceEventLogList.add(invoiceEventLog);
				}
				invoicePDFVO.setInvoiceEventLogList(invoiceEventLogList);
			} else {
				LOGGER.debug("InvSettleServiceImpl.findReportDataForInvoicePDF end : Invoice ID not find!");
				throw new InsightApplicationException(messageSource.getMessage("IS.IS.E0519", null, null));
			}
			bean.add(invoicePDFVO);
		}

		LOGGER.debug("InvSettleServiceImpl.findReportDataForInvoicePDF end");
		return bean;
	}

	public CnCostItemListResponse getCnCostItemList(CnCostItemsRequestDTO reqDTO) throws InsightApplicationException {
		CnCostItemListResponse response = new CnCostItemListResponse();

		List<CnCostItemResponse> costItemList = new ArrayList<CnCostItemResponse>();
		String invoiceNum = null;
		if (reqDTO.getInvoiceId() != null || reqDTO.getInvoiceNum() != null) {
			if (reqDTO.getInvoiceNum() != null) {
				invoiceNum = "%" + reqDTO.getInvoiceNum().replaceAll("/[^A-Za-z0-9]/", "").toUpperCase() + "%";
			}
			List<Integer> cnOffSetInvID = invoiceSettlementMapper.getCNOffSetInvID(reqDTO.getSignedCompanyId(),
					reqDTO.getVendorCode(), reqDTO.getCurrency(), reqDTO.getInvoiceId(), invoiceNum);
			if (cnOffSetInvID.size() > 0) {
				for (int i = 0; i < cnOffSetInvID.size(); i++) {
					Double invLineWithHoldAmount = getInvLineWithholdAmount(cnOffSetInvID.get(i));
					if (invLineWithHoldAmount > 0) {
						List<CnCostItemListDTO> cnOffSetList = invoiceSettlementMapper.getCNOffSet(
								reqDTO.getSignedCompanyId(), reqDTO.getVendorCode(), reqDTO.getCurrency(),
								reqDTO.getInvoiceId(), invoiceNum, cnOffSetInvID.get(i));

						/*
						 * SELECT il.InvoiceID, il.InvoiceLine, il.ID as
						 * InvoiceLnID, il.VendorRef, iv.InvoiceNum, il.PONum,
						 * iv.Currency, il.InvAmount as UnitPrice FROM
						 * tblISInvoice as iv, tblISInvLine as il
						 */
						CnCostItemListDTO cnOffSet = null;
						if (cnOffSetList != null && cnOffSetList.size() > 0) {
							for (int k = 0; k < cnOffSetList.size(); k++) {
								cnOffSet = cnOffSetList.get(k);

								CnCostItemResponse rspObj = new CnCostItemResponse();

								rspObj.setOrgInvoiceId(cnOffSet.getInvoiceId());
								rspObj.setOrgInvoiceLine(cnOffSet.getInvoiceLine());
								rspObj.setInvoiceLineId(cnOffSet.getInvoiceLnID());
								rspObj.setVendorRef(cnOffSet.getVendorRef());
								rspObj.setInvoiceNum(cnOffSet.getInvoiceNum());
								rspObj.setPoNumber(cnOffSet.getPoNum());
								rspObj.setCurrency(cnOffSet.getCurrency());
								rspObj.setUnitPrice(cnOffSet.getUnitPrice());
								rspObj.setType("Offset");
								// rspObj.setDisplayId(cnOffSet.getInvoiceId() +
								// ":" + cnOffSet.getInvoiceLnID());

								costItemList.add(rspObj);
							}

						}
					}
				}
			}
		}
		Integer signedCo = reqDTO.getSignedCompanyId();
		String vendorCode = reqDTO.getVendorCode();
		String currency = reqDTO.getCurrency();
		Integer invoiceId = reqDTO.getInvoiceId();
		String costItemId = reqDTO.getCostItemId();
		String vendorRef = reqDTO.getVendorRef();
		if (vendorRef != null && !"".equals(vendorRef)) {
			vendorRef = "%" + vendorRef + "%";
		}
		String poNum = reqDTO.getPoNumber();
		if (poNum != null && !"".equals(poNum)) {
			poNum = "%" + poNum + "%";
		}
		String prId = reqDTO.getPrId();
		if (prId != null && !"".equals(prId)) {
			prId = "%" + prId + "%";
		}
		Integer totalCount = invoiceSettlementMapper.getCnCostItemTotalCount(signedCo, vendorCode, currency, invoiceId,
				invoiceNum, vendorRef, poNum, costItemId, prId);
		Integer limit = reqDTO.getLimit();
		Integer offset = reqDTO.getOffset();
		String sortBy = reqDTO.getSortBy();
		String sortSequence = reqDTO.getSortSequence();
		Boolean allData = reqDTO.getAllData();
		List<CnCostItemListDTO> cnCostItemDTOList = invoiceSettlementMapper.getCnCostItemList(signedCo, vendorCode,
				currency, invoiceId, invoiceNum, vendorRef, poNum, costItemId, prId, limit, offset, sortBy,
				sortSequence, allData);
		CnCostItemListDTO cnCostItem = new CnCostItemListDTO();
		if (cnCostItemDTOList != null && cnCostItemDTOList.size() > 0) {
			for (int k = 0; k < cnCostItemDTOList.size(); k++) {
				cnCostItem = cnCostItemDTOList.get(k);
				CnCostItemResponse rspObj = new CnCostItemResponse();
				rspObj.setOrgInvoiceId(cnCostItem.getInvoiceId());
				rspObj.setOrgInvoiceLine(cnCostItem.getInvoiceLine());
				rspObj.setVendorRef(cnCostItem.getVendorRef());
				rspObj.setInvoiceNum(cnCostItem.getInvoiceNum());
				rspObj.setPoNumber(cnCostItem.getPoNum());
				rspObj.setCostItemId(cnCostItem.getCostItemId());
				rspObj.setCurrency(cnCostItem.getCurrency());
				rspObj.setUnitPrice(cnCostItem.getUnitPrice());
				rspObj.setChargeToCompany(cnCostItem.getSignedCo());
				rspObj.setVendor(cnCostItem.getVendorCode());
				rspObj.setVendorSrNumber(cnCostItem.getSrNum());
				rspObj.setPrId(cnCostItem.getPopId());
				rspObj.setServiceId(cnCostItem.getPccwGServiceID());
				rspObj.setStatus(cnCostItem.getItemStatus());
				rspObj.setRequester(cnCostItem.getRequestUser());
				rspObj.setRequesterFullName(getUserFullName(cnCostItem.getRequestUser()));
				rspObj.setCostItemMatchingId(cnCostItem.getCostItemMatchingId());
				rspObj.setType("Refund");
				// rspObj.setDisplayId(cnCostItem.getInvoiceId() + "-" +
				// cnCostItem.getCostItemId());

				costItemList.add(rspObj);
			}
		}
		response.setCnCostItemList(costItemList);
		response.setTotalCount(totalCount);
		response.setCount(costItemList.size());
		response.setLimit(limit);
		response.setOffset(offset);
		return response;
	}

	private String getStatusDescBySeq(int seq) {

		Map<Integer, String> tmpInvStatusMap = new Hashtable<Integer, String>();

		Map<Integer, String> invStatusMap = invStatusUtil.getInvStatusMap();

		if (invStatusMap != null && invStatusMap.size() > 0) {
			LOGGER.debug("invStatusMap singleton " + invStatusMap.size());
			tmpInvStatusMap = invStatusMap;
		} else {
			// Query invoice status from database
			List<InvoiceStatusDTO> statusDTOList = invoiceSettlementMapper.getInvoiceStatus();

			if (statusDTOList != null) {
				LOGGER.debug("statusDTOList length : " + statusDTOList.size());
			}

			InvoiceStatusDTO tmpDto = null;
			if (statusDTOList != null) {
			for (int i = 0; i < statusDTOList.size(); i++) {
				tmpDto = statusDTOList.get(i);
				tmpInvStatusMap.put(new Integer(tmpDto.getSequence()), tmpDto.getStatus());
			}
			}

			invStatusUtil.setInvStatusMap(tmpInvStatusMap);
		}

		Integer key = new Integer(seq);
		if (tmpInvStatusMap.containsKey(key)) {
			return (String) tmpInvStatusMap.get(key);
		} else {
			return null;
		}
	}

	private String intZeroToEmpty(int dtoIntData) {

		DecimalFormat df2 = new DecimalFormat("#,###,###");
		String dataStr = df2.format(dtoIntData);
		if ("0".equals(dataStr)) {
			dataStr = "";
		}

		return dataStr;
	}

	public CNReceivingInfoListResponse getCNReceivingInfoList(int offset, int limit, String sortBy, String sortSequence,
			Boolean allData, Integer cnCostItemId) throws InsightApplicationException {

		Integer totalCount = invoiceSettlementMapper.getCnReceivingInfoTotalCount(cnCostItemId);
		List<CNReceivingInfoDTO> CNReceivingInfoDTOList = invoiceSettlementMapper.getCnReceivingInfoList(offset, limit,
				sortBy, sortSequence, allData, cnCostItemId);

		CNReceivingInfoListResponse CNReceivingListResponse = new CNReceivingInfoListResponse();
		List<CNReceivingInfoResponse> cnReceivingList = new ArrayList<CNReceivingInfoResponse>();
		CNReceivingInfoDTO cnReceiving = new CNReceivingInfoDTO();

		if (CNReceivingInfoDTOList != null && CNReceivingInfoDTOList.size() > 0) {
			for (int k = 0; k < CNReceivingInfoDTOList.size(); k++) {
				cnReceiving = CNReceivingInfoDTOList.get(k);
				CNReceivingInfoResponse rspObj = new CNReceivingInfoResponse();

				rspObj.setCiMatchID(cnReceiving.getCiMatchID());
				rspObj.setCiMatchReceiptID(cnReceiving.getId());
				rspObj.setReceiptID(cnReceiving.getReceiptID());

				Double paidQuantity = InvSettlementUtil.doubleNullToZero(cnReceiving.getMPaidQuantity());
				Double creditedQuantity = InvSettlementUtil.doubleNullToZero(cnReceiving.getMCrdQuantity());
				Double creditedRemainingQuantity = paidQuantity + creditedQuantity;
				rspObj.setCreditiedRemainingQuantity(InvSettlementUtil.doubleNullToZero(creditedRemainingQuantity));
				rspObj.setPaidQuantity(InvSettlementUtil.doubleNullToZero(paidQuantity));
				rspObj.setCreditedQuantity(InvSettlementUtil.doubleNullToZero(creditedQuantity));
				rspObj.setCreditQuantity(InvSettlementUtil.doubleNullToZero(cnReceiving.getMCrQuantity()));
				rspObj.setCreateUser(cnReceiving.getCreateUser());
				rspObj.setCreateUserFullname(getUserFullName(cnReceiving.getCreateUser()));
				rspObj.setLastUpdateUser(cnReceiving.getLastUpdUser());
				rspObj.setLastUpdateUserFullname(getUserFullName(cnReceiving.getLastUpdUser()));
				rspObj.setCreateDate(cnReceiving.getCreateDate());
				rspObj.setLastUpdateDate(cnReceiving.getLastUpdDate());
				rspObj.setDateFrom(cnReceiving.getReDateFrom());
				rspObj.setDateTo(cnReceiving.getReDateTo());
				rspObj.setConfirmDate(returnConfirmDate(cnReceiving.getReDateFrom(), cnReceiving.getConfirmDate()));

				cnReceivingList.add(rspObj);
			}
		}
		CNReceivingListResponse.setOffset(offset);
		CNReceivingListResponse.setLimit(limit);
		CNReceivingListResponse.setCount(cnReceivingList.size());
		CNReceivingListResponse.setTotalCount(totalCount);
		CNReceivingListResponse.setReceivingInfoList(cnReceivingList);
		return CNReceivingListResponse;

	}

	public CNOriginalDetailListResponse getCNOriginalDetailList(CNOriginalInvoicesDTO originalInvoicesDto)
			throws InsightApplicationException {

		Integer signedCompId = originalInvoicesDto.getSignedCompanyId();
		Integer invoiceLineId = originalInvoicesDto.getLineItemId();

		List<Integer> offsetLineId = new ArrayList<Integer>();
		List<Integer> creditBackOIS = new ArrayList<Integer>();
		List<Integer> creditBackCIID = new ArrayList<Integer>();

		// for (int i = 0; i < selectedIdList.size(); i++) {
		// int pos = selectedIdList.get(i).indexOf(':');
		// int pos2 = selectedIdList.get(i).indexOf('-');
		// if (pos > 0) {
		// offsetLineId.add(selectedIdList.get(i).substring(pos + 1)); // cost
		// item id????
		// } else if (pos2 > 0) {
		// creditBackOIS.add(selectedIdList.get(i).substring(0, pos2)); // org
		// invoice id????
		// creditBackCIID.add(selectedIdList.get(i).substring(pos2 + 1));// cost
		// item id????
		// }
		// }

		if (originalInvoicesDto.getSelectedIdList() != null && originalInvoicesDto.getSelectedIdList().size() > 0) {
			for (SelectedIdDTO selectIdDto : originalInvoicesDto.getSelectedIdList()) {
				if (selectIdDto.getType().equals("Offset")) {
					offsetLineId.add(selectIdDto.getCostItemId());
				} else if (selectIdDto.getType().equals("Refund")) {
					creditBackOIS.add(selectIdDto.getInvoiceId());
					creditBackCIID.add(selectIdDto.getCostItemId());
				}
			}
		}

		String ajaxInvoiceData[];
		List<CNOriginalInvoiceInfoDTO> vCNchLineData = new ArrayList<CNOriginalInvoiceInfoDTO>();

		if (offsetLineId.size() > 0) {
			for (int i = 0; i < offsetLineId.size(); i++) {
				Double invLineWithHoldAmount = getInvLineWithholdAmount(offsetLineId.get(i));
				LOGGER.debug("invLineWithHoldAmount: " + invLineWithHoldAmount);
				if (invLineWithHoldAmount > 0) {
					String glCode = getInvLineGLCode(invoiceLineId, signedCompId);
					LOGGER.debug("glCode: " + glCode);

					List<CNOriginalInvoiceInfoDTO> CNoffsetList = new ArrayList<CNOriginalInvoiceInfoDTO>();
					CNoffsetList = invoiceSettlementMapper.getCNOffsetList(invoiceLineId, invLineWithHoldAmount, glCode,
							offsetLineId.get(i));
					if (CNoffsetList.size() > 0) {
						vCNchLineData.addAll(CNoffsetList);
					}
				}
			}
		}

		Double crdQuantity = null;
		Double crdAmount = null;
		List<Integer> costItemIdList = null;
		List<Integer> oInvLineIdList = null;
		List<Integer> originalInvoiceIdList = null;
		if (creditBackOIS != null && creditBackOIS.size() > 0) {
			List<CNOriginalInvoiceInfoDTO> CNCreditBackCostItemList = new ArrayList<CNOriginalInvoiceInfoDTO>();
			CNCreditBackCostItemList = invoiceSettlementMapper.getCNCreditBackCostItemList(invoiceLineId, creditBackOIS,
					creditBackCIID);
			costItemIdList = new ArrayList<Integer>();
			oInvLineIdList = new ArrayList<Integer>();
			originalInvoiceIdList = new ArrayList<Integer>();
			if (CNCreditBackCostItemList != null && CNCreditBackCostItemList.size() > 0) {
				for (CNOriginalInvoiceInfoDTO CNCreditBackCost : CNCreditBackCostItemList) {
					costItemIdList.add(CNCreditBackCost.getCostItemID());
					oInvLineIdList.add(CNCreditBackCost.getoInvLineID());
					originalInvoiceIdList.add(CNCreditBackCost.getOriginalInvoiceID());
				}
				vCNchLineData.addAll(CNCreditBackCostItemList);
				if (originalInvoiceIdList != null && originalInvoiceIdList.size() > 0) {
					List<CNOriginalInvoiceInfoDTO> CNMatchedCIFilter = invoiceSettlementMapper
							.getCNMatchedCIFilter(invoiceLineId, originalInvoiceIdList);
					if (CNMatchedCIFilter.size() > 0) {
						if (CNMatchedCIFilter.get(0) != null) {
							if (CNMatchedCIFilter.get(0).getCrdQuantity() != null) {
								crdQuantity = CNMatchedCIFilter.get(0).getCrdQuantity();
							}
							if (CNMatchedCIFilter.get(0).getCrdAmount() != null) {
								crdAmount = CNMatchedCIFilter.get(0).getCrdAmount();
							} else {
								crdAmount = new Double(0);
							}
						}
					}
				}
			}
		}
		List<CNOriginalDetailResponse> cnOrgInvList = new ArrayList<CNOriginalDetailResponse>();
		for (CNOriginalInvoiceInfoDTO dto : vCNchLineData) {
			CNOriginalDetailResponse cnOrgInvObj = new CNOriginalDetailResponse();
			if (dto.getId2() != null) {// refund
				dto.setPaidAmount(InvSettlementUtil.doubleNullToZero(dto.getPaidAmount()));
				cnOrgInvObj.setPaidAmt(dto.getPaidAmount());
				Double paidCurrencyExchange = invoiceSettlementMapper.getRateByCurrency(dto.getPaidCurrency())
						.doubleValue();
				dto.setPaidAmountUSD(dto.getPaidAmount() * paidCurrencyExchange);
				cnOrgInvObj.setPaidAmtUsd(dto.getPaidAmountUSD());
				dto.setCrdQuantity(crdQuantity);
				cnOrgInvObj.setCrdQuantity(dto.getCrdQuantity());
				dto.setCrdAmount(InvSettlementUtil.doubleNullToZero(crdAmount));
				cnOrgInvObj.setCrdAmount(InvSettlementUtil.doubleNullToZero(dto.getCrdAmount()));
				dto.setCrdAmountUSD(dto.getCrdAmount() * paidCurrencyExchange);
				cnOrgInvObj.setCrdAmtUsd(InvSettlementUtil.doubleNullToZero(dto.getCrdAmountUSD()));
				cnOrgInvObj.setCostItemId(dto.getCostItemID());
				cnOrgInvObj.setInvoiceLineItemId(dto.getInvLineID());
				cnOrgInvObj.setOrgInvoiceId(dto.getOriginalInvoiceID());
				cnOrgInvObj.setOrgInvLineId(dto.getoInvLineID());
				cnOrgInvObj.setVendorCircuitId(dto.getVendorCircuitID());
				cnOrgInvObj.setPoNum(dto.getPoNumber());
				cnOrgInvObj.setPaidCurrency(dto.getPaidCurrency());
				cnOrgInvObj.setVendorRefNo(dto.getVendorRefNo());
				cnOrgInvObj.setPoLineNum(dto.getPoLineNum());
				cnOrgInvObj.setPaidUnitPrice(InvSettlementUtil.doubleNullToZero(dto.getPaidUnitPrice()));
				cnOrgInvObj.setSignedCompanyId(dto.getSignedCo());
				cnOrgInvObj.setVendorCode(dto.getVendorCode());
				cnOrgInvObj.setReqDetailId(dto.getReqDetailID());
				cnOrgInvObj.setTermReqId(dto.getTermReqID());
				cnOrgInvObj.setWoNum(dto.getWoNum());
				cnOrgInvObj.setGlcode(dto.getGlCode());
				cnOrgInvObj.setPaidQuantity(InvSettlementUtil.doubleNullToZero(dto.getPaidQuantity()));
				cnOrgInvObj.setDebitMemoNo(dto.getDebitMemoNo());
				cnOrgInvObj.setCostType(dto.getCostType());
				cnOrgInvObj.setWithHoldAmount(null);
				cnOrgInvObj.setWithHoldAmountUsd(null);
			} else {// offset
				Double currencyExchange = invoiceSettlementMapper.getRateByCurrency(dto.getCurrency()).doubleValue();
				dto.setWithholdAmount(InvSettlementUtil.doubleNullToZero(dto.getWithholdAmount()));
				cnOrgInvObj.setWithHoldAmount(InvSettlementUtil.doubleNullToZero(dto.getWithholdAmount()));
				dto.setWithholdAmountUSD(
						InvSettlementUtil.doubleNullToZero(dto.getWithholdAmount() * currencyExchange));
				cnOrgInvObj.setWithHoldAmountUsd(InvSettlementUtil.doubleNullToZero(dto.getWithholdAmountUSD()));
				cnOrgInvObj.setInvoiceLineItemId(dto.getInvLineID());
				cnOrgInvObj.setOrgInvoiceId(dto.getOriginalInvoiceID());
				cnOrgInvObj.setOrgInvLineId(dto.getOriginalInvLineID());
				cnOrgInvObj.setGlcode(dto.getGlCode());
				cnOrgInvObj.setOrgInvLine(dto.getOriginalInvLine());
				cnOrgInvObj.setPaidCurrency(dto.getCurrency());
				cnOrgInvObj.setPaidAmt(null);
				cnOrgInvObj.setPaidAmtUsd(null);
				cnOrgInvObj.setCrdQuantity(null);
				cnOrgInvObj.setCrdAmount(null);
				cnOrgInvObj.setCrdAmtUsd(null);
				cnOrgInvObj.setPaidUnitPrice(null);
				cnOrgInvObj.setPaidQuantity(null);
			}
			String cnType = (dto.getOriginalInvLine() == null || dto.getOriginalInvLine().toString().equals("")
					|| dto.getOriginalInvLine().equals(0)) ? "Refund" : "Offset";
			dto.setCnType(cnType);
			cnOrgInvObj.setCnType(dto.getCnType());
			cnOrgInvList.add(cnOrgInvObj);
		}
		List<CNOriginalInvoiceReceivingInfoDTO> CNMchLineData = new ArrayList<CNOriginalInvoiceReceivingInfoDTO>();
		if (costItemIdList != null && costItemIdList.size() > 0) {
			for (int i = 0; i < costItemIdList.size(); i++) {
				List<CNOriginalInvoiceReceivingInfoDTO> CNmachLineList = new ArrayList<CNOriginalInvoiceReceivingInfoDTO>();
				CNmachLineList = invoiceSettlementMapper.getCNmachLineList(costItemIdList.get(i), oInvLineIdList.get(i),
						originalInvoiceIdList.get(i));
				if (CNmachLineList != null && CNmachLineList.size() > 0) {
					CNMchLineData.addAll(CNmachLineList);
				}
			}
		}

		List<CNOriginalReceivingDetailResponse> cnOrgReceList = new ArrayList<CNOriginalReceivingDetailResponse>();
		for (CNOriginalInvoiceReceivingInfoDTO receivingDto : CNMchLineData) {
			CNOriginalReceivingDetailResponse cnOrgReceObj = new CNOriginalReceivingDetailResponse();
			receivingDto.setmPaidQuantity(InvSettlementUtil.doubleNullToZero(receivingDto.getmPaidQuantity()));
			cnOrgReceObj.setCreditedQuantity(InvSettlementUtil.doubleNullToZero(receivingDto.getmCrdQuantity()));
			cnOrgReceObj.setPaidQuautity(InvSettlementUtil.doubleNullToZero(receivingDto.getmPaidQuantity()));
			cnOrgReceObj.setCreditedRemainingQuantity(InvSettlementUtil
					.doubleNullToZero(cnOrgReceObj.getCreditedQuantity() + cnOrgReceObj.getPaidQuautity()));
			cnOrgReceObj.setConfirmDate(returnConfirmDate(receivingDto.getReDateFrom(), receivingDto.getConfirmDate()));
			cnOrgReceObj.setOriginalInvoiceId(receivingDto.getOriginalInvoiceID());
			cnOrgReceObj.setReceiptId(receivingDto.getReceiptID());
			cnOrgReceObj.setCostItemId(receivingDto.getCostItemID());
			cnOrgReceObj.setReceiveDate(receivingDto.getReceiveDate());
			cnOrgReceObj.setDateFrom(receivingDto.getReDateFrom());
			cnOrgReceObj.setDateTo(receivingDto.getReDateTo());
			cnOrgReceObj.setConfirmFlag((receivingDto.getConfirmFlag().equals("0")) ? false : true);
			cnOrgReceObj.setHandshakeFlag((receivingDto.getHandShakeFlag().equals("0")) ? false : true);
			cnOrgReceObj.setEpicorReceiptId(receivingDto.getEpicorReceiptID());
			cnOrgReceList.add(cnOrgReceObj);
		}
		for (CNOriginalDetailResponse cnOrgInv : cnOrgInvList) {
			List<CNOriginalReceivingDetailResponse> allCnOrgRece = new ArrayList<CNOriginalReceivingDetailResponse>();
			for (CNOriginalReceivingDetailResponse cnOrgRece : cnOrgReceList) {
				if (cnOrgInv.getCostItemId().equals(cnOrgRece.getCostItemId())
						&& cnOrgInv.getOrgInvoiceId().equals(cnOrgRece.getOriginalInvoiceId())) {
					allCnOrgRece.add(cnOrgRece);
				}
			}
			cnOrgInv.setCnReceivingInfoList(allCnOrgRece);
		}

		CNOriginalDetailListResponse response = new CNOriginalDetailListResponse();
		response.setCnOrgInvList(cnOrgInvList);
		return response;
	}

	@Override
	public GetAvaliableRequesterResponse getAvaliableRequester() throws InsightApplicationException {
		GetAvaliableRequesterResponse response = new GetAvaliableRequesterResponse();
		List<RequesterResponseDTO> listReq = new ArrayList<RequesterResponseDTO>();
		List<RequesterResponse> listResponse = new ArrayList<RequesterResponse>();
		listReq = invoiceSettlementMapper.getAvaliableRequester();
		dozerMapper.map(listReq, listResponse);
		response.setReqList(listResponse);
		return response;
	}

	@Override
	public PaymentRequisitionDetailResponse getPaymentRequisitionDetail(String userName, Integer crId)
			throws InsightApplicationException {
		PaymentRequisitionDetailResponse response = new PaymentRequisitionDetailResponse();
		response.setId(crId);
		List<RequesterInfoResponse> requester = invoiceSettlementMapper.getRequesterInfo(userName);
		List<Map<String, Object>> mapList = invoiceSettlementMapper.paymentRequesterDetail(crId);
		List<ApproverResponse> approverList = new ArrayList<ApproverResponse>();
		List<VerifierResponse> verifierList = new ArrayList<VerifierResponse>();
		List<ProcessorResponse> processorList = new ArrayList<ProcessorResponse>();
		List<PaymentDetailsResponse> paymentDetailsList = invoiceSettlementMapper.getChargeDetails(crId);
		List<OffsetDetailsResponse> offsetDetailsList = invoiceSettlementMapper.getChequeOffset(crId);

		for (Map<String, Object> map : mapList) {
			if (!String.valueOf(map.get("approver1")).equalsIgnoreCase("")) {
				ApproverResponse appr = new ApproverResponse();
				appr.setName(String.valueOf(map.get("approver1")));
				approverList.add(appr);
			}
			if (!String.valueOf(map.get("approver2")).equalsIgnoreCase("")) {
				ApproverResponse appr = new ApproverResponse();
				appr.setName(String.valueOf(map.get("approver2")));
				approverList.add(appr);
			}
			if (!String.valueOf(map.get("approver3")).equalsIgnoreCase("")) {
				ApproverResponse appr = new ApproverResponse();
				appr.setName(String.valueOf(map.get("approver3")));
				approverList.add(appr);
			}
			if (!String.valueOf(map.get("verifier1")).equalsIgnoreCase("")) {
				VerifierResponse veri = new VerifierResponse();
				veri.setName(String.valueOf(map.get("verifier1")));
				verifierList.add(veri);
			}
			if (!String.valueOf(map.get("verifier2")).equalsIgnoreCase("")) {
				VerifierResponse veri = new VerifierResponse();
				veri.setName(String.valueOf(map.get("verifier2")));
				verifierList.add(veri);
			}
			if (!String.valueOf(map.get("verifier3")).equalsIgnoreCase("")) {
				VerifierResponse veri = new VerifierResponse();
				veri.setName(String.valueOf(map.get("verifier3")));
				verifierList.add(veri);
			}
			if (!String.valueOf(map.get("processor1")).equalsIgnoreCase("")) {
				ProcessorResponse proc = new ProcessorResponse();
				proc.setName(String.valueOf(map.get("processor1")));
				processorList.add(proc);
			}
			if (!String.valueOf(map.get("processor2")).equalsIgnoreCase("")) {
				ProcessorResponse proc = new ProcessorResponse();
				proc.setName(String.valueOf(map.get("processor2")));
				processorList.add(proc);
			}
			Double amount = (double) 0;
			for (PaymentDetailsResponse item : paymentDetailsList) {
				amount += item.getAmount();
			}
			response.setTotalAmount(amount);
			response.setOffsetDetailsList(offsetDetailsList);
			response.setPaymentDetailsList(paymentDetailsList);
			response.setRequesterInfoList(requester);
			response.setApproverList(approverList);
			response.setProcessorList(processorList);
			response.setVerifierList(verifierList);
			response.setCrRef(String.valueOf(map.get("crRef")));
			response.setFinanceApprover(String.valueOf(map.get("financeApprover")));
			response.setCfoApprover(String.valueOf(map.get("cfoApprover")));
			response.setCeoApprover(String.valueOf(map.get("ceoApprover")));
			response.setFinanceVerifier(String.valueOf(map.get("financeVerifier")));
			response.setCreatedBy(String.valueOf(map.get("createdBy")));
			response.setRequester(String.valueOf(map.get("requester")));
			response.setRequestDate(String.valueOf(map.get("requestDate")));
			response.setCompanyEntity(String.valueOf(map.get("companyEntity")));
			response.setRegionCode(String.valueOf(map.get("regionCode")));
			response.setUrgentReason(String.valueOf(map.get("urgentReason")));
			response.setCurrency(String.valueOf(map.get("currency")));
			response.setPayType(String.valueOf(map.get("payType")));
			response.setInvoiceNo(Integer.parseInt(String.valueOf(map.get("invoiceNo"))));
			response.setInvoiceDate(String.valueOf(map.get("invoiceDate")));
			response.setInvoiceAmount(Double.valueOf(String.valueOf(map.get("invoiceAmount"))));
			response.setChequeAmount(Double.valueOf(String.valueOf(map.get("chequeAmount"))));
			// System.out.println(map.get("description").getClass());
			byte[] desc = (byte[]) map.get("description");
			// byte[] imgData = desc.getBytes(0, (int) desc.length());
			String s = new String(desc);
			response.setDescription(s);
			response.setVendorId((int) map.get("vendorId"));
			response.setPayee(String.valueOf(map.get("payee")));
			response.setPayMethod(String.valueOf(map.get("payMethod")));
			response.setPayDescription(String.valueOf(map.get("payDescription")));
			response.setDueDate(String.valueOf(map.get("dueDate")));
			response.setAttachment(String.valueOf(map.get("attachment")));
			response.setAttachmentLink(String.valueOf(map.get("attachmentLink")));
			response.setHoldReason(String.valueOf(map.get("holdReason")));
		}
		return response;
	}

	@Override
	public ListPaymentRequisitionResponse listPaymentRequisition(String userName, String status, String region,
			Integer month, Integer vendorId, Integer crRef, Integer offset, Integer limit, Boolean isMyAction,
			Boolean isMe, String sortBy, String sortSeq, String requester) throws InsightApplicationException {
		ListPaymentRequisitionResponse response = new ListPaymentRequisitionResponse();
		List<CRListResponse> crListResponse = new ArrayList<CRListResponse>();

		String regionStmt = "";
		if (region != null) {
			List<String> regionList = new ArrayList<String>();
			regionList.add(region);
			regionList = findSubRegion(region, regionList);
			int count = 0;
			for (String re : regionList) {
				if (count != 0) {
					regionStmt += ",";
				}
				regionStmt += "'" + re + "'";
				count++;
			}
			if (count == 0) {
				regionStmt = "";
			}
		}
		// System.out.println("aa"+regionStmt);

		crListResponse = invoiceSettlementMapper.listPaymentRequisition(userName, status, regionStmt, month, vendorId,
				crRef, offset, limit, isMyAction, isMe, sortBy, sortSeq, requester);
		response.setCrList(crListResponse);

		List<Integer> crList = new ArrayList<Integer>();
		for (CRListResponse cr : crListResponse) {
			crList.add(cr.getId());
		}

		UserCrPrivilegesListResponse crRole = crService.getUserCrPrivileges(crList, userName);
		List<UserCrPrivilegesResponse> roles = crRole.getCrList();
		for (UserCrPrivilegesResponse role : roles) {
			for (CRListResponse cr : crListResponse) {
				if (role.getCrNo() == cr.getId()) {
					List<RoleResponse> roleList = new ArrayList<RoleResponse>();
					RoleResponse roleRespone = new RoleResponse();
					roleRespone.setRole(role.getRole());
					roleList.add(roleRespone);
					cr.setRoleList(roleList);
				}
			}
		}
		response.setOffset(offset);
		response.setLimit(limit);
		response.setCount(crList.size());
		response.setTotalCount(invoiceSettlementMapper.listPaymentRequisitionTotalCount(userName, status, regionStmt,
				month, vendorId, crRef, offset, limit, isMyAction, isMe, requester));
		return response;
	}

	private List<String> findSubRegion(String region, List<String> regionList) {
		List<String> list = invoiceSettlementMapper.findSubRegion(region);
		for (String re : list) {
			regionList.add(re);
			regionList = findSubRegion(re, regionList);
		}
		return regionList;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public CrIdResponse deleteAttachment(String userName, DeleteAttachmentRequest request)
			throws InsightApplicationException {
		List<Map<String, Object>> map = invoiceSettlementMapper.getAttachmentUsage(userName, request.getCrId(),
				request.getFileName());

		if (map.size() > 0) {
			String usedCr = "";
			for (Map<String, Object> item : map) {
				if (!"".equalsIgnoreCase(usedCr)) {
					usedCr += ",";
				}
				usedCr += item.get("CRRefNo");
			}
			Object[] arguments = { usedCr };
			throw new InsightApplicationException(-1, messageSource.getMessage("IS.IS.E0520", arguments, null));
		}
		String type = request.getAttachmentType();
		if (!("veri".equalsIgnoreCase(type) || "finveri".equalsIgnoreCase(type)
				|| "attachment".equalsIgnoreCase(type))) {
			throw new InsightApplicationException(-1, messageSource.getMessage("IS.IS.E0521", null, null));
		}

		try {
			File file = new File(
					insightPropertiesUtil.getEventLogImageFileSourcePath() + File.separator + request.getFileName());

			if (!file.exists()) {
				String errorMessage = "Sorry. The file you are looking for does not exist";
				LOGGER.error(errorMessage);
			} else {
				file.delete();
			}

		} catch (Exception e) {

		}

		invoiceSettlementMapper.deleteAttachment(userName, request.getAttachmentType(), request.getFileName(),
				request.getCrId());

		CrIdResponse response = new CrIdResponse();
		response.setCrId(request.getCrId());
		return response;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public CrIdResponse deleteAttachmentLink(String userName, DeleteAttachmentLinkRequest request)
			throws InsightApplicationException {
		String type = request.getAttachmentType();
		if (!("veri".equalsIgnoreCase(type) || "finveri".equalsIgnoreCase(type)
				|| "attachment".equalsIgnoreCase(type))) {
			throw new InsightApplicationException(-1, messageSource.getMessage("IS.IS.E0521", null, null));
		}

		invoiceSettlementMapper.deleteAttachmentLink(userName, request.getAttachmentType(), request.getCrId());

		CrIdResponse response = new CrIdResponse();
		response.setCrId(request.getCrId());
		return response;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void holdPaymentRequisition(String userName, CrReasonRequest request) throws InsightApplicationException {

		List<Map<String, Object>> emailMap = invoiceSettlementMapper.getEmailInfo(userName, request.getCrId());
		for (Map<String, Object> map : emailMap) {
			map.put("HoldReason", "Hold Reason :" + request.getReason());
			String tempComments = "";
			String veriComments = null;
			veriComments = String.valueOf(map.get("Veri_Comments"));
			if (veriComments.length() > 0) {
				tempComments += "Comments from verifier 1: " + veriComments + "\r\n\n";
			}
			veriComments = String.valueOf(map.get("Veri_Comments2"));
			if (veriComments.length() > 0) {
				tempComments += "Comments from verifier 2: " + veriComments + "\r\n\n";
			}
			veriComments = String.valueOf(map.get("Veri_Comments3"));
			if (veriComments.length() > 0) {
				tempComments += "Comments from verifier 3: " + veriComments + "\r\n\n";
			}
			veriComments = String.valueOf(map.get("FinVeri_Comments"));
			if (veriComments.length() > 0) {
				tempComments += "Comments from verifier 1: " + veriComments + "\r\n\n";
			}
			veriComments = String.valueOf(map.get("Appr1_Comments"));
			if (veriComments.length() > 0) {
				tempComments += "Comments from approver 1: " + veriComments + "\r\n\n";
			}
			veriComments = String.valueOf(map.get("Appr2_Comments"));
			if (veriComments.length() > 0) {
				tempComments += "Comments from approver 2: " + veriComments + "\r\n\n";
			}
			veriComments = String.valueOf(map.get("Appr3_Comments"));
			if (veriComments.length() > 0) {
				tempComments += "Comments from approver 3: " + veriComments + "\r\n\n";
			}
			veriComments = String.valueOf(map.get("FinAppr_Comments"));
			if (veriComments.length() > 0) {
				tempComments += "Comments from financial approver: " + veriComments + "\r\n\n";
			}
			map.put("comments", tempComments);

			if ("Cost".equalsIgnoreCase(String.valueOf(map.get("Type")))) {
				map.put("TypeUrl",
						insightPropertiesUtil.getOldSmBasePath() + "/eForm/Finance/CR/Cost_ShowRec.php?show=1&ID=");
			} else {
				map.put("TypeUrl",
						insightPropertiesUtil.getOldSmBasePath() + "/eForm/Finance/CR/ShowRec.php?show=1&ID=");
			}
			map.put("Action", "&Action=hold");
			String subject = "Payment Requisition : " + String.valueOf(map.get("CRRefNo"))
					+ " is waiting for your process";

			EmailContent dto = new EmailContent();
			dto.setToEmail(String.valueOf(map.get("requesterEmail")));
			dto.setFromEmail(InvSettleConstants.IS_SENDER_EMAIL);

			dto.setSubject(subject);
			String content = "";

			content = VelocityFormatter.mapString(map, "/com/pccw/insight/is/service/emailAppr.vm");
			dto.setContent(content);

			sendEmail.send(userName, dto);
			String setStr = "";
			if (userName.equalsIgnoreCase(String.valueOf(map.get("Approver1")))) {
				setStr = "Status1='H', Date1=NOW(), FormStatus='H', HoldReason='" + request.getReason() + "'";
			} else if (userName.equalsIgnoreCase(String.valueOf(map.get("Approver2")))) {
				setStr = "Status2='H', Date2=NOW(), FormStatus='H', HoldReason='" + request.getReason() + "'";
			} else if (userName.equalsIgnoreCase(String.valueOf(map.get("Approver3")))) {
				setStr = "Status3='H', Date3=NOW(), FormStatus='H', HoldReason='" + request.getReason() + "'";
			} else if (userName.equalsIgnoreCase(String.valueOf(map.get("Verifiedby")))) {
				setStr = "VerifiedStatus='H', verifieddate=NOW(), FormStatus='H', HoldReason='" + request.getReason()
						+ "'";
			} else if (userName.equalsIgnoreCase(String.valueOf(map.get("Verifiedby2")))) {
				setStr = "VerifiedStatus2='H', verifieddate2=NOW(), FormStatus='H', HoldReason='" + request.getReason()
						+ "'";
			} else if (userName.equalsIgnoreCase(String.valueOf(map.get("Verifiedby3")))) {
				setStr = "VerifiedStatus3='H', verifieddate3=NOW(), FormStatus='H', HoldReason='" + request.getReason()
						+ "'";
			}
			try {
				invoiceSettlementMapper.holdPaymentRequisition(request.getCrId(), setStr);
			} catch (Exception e) {
				throw new InsightApplicationException(-1, messageSource.getMessage("IS.IS.E0522", null, null));
			}

		}

	}

	private String getInvLineGLCode(Integer invoiceLineId, Integer signedCompId) {

		InvoiceLineItemDTO lineItemDto = invoiceSettlementMapper.getLineItemTaxFlag(invoiceLineId);
		String glCode = lineItemDto.getgLCode();
		Integer taxFlag = lineItemDto.getTaxFlag();
		String taxCode = lineItemDto.getItemTaxCode();
		LOGGER.debug("glCode: " + glCode);
		LOGGER.debug("taxFlag: " + taxFlag);
		LOGGER.debug("taxCode: " + taxCode);

		return getInvLineGLCode(glCode, taxFlag, taxCode, signedCompId);
	}

	private String getInvLineGLCode(String glCode, Integer taxFlag, String taxCode, Integer signedCompId) {
		// InvoiceLineItemDTO lineItemDto =
		// invoiceSettlementMapper.getLineItemTaxFlag(invoiceLineId);
		// String glCode = lineItemDto.getgLCode();
		// Integer taxFlag = lineItemDto.getTaxFlag();
		// String taxCode = lineItemDto.getItemTaxCode();

		if (glCode == null) {
			glCode = "";
		}

		if (taxFlag == null) {
			taxFlag = new Integer(0);
		}

		if (taxCode == null) {
			taxCode = "";
		}

		LOGGER.debug("glCode: " + glCode);
		LOGGER.debug("taxFlag: " + taxFlag);
		LOGGER.debug("taxCode: " + taxCode);

		String ISTrxCodeGLCode = invoiceSettlementMapper.getISTrxCodeGLCode(taxFlag, signedCompId);
		LOGGER.debug("ISTrxCodeGLCode: " + ISTrxCodeGLCode);
		if (ISTrxCodeGLCode == null || ISTrxCodeGLCode.equals("")) {
			ISTrxCodeGLCode = invoiceSettlementMapper.getISTrxCodeGLCode(taxFlag, 0);
			if (ISTrxCodeGLCode != null && !ISTrxCodeGLCode.equals("")) {
				glCode = ISTrxCodeGLCode;
			}
		} else {
			glCode = ISTrxCodeGLCode;
		}

		if (taxFlag > 0 && taxFlag < 10 && !taxCode.equals("") && taxCode != null) {
			String taxAccount = invoiceSettlementMapper.getTaxAccount(taxCode, signedCompId);
			LOGGER.debug("taxAccount: " + taxAccount);
			if (taxAccount != null && !taxAccount.equals("")) {
				glCode = taxAccount;
			}
		}

		LOGGER.debug("glCode: " + glCode);

		return glCode;
	}

	// public List<RegisteredCoResponse> getRegisteredCoDbName() throws
	// InsightApplicationException {
	//
	// List<RegisteredCoResponse> respList = new
	// ArrayList<RegisteredCoResponse>();
	//
	// List<RegisteredCoDTO> dtoList =
	// invoiceSettlementMapper.getRegisteredCoDbName();
	//
	// if (dtoList != null && dtoList.size() > 0) {
	// for (RegisteredCoDTO dto : dtoList) {
	// RegisteredCoResponse resp = new RegisteredCoResponse();
	// resp.setId(dto.getId());
	// resp.setDbName(dto.getDbName());
	//
	// respList.add(resp);
	// }
	// }
	//
	// return respList;
	// }

	@Override
	public MatchedCIResponse countInvoiceMatchedCI(int invoiceId) {
		MatchedCIResponse response = invoiceSettlementMapper.countInvoiceMatchedCI(invoiceId);
		return response;
	}

	@Override
	public ImportLineItemValidateListResponse importLineItemsValidate(ImportLineItemsRequestDTO reqDTO)
			throws InsightApplicationException {

		// 1.Check whether input invoice id exists
		Integer checkInvoiceId = null;
		checkInvoiceId = invoiceSettlementMapper.checkInvoiceId(reqDTO.getInvoiceId());
		// System.out.println(checkInvoiceId);

		if (checkInvoiceId == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0502", null, null));
		}

		// 2.Extract data from uploaded csv file
		// decode Base64 csv content
		// byte[] bytes =
		// Base64.getDecoder().decode(reqDTO.getImportLineItemsContent());
		// byte[] tmpBytesArr = null;
		// String fileContent =
		// reqDTO.getImportLineItemsContent().split(",")[1];
		// try {
		// tmpBytesArr = Base64.decode(fileContent);
		// } catch (Exception ex) {
		// LOGGER.error("Exception thrown when try to decode line items
		// content");
		// throw new
		// InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
		// messageSource.getMessage("IS.IS.E0502", null, null));
		// }
		//
		// // bytes to string and convert string content to two dimensional
		// array
		// String content = new String(tmpBytesArr);
		// System.out.println(content);
		// String[] noEnterContentArray = content.split("\n");
		// List<String[]> contentArray = new ArrayList<String[]>();
		//
		// for (int i = 0; i < noEnterContentArray.length; i++) {
		//
		// String[] contentFields = noEnterContentArray[i].split(",");
		//
		// contentArray.add(contentFields);
		//
		// }
		//
		// String[][] data = new String[contentArray.size()][];
		// contentArray.toArray(data);
		//
		// for (int i = 0; i < data.length; i++) {
		// for (int j = 0; j < data[i].length; j++) {
		// // System.out.print(data[i][j] + " ");
		// System.out.println("data[" + i + "][" + j + "] : " + data[i][j]);
		// data[i][j] = data[i][j].replaceAll("\\r\\n|\\r|\\n", "");
		// }
		// System.out.println();
		// }
		List<List<String>> contentList = reqDTO.getImportLineItemsContent().getBody();

		String[][] data = new String[contentList.size() + 1][];

		int lineitemRow = 1;
		for (List<String> nestedList : contentList) {
			data[lineitemRow++] = nestedList.toArray(new String[nestedList.size()]);
		}
		data[0] = reqDTO.getImportLineItemsContent().getHeader()
				.toArray(new String[reqDTO.getImportLineItemsContent().getHeader().size()]);
		String[][] userInputData = data.clone();

		for (int i = 0; i < userInputData.length; i++) {
			userInputData[i] = data[i].clone();
		}

		// get table structure
		List<ImportLineItemStructureDTO> tableStructure = invoiceSettlementMapper.getImportLineItemStructure();
		if (tableStructure.size() == 0) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0523", null, null));
		}
		// int verifyDataConstraint = 0;
		String[][][] dcCheckingResult = new String[2][data.length][data[0].length];
		Map<String, Integer> importInvoiceLineMapper = new HashMap<String, Integer>();
		String[] headerRow = new String[data[0].length];
		// LOGGER.debug("data[0].length " + data[0].length);
		// LOGGER.debug("data.length " + data.length);
		for (int i = 0; i < data.length; i++) {
			// LOGGER.debug(""+i);
			if (i == 0) { // header row
				// LOGGER.debug("0");
				for (int j = 0; j < data[0].length; j++) {// horizontal scanning
					headerRow[j] = data[0][j].trim();
					for (int k = 0; k < tableStructure.size(); k++) {
						ImportLineItemStructureDTO dto = tableStructure.get(k);
						// LOGGER.debug(data[0][j]);
						// LOGGER.debug(dto.getDocElementName());
						if (dto.getDocElementName().equals(data[0][j])) {
							// LOGGER.debug(data[0][j]);
							// LOGGER.debug("match index: " + k);
							importInvoiceLineMapper.put(data[0][j], k);// To
																		// know
																		// where
																		// is
																		// the
																		// index
																		// in
																		// the
																		// data
																		// structure
							break;
						}
					}
				}
			}
			if (i >= 1) {// is NOT header row
				// LOGGER.debug("i>=1");

				for (int j = 0; j < data[0].length; j++) {// horizontal scanning
					// LOGGER.debug(headerRow[j]);
					// LOGGER.debug(""+importInvoiceLineMapper.get(headerRow[j]));
					ImportLineItemStructureDTO dto = tableStructure.get(importInvoiceLineMapper.get(headerRow[j]));

					// elementType
					String elementType = dto.getElementType();
					// LOGGER.debug(Integer.toString(importInvoiceLineMapper.get(headerRow[j])));
					// LOGGER.debug("elementType");
					// LOGGER.debug(elementType);
					if (elementType == null || elementType.trim().equals("")) {
						// verifyDataConstraint--;
					}

					// dataType
					String dataType = dto.getDataType();
					if (dataType == null || dataType.trim().equals("")) {
						// verifyDataConstraint--;
					}

					// constraintType
					String constraintType = dto.getConstraintType();
					if (constraintType == null || constraintType.trim().equals("")) {
						constraintType = "";
					}

					// defaultNull
					String defaultNull = dto.getDefaultNull();
					if (defaultNull == null || defaultNull.trim().equals("")) {
						defaultNull = "0";
					}

					// defaultValue
					String defaultValue = dto.getDefaultValue();
					if (defaultValue == null) {
						defaultValue = "";
					} else if (data[i][j].trim().equals("")) {
						data[i][j] = defaultValue;
					}

					// capacity
					String capacity = dto.getCapacity();
					if (capacity == null || capacity.trim().equals("")) {
						capacity = "";
					}

					// capacityMask
					String capacityMask = dto.getCapacityMask();
					if (capacityMask == null || capacityMask.trim().equals("")) {
						capacityMask = "";
					}

					// rangeFrom
					String rangeFrom = dto.getRangeFrom();
					if (rangeFrom == null || "".equals(rangeFrom.trim())) {
						rangeFrom = "";
					}

					// rangeTo
					String rangeTo = dto.getRangeTo();
					if (rangeTo == null || "".equals(rangeTo.trim())) {
						rangeTo = "";
					}

					// exception
					String exception = dto.getException();
					if (exception == null || "".equals(exception.trim())) {
						exception = "";
					}

					// *** Data constraint verifications *** Start
					if ("UserData".equals(elementType)) {

						LOGGER.debug("dataType: " + dataType.toUpperCase());
						// Using DefaultNull
						if ((data[i][j] == null || data[i][j].trim().equals("")) && defaultNull.equals("1")) {

							dcCheckingResult[0][i][j] = "-1";
							dcCheckingResult[1][i][j] = "Mandate field";
						}
						// Other data type
						else {
							// Numeric data type
							if (dataType.toUpperCase().equals("INTEGER") || dataType.toUpperCase().equals("INT")
									|| dataType.toUpperCase().equals("BIGINT")
									|| dataType.toUpperCase().equals("TINYINT")
									|| dataType.toUpperCase().equals("DECIMAL")
									|| dataType.toUpperCase().equals("DOUBLE")
									|| dataType.toUpperCase().equals("FLOAT")) {

								if (isNumeric(data[i][j])) {
									dcCheckingResult[0][i][j] = "0";

									// capacity
									if (capacity != null && capacity.indexOf(".") >= 1) {
										LOGGER.debug("capacity: " + capacity);
										LOGGER.debug("field: " + dto.getDocElementName());
										int decPos = capacity.indexOf(".");
										LOGGER.debug("decPos: " + decPos);
										int intPortionCapacity = Integer.parseInt(capacity.substring(0, decPos));
										int dec_portion_capacity = Integer
												.parseInt(capacity.substring(decPos + 1, capacity.length()));
										LOGGER.debug("intPortionCapacity: " + intPortionCapacity);
										LOGGER.debug("dec_portion_capacity: " + dec_portion_capacity);

										double int_mask = Math.pow(10, intPortionCapacity) - 1;
										LOGGER.debug("int_mask: " + int_mask);
										double dec_mask = Math.pow(10, dec_portion_capacity) - 1;
										LOGGER.debug("dec_mask: " + dec_mask);

										double exceedAmount = int_mask + dec_mask;
										LOGGER.debug("exceedAmount: " + exceedAmount);

										if (exceedAmount >= Float.parseFloat(data[i][j])) {

											dcCheckingResult[0][i][j] = "0";
										} else {
											dcCheckingResult[0][i][j] = "-1";
											dcCheckingResult[1][i][j] = "Value exceeded capacity limit - Constraint: "
													+ capacity;
										}
									}
								} else {
									dcCheckingResult[0][i][j] = "-1";
									dcCheckingResult[1][i][j] = "Not a numeric value.";
								}
							} else if (dataType.toUpperCase().equals("DATE")
									|| dataType.toUpperCase().equals("DATETIME")) {
								LOGGER.debug("data: " + data[i][j]);
								data[i][j] = data[i][j].replaceAll("D", "");
								if (isThisDateValid(data[i][j], "yyyy-MM-dd") == true) {
									LOGGER.debug("valid date format");
									dcCheckingResult[0][i][j] = "0";
									if (rangeFrom != null && !rangeFrom.equals("")) {
										if (parseStringToSimpleDateFormat(data[i][j])
												.compareTo(parseStringToSimpleDateFormat(rangeFrom)) == 1) {
											LOGGER.debug("larger than range form: "
													+ parseStringToSimpleDateFormat(rangeFrom));
											if (rangeTo != null && !rangeTo.equals("")) {
												if (parseStringToSimpleDateFormat(data[i][j])
														.compareTo(parseStringToSimpleDateFormat(rangeTo)) == -1) {
													LOGGER.debug("smaller than range to: "
															+ parseStringToSimpleDateFormat(rangeTo));
													dcCheckingResult[0][i][j] = "0";
												} else {
													LOGGER.debug("larger than range to: "
															+ parseStringToSimpleDateFormat(rangeTo));
													dcCheckingResult[0][i][j] = "-11";
													dcCheckingResult[1][i][j] = "Not a valid date (range).";
												}
											}
										} else {
											LOGGER.debug("smaller than range form: "
													+ parseStringToSimpleDateFormat(rangeFrom));
											dcCheckingResult[0][i][j] = "-1";
											dcCheckingResult[1][i][j] = "Not a valid date format.";
										}

									}
								} else {
									LOGGER.debug("wrong date format");
									dcCheckingResult[0][i][j] = "-1";
									dcCheckingResult[1][i][j] = "Not a valid date format.";
								}
							} else // Non-numeric data type ( Eg.: TEXT, CHAR,
									// VARCHAR etc.)
							{
								dcCheckingResult[0][i][j] = "0";

								// capacity
								if (capacity != null && !capacity.equals("")) {
									int decPos = capacity.indexOf(".");
									LOGGER.debug("decPos: " + decPos);
									int intPortionCapacity = Integer.parseInt(capacity.substring(0, decPos));
									if (data[i][j].length() <= intPortionCapacity || "".equals(data[i][j].trim()) ) {
										dcCheckingResult[0][i][j] = "0";
									} else {
										dcCheckingResult[0][i][j] = "-1";
										dcCheckingResult[1][i][j] = "Total number of input character ("
												+ data[i][j].length() + ") over the predefined limit("
												+ Integer.parseInt(capacity) + ").";
									}
								}
							}
						}
					} else // not user data
					{
						dcCheckingResult[0][i][j] = "0";
					}

					if (j == 10) {
						if (StringUtils.isEmpty(userInputData[i][j])) {
							Integer signedCoId = invoiceSettlementMapper.getSignedCo(checkInvoiceId);
							userInputData[i][j] = getLineGLCode(signedCoId, userInputData[i][9]);
							LOGGER.debug("glCode: " + userInputData[i][j]);
							if (userInputData[i][j] == null) {
								userInputData[i][j] = data[i][j];// defaultValue
							}
						}
					}
				}
			}
		}
		ImportLineItemValidateListResponse response = new ImportLineItemValidateListResponse();
		List<ImportLineItemValidateResponse> list = new ArrayList<ImportLineItemValidateResponse>();
		List<ImportLineItemDatabaseValueResponse> databaseValueList = new ArrayList<ImportLineItemDatabaseValueResponse>();
		boolean hasError = false;
		for (int i = 1; i < data.length; i++) {
			boolean rowHasError = false;
			List<String> rowErrorMsg = new ArrayList<String>();
			ImportLineItemValidateResponse row = new ImportLineItemValidateResponse();
			ImportLineItemDatabaseValueResponse databaseValueRow = new ImportLineItemDatabaseValueResponse();
			for (int j = 0; j < data[0].length; j++) {
				if (!dcCheckingResult[0][i][j].equals("0")) {
					hasError = true;
					rowHasError = true;
				}
				switch (data[0][j]) {
				case "Desc.":
					row.setDesc(userInputData[i][j]);
					databaseValueRow.setDesc(data[i][j]);
					row.setIsDescValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setDescErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;
				case "Start Date":
					row.setStartDate(userInputData[i][j]);
					databaseValueRow.setStartDate(data[i][j]);
					row.setIsStartDateValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setStartDateErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;
				case "End Date":
					row.setEndDate(userInputData[i][j]);
					databaseValueRow.setEndDate(data[i][j]);
					row.setIsEndDateValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setEndDateErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;
				case "Qty":
					row.setQty(userInputData[i][j]);
					databaseValueRow.setQty(data[i][j]);
					row.setIsQtyValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setQtyErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;
				case "Vendor Ref.":
					row.setVendorRef(userInputData[i][j]);
					databaseValueRow.setVendorRef(data[i][j]);
					row.setIsVendorRefValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setVendorRefErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;
				case "PO Number":
					row.setPoNumber(userInputData[i][j]);
					databaseValueRow.setPoNumber(data[i][j]);
					row.setIsPoNumberValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setPoNumberErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;
				case "Invoice Amount":
					row.setInvoiceAmount(userInputData[i][j]);
					databaseValueRow.setInvoiceAmount(data[i][j]);
					row.setIsInvoiceAmountValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setInvoiceAmountErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;
				case "Disputed Amt":
					row.setDisputedAmount(userInputData[i][j]);
					databaseValueRow.setDisputedAmount(data[i][j]);
					row.setIsDisputedAmountValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setDisputedAmountErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;
				case "PR Requester":
					row.setPrRequester(userInputData[i][j]);
					databaseValueRow.setPrRequester(data[i][j]);
					row.setIsPrRequesterValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setPrRequesterErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;
				case "Tax Info":
					row.setTaxInfo(userInputData[i][j]);
					databaseValueRow.setTaxInfo(data[i][j]);
					row.setIsTaxInfoValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setTaxInfoErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;
				case "GL Code":
					row.setGlCode(userInputData[i][j]);
					databaseValueRow.setGlCode(userInputData[i][j]);
					row.setIsGlCodeValid((dcCheckingResult[0][i][j].equals("0") ? true : false));
					row.setGlCodeErrorMsg(dcCheckingResult[1][i][j]);
					if (dcCheckingResult[1][i][j] != null) {
						rowErrorMsg.add(dcCheckingResult[1][i][j]);
					}
					break;

				default:
					break;
				}
			}
			row.setRowErrorMsg(rowErrorMsg);
			row.setRowHasError(rowHasError);
			databaseValueList.add(databaseValueRow);
			list.add(row);
		}
		response.setHasError(hasError);
		response.setImportDatabaseList(databaseValueList);
		response.setValidateList(list);
		return response;

	}

	public boolean isThisDateValid(String dateToValidate, String dateFromat) {

		if (dateToValidate == null) {
			return false;
		}

		SimpleDateFormat sdf = new SimpleDateFormat(dateFromat);
		sdf.setLenient(false);

		try {

			// if not valid, it will throw ParseException
			Date date = sdf.parse(dateToValidate);
			LOGGER.debug("" + date);

		} catch (ParseException e) {

			return false;
		}

		return true;
	}

	public static boolean isNumeric(String str) {
		return str.matches("-?\\d+(\\.\\d+)?");
	}

	public TaxRateFromTaxCodeResponse getTaxRateFromTaxCode(String taxCode, Integer signedCo)
			throws InsightApplicationException {
		TaxRateFromTaxCodeDTO dto = invoiceSettlementMapper.getTaxRateFromTaxCode(taxCode, signedCo);

		TaxRateFromTaxCodeResponse response = new TaxRateFromTaxCodeResponse();

		if (dto != null) {
			response.setRate(dto.getRate());
			response.setNonDeductAccount(dto.getNonDeductAccount());
			response.setReverseRate(dto.getReverseRate());
			response.setReverseTaxAccount(dto.getReverseTaxAccount());
			response.setTaxAccount(dto.getTaxAccount());
		}

		return response;
	}

	@Override
	public PrepareVoucherHandshakeResponse postPrepareVoucherHandshake(Integer invoiceId, String username)
			throws InsightApplicationException {
		// TODO Auto-generated method stub
		LOGGER.debug("get into PrepareVoucherHandshakeResponse");
		PrepareVoucherHandshakeResponse response = new PrepareVoucherHandshakeResponse();
		// List<InvoiceLinesPrepareVoucherHandshake> invoiceLines = new
		// InvoiceLinesPrepareVoucherHandshake();
		String databaseName = null;
		Integer signedCo = null;
		// 1.Retrieve Invoice Header using :invoice_id
		InvoiceHeaderHandshakeDTO invHeaderDTO = invoiceSettlementMapper.getInvoiceHeaderHandshake(invoiceId);
		response.setInvoiceId(invoiceId);

		signedCo = invHeaderDTO.getSignedCo();
		// 2.Retrieve Database name and signed company
		String coCode = invoiceSettlementMapper.getCoNameHandshake(invHeaderDTO.getSignedCo());

		// need testing
		// if(coCode != null && !"".equals(coCode)){
		if (coCode != null && !"".equals(coCode)) {
			databaseName = "BTN" + coCode;
		}
		response.setDatabase(databaseName);
		response.setCompanyCode(coCode);
		LOGGER.debug("invHeaderDTO.getCurrentStep() " + invHeaderDTO.getCurrentStep());
		response.setCurrentStep(invHeaderDTO.getCurrentStep());

		Calendar now = Calendar.getInstance();

		int currentYear = now.get(Calendar.YEAR);
		int currentMonth = now.get(Calendar.MONTH);
		LOGGER.debug("currentMonth " + currentMonth);
		int currentDay = now.get(Calendar.DATE);

		String description = invoiceSettlementMapper.getDateAppliedDescHandshake(currentMonth);
		// Date enteredDate = now.getTime();
		Date appliedDate = now.getTime();
		int intDesc = Integer.parseInt(description);

		if (currentDay > intDesc) {
			appliedDate = InvSettlementUtil.nextMonthFirstDate();
		}

		response.setSignedCompany(invHeaderDTO.getSignedCo());
		Integer nextPaymentSeq = invHeaderDTO.getNextPaymentSeq();
//		response.setNextPaymentSeq(nextPaymentSeq);
		response.setInvoiceDate(invHeaderDTO.getInvoiceDate());
		response.setDueDate(invHeaderDTO.getDueDate());
		response.setInvoiceReceivedDate(invHeaderDTO.getReceiveDate());
		response.setVendorCode(nullToEmptyString(invHeaderDTO.getVendorCode()));
		response.setPayToCode(nullToEmptyString(invHeaderDTO.getPaytoCode()));
		response.setPaymentTerm(nullToEmptyString(invHeaderDTO.getPaymentTerm()));
		String paymentCode = invHeaderDTO.getPaymentCode();
		response.setPaymentCode(nullToEmptyString(paymentCode));
		response.setCurrency(nullToEmptyString(invHeaderDTO.getCurrency()));
		response.setDateApplied(appliedDate);
		response.setInvoiceNumber(nullToEmptyString(invHeaderDTO.getInvoiceNum()));

		// 4. Increment Voucher ID
		LOGGER.debug("nextpaymentseq:" + nextPaymentSeq);
		Integer budgetHeaderId = null;

		// if nextPaymentSeq > 1, Insert into tblVoucher, with paymentSeq =
		// nextPaymentSeq
		Map<String, Object> insertVoucherSeqsMapper = new HashMap<String, Object>();
		insertVoucherSeqsMapper.put("invoiceId", invoiceId);
		insertVoucherSeqsMapper.put("username", username);
		insertVoucherSeqsMapper.put("paymentCode", paymentCode);
		insertVoucherSeqsMapper.put("nextPaymentSeq", nextPaymentSeq);
		invoiceSettlementMapper.insertVoucherHandshakeSeqs(insertVoucherSeqsMapper);
		budgetHeaderId = Integer.valueOf(String.valueOf(insertVoucherSeqsMapper.get("returnedId")));

		response.setBudgetHeaderId(budgetHeaderId);

		// 5.Retrieve invoice lines items by using :invoice_id and :record_type
		List<InvoiceLineHandshakeDTO> invLineDTOList = invoiceSettlementMapper.getInvoiceLineHandshake(invoiceId,
				"Charge");

		if (invLineDTOList != null && invLineDTOList.size() > 0) {
			List<InvoiceLinesPrepareHandshakeResponse> invLinRsqList = new ArrayList<InvoiceLinesPrepareHandshakeResponse>();
			for (InvoiceLineHandshakeDTO lineDTO : invLineDTOList) {
				if (lineDTO != null) {
					BigDecimal matchCITotalAmt = new BigDecimal(0);
					InvoiceLinesPrepareHandshakeResponse invLineRsp = new InvoiceLinesPrepareHandshakeResponse();
					String invLineId = String.valueOf(lineDTO.getId());
					;
					if (lineDTO.getId() != null) {
						matchCITotalAmt = invoiceSettlementMapper.tblISMatchCITotalAmt(lineDTO.getId());
					}
					invLineRsp.setInvoiceLineId(nullToEmptyString(invLineId));
					invLineRsp.setTotalMatchCIAmt(matchCITotalAmt);
					LOGGER.debug("matchCITotalAmt " + matchCITotalAmt);
					invLineRsp.setCurrentStep(lineDTO.getCurrentStep());
					LOGGER.debug("lineDTO.getInvAmount() " + lineDTO.getInvAmount());
					invLineRsp.setInvoiceAmount(lineDTO.getInvAmount());
					invLineRsp.setDescription(nullToEmptyString(lineDTO.getDescription()));
					invLineRsp.setVendorReference(nullToEmptyString(lineDTO.getVendorRef()));
					invLineRsp.setTaxFlag(lineDTO.getTaxFlag());
					invLineRsp.setDisputeAmount(lineDTO.getDisputeAmount());
					invLineRsp.setGlCode(nullToEmptyString(lineDTO.getGlCode()));

					// 6.Retrieve Tax details
					String taxCode = lineDTO.getTaxCode();
					if (taxCode != null && !"".equals(taxCode)) {

						TaxDetailHandShakeDTO taxDetailDTO = invoiceSettlementMapper.getTaxDetailHandshake(taxCode,
								signedCo);
						if (taxDetailDTO != null) {
							TaxDetailPrepareHandshakeResponse taxDetailRsp = new TaxDetailPrepareHandshakeResponse();
//							taxDetailRsp.setTaxCode(nullToEmptyString(taxDetailDTO.getTaxCode()));
							taxDetailRsp.setEnglishName(nullToEmptyString(taxDetailDTO.getEnglishName()));
							taxDetailRsp.setRate(taxDetailDTO.getRate());
							taxDetailRsp.setTaxAccount(nullToEmptyString(taxDetailDTO.getTaxAccount()));
							taxDetailRsp.setReverseTaxAccount(nullToEmptyString(taxDetailDTO.getReverseTaxAccount()));
							taxDetailRsp.setAliasTaxCode(nullToEmptyString(taxDetailDTO.getAliasTaxCode()));
							taxDetailRsp.setNonDeductRate(taxDetailDTO.getNonDeductRate());
							taxDetailRsp.setNonDeductAccount(nullToEmptyString(taxDetailDTO.getNonDeductAccount()));
							invLineRsp.setTaxDetail(taxDetailRsp);
						}
					}

					// MatchedCostItemsPrepareHandshakeResponse
					List<MatchedCostItemsPrepareHandshakeResponse> matchListRsp = new ArrayList<MatchedCostItemsPrepareHandshakeResponse>();
					if (invLineId != null && !"".equals(invLineId)) {

						List<MatchedCostItemHandshakeDTO> matchDTOList = new ArrayList<MatchedCostItemHandshakeDTO>();
						LOGGER.debug("nextPaymentSeq " + nextPaymentSeq);
						if (nextPaymentSeq == 1) {
							matchDTOList = invoiceSettlementMapper.getMatchedCostItemHandshake(invLineId);
						}

						if (nextPaymentSeq > 1) {
							matchDTOList = invoiceSettlementMapper.getMatchedCostItemNextHandshake(invLineId);
						}

						if (matchDTOList != null && matchDTOList.size() > 0) {
							for (MatchedCostItemHandshakeDTO matchDTO : matchDTOList) {
								// private
								// List<MatchedCostItemsPrepareHandshakeResponse>
								// matchedCostItems;
								MatchedCostItemsPrepareHandshakeResponse matchRsp = new MatchedCostItemsPrepareHandshakeResponse();
//								matchRsp.setMatchCIId(matchDTO.getId());
								matchRsp.setAmount(matchDTO.getAmount());
								matchRsp.setVoucherLine(String.valueOf(matchDTO.getVoucherLine()));
								matchRsp.setCostItemId(String.valueOf(matchDTO.getCostItemID()));
								matchRsp.setOriginalInvoiceId(matchDTO.getOriginalInvoiceId());
								matchRsp.setOriginalInvoiceLineId(matchDTO.getOriginalInvLineId());
								matchRsp.setGlCode(nullToEmptyString(matchDTO.getGlCode()));
//								MatchedCostItemInfoDTO costItemInfo = invoiceSettlementMapper
//										.getMatchedCostItemInfo(matchDTO.getCostItemID());
//								if (costItemInfo != null) {
//									if (costItemInfo.getPartNum() == null) {
//										matchRsp.setItemCode(nullToEmptyString(costItemInfo.getItemCode()));
//									} else {
//										matchRsp.setItemCode(costItemInfo.getItemCode() + " "
//												+ costItemInfo.getPartNum().replace("'", ""));
//									}
//									matchRsp.setPoNum(nullToEmptyString(costItemInfo.getPoNum()));
//									matchRsp.setShipToLoc(nullToEmptyString(invoiceSettlementMapper
//											.getReqDetailShipToLoc(costItemInfo.getReqDetailID())));
//								}
								matchListRsp.add(matchRsp);

								Map<String, Object> updateCostMapper = new HashMap<String, Object>();
								updateCostMapper.put("voucherId", budgetHeaderId);
								updateCostMapper.put("voucherLine", matchDTO.getVoucherLine());
								updateCostMapper.put("matchedCIId", matchDTO.getCostItemID());
								invoiceSettlementMapper.updateMatchedCostItemHandshake(updateCostMapper);
							}
							invLineRsp.setMatchedCostItems(matchListRsp);
						}
					}
					invLinRsqList.add(invLineRsp);
				}
			}

			response.setInvoiceLines(invLinRsqList);
		}

		return response;
	}

	@Override
	public PrepareDebitMemoHandshakeResponse postPrepareDebitMemoHandshake(Integer invoiceId, String username)
			throws InsightApplicationException {
		// TODO Auto-generated method stub
		PrepareDebitMemoHandshakeResponse response = new PrepareDebitMemoHandshakeResponse();

		String databaseName = null;
		Integer signedCo = null;

		// 1.Retrieve Invoice Header using :invoice_id
		InvoiceHeaderHandshakeDTO invHeaderDTO = invoiceSettlementMapper.getInvoiceHeaderHandshake(invoiceId);
		response.setInvoiceId(invoiceId);
		signedCo = invHeaderDTO.getSignedCo();

		// 2.Retrieve Database name and signed company
		String coCode = invoiceSettlementMapper.getCoNameHandshake(invHeaderDTO.getSignedCo());
		if (coCode != null && !"".equals(coCode)) {
			databaseName = InvSettlementUtil.getDatabaseName(coCode);
		} else {
			databaseName = "";
		}
		response.setDatabase(databaseName);
		response.setCompanyCode(coCode);

		Calendar now = Calendar.getInstance();

		int currentYear = now.get(Calendar.YEAR);
		int currentMonth = now.get(Calendar.MONTH);
		LOGGER.debug("currentMonth " + currentMonth);
		int currentDay = now.get(Calendar.DATE);

		String description = invoiceSettlementMapper.getDateAppliedDescHandshake(currentMonth);
		// Date enteredDate = now.getTime();
		Date appliedDate = now.getTime();
		int intDesc = Integer.parseInt(description);

		if (currentDay > intDesc) {
			appliedDate = InvSettlementUtil.nextMonthFirstDate();
		}

		response.setSignedCompany(invHeaderDTO.getSignedCo());
		response.setInvoiceNum(invHeaderDTO.getInvoiceNum());
		response.setCurrentStep(invHeaderDTO.getCurrentStep());
		// Integer nextPaymentSeq = invHeaderDTO.getNextPaymentSeq();
		// response.setNextPaymentSeq(nextPaymentSeq);
		response.setInvoiceDate(invHeaderDTO.getInvoiceDate());
		response.setDueDate(invHeaderDTO.getDueDate());
		response.setInvoiceReceivedDate(invHeaderDTO.getReceiveDate());
		response.setVendorCode(invHeaderDTO.getVendorCode());
		response.setPayToCode(invHeaderDTO.getPaytoCode());
		response.setPaymentTerm(invHeaderDTO.getPaymentTerm());
		String paymentCode = invHeaderDTO.getPaymentCode();
		response.setPaymentCode(paymentCode);
		response.setCurrency(invHeaderDTO.getCurrency());
		response.setDateApplied(appliedDate);

		// 4.Put the last inserted ID into the field "budget_header_id" in
		// response
		Integer budgetHeaderId = null;
		Map<String, Object> insertVoucherSeqsMapper = new HashMap<String, Object>();
		insertVoucherSeqsMapper.put("invoiceId", invoiceId);
		insertVoucherSeqsMapper.put("username", username);
		insertVoucherSeqsMapper.put("paymentCode", paymentCode);
		insertVoucherSeqsMapper.put("nextPaymentSeq", 0);
		invoiceSettlementMapper.insertVoucherHandshakeSeqs(insertVoucherSeqsMapper);
		budgetHeaderId = Integer.valueOf(String.valueOf(insertVoucherSeqsMapper.get("returnedId")));

		response.setBudgetHeaderId(budgetHeaderId);

		// 5.Retrieve invoice lines items by using :invoice_id and :record_type
		List<InvoiceLineHandshakeDTO> invLineDTOList = invoiceSettlementMapper.getInvoiceLineHandshake(invoiceId, "CN");

		if (invLineDTOList != null && invLineDTOList.size() > 0) {
			List<InvoiceLinesPrepareHandshakeResponse> invLinRsqList = new ArrayList<InvoiceLinesPrepareHandshakeResponse>();
			for (InvoiceLineHandshakeDTO lineDTO : invLineDTOList) {
				InvoiceLinesPrepareHandshakeResponse invLineRsp = new InvoiceLinesPrepareHandshakeResponse();
				String invLineId = String.valueOf(lineDTO.getId());
				;
				invLineRsp.setInvoiceLineId(invLineId);
				invLineRsp.setInvoiceAmount(lineDTO.getInvAmount());
				invLineRsp.setDescription(lineDTO.getDescription());
				invLineRsp.setVendorReference(lineDTO.getVendorRef());
				invLineRsp.setTaxFlag(lineDTO.getTaxFlag());
				invLineRsp.setDisputeAmount(lineDTO.getDisputeAmount());
				invLineRsp.setGlCode(lineDTO.getGlCode());
				invLineRsp.setCurrentStep(lineDTO.getCurrentStep());
				// 6.Retrieve Tax details
				String taxCode = lineDTO.getTaxCode();
				if (taxCode != null && !"".equals(taxCode)) {

					TaxDetailHandShakeDTO taxDetailDTO = invoiceSettlementMapper.getTaxDetailHandshake(taxCode,
							signedCo);
					if (taxDetailDTO != null) {
						TaxDetailPrepareHandshakeResponse taxDetailRsp = new TaxDetailPrepareHandshakeResponse();
//						taxDetailRsp.setTaxCode(taxDetailDTO.getTaxCode());
						taxDetailRsp.setEnglishName(taxDetailDTO.getEnglishName());
						taxDetailRsp.setRate(taxDetailDTO.getRate());
						taxDetailRsp.setTaxAccount(taxDetailDTO.getTaxAccount());
						taxDetailRsp.setReverseTaxAccount(taxDetailDTO.getReverseTaxAccount());
						taxDetailRsp.setReverseTaxFlag((taxDetailDTO.getReverseTaxAccount() == null
								|| taxDetailDTO.getReverseTaxAccount().equals("")) ? "N" : "Y");
						taxDetailRsp.setAliasTaxCode(taxDetailDTO.getAliasTaxCode());
						taxDetailRsp.setNonDeductRate(taxDetailDTO.getNonDeductRate());
						taxDetailRsp.setNonDeductAccount(taxDetailDTO.getNonDeductAccount());
						taxDetailRsp.setNonDeductFlag((taxDetailDTO.getNonDeductAccount() == null
								|| taxDetailDTO.getNonDeductAccount().equals("")) ? "N" : "Y");
						invLineRsp.setTaxDetail(taxDetailRsp);
					}
				}

				// 7.MatchedCostItemsPrepareHandshakeResponse
				List<MatchedCostItemsPrepareHandshakeResponse> matchListRsp = new ArrayList<MatchedCostItemsPrepareHandshakeResponse>();
				if (invLineId != null && !"".equals(invLineId)) {
					List<MatchedCostItemHandshakeDTO> matchDTOList = invoiceSettlementMapper
							.getMatchedCostItemHandshake(invLineId);
					if (matchDTOList != null && matchDTOList.size() > 0) {
						for (MatchedCostItemHandshakeDTO matchDTO : matchDTOList) {
							MatchedCostItemsPrepareHandshakeResponse matchRsp = new MatchedCostItemsPrepareHandshakeResponse();
							matchRsp.setAmount(matchDTO.getAmount());
							matchRsp.setVoucherLine(String.valueOf(matchDTO.getVoucherLine()));
							matchRsp.setCostItemId(String.valueOf(matchDTO.getCostItemID()));
							matchRsp.setOriginalInvoiceId(matchDTO.getOriginalInvoiceId());
							matchRsp.setOriginalInvoiceLineId(matchDTO.getOriginalInvLineId());
							matchRsp.setGlCode(matchDTO.getGlCode());
//							MatchedCostItemInfoDTO costItemInfo = invoiceSettlementMapper
//									.getMatchedCostItemInfo(matchDTO.getCostItemID());
//							if (costItemInfo != null) {
//								if (costItemInfo.getPartNum() == null) {
//									matchRsp.setItemCode(costItemInfo.getItemCode());
//								} else {
//									matchRsp.setItemCode(costItemInfo.getItemCode() + " "
//											+ costItemInfo.getPartNum().replace("'", ""));
//								}
//								matchRsp.setPoNum(costItemInfo.getPoNum());
//								matchRsp.setShipToLoc(
//										invoiceSettlementMapper.getReqDetailShipToLoc(costItemInfo.getReqDetailID()));
//							}
							matchListRsp.add(matchRsp);

							// //8. Update Matched Cost Item
							// Map<String, Object> updateCostMapper = new
							// HashMap<String, Object>();
							// updateCostMapper.put("voucherId",
							// budgetHeaderId);
							// updateCostMapper.put("voucherLine",
							// matchDTO.getVoucherLine());
							// updateCostMapper.put("matchedCIId",matchDTO.getCostItemID());
							// invoiceSettlementMapper.updateMatchedCostItemHandshake(updateCostMapper);
						}
						invLineRsp.setMatchedCostItems(matchListRsp);
					}
				}
				invLinRsqList.add(invLineRsp);
			}

			response.setInvoiceLines(invLinRsqList);
		}

		LOGGER.debug("get into PrepareDebitMemoHandshakeResponse");
		return response;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void putVoucher(List<ISVoucherDTO> voucherDtoList, Integer invoiceId) throws InsightApplicationException {
		LOGGER.debug("get into put voucher");

		try {

			Double dmTotalAmount = null;
			Double voucherTotalAmount = null;

			for (ISVoucherDTO dto : voucherDtoList) {

				dmTotalAmount = dto.getDmTotalAmount();
				voucherTotalAmount = dto.getVoucherTotalAmount();

				if (dmTotalAmount == null) {
					dmTotalAmount = new Double(0);
				}

				if (voucherTotalAmount == null) {
					voucherTotalAmount = new Double(0);
				}

				if ("V".equals(dto.getHandshakeType())) {

					List<ISVoucherMatchCiDTO> matchCiList = dto.getMatchCiList();

					if (matchCiList != null) {
						for (int i = 0; i < matchCiList.size(); i++) {
							ISVoucherMatchCiDTO isVoucherMatchCidto = matchCiList.get(i);
							MatchCIDTO matchCiDto = new MatchCIDTO();

							matchCiDto.setVoucherId(dto.getBudgetHeaderId());
							if (isVoucherMatchCidto.getVoucherLine() != null) {
								matchCiDto.setVoucherLine(isVoucherMatchCidto.getVoucherLine());
							}
							matchCiDto.setInvLineId(null);
							matchCiDto.setId(isVoucherMatchCidto.getMatchCiId());

							invoiceSettlementMapper.updateIsVoucherMatchCi(matchCiDto);
						}
					}

					if (dmTotalAmount.doubleValue() > 0) {
						invoiceSettlementMapper.updateIsVoucher(dto);
					} else {
						invoiceSettlementMapper.updateIsVoucherOnlyVoucher(dto);
					}
				} else if ("D".equals(dto.getHandshakeType())) {

					List<ISVoucherMatchCiDTO> matchCiList = dto.getMatchCiList();

					if (matchCiList != null) {
						for (int i = 0; i < matchCiList.size(); i++) {
							ISVoucherMatchCiDTO isVoucherMatchCidto = matchCiList.get(i);
							MatchCIDTO matchCiDto = new MatchCIDTO();

							matchCiDto.setVoucherId(dto.getBudgetHeaderId());
							matchCiDto.setVoucherLine(isVoucherMatchCidto.getVoucherLine());
							matchCiDto.setInvLineId(isVoucherMatchCidto.getInvLineId());
							matchCiDto.setId(0);

							invoiceSettlementMapper.updateIsVoucherMatchCi(matchCiDto);
						}
					}

					if (voucherTotalAmount.doubleValue() > 0) {
						invoiceSettlementMapper.updateIsVoucher(dto);
					} else {
						invoiceSettlementMapper.updateIsVoucherOnlyDm(dto);
					}
				}
			}
		} catch (Exception ex) {
			LOGGER.error("Exception thrown when updating voucher from handshake", ex);

			TblPCEventLogDTO eventlog = new TblPCEventLogDTO();
			eventlog.setLevelInd("ISInv");
			eventlog.setReferenceID(invoiceId);
			eventlog.setLogDate(new Timestamp(System.currentTimeMillis()));
			eventlog.setLogUser("insight");
			eventlog.setDocType("HANDSHAKE");
			eventlog.setAction("Handshake");
			eventlog.setDescription("Handshake Error ! Can't update Voucher Header in Insight.");
			invoiceSettlementMapper.insertTblPCEventLog(eventlog);

			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0524", null, null));
		}
	}

	public DisputeReasonValidationListResponse disputeReasonChecking(Integer invoiceId, String userName)
			throws InsightApplicationException {
		DisputeReasonValidationListResponse response = new DisputeReasonValidationListResponse();
		List<DisputeReasonValidationResponse> list = new ArrayList<DisputeReasonValidationResponse>();
		List<InvoiceLineItemDTO> lineItemDTOList = invoiceSettlementMapper.getLineItem(invoiceId, null, null, null,
				null, InvSettleConstants.SASEARCH_SORTBY_DEFAULT, InvSettleConstants.SORT_SEQ_DEFAULT, 0, 0, true);
		if (lineItemDTOList != null && lineItemDTOList.size() > 0) {
			for (int i = 0; i < lineItemDTOList.size(); i++) {
				DisputeReasonValidationResponse obj = new DisputeReasonValidationResponse();
				obj.setId(lineItemDTOList.get(i).getId());
				obj.setLineNo(lineItemDTOList.get(i).getInvoiceLine());
				Boolean missingflag = true;
				LOGGER.debug("lineitemid: " + lineItemDTOList.get(i).getId());
				List<EventLogDTO> logDTOList = invoiceSettlementMapper.getLineitemEventLogList(invoiceId.toString(),
						Integer.toString(lineItemDTOList.get(i).getId()), 0, 0,
						InvSettleConstants.SASEARCH_LINEITEM_EVENTLOG_SORTBY_DEFAULT,
						InvSettleConstants.SORT_SEQ_DEFAULT, true);
				if (logDTOList != null && logDTOList.size() > 0) {
					for (int j = 0; j < logDTOList.size(); j++) {
						if (logDTOList.get(j).getDocType().equals("DISPUTE")) {
							missingflag = false;
							break;
						}
					}
				}
				if (missingflag == false) {
					obj.setDisputeMissingFlag(false);
				} else {
					obj.setDisputeMissingFlag(true);
				}
				list.add(obj);
			}
		}
		response.setLineItemList(list);
		return response;
	}

	public ListSignedCompanyCollectionResponse getSignedCompanyForTaxReporting() throws InsightApplicationException {

		ListSignedCompanyCollectionResponse response = new ListSignedCompanyCollectionResponse();

		List<RegisteredCompanyDTO> signedCompanyList = invoiceSettlementMapper.getSignedCompanyForTaxReporting();

		response.setSignedCompanyList(signedCompanyList);

		return response;
	}

	public RefVatCodeListResponse getRefVatCodeList(Integer limit, Integer offset, String sortBy, String sortSequence,
			Boolean allData) throws InsightApplicationException {

		List<RefVatCodeDTO> refVatCodeDTOList = invoiceSettlementMapper.getRefVatCodeList(limit, offset, sortBy,
				sortSequence, allData);

		List<RefVatCodeResponse> refVatCodeList = new ArrayList<RefVatCodeResponse>();

		for (RefVatCodeDTO refVatCodeDTO : refVatCodeDTOList) {
			RefVatCodeResponse refVatCodeResponse = new RefVatCodeResponse();

			refVatCodeResponse.setId(refVatCodeDTO.getId());
			refVatCodeResponse.setTaxCode(refVatCodeDTO.getTaxCode());
			refVatCodeResponse.setEnglishName(refVatCodeDTO.getEnglishName());
			refVatCodeResponse.setFrenchName(refVatCodeDTO.getFrenchName());
			refVatCodeResponse.setComment(refVatCodeDTO.getComment());
			refVatCodeResponse.setCategory(refVatCodeDTO.getCategory());
			refVatCodeResponse.setEffectiveFrom(refVatCodeDTO.getEffectiveFrom());
			refVatCodeResponse.setEffectiveTo(refVatCodeDTO.getEffectiveTo());
			refVatCodeResponse.setRate(refVatCodeDTO.getRate());
			refVatCodeResponse.setReverseRate(refVatCodeDTO.getReverseRate());
			refVatCodeResponse.setNonDeductRate(refVatCodeDTO.getNonDeductRate());
			refVatCodeResponse.setTaxAccount(refVatCodeDTO.getTaxAccount());
			refVatCodeResponse.setReverseTaxAccount(refVatCodeDTO.getReverseTaxAccount());
			refVatCodeResponse.setNonDeductAccount(refVatCodeDTO.getNonDeductAccount());
			refVatCodeResponse.setChargeType(refVatCodeDTO.getChargeType());
			refVatCodeResponse.setVatCorrection(refVatCodeDTO.getVatCorrection());
			refVatCodeResponse.setSignedCo(refVatCodeDTO.getSignedCo());
			refVatCodeResponse.setAliasTaxCode(refVatCodeDTO.getAliasTaxCode());

			refVatCodeList.add(refVatCodeResponse);
		}

		RefVatCodeListResponse response = new RefVatCodeListResponse();
		response.setRefVatCodeList(refVatCodeList);

		return response;
	}

	@Override
	public InvoiceLineItemRevisedResponse newInvoiceLineItem(InvoiceLineItemRevisedRequest req, String username)
			throws InsightApplicationException {
		// TODO Auto-generated method stub

		InvoiceLineItemRevisedResponse response = new InvoiceLineItemRevisedResponse();
		BigDecimal invoiceAmt;
		invoiceAmt = req.getInvoiceAmt();
		Integer newInvoiceLineId;
		String prRequester = "";
		Integer taxFlag = 0;
		List<String> userGroupIds = invoiceSettlementMapper.getGroupIDList(username);

		LOGGER.debug("userGroupIds.contains" + userGroupIds.contains("ISC"));
		if (!(  (userGroupIds.contains("ISC")))) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		Map<String, Object> itemMap = new HashMap<String, Object>();

		itemMap.put("invoiceId", req.getInvoiceId());
		itemMap.put("invoiceLine", req.getInvoiceLineNumber());
		itemMap.put("description", req.getDescription());
		itemMap.put("periodFrom", req.getPeriodFrom());
		itemMap.put("periodTo", req.getPeriodTo());
		itemMap.put("chargeQty", req.getChargeQty());
		itemMap.put("vendorRef", req.getVendorRef());
		itemMap.put("poNum", req.getPoNum());
		itemMap.put("invoiceAmt", invoiceAmt);
		itemMap.put("disputeAmt", req.getDisputeAmt());
		itemMap.put("nettingFlag", req.getPaymentFlag());
		if (req.getTaxFlag() != null) {
			taxFlag = req.getTaxFlag();
		}
		itemMap.put("taxFlag", taxFlag);

		String glCode;
		Integer signedCo = invoiceSettlementMapper.getSignedCoByInoiceID(req.getInvoiceId());

		if (req.getGlCode() == null || "".equals(req.getGlCode())) {
			if (signedCo != null) {
				String descTaxFlagSignCo = invoiceSettlementMapper.getGLCodeByTaxFlagSignCo(taxFlag, signedCo);
				if (descTaxFlagSignCo != null && !"".equals(descTaxFlagSignCo)  ) {
					glCode = descTaxFlagSignCo;
				} else {
					String descTaxFlag = invoiceSettlementMapper.getGLCodeByTaxFlag(taxFlag);
					glCode = descTaxFlag;
				}
			} else {
				String descTaxFlag = invoiceSettlementMapper.getGLCodeByTaxFlag(taxFlag);
				glCode = descTaxFlag;
			}

		} else {
			glCode = req.getGlCode();
		}

		itemMap.put("glCode", glCode);
		itemMap.put("taxCode", req.getTaxCode());
		itemMap.put("taxAmt", req.getItemTaxAmt());

		String recordType = null;
		if (invoiceAmt != null) {
			if (invoiceAmt.compareTo(new BigDecimal(0)) < 0) {
				recordType = "CN";
			} else if (invoiceAmt.compareTo(new BigDecimal(0)) >= 0) {
				recordType = "Charge";
			}
		}
		itemMap.put("recordType", recordType);
		itemMap.put("lineStatus", "");

		if (req.getPrRequester() != null) {
			prRequester = req.getPrRequester();
		}
		itemMap.put("prRequester", prRequester);
		itemMap.put("lastUpdateUser", username);
		itemMap.put("currentStep", 1);
		itemMap.put("createUser", username);

		invoiceSettlementMapper.insertInvoiceLineRevised(itemMap);

		newInvoiceLineId = Integer.valueOf(String.valueOf(itemMap.get("returnedId")));
		response.setLineItemId(newInvoiceLineId);

		if (req.getInvoiceLineNumber() != null) {
			List<Integer> invoiceIds = invoiceSettlementMapper.getInvoiceLineSameInvoiceID(req.getInvoiceId(),
					req.getInvoiceLineNumber(), newInvoiceLineId);
			LOGGER.debug("get into invoice line number");
			if (invoiceIds != null && invoiceIds.size() > 0) {
				invoiceSettlementMapper.updateTblISInvLineID(invoiceIds);
			}
//			else {
//				invoiceSettlementMapper.updateNewInvoiceLine(1, newInvoiceLineId);
//			}
		} else {
			List<Integer> invoiceLines = invoiceSettlementMapper.getInvoiceLines(req.getInvoiceId());
			if (invoiceLines != null && invoiceLines.size() > 0) {
				Integer newInvoiceLineVal = invoiceLines.get(0);
				invoiceSettlementMapper.updateNewInvoiceLine(newInvoiceLineVal, newInvoiceLineId);
			} else {
				invoiceSettlementMapper.updateNewInvoiceLine(1, newInvoiceLineId);
			}
		}

		return response;
	}

	@Override
	public void updateInvoiceLineItemRevised(UpdateInvoiceLineItemRevisedRequest req, String username,
			Integer lineItemId) throws InsightApplicationException {
		// TODO Auto-generated method stub
		BigDecimal invoiceAmt;
		invoiceAmt = req.getInvoiceAmt();
		String prRequester = "";
		Integer taxFlag = 0;
		Integer invoiceId;
		Integer currentStep;

		TblISInvLineInfoByIDDTO lineInfo = invoiceSettlementMapper.getTblInvLineInfoByLineId(lineItemId);
		currentStep = lineInfo.getCurrentStep();
		invoiceId = lineInfo.getInvoiceId();

		List<String> userGroupIds = invoiceSettlementMapper.getGroupIDList(username);
		LOGGER.debug("userGroupIds.contains" + userGroupIds.contains("ISC"));
		if (!( (userGroupIds.contains("ISC")) && currentStep == 1)) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		Map<String, Object> itemMap = new HashMap<String, Object>();

		itemMap.put("lineItemId", lineItemId);
		itemMap.put("invoiceLine", req.getInvoiceLineNumber());
		itemMap.put("description", req.getDescription());
		itemMap.put("periodFrom", req.getPeriodFrom());
		itemMap.put("periodTo", req.getPeriodTo());
		itemMap.put("chargeQty", req.getChargeQty());
		itemMap.put("vendorRef", req.getVendorRef());
		itemMap.put("poNum", req.getPoNum());
		itemMap.put("invoiceAmt", invoiceAmt);
		itemMap.put("disputeAmt", req.getDisputeAmt());
		itemMap.put("nettingFlag", req.getPaymentFlag());
		if (req.getTaxFlag() != null) {
			taxFlag = req.getTaxFlag();
		}
		itemMap.put("taxFlag", taxFlag);
		itemMap.put("glCode", req.getGlCode());
		itemMap.put("taxCode", req.getTaxCode());
		itemMap.put("taxAmt", req.getItemTaxAmt());

		String recordType = null;
		if (invoiceAmt != null) {
			if (invoiceAmt.compareTo(new BigDecimal(0)) < 0) {
				recordType = "CN";
			} else if (invoiceAmt.compareTo(new BigDecimal(0)) >= 0) {
				recordType = "Charge";
			}
		}

		itemMap.put("recordType", recordType);
		// itemMap.put("lineStatus", "");

		if (req.getPrRequester() != null) {
			prRequester = req.getPrRequester();
		}
		itemMap.put("prRequester", prRequester);
		itemMap.put("lastUpdateUser", username);
		// itemMap.put("currentStep",1);

		invoiceSettlementMapper.updateTblInvLineItemRevised(itemMap);
		updateInvoiceRevised(lineInfo.getInvoiceId(), "", lineItemId.toString(), "", username);
	}

	public RegisterNewInvoiceResponse registerNewInvoice(String username, InvHeaderDTO dto)
			throws InsightApplicationException {

		Integer newInvoiceId = null;

		// 1.Insert data into table tblIsInvoice
		Map<String, Object> insertInvoiceHeaderMapper = new HashMap<String, Object>();
		insertInvoiceHeaderMapper.put("signedCompanyId", dto.getSignedCompany().getId());
		insertInvoiceHeaderMapper.put("vendorCode", dto.getVendorCode());
		if (dto.getInvoiceNumber() != null) {
			insertInvoiceHeaderMapper.put("invoiceNum", dto.getInvoiceNumber().trim());
			insertInvoiceHeaderMapper.put("normalizedInvoiceNum",
					dto.getInvoiceNumber().replaceAll("/[^A-Za-z0-9]/", ""));
		} else {
			insertInvoiceHeaderMapper.put("invoiceNum", "");
			insertInvoiceHeaderMapper.put("normalizedInvoiceNum", "");
		}
		insertInvoiceHeaderMapper.put("receiveDate", dto.getReceiveDate());
		insertInvoiceHeaderMapper.put("invoiceDate", dto.getInvoiceDate());
		insertInvoiceHeaderMapper.put("paymentDueDate", dto.getPaymentDueDate());
		insertInvoiceHeaderMapper.put("currency", dto.getCurrency());
		insertInvoiceHeaderMapper.put("invoiceAmount", dto.getInvoiceAmount());
		if (dto.getSignedCompany().getId() == null || dto.getSignedCompany().getId().equals("0")) {
			insertInvoiceHeaderMapper.put("otherSignedCompany", dto.getSignedCompany().getName());
		} else {
			insertInvoiceHeaderMapper.put("otherSignedCompany", null);
		}
		insertInvoiceHeaderMapper.put("payToCode", dto.getPayToCode());
		insertInvoiceHeaderMapper.put("paymentCode", dto.getPaymentCode());
		insertInvoiceHeaderMapper.put("nettingFlag", nullToEmptyString(dto.getPaymentFlag()));
		insertInvoiceHeaderMapper.put("lastUpdateUser", username);
		insertInvoiceHeaderMapper.put("createUser", username);
		insertInvoiceHeaderMapper.put("username", username);

		invoiceSettlementMapper.insertInvoiceHeader(insertInvoiceHeaderMapper);
		newInvoiceId = Integer.valueOf(String.valueOf(insertInvoiceHeaderMapper.get("returnedId")));

		// 2.Insert data into table tblPCTActFlow
		List<CreateInvoiceGetGenericCodeDTO> flowDTO = invoiceSettlementMapper.getGenericCodeForInsertPCActFlow();

		/*
		 * cn_verifier - Verified_3 functional_verifier - Verified_4
		 * payment_processor - Verified_10 voucher_processor - Verified_11
		 */

		for (int i = 0; i < flowDTO.size(); i++) {

			CreateInvoiceGetGenericCodeDTO getGenericCodeDto = flowDTO.get(i);
			Map<String, Object> insertInvoiceHeaderPCActFlowMapper = new HashMap<String, Object>();
			insertInvoiceHeaderPCActFlowMapper.put("newInvoiceId", newInvoiceId);
			insertInvoiceHeaderPCActFlowMapper.put("sequence", getGenericCodeDto.getSequence());
			// Role field of table tblPCTActFlow can not be null(error
			// occurred)
			insertInvoiceHeaderPCActFlowMapper.put("roleName", nullToEmptyString(getGenericCodeDto.getRoleName()));
			insertInvoiceHeaderPCActFlowMapper.put("status", nullToEmptyString(getGenericCodeDto.getStatus()));
			if (i == 0) {
				insertInvoiceHeaderPCActFlowMapper.put("username", username);
			} else {
				if (getGenericCodeDto.getSequence() == 3) {
					insertInvoiceHeaderPCActFlowMapper.put("username", nullToEmptyString(dto.getCnVerifier()));
				} else if (getGenericCodeDto.getSequence() == 4) {
					insertInvoiceHeaderPCActFlowMapper.put("username", nullToEmptyString(dto.getFunctionalVerifier()));
				} else if (getGenericCodeDto.getSequence() == 10) {
					insertInvoiceHeaderPCActFlowMapper.put("username", nullToEmptyString(dto.getPaymentProcessor()));
				} else if (getGenericCodeDto.getSequence() == 11) {
					insertInvoiceHeaderPCActFlowMapper.put("username", nullToEmptyString(dto.getVoucherProcessor()));
				} else {
					insertInvoiceHeaderPCActFlowMapper.put("username", "");
				}
			}
			invoiceSettlementMapper.insertInvoiceHeaderPCActFlow(insertInvoiceHeaderPCActFlowMapper);
		}

		RegisterNewInvoiceResponse response = new RegisterNewInvoiceResponse();

		response.setInvoiceId(newInvoiceId);

		return response;
	}

	public void updateInvoiceHeader(String username, InvHeaderDTO dto) throws InsightApplicationException {
		// 1. get userrole codevalue and current step to determine the updated
		// fields
		List<String> codeValueList = new ArrayList<String>();
		codeValueList = invoiceSettlementMapper.selectLoginUserCodeValue(username);
		InvoiceHeaderDTO headerDto = invoiceSettlementMapper.findInvoiceHeader(dto.getInvoiceId());
		if (headerDto == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0519", null, null));
		}
		Integer currentStep = invoiceSettlementMapper.findInvoiceHeader(dto.getInvoiceId()).getInvcurrentstep();

		Map<Object, Object> updateInvoiceHeaderMapper = new HashMap<Object, Object>();

		updateInvoiceHeaderMapper.put("codeValueList", codeValueList);
		updateInvoiceHeaderMapper.put("currentStep", currentStep);

		updateInvoiceHeaderMapper.put("signedCompanyId", dto.getSignedCompany().getId());
		updateInvoiceHeaderMapper.put("vendorCode", dto.getVendorCode());
		if (dto.getInvoiceNumber() != null) {
			updateInvoiceHeaderMapper.put("invoiceNum", dto.getInvoiceNumber().trim());
			updateInvoiceHeaderMapper.put("normalizedInviceNum",
					dto.getInvoiceNumber().replaceAll("/[^A-Za-z0-9]/", ""));
		} else {
			updateInvoiceHeaderMapper.put("invoiceNum", "");
			updateInvoiceHeaderMapper.put("normalizedInviceNum", "");
		}
		updateInvoiceHeaderMapper.put("receiveDate", dto.getReceiveDate());
		updateInvoiceHeaderMapper.put("invoiceDate", dto.getInvoiceDate());
		updateInvoiceHeaderMapper.put("paymentDueDate", dto.getPaymentDueDate());
		updateInvoiceHeaderMapper.put("currency", dto.getCurrency());
		updateInvoiceHeaderMapper.put("invoiceAmount", dto.getInvoiceAmount());
		if (dto.getSignedCompany().getId() == null || dto.getSignedCompany().getId().equals("0")) {
			updateInvoiceHeaderMapper.put("otherSignedCompany", dto.getSignedCompany().getName());
		} else {
			updateInvoiceHeaderMapper.put("otherSignedCompany", null);
		}
		updateInvoiceHeaderMapper.put("payToCode", dto.getPayToCode());
		updateInvoiceHeaderMapper.put("paymentCode", dto.getPaymentCode());
		updateInvoiceHeaderMapper.put("nettingFlag", nullToEmptyString(dto.getPaymentFlag()));
		updateInvoiceHeaderMapper.put("username", username);
		updateInvoiceHeaderMapper.put("invoiceId", dto.getInvoiceId());

		if ((codeValueList.contains("ISC") && currentStep == 1) || (codeValueList.contains("ISC") && currentStep == 4)
				|| (codeValueList.contains("ISPP") && currentStep == 10)
				|| (codeValueList.contains("ISV") && currentStep == 4)
				|| (codeValueList.contains("ISVC") && currentStep == 3)
				|| (codeValueList.contains("ISVP") && currentStep == 11)) {
			// 2. update invoice header
			invoiceSettlementMapper.updateInvoiceHeaderWithDifferenctRole(updateInvoiceHeaderMapper);

			// 3. update action flow
			if (codeValueList.contains("ISC") && currentStep == 1) {
				invoiceSettlementMapper.updateActFlow(dto.getCnVerifier(), dto.getInvoiceId(), 3); // CN
																									// Verifier
				invoiceSettlementMapper.updateActFlow(dto.getFunctionalVerifier(), dto.getInvoiceId(), 4); // Functional
																											// Verifier
				invoiceSettlementMapper.updateActFlow(dto.getPaymentProcessor(), dto.getInvoiceId(), 10); // Payment
																											// Processor
				invoiceSettlementMapper.updateActFlow(dto.getVoucherProcessor(), dto.getInvoiceId(), 11); // Voucher
																											// Processor
				invoiceSettlementMapper.updateActFlow(dto.getPaymentProcessor(), dto.getInvoiceId(), 12); // Payment
																											// Processor
			} else if (codeValueList.contains("ISV") && currentStep == 4) {
				invoiceSettlementMapper.updateActFlow(dto.getFunctionalVerifier(), dto.getInvoiceId(), 4); // Functional
																											// Verifier
			} else if (codeValueList.contains("ISVC") && currentStep == 3) {
				invoiceSettlementMapper.updateActFlow(dto.getCnVerifier(), dto.getInvoiceId(), 3); // CN
																									// Verifier
			} else if (codeValueList.contains("ISPP") && currentStep == 10) {
				invoiceSettlementMapper.updateActFlow(dto.getPaymentProcessor(), dto.getInvoiceId(), 10); // Payment
																											// Processor
				invoiceSettlementMapper.updateActFlow(dto.getPaymentProcessor(), dto.getInvoiceId(), 12); // need
																											// update
																											// 12?
			} else if (codeValueList.contains("ISVP") && currentStep == 11) {
				invoiceSettlementMapper.updateActFlow(dto.getVoucherProcessor(), dto.getInvoiceId(), 11); // Voucher
																											// Processor
			}
		}

	}

	public void validateInvoiceHeader(InvHeaderDTO dto) throws InsightApplicationException {
		Date today = new Date();
		// System.out.println("today: " + today);
		// System.out.println("dto.getReceiveDate(): " + dto.getReceiveDate());

		if (dto.getReceiveDate() != null) {
			if (dto.getReceiveDate().after(today)) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0526", null, null));
			}
		}
		if (dto.getInvoiceDate() != null) {
			if (dto.getInvoiceDate().after(today)) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0527", null, null));
			}
		}
		if (dto.getPaymentDueDate() != null) {
			if (dto.getPaymentDueDate().before(dto.getInvoiceDate())) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0528", null, null));
			}
		}
		if (dto.getCurrency() != null) {
			if (!getCurrencyList().contains(dto.getCurrency())) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0529", null, null));
			}

		}
		if (dto.getSignedCompany() != null) {
			if (dto.getSignedCompany().getId() != null && dto.getSignedCompany().getName() != null) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0530", null, null));
			}
		}
		if (dto.getPaymentFlag() != null) {
			if (!dto.getPaymentFlag().equals("NO") && !dto.getPaymentFlag().equals("YES")
					&& !dto.getPaymentFlag().equals("LOCAL")) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0531", null, null));
			}
		}
		if (dto.getCnVerifier() != null) {
			List<String> cnVerifierList = invoiceSettlementMapper
					.getActionUserList(InvSettleConstants.USER_ROLE_CNVERIFIER);
			if (!cnVerifierList.contains(dto.getCnVerifier())) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0532", null, null));
			}
		}
		if (dto.getFunctionalVerifier() != null) {
			List<String> functionalVerifierList = invoiceSettlementMapper
					.getActionUserList(InvSettleConstants.USER_ROLE_FUNCTIONALVERIFIER);
			if (!functionalVerifierList.contains(dto.getFunctionalVerifier())) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0533", null, null));
			}
		}
		if (dto.getPaymentProcessor() != null) {
			List<String> paymentProcessorList = invoiceSettlementMapper
					.getActionUserList(InvSettleConstants.USER_ROLE_PAYMENTPROCESSOR);
			if (!paymentProcessorList.contains(dto.getPaymentProcessor())) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0534", null, null));
			}
		}
		if (dto.getVoucherProcessor() != null) {
			List<String> voucherProcessorList = invoiceSettlementMapper
					.getActionUserList(InvSettleConstants.USER_ROLE_VOUCHERPROCESSOR);
			if (!voucherProcessorList.contains(dto.getVoucherProcessor())) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0545", null, null));
			}
		}
	}

	private List<String> getCurrencyList() {
		// TODO Auto-generated method stub
		List<CurrencyDTO> currencyDto = invoiceSettlementMapper.getCurrency();
		List<String> currencyList = new ArrayList<String>();
		for (CurrencyDTO currency : currencyDto) {
			currencyList.add(currency.getCodeValue());
		}
		return currencyList;
	}

	public CreatorListResponse getCreatorList(Integer invoiceId, String username, String loginName)
			throws InsightApplicationException {

		CreatorListResponse response = new CreatorListResponse();
		response.setCreators(
				getDifferentRoleList(invoiceId, username, InvSettleConstants.USER_ROLE_CREATOR, loginName));
		return response;
	}

	public FunctionalVerifierListResponse getFunctionalVerifierList(Integer invoiceId, String username,
			String loginName) throws InsightApplicationException {

		FunctionalVerifierListResponse response = new FunctionalVerifierListResponse();
		response.setFunctionalVerifiers(
				getDifferentRoleList(invoiceId, username, InvSettleConstants.USER_ROLE_FUNCTIONALVERIFIER, loginName));
		return response;
	}

	public CreditNoteVerifierListResponse getCreditNoteVerifierList(Integer invoiceId, String username,
			String loginName) throws InsightApplicationException {

		CreditNoteVerifierListResponse response = new CreditNoteVerifierListResponse();
		response.setCreditNoteVerifiers(
				getDifferentRoleList(invoiceId, username, InvSettleConstants.USER_ROLE_CNVERIFIER, loginName));
		return response;
	}

	public PaymentProcessorListResponse getPaymentProcessorList(Integer invoiceId, String username, String loginName)
			throws InsightApplicationException {

		PaymentProcessorListResponse response = new PaymentProcessorListResponse();
		response.setPaymentProcessors(
				getDifferentRoleList(invoiceId, username, InvSettleConstants.USER_ROLE_PAYMENTPROCESSOR, loginName));
		return response;
	}

	public VoucherProcessorListResponse getVoucherProcessorList(Integer invoiceId, String username, String loginName)
			throws InsightApplicationException {

		VoucherProcessorListResponse response = new VoucherProcessorListResponse();
		response.setVoucherProcessors(
				getDifferentRoleList(invoiceId, username, InvSettleConstants.USER_ROLE_VOUCHERPROCESSOR, loginName));
		return response;
	}

	public CreatorListResponse getHistoricalCreatorList(Integer invoiceId, String username)
			throws InsightApplicationException {

		CreatorListResponse response = new CreatorListResponse();
		response.setCreators(convertUserCommonDtoToResponse(
				invoiceSettlementMapper.getDifferentRoleFullList(InvSettleConstants.USER_ROLE_CREATOR)));
		return response;
	}

	public FunctionalVerifierListResponse getHistoricalFunctionalVerifierList(Integer invoiceId, String username)
			throws InsightApplicationException {

		FunctionalVerifierListResponse response = new FunctionalVerifierListResponse();
		response.setFunctionalVerifiers(convertUserCommonDtoToResponse(
				invoiceSettlementMapper.getDifferentRoleFullList(InvSettleConstants.USER_ROLE_FUNCTIONALVERIFIER)));
		return response;
	}

	public CreditNoteVerifierListResponse getHistoricalCreditNoteVerifierList(Integer invoiceId, String username)
			throws InsightApplicationException {

		CreditNoteVerifierListResponse response = new CreditNoteVerifierListResponse();
		response.setCreditNoteVerifiers(convertUserCommonDtoToResponse(
				invoiceSettlementMapper.getDifferentRoleFullList(InvSettleConstants.USER_ROLE_CNVERIFIER)));
		return response;
	}

	public PaymentProcessorListResponse getHistoricalPaymentProcessorList(Integer invoiceId, String username)
			throws InsightApplicationException {

		PaymentProcessorListResponse response = new PaymentProcessorListResponse();
		response.setPaymentProcessors(convertUserCommonDtoToResponse(
				invoiceSettlementMapper.getDifferentRoleFullList(InvSettleConstants.USER_ROLE_PAYMENTPROCESSOR)));
		return response;
	}

	public VoucherProcessorListResponse getHistoricalVoucherProcessorList(Integer invoiceId, String username)
			throws InsightApplicationException {

		VoucherProcessorListResponse response = new VoucherProcessorListResponse();
		response.setVoucherProcessors(convertUserCommonDtoToResponse(
				invoiceSettlementMapper.getDifferentRoleFullList(InvSettleConstants.USER_ROLE_VOUCHERPROCESSOR)));
		return response;
	}

	private List<UserCommonResponse> convertUserCommonDtoToResponse(List<UserCommonDTO> userListDto) {
		// TODO Auto-generated method stub
		List<UserCommonResponse> userListResponse = new ArrayList<UserCommonResponse>();
		for (int i = 0; i < userListDto.size(); i++) {
			UserCommonResponse user = new UserCommonResponse();
			user.setLoginName(userListDto.get(i).getLoginName());
			user.setFirstName(userListDto.get(i).getStaffNameFirst());
			user.setLastName(userListDto.get(i).getStaffNameLast());
			user.setNickName(userListDto.get(i).getStaffNickname());
			userListResponse.add(user);
		}
		return userListResponse;
	}

	private List<UserCommonResponse> getDifferentRoleList(Integer invoiceId, String username, String roleDesc,
			String loginName) throws InsightApplicationException {
		// TODO Auto-generated method stub
		ForTblPCActFlowDTO dataList = invoiceSettlementMapper.getVerifyDataList(roleDesc).get(0);
		String ISCLoginName = findISCLoginName(invoiceId, username);
		List<UserCommonDTO> userListDto = new ArrayList<UserCommonDTO>();
		userListDto = invoiceSettlementMapper.userDataList(dataList.getRole(), ISCLoginName, loginName);
		return convertUserCommonDtoToResponse(userListDto);
	}

	private String findISCLoginName(Integer invoiceId, String username) throws InsightApplicationException {
		// TODO Auto-generated method stub
		if (invoiceId != null && invoiceId > 0) {
			String user = invoiceSettlementMapper.getISCLoginName(invoiceId);
			if (user != null) {
				return user;
			} else {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						"no ISCLoginName on this invoice id");
			}
		} else {
			return username;
		}
	}

	public LinkCostItemResponse linkCostItemToLineItem(LinkCostItemDTO dto, String username)
			throws InsightApplicationException {

		LinkCostItemResponse response = new LinkCostItemResponse();
		List<CostItemMatchingResponse> costItemMatchingList = new ArrayList<CostItemMatchingResponse>();
		TblISInvLineDTO lineItemDetail = invoiceSettlementMapper.getLineItemDetailByLineItemId(dto.getLineItemId());
		InvoiceHeaderDetailDTO invoiceHeaderDetail = invoiceSettlementMapper
				.getInvoiceHeaderByLineItemId(dto.getLineItemId());
      
		if (lineItemDetail == null || invoiceHeaderDetail == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0511", null, null));
		}
		
		// get currentstep, role, recordtype, signedcomp of lineitem
		Integer currentStep = lineItemDetail.getCurrentstep();
		List<String> codeValueList = new ArrayList<String>();
		codeValueList = invoiceSettlementMapper.selectLoginUserCodeValue(username); // role
		String recordType = lineItemDetail.getRecordtype();
		Integer signedComp = invoiceHeaderDetail.getSignedCo();
		Date periodFrom = lineItemDetail.getPeriodfrom();
		Date periodTo = lineItemDetail.getPeriodto();
        BigDecimal periodQuantity = calculateQuantityByPeriod(periodFrom, periodTo);
		System.out.println("periodFrom2 " + lineItemDetail.getPeriodfrom());
		System.out.println("periodTo2 " + lineItemDetail.getPeriodto());
		System.out.println("periodQuantity " + periodQuantity);

		// System.out.println("currentStep: " + currentStep);
		// System.out.println("codeValueList: " + codeValueList);
		// System.out.println("recordType: " + recordType);
		//
		if ((codeValueList.contains("ISC") && currentStep == 1)
				|| (codeValueList.contains("ISV") && currentStep == 4)) {
			if (dto.getCostItemList() != null) {

				if (recordType.equals("Charge")) {
					// for charge item
					List<Integer> sidList = new ArrayList<Integer>();
					for (int i = 0; i < dto.getCostItemList().size(); i++) {
						sidList.add(dto.getCostItemList().get(i).getCostItemId());
					}

					List<CostItemInfoDTO> ciDTOList = invoiceSettlementMapper.getCostItemInfo(sidList);
					if (ciDTOList != null && ciDTOList.size() > 0) {
						for (CostItemInfoDTO costitem : ciDTOList) {
							CostItemMatchingResponse costItemMatching = new CostItemMatchingResponse();

							BigDecimal quantity = InvSettlementUtil.bigdecimalNullToZero(invoiceSettlementMapper.getSumQuantity(costitem.getCostItemID()));
							BigDecimal maxQty = InvSettlementUtil.bigdecimalNullToZero(costitem.getReQuantity()).subtract(quantity);
							BigDecimal paAmount = new BigDecimal(0.0000);

							if (maxQty.compareTo(periodQuantity) > 0 && (periodQuantity.compareTo(BigDecimal.ZERO) != 0)) {
								
								paAmount = InvSettlementUtil.bigdecimalNullToZero(costitem.getOrUnitPrice()).multiply(periodQuantity);

							}
									
							MatchCIDTO matchCiDto = new MatchCIDTO();
							matchCiDto.setInvLineId(dto.getLineItemId());
							matchCiDto.setCostItemId(costitem.getCostItemID());
							matchCiDto.setQuantity(periodQuantity);
							matchCiDto.setAmount(paAmount);
							if (costitem.getGlCode() != null) {
								matchCiDto.setGlCode(costitem.getGlCode());

							} else {
								// set default GL code
								String defaultGlCode = invoiceSettlementMapper.getDefaultGlCode(signedComp);
								LOGGER.debug("Default GL Code : " + defaultGlCode);
								matchCiDto.setGlCode(defaultGlCode);
							}
							matchCiDto.setVoucherId(0);
							// no voucherline, orginvid, orginvlineid for charge
							// item
							matchCiDto.setCreateUser(username);
							matchCiDto.setLastUpdUser(username);
							if (duplicateCheckForInsertMatchCI("Charge", costitem.getCostItemID(), dto.getLineItemId(),
									null) == true) {
								invoiceSettlementMapper.insertMatchCostItemRevised(matchCiDto);
								costItemMatching.setCostItemMatchingId(matchCiDto.getId());
								// insert tblISMatchReceipt when matchci exist??
								List<CostItemReceivingInfoDTO> ciReceivingInfoDTOList = invoiceSettlementMapper
										.getCostItemReceivingInfo(costitem.getCostItemID());
								if (ciReceivingInfoDTOList != null && ciReceivingInfoDTOList.size() > 0) {
									for (CostItemReceivingInfoDTO receDto : ciReceivingInfoDTOList) {
										MatchReceiptDTO matchReceiptDto = new MatchReceiptDTO();
										matchReceiptDto.setCiMatchId(matchCiDto.getId());
										matchReceiptDto.setReceiptId(receDto.getReceiptId());
										matchReceiptDto.setMatchQty(new BigDecimal(0.0000));
										matchReceiptDto.setCreateUser(username);
										matchReceiptDto.setLastUpdUser(username);
										invoiceSettlementMapper.insertMatchReceiptRevised(matchReceiptDto);
										// System.out.println("matchReceiptDto
										// gen id : " +
										// matchReceiptDto.getId());
									}
								}
							}
							costItemMatching.setCostItemID(costitem.getCostItemID());
							costItemMatchingList.add(costItemMatching);
						}
					}
				} else if (recordType.equals("CN")) {
					// for credit note
					// List<Integer> sidList = new ArrayList<Integer>();
					// for(int i=0; i< dto.getCostItemList().size(); i++){
					// sidList.add(dto.getCostItemList().get(i).getId());
					// }

					List<Integer> offsetLineId = new ArrayList<Integer>();
					List<Integer> creditBackOIS = new ArrayList<Integer>();
					List<Integer> creditBackCIID = new ArrayList<Integer>();

					// for (int i = 0; i < sidList.size(); i++) {
					// int pos = sidList.get(i).indexOf(':');
					// int pos2 = sidList.get(i).indexOf('-');
					// if (pos > 0) {
					// offsetLineId.add(sidList.get(i).substring(pos + 1));
					// } else if (pos2 > 0) {
					// creditBackOIS.add(sidList.get(i).substring(0, pos2));
					// creditBackCIID.add(sidList.get(i).substring(pos2 + 1));
					// }
					// }
					// System.out.println("offsetLineId: " + offsetLineId);
					// System.out.println("creditBackOIS: " + creditBackOIS);
					// System.out.println("creditBackCIID: " + creditBackCIID);
					//
					if (dto.getCostItemList() != null && dto.getCostItemList().size() > 0) {
						for (SelectedIdDTO selectIdDto : dto.getCostItemList()) {
							if (selectIdDto.getType().equals("Offset")) {
								offsetLineId.add(selectIdDto.getCostItemId());
							} else if (selectIdDto.getType().equals("Refund")) {
								creditBackOIS.add(selectIdDto.getInvoiceId());
								creditBackCIID.add(selectIdDto.getCostItemId());
							}
						}
					}

					List<CNOriginalInvoiceInfoDTO> vCNchLineData = new ArrayList<CNOriginalInvoiceInfoDTO>();

					if (offsetLineId.size() > 0) {// offset
						for (int i = 0; i < offsetLineId.size(); i++) {
							Double invLineWithHoldAmount = getInvLineWithholdAmount(offsetLineId.get(i));
							LOGGER.debug("invLineWithHoldAmount: " + invLineWithHoldAmount);
							if (invLineWithHoldAmount > 0) {
								String glCode = getInvLineGLCode(dto.getLineItemId(), signedComp);
								LOGGER.debug("cnoffset glCode: " + glCode);

								List<CNOriginalInvoiceInfoDTO> CNoffsetList = new ArrayList<CNOriginalInvoiceInfoDTO>();
								CNoffsetList = invoiceSettlementMapper.getCNOffsetList(dto.getLineItemId(),
										invLineWithHoldAmount, glCode, offsetLineId.get(i));

								for (CNOriginalInvoiceInfoDTO CNoffset : CNoffsetList) {
									CostItemMatchingResponse costItemMatching = new CostItemMatchingResponse();
									// insert tblMatchCI
									MatchCIDTO matchCiDto = new MatchCIDTO();
									matchCiDto.setInvLineId(dto.getLineItemId());
									matchCiDto.setCostItemId(CNoffset.getCostItemID());
									matchCiDto.setQuantity(new BigDecimal(0.0000));
									matchCiDto.setAmount(new BigDecimal(0.0000));
									matchCiDto.setGlCode(CNoffset.getGlCode());
									matchCiDto.setVoucherId(0);
									matchCiDto.setOriginalInvoiceID(CNoffset.getOriginalInvoiceID());
									matchCiDto.setCreateUser(username);
									matchCiDto.setLastUpdUser(username);
									if (CNoffset.getCostItemID() != null) {
										matchCiDto.setCostItemId(CNoffset.getCostItemID());
										matchCiDto.setOriginalInvLineID(null);
									} else {
										matchCiDto.setOriginalInvLineID(CNoffset.getOriginalInvLineID());
										matchCiDto.setCostItemId(new Integer(0));
									}
									if (duplicateCheckForInsertMatchCI("CN", CNoffset.getCostItemID(),
											dto.getLineItemId(), CNoffset.getOriginalInvoiceID()) == true) {
										invoiceSettlementMapper.insertMatchCreditNoteRevised(matchCiDto);
										costItemMatching.setCostItemMatchingId(matchCiDto.getId());
									}
									costItemMatching.setCostItemID(CNoffset.getCostItemID());
									costItemMatchingList.add(costItemMatching);
								}

							}
						}
					}

					if (creditBackOIS != null && creditBackOIS.size() > 0) { // refund
						List<CNOriginalInvoiceInfoDTO> CNCreditBackCostItemList = new ArrayList<CNOriginalInvoiceInfoDTO>();
						CNCreditBackCostItemList = invoiceSettlementMapper
								.getCNCreditBackCostItemList(dto.getLineItemId(), creditBackOIS, creditBackCIID);
						if (CNCreditBackCostItemList != null && CNCreditBackCostItemList.size() > 0) {

							for (CNOriginalInvoiceInfoDTO CNCreditBackCost : CNCreditBackCostItemList) {
								Integer costItemId = CNCreditBackCost.getCostItemID();
								Integer oInvLineId = CNCreditBackCost.getoInvLineID();
								Integer originalInvoiceId = CNCreditBackCost.getOriginalInvoiceID();

								CostItemMatchingResponse costItemMatching = new CostItemMatchingResponse();
								// insert tblMatchCI
								MatchCIDTO matchCiDto = new MatchCIDTO();
								matchCiDto.setInvLineId(dto.getLineItemId());
								matchCiDto.setCostItemId(CNCreditBackCost.getCostItemID());
								matchCiDto.setQuantity(new BigDecimal(0.0000));
								matchCiDto.setAmount(new BigDecimal(0.0000));
								matchCiDto.setGlCode(CNCreditBackCost.getGlCode());
								matchCiDto.setVoucherId(0);
								matchCiDto.setOriginalInvoiceID(CNCreditBackCost.getOriginalInvoiceID());
								matchCiDto.setCreateUser(username);
								matchCiDto.setLastUpdUser(username);
								if (CNCreditBackCost.getCostItemID() != null) {
									matchCiDto.setCostItemId(CNCreditBackCost.getCostItemID());
									matchCiDto.setOriginalInvLineID(null);
								} else {
									matchCiDto.setOriginalInvLineID(CNCreditBackCost.getoInvLineID());
									matchCiDto.setCostItemId(new Integer(0));
								}
								if (duplicateCheckForInsertMatchCI("CN", CNCreditBackCost.getCostItemID(),
										dto.getLineItemId(), CNCreditBackCost.getOriginalInvoiceID()) == true) {
									invoiceSettlementMapper.insertMatchCreditNoteRevised(matchCiDto);
									costItemMatching.setCostItemMatchingId(matchCiDto.getId());
									// only refund have receiving?
									List<CNOriginalInvoiceReceivingInfoDTO> CNmachLineList = new ArrayList<CNOriginalInvoiceReceivingInfoDTO>();
									CNmachLineList = invoiceSettlementMapper.getCNmachLineList(costItemId, oInvLineId,
											originalInvoiceId);
									if (CNmachLineList != null && CNmachLineList.size() > 0) {
										for (CNOriginalInvoiceReceivingInfoDTO receivingDto : CNmachLineList) {
											MatchReceiptDTO receiptDto = new MatchReceiptDTO();
											receiptDto.setCiMatchId(matchCiDto.getId());
											receiptDto.setReceiptId(receivingDto.getReceiptID());
											receiptDto.setMatchQty(new BigDecimal(0.0000));
											receiptDto.setCreateUser(username);
											receiptDto.setLastUpdUser(username);
											invoiceSettlementMapper.insertMatchReceiptRevised(receiptDto);
										}
									}
								}
								costItemMatching.setCostItemID(CNCreditBackCost.getCostItemID());
								costItemMatchingList.add(costItemMatching);
							}
						}
					}
				}
				// update invoice
				updateInvoiceRevised(lineItemDetail.getInvoiceid(), "", dto.getLineItemId().toString(), "", username);
			}
		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}
		response.setCostItemMatchingList(costItemMatchingList);
		return response;
	}

	private boolean duplicateCheckForInsertMatchCI(String recordType, Integer costItemId, Integer lineItemId,
			Integer orginalInvoiceId) {
		// TODO Auto-generated method stub
		List<Integer> lineItemList = new ArrayList<Integer>();
		lineItemList.add(lineItemId);
		List<CostItemDTO> matchCIListInDB = invoiceSettlementMapper.getMatchedCostItems(lineItemList, false, null, 0, 0,
				"py.ID", null, true);

		for (CostItemDTO matchCI : matchCIListInDB) {
			if (recordType == "Charge") {
				if (matchCI.getCostItemID().equals(costItemId)) {
					return false;
				}
			} else if (recordType == "CN") {
				if (matchCI.getCostItemID().equals(costItemId)
						&& matchCI.getOriginalInvoiceId().equals(orginalInvoiceId)) {
					return false;
				}
			}
		}
		return true;
	}

	public void unlinkCostItemToLineItem(Integer costItemMatchingId, String username)
			throws InsightApplicationException {
		// get lineitemid by matchci
		Integer lineItemId = invoiceSettlementMapper.getLineItemIdByMatchCI(costItemMatchingId);
		if (lineItemId == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0525", null, null));
		}
		// get currentstep, role of lineitem
		TblISInvLineDTO lineItemDetail = invoiceSettlementMapper.getLineItemDetailByLineItemId(lineItemId);
		Integer currentStep = lineItemDetail.getCurrentstep();
		List<String> codeValueList = new ArrayList<String>();
		codeValueList = invoiceSettlementMapper.selectLoginUserCodeValue(username); // role
		if ((codeValueList.contains("ISC") && currentStep == 1)
				|| (codeValueList.contains("ISV") && currentStep == 4)) {

			invoiceSettlementMapper.deleteMatchCIByMatchCIId(costItemMatchingId);
			invoiceSettlementMapper.deleteMatchReceiptByMatchCIId(costItemMatchingId);

			// update invoice
			updateInvoiceRevised(lineItemDetail.getInvoiceid(), "", lineItemId.toString(), "", username);
		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}
	}

	public void batchUpdateCostItem(BatchUpdateCostItemDTO dto, String username) throws InsightApplicationException {
		TblISInvLineDTO lineItemDetail = invoiceSettlementMapper.getLineItemDetailByLineItemId(dto.getLineItemId());

		if (lineItemDetail == null) {
			Object[] arguments = { dto.getLineItemId() };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0518", arguments, null));
		}

		// get currentstep, role, recordtype of lineitem
		Integer currentStep = lineItemDetail.getCurrentstep();
		List<String> codeValueList = new ArrayList<String>();
		codeValueList = invoiceSettlementMapper.selectLoginUserCodeValue(username); // role
		String recordType = lineItemDetail.getRecordtype();
		if ((recordType.equals("Charge") && ((codeValueList.contains("ISC") && currentStep == 1)
				|| (codeValueList.contains("ISV") && currentStep == 4)))
				|| ((recordType.equals("CN") && ((codeValueList.contains("ISC") && currentStep == 1)
						|| (codeValueList.contains("ISV") && currentStep == 3))))) {

			// update qty, amt in tblISMatchCI
			for (MatchedCostItemDTO costItem : dto.getCostItemList()) {
				MatchCIDTO matchCiDto = new MatchCIDTO();
				matchCiDto.setAmount(costItem.getAmount());
				matchCiDto.setQuantity(costItem.getQuantity());
				matchCiDto.setId(costItem.getCostItemMatchingId());
				matchCiDto.setLastUpdUser(username);
				invoiceSettlementMapper.batchUpdateMatchCostItem(matchCiDto);
				// update qty in tblISMatchReceipt
				for (MatchReceiptDTO rece : costItem.getReceivingList()) {
					MatchReceiptDTO matchCiRecipt = new MatchReceiptDTO();
					matchCiRecipt.setMatchQty(rece.getMatchQty());
					matchCiRecipt.setId(rece.getId());
					matchCiRecipt.setLastUpdUser(username);
					invoiceSettlementMapper.batchUpdateMatchReceipt(matchCiRecipt);
				}
			}
		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// update invoice
		updateInvoiceRevised(lineItemDetail.getInvoiceid(), "", dto.getLineItemId().toString(), "", username);
	}

	public UpdateInvoiceResponse updateInvoiceRevised(Integer invoiceId, String nextAction, String nextActionParm,
			String nextActionString, String username) throws InsightApplicationException {

		UpdateInvoiceResponse response = new UpdateInvoiceResponse();

		try {
			// update LineItem and related action
			UpdateInvoiceLineItemListResponse lineItemResponse = this.updateLineItemRevised(invoiceId, nextAction,
					nextActionParm, nextActionString, username);

			if (!lineItemResponse.getSendEmailResult()) {
				response.setSendEmailResult(false);
			}

		} catch (InsightApplicationException inAppEx) {
			LOGGER.error("Exception thrown when updating invoice", inAppEx);

		} catch (Exception ex) {
			LOGGER.error("Exception thrown when updating invoice", ex);
			throw new InsightApplicationException(messageSource.getMessage("IS.IS.E0513", null, null), ex);
		}

		response.setInvoiceId(invoiceId);
		return response;
	}

	public UpdateInvoiceLineItemListResponse updateLineItemRevised(Integer invoiceId, String nextAction,
			String nextActionParm, String nextActionString, String username) throws InsightApplicationException {

		UpdateInvoiceLineItemListResponse updateInvoiceLineItemListResponse = new UpdateInvoiceLineItemListResponse();
		List<UpdateInvoiceLineItemResponse> updateInvoiceLineItemResponse = new ArrayList<UpdateInvoiceLineItemResponse>();
		try {
			// line item List
			List<Integer> lineItemStep = new ArrayList<Integer>();

			List<InvoiceLineItemDTO> lineItemDtoList = invoiceSettlementMapper.getLineItem(invoiceId, null, null, null,
					null, "InvoiceLine", "ASC", 0, 0, true);
			if (lineItemDtoList != null && lineItemDtoList.size() > 0) {
				for (InvoiceLineItemDTO dto : lineItemDtoList) {
					lineItemStep.add(dto.getCurrentStep());
				}
			}

			// invoice detail
			String nextActionObjStep = "";
			Integer currentStepBeforeUpdate = null;
			String currentStatusBeforeUpdate = null;
			InvoiceHeaderDetailDTO invoiceHeaderDto = invoiceSettlementMapper.getInvoiceHeader(invoiceId);
			if (invoiceHeaderDto != null) {
				currentStepBeforeUpdate =invoiceHeaderDto.getInvCurrentStep();
				currentStatusBeforeUpdate = invoiceHeaderDto.getInvoiceStatus();
			}

			nextActionObjStep = calNextActionObjStep(nextActionString, nextActionParm, currentStepBeforeUpdate,
					lineItemStep, username);

			// handle Cancel, Reject is
			if (nextActionString.equals("Cancel")) {
				currentStepBeforeUpdate = 0;
				currentStatusBeforeUpdate = "Cancelled";
			} else if (nextActionString.equals("Reject")) {
				currentStepBeforeUpdate = 0;
				currentStatusBeforeUpdate = "Rejected";
			}

			boolean nextStep = false;
			if ("NextStep".equals(nextAction)) {
				nextStep = true;
			}

			Double taxTemp = invoiceSettlementMapper.getTaxCeiling(invoiceId);
			BigDecimal taxRate = new BigDecimal(0);
			if (taxTemp == null) {
				taxTemp = invoiceSettlementMapper.getTaxRate(invoiceId);
				if (taxTemp == null) {
					taxRate = new BigDecimal(0);
				} else {
					taxRate = new BigDecimal(taxTemp);
				}
			} else {
				taxRate = new BigDecimal(taxTemp);
			}
			Integer signedCompId = invoiceSettlementMapper.getSignedCoByInoiceID(invoiceId);
			BigDecimal invoiceAmt = new BigDecimal(invoiceSettlementMapper.getInvoiceAmount(invoiceId));
			List<InvoiceStatusDTO> statusDTOList = invoiceSettlementMapper.getInvoiceStatus();

			if (lineItemDtoList != null && lineItemDtoList.size() > 0) {
				for (InvoiceLineItemDTO lineItemDTO : lineItemDtoList) {

					// add from getlineitem ??
					BigDecimal cnOffsetAmt = InvSettlementUtil.bigdecimalNullToZero(lineItemDTO.getcNOffSetAmount());
					BigDecimal disputeAmt = InvSettlementUtil.bigdecimalNullToZero(lineItemDTO.getDisputeAmount());
					BigDecimal invAmt = InvSettlementUtil.bigdecimalNullToZero(lineItemDTO.getInvAmount());
					BigDecimal paidAmt = InvSettlementUtil
							.bigdecimalNullToZero(calPaidOrPaymentAmount(lineItemDTO.getId(), "Paid"));
					BigDecimal paymentAmt = InvSettlementUtil
							.bigdecimalNullToZero(calPaidOrPaymentAmount(lineItemDTO.getId(), "Payment"));

					BigDecimal matchAmount = new BigDecimal(0);

					Map<String, Object> updateLineItemMapper = new HashMap<String, Object>();
					// updateLineItemMapper.put("invoiceId", invoiceId);
					updateLineItemMapper.put("lineItemId", lineItemDTO.getId());
					// updateLineItemMapper.put("invoiceLine",
					// lineItemDTO.getInvoiceLine());
					// updateLineItemMapper.put("description",
					// lineItemDTO.getDescription());
					// updateLineItemMapper.put("periodFrom",
					// lineItemDTO.getPeriodFrom());
					// updateLineItemMapper.put("periodTo",
					// lineItemDTO.getPeriodTo());
					// updateLineItemMapper.put("chargeQty",
					// lineItemDTO.getChargeQty());
					// updateLineItemMapper.put("vendorRef",
					// lineItemDTO.getVendorRef());
					// updateLineItemMapper.put("poNum",
					// lineItemDTO.getpONum());
					// updateLineItemMapper.put("invoiceAmt",
					// lineItemDTO.getInvAmount());

					if (lineItemDTO.getDisputeAmount() == null) {
						updateLineItemMapper.put("disputeAmt", new Double(0.0000));
					} else {
						updateLineItemMapper.put("disputeAmt", disputeAmt);
					}

					updateLineItemMapper.put("lineStatus", lineItemDTO.getLineStatus());
					if (lineItemDTO.getNettingFlag() != null) {
						updateLineItemMapper.put("nettingFlag", lineItemDTO.getNettingFlag());
					}
					Integer taxFlagValue = lineItemDTO.getTaxFlag(); // get from
																		// db
																		// cant
																		// be
																		// null
																		// for
																		// int?
					// if (lineItemDTO.getTaxFlag() == null) {
					// updateLineItemMapper.put("taxFlag", 0);
					// } else {
					// taxFlagValue = lineItemDTO.getTaxFlag();
					// updateLineItemMapper.put("taxFlag",
					// lineItemDTO.getTaxFlag());
					// }
					if (lineItemDTO.getgLCode() != null) {
						updateLineItemMapper.put("glCode", lineItemDTO.getgLCode().replaceAll("/[^A-Za-z0-9]/", ""));
					}
					// updateLineItemMapper.put("taxCode",
					// lineItemDTO.getTaxCode());

					if (invAmt.compareTo(BigDecimal.ZERO) >= 0) {
						lineItemDTO.setRecordType("Charge");
						updateLineItemMapper.put("recordType", "Charge");
					} else {
						lineItemDTO.setRecordType("CN");
						updateLineItemMapper.put("recordType", "CN");
					}

					BigDecimal itemTaxAmt = lineItemDTO.getItemTaxAmt(); // +
																			// lineItemDTO.getReverseTaxAmt();
																			// handle
																			// later
					if (taxFlagValue != '1') {
						updateLineItemMapper.put("taxAmt", itemTaxAmt);
					} else {
						updateLineItemMapper.put("taxAmt", 0.0000);
					}

					if (taxFlagValue > 0 && lineItemDTO.getId() > 0 && lineItemDTO.getRecordType().equals("Charge")) {
						BigDecimal matchSum = new BigDecimal(0);
						MatchedCostItemListResponse costItemListFromWs = getCostItemList(invoiceId, lineItemDTO.getId(),
								false, Integer.parseInt(InvSettleConstants.OFFSET_DEFAULT),
								Integer.parseInt(InvSettleConstants.LIMIT_DEFAULT),
								InvSettleConstants.SASEARCH_MATCHED_COSTITEM_SORTBY_DEFAULT,
								InvSettleConstants.SORT_SEQ_DEFAULT, true);
						List<CostItemResponse> costItemResponseList = costItemListFromWs.getCostItemList();
						for (int i = 0; i < costItemResponseList.size(); i++) {
							CostItemResponse CostItemResponse = costItemResponseList.get(i);
							matchSum = matchSum
									.add(InvSettlementUtil.bigdecimalNullToZero(CostItemResponse.getPaAmount()));
						}

						LOGGER.debug("matchSum : " + matchSum);

						matchAmount = (invAmt.subtract(paidAmt).subtract(matchSum).subtract(disputeAmt)
								.add(cnOffsetAmt)).setScale(4, BigDecimal.ROUND_UP);

						paymentAmt = (matchSum.add(matchAmount)).setScale(4, BigDecimal.ROUND_UP);
					}
					if (disputeAmt.compareTo(BigDecimal.ZERO) > 0 && paymentAmt.compareTo(BigDecimal.ZERO) == 0
							&& disputeAmt.compareTo((invAmt.subtract(paidAmt).add(cnOffsetAmt)).setScale(4,
									BigDecimal.ROUND_UP)) >= 0) {
						updateLineItemMapper.put("lineStatus", "Disputed");
					} else if (lineItemDTO.getLineStatus() != null) {
						if (lineItemDTO.getLineStatus().indexOf("Disputed") > -1) {
							updateLineItemMapper.put("lineStatus", "");
						}
					}

					// updateLineItemMapper.put("prRequester",
					// lineItemDTO.getPrRequester());
					updateLineItemMapper.put("lastUpdateUser", username);
					// updateLineItemMapper.put("lastUpdDate", new
					// Timestamp(nowTs));

					// printDebug("lineItemDTO.getCurrentStep() == null : " +
					// (lineItemDTO.getCurrentStep() == null));
					// printDebug(
					// "lineItemDTO.getCurrentStep().intValue() : " +
					// (lineItemDTO.getCurrentStep().intValue()));
					//
					if (lineItemDTO.getCurrentStep() == 0) {
						lineItemDTO.setCurrentStep(1);
					}

					if (currentStepBeforeUpdate != null && currentStepBeforeUpdate.intValue() == 0) { // handle
																										// cancel,
																										// reject
						updateLineItemMapper.put("lineStatus", currentStatusBeforeUpdate);
						lineItemDTO.setCurrentStep(currentStepBeforeUpdate);
					}

					Integer invLineID = lineItemDTO.getId();
					Integer currentStep = lineItemDTO.getCurrentStep();
					String nextStepParm = nextActionParm;
					String objStep = nextActionObjStep;

					printDebug("nextStep : " + nextStep);
					printDebug("invLineID : " + invLineID);
					printDebug("nextStepParm : " + nextStepParm);
					printDebug("currentStep : " + currentStep);
					printDebug("objStep : " + objStep);
					printDebug("lineItemDTO.getInvoiceAmt() : " + lineItemDTO.getInvAmount());

					if (nextStep && (String.valueOf(invLineID).equals(nextStepParm)
							|| "ALL".equals(nextStepParm) && (String.valueOf(currentStep).equals(objStep)))) {

						BigDecimal withHoldAmount = null;
						Integer nextStepValue = null;
						if (lineItemDTO.getInvAmount().compareTo(BigDecimal.ZERO) >= 0) {
							if (lineItemDTO.getCurrentStep() == 1) {
								withHoldAmount = (invAmt.subtract(paidAmt).subtract(paymentAmt).add(cnOffsetAmt))
										.setScale(4, BigDecimal.ROUND_UP);

								if (invAmt.compareTo(BigDecimal.ZERO) == 0) {
									nextStepValue = getNextISSequence(12, lineItemDTO.getRecordType());
								} else if ((withHoldAmount.compareTo(BigDecimal.ZERO) == 0 && taxFlagValue.equals(0))
										|| (taxFlagValue > 0 && taxRate.compareTo(invAmt.divide(invoiceAmt)) >= 0)) {
									nextStepValue = getNextISSequence(4, lineItemDTO.getRecordType());
								} else {
									nextStepValue = getNextISSequence(lineItemDTO.getCurrentStep(),
											lineItemDTO.getRecordType());
								}
								updateLineItemMapper.put("lineStatus", "");
								updateLineItemMapper.put("currentStep", nextStepValue);
							} else {
								if (paymentAmt.compareTo(BigDecimal.ZERO) == 0) {
									if (disputeAmt.compareTo(BigDecimal.ZERO) == 0) {
										nextStepValue = getNextISSequence(12, lineItemDTO.getRecordType());
										updateLineItemMapper.put("lineStatus", "");
										updateLineItemMapper.put("currentStep", nextStepValue);
									} else {
										updateLineItemMapper.put("lineStatus", "Disputed");
										updateLineItemMapper.put("currentStep", 4);
									}
								} else {
									nextStepValue = getNextISSequence(lineItemDTO.getCurrentStep(),
											lineItemDTO.getRecordType());
									updateLineItemMapper.put("lineStatus", "");
									updateLineItemMapper.put("currentStep", nextStepValue);
								}
							}
						} else if (invAmt.compareTo(BigDecimal.ZERO) <= 0) {
							// if (lineItemDTO.getCurrentStep().equals(10)) {

							nextStepValue = getNextISSequence(lineItemDTO.getCurrentStep(),
									lineItemDTO.getRecordType());

							/*
							 * List<CNOriginalInvoiceInfoDTO> cnOrgDetailDtolist
							 * = lineItemDTO.getCnOrgDetailDtoList(); double
							 * offsetAmount = 0.0; boolean refundFlag = false;
							 * 
							 * if (cnOrgDetailDtolist != null &&
							 * cnOrgDetailDtolist.size() > 0) { nextStepValue =
							 * getNextISSequence(lineItemDTO.getCurrentStep(),
							 * lineItemDTO.getRecordType()); } else {
							 * nextStepValue =
							 * getNextISSequence(lineItemDTO.getCurrentStep(),
							 * lineItemDTO.getRecordType()); }
							 */

							// Tony [26-Aug-2016]: below is the originial source
							// code from PHP. after eval refundFlag and
							// offsetAmount:
							// Both cases are going to the same results :
							// $NextStepValue =
							// getNextISSequence($currentstep,$RecordType);
							// So just direct go to the result without eval
							// refundFlag and offsetAmount
							/*
							 * if($data_level3a_temp) {
							 * foreach($data_level3a_temp as $row4 ) {
							 * $rowdataCN_temp = parse_data_row($row4);
							 * $data_arr3a_temp[] = $rowdataCN_temp; }
							 * 
							 * foreach($data_arr3a_temp as $m=>$row5) {
							 * if($InvLineID == $row5['parentdataid']){
							 * if($row5['OriginalInvLineID']==""){ $RefundFlag =
							 * true; break; }
							 * elseif(intval($row5['OriginalInvLineID'])>0){
							 * $offsetAmount +=
							 * floatval(unformatAmount($row5['CrAmount'])); } }
							 * }
							 * 
							 * if (abs($offsetAmount-$rowInvAmount) < 0.00001 &&
							 * !$RefundFlag){ //[20150811:Remove:Ken] Because of
							 * new handshake logic, the credit note item will
							 * handshake to Epicor also. //$NextStepValue = 13;
							 * 
							 * $NextStepValue =
							 * getNextISSequence($currentstep,$RecordType); }
							 * else { $NextStepValue =
							 * getNextISSequence($currentstep,$RecordType); }
							 * 
							 * }
							 */
							//////////////////////////////////////////////////
							/*
							 * } else { nextStepValue =
							 * getNextISSequence(lineItemDTO.getCurrentStep(),
							 * lineItemDTO.getRecordType()); }
							 */
							updateLineItemMapper.put("lineStatus", "");
							updateLineItemMapper.put("currentStep", nextStepValue);
						}

						if (lineItemDTO.getCurrentStep() != (nextStepValue == null ? 0 : nextStepValue.intValue())) {// ?
							String invCurrentStatus = null;
							String invNextStepStatus = null;
							String role = null;
							String action = null;
							String description = null;
							for (InvoiceStatusDTO statusDTO : statusDTOList) {
								if (statusDTO.getSequence() == lineItemDTO.getCurrentStep()) {
									invCurrentStatus = statusDTO.getStatus();
									role = statusDTO.getRoleName();
									action = statusDTO.getButton();
									LOGGER.debug("invCurrentStatus: " + invCurrentStatus);
									LOGGER.debug("role: " + role);
									LOGGER.debug("action: " + action);
								}
								if (statusDTO.getSequence().intValue() == nextStepValue.intValue()) {
									invNextStepStatus = statusDTO.getStatus();
									LOGGER.debug("invNextStepStatus: " + invNextStepStatus);
								}
							}

							if (username == "" || username == "insight") {
								role = getUserFullName("insight");
							}

							description = "status changed from " + invCurrentStatus + " to " + invNextStepStatus
									+ " by " + role;
							LOGGER.debug("description : " + description);
							TblPCEventLogDTO eventlog = new TblPCEventLogDTO();
							eventlog.setLevelInd("ISInvLine");
							eventlog.setReferenceID(lineItemDTO.getId());
							eventlog.setLogUser(username);
							eventlog.setDocType("STATUS");
							eventlog.setAction(action);
							eventlog.setDescription(description);
							invoiceSettlementMapper.insertTblPCEventLog(eventlog);

						}

					} else {
						printDebug("after else lineItemDTO.getCurrentStep() : " + lineItemDTO.getCurrentStep());
						updateLineItemMapper.put("currentStep", lineItemDTO.getCurrentStep());
					}

					if ("Charge".equals(lineItemDTO.getRecordType())) {
						String defaultGlCode = this.getInvLineGLCode(lineItemDTO.getgLCode(), lineItemDTO.getTaxFlag(),
								lineItemDTO.getItemTaxCode(), signedCompId);
						updateLineItemMapper.put("glCode", defaultGlCode.replaceAll("/[^A-Za-z0-9]/", ""));
					}

					invoiceSettlementMapper.updateLineItemRevised(updateLineItemMapper);

					UpdateInvoiceLineItemResponse obj = new UpdateInvoiceLineItemResponse();
					obj.setLineItemId(String.valueOf(lineItemDTO.getId()));
					updateInvoiceLineItemResponse.add(obj);
					LOGGER.debug("line Item current step : " + String.valueOf(lineItemDTO.getCurrentStep()));

					// // insert line item event log
					// List<InsertISLineItemEventLogDTO> eventLogList =
					// lineItemDTO.getEventLogDtoList();
					// if (eventLogList != null) {
					// printDebug("eventLogList : " + eventLogList.size());
					// }
					//
					// for (InsertISLineItemEventLogDTO eventLogDto :
					// eventLogList) {
					// printDebug(eventLogDto.toString());
					// insertISLineItemEventLog(eventLogDto, username);
					// }
					//
					// printDebug("end of event Log List");

					// Prepare a cost item record for tax
					// if ($row['TaxFlag']>0 && $newid !='' &&
					// $RecordType=="Charge" && $currentstep<10){
					LOGGER.debug("taxFlagValue : " + taxFlagValue);
					LOGGER.debug("lineItemDTO.getLineItemId() : " + lineItemDTO.getId());
					LOGGER.debug("lineItemDTO.getRecordType() : " + lineItemDTO.getRecordType());
					LOGGER.debug("lineItemDTO.getCurrentStep() : " + lineItemDTO.getCurrentStep());

					if (taxFlagValue.compareTo(new Integer(0)) > 0 && lineItemDTO.getId() != 0
							&& "Charge".equals(lineItemDTO.getRecordType()) && lineItemDTO.getCurrentStep() < 10) {

						LOGGER.debug("!!!match Amount: " + matchAmount);

						if (matchAmount.compareTo(BigDecimal.ZERO) > 0) {

							TblISMatchCIDTO matchCiDto = invoiceSettlementMapper
									.getCostitemWithTaxflag(lineItemDTO.getId());
							String glCode = getInvLineGLCode(lineItemDTO.getId(), signedCompId);
							LOGGER.debug("glCode: " + glCode);

							CostItemDTO costItemDto = new CostItemDTO();
							costItemDto.setPaAmount(matchAmount);
							costItemDto.setGlCode(glCode);
							costItemDto.setLastUpdUser(username);
							costItemDto.setCreateUser(username);
							costItemDto.setInvLineID(lineItemDTO.getId());
							costItemDto.setVoucherId(new Integer(0));

							if (matchCiDto != null && matchCiDto.getId() != null
									&& (matchCiDto.getId().compareTo(new Integer(0)) != 0)) {
								costItemDto.setId(matchCiDto.getId());
								// update cost item
								invoiceSettlementMapper.updateCostitemWithTaxflag(costItemDto);

							} else {
								// insert cost item
								invoiceSettlementMapper.insertCostitemWithTaxflag(costItemDto);
							}

						} else {
							invoiceSettlementMapper.removeCostitemWithTaxflag(lineItemDTO.getId());
						}

					}

					if (taxFlagValue.compareTo(new Integer(0)) == 0 && lineItemDTO.getId() != 0
							&& "Charge".equals(lineItemDTO.getRecordType())) {

						invoiceSettlementMapper.removeCostitemWithTaxflag(lineItemDTO.getId());
					}
				}
			}

			try {
				updateInvoiceStatus(invoiceId, nextAction, nextActionParm, nextActionObjStep, username,
						currentStatusBeforeUpdate, currentStepBeforeUpdate);
			} catch (InsightApplicationException insightAppEx) {
				LOGGER.error("Exception thrown when updating line item", insightAppEx);

				if (insightAppEx.getErrorCode() == InsightApplicationException.CUSTOM_EMAIL_SEND_EXCEPTION) {
					updateInvoiceLineItemListResponse.setSendEmailResult(false);
				} else {
					throw insightAppEx;
				}
			}

		} catch (InsightApplicationException insightAppEx) {
			LOGGER.error("Exception thrown when updating line item", insightAppEx);

			throw insightAppEx;
		} catch (Exception ex) {
			LOGGER.error("Exception thrown when updating line item", ex);
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0515", null, null));
		}

		updateInvoiceLineItemListResponse.setLineItemList(updateInvoiceLineItemResponse);
		return updateInvoiceLineItemListResponse;

	}

	private String calNextActionObjStep(String nextActionString, String nextActionParm, Integer currentStepBeforeUpdate,
			List<Integer> lineItemStep, String username) {
		// frontend check role and sequence logic, get nextActionStep

		String nextActionObjStep = "";
		Boolean matchedStep = false;
		Boolean updateLineItemOnly = (!StringUtils.isEmpty(nextActionParm) && !nextActionParm.equals("ALL")) ? true
				: false; // lineitem id
		Boolean updateInvoice = (nextActionParm.equals("ALL") ? true : false);
		// nextAction = NextStep or action name

		if (updateLineItemOnly) {
			if (nextActionString.equals("Submit")) {
				// submit lineitem
				nextActionObjStep = "1";
			} else if (nextActionString.equals("Withdraw")) {
				// withdraw lineitem
				nextActionObjStep = "10";
			}

		}

		if (updateInvoice) {
			if (nextActionString.equals("Submit") || nextActionString.equals("Verify")
					|| nextActionString.equals("Confirm")) {
				// submit
				nextActionObjStep = "" + currentStepBeforeUpdate;
			}
		}

		// UI currenctRoleSequence /Deny /confirm lineitem
		if ((nextActionString.equals("Deny")) || (updateLineItemOnly && nextActionString.equals("Confirm"))) {
			PaymentRoleListResponse paymentRoleListResponse = userAuthService.getPaymentRole(username);
			if (paymentRoleListResponse != null && paymentRoleListResponse.getPaymentRoleList() != null) {
				List<PaymentRoleResponse> paymentRoleList = paymentRoleListResponse.getPaymentRoleList();
				for (PaymentRoleResponse paymentRole : paymentRoleList) {
					if (paymentRole.getSequence().equals(currentStepBeforeUpdate.toString())) {
						matchedStep = true;
						nextActionObjStep = paymentRole.getSequence();
					} else if (lineItemStep != null && !matchedStep) {
						if (lineItemStep.contains(Integer.parseInt(paymentRole.getSequence()))) {
							matchedStep = true;
							nextActionObjStep = paymentRole.getSequence();
						}
					}
				}
			}
		}

		return nextActionObjStep;
	}

	@Override
	public void deleteLineItemRevised(Integer lineItemId, String username) throws InsightApplicationException {
		// TODO Auto-generated method stub

		LOGGER.debug("get into delete line item revised");
		TblISInvLineInfoByIDDTO lineInfo = invoiceSettlementMapper.getTblInvLineInfoByLineId(lineItemId);
		Integer invoiceId = lineInfo.getInvoiceId();
		Integer invoiceLine = lineInfo.getInvoiceLine();
		Integer currentStep = lineInfo.getCurrentStep();
		List<String> userGroupIds = invoiceSettlementMapper.getGroupIDList(username);

		//1.If Role = ISC and CurrentStep = 1 (Saved), proceed with the following logic, otherwise, return error
		if (!(userGroupIds != null && (userGroupIds.contains("ISC")) && currentStep == 1)) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		if (lineItemId != null) {
			//2.	Delete an invoice line item from invoice
			invoiceSettlementMapper.deleteLineItemByLineItemId(lineItemId);
            //3.	Delete Cost items which linked to the line item
			invoiceSettlementMapper.deleteMatchCIByLineItemId(lineItemId);

			List<Integer> matchCIIds = invoiceSettlementMapper.getMatchCIIDListbyInvLineID(lineItemId);

			//4.	Delete the Receipts which related to the deleted cost items
			if (matchCIIds != null) {
				if (matchCIIds.size() > 0) {
					invoiceSettlementMapper.deleteMatchReceiptByLineItemId(matchCIIds);
				}
			}
			
			//5.	Re-arrange the sequence of other line items which belongs to the same invoice
			List<Integer> lineIdList = invoiceSettlementMapper.getInvoiceLineSameInvoiceIDLargerLineNum(invoiceId,invoiceLine);
			if(lineIdList != null && lineIdList.size()>0){
				invoiceSettlementMapper.updateTblISInvLineIDMinus(lineIdList);
			}	
			
			//6.call common function
			updateInvoiceRevised(invoiceId, "", "ALL", "", username);
		}
	}

	@Override
	public void submitInvoiceRevised(Integer invoiceId, String username) throws InsightApplicationException {
		// TODO Auto-generated method stub
		LOGGER.debug("get into submit invoice revised");

		// 1. Determine whether user/CurrentStep has rights to perform the
		// action:
		Integer currentStep = invoiceSettlementMapper.findInvoiceHeader(invoiceId).getInvcurrentstep();
		List<String> userGroupIds = invoiceSettlementMapper.getGroupIDList(username);
		if (!(userGroupIds != null && (userGroupIds.contains("ISC")) && currentStep == 1)) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		validateSubmit(invoiceId, username);

		updateInvoiceRevised(invoiceId, "NextStep", "ALL", "Submit", username);

	}

	private void validateSubmit(Integer invoiceId, String username) throws InsightApplicationException {
		// TODO Auto-generated method stub

		// 2. Check whether the API caller has rights to call this service by
		// the following SQL

		InvoiceInfoRevisedDTO invFullInfoDto = invoiceSettlementMapper.getInvoiceInfoByIdUserFull(invoiceId, username);
		if (invFullInfoDto == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// 3. Retrieve invoice details using the invoice id in input parameter
		Integer signedCo = invFullInfoDto.getSignedCo();
		String vendorCode = invFullInfoDto.getVendorCode();
		String paymentTerm = invFullInfoDto.getPaymentTerm();
		String currency = invFullInfoDto.getCurrency();
		BigDecimal invoiceAmount = invFullInfoDto.getInvoiceAmount();
		Integer invCurrentStep = invFullInfoDto.getInvCurrentStep();
		Integer nextPaymentSeq = invFullInfoDto.getNextPaymentSeq();
		String createUser = invFullInfoDto.getCreateUser();
		Date createDate = invFullInfoDto.getCreateDate();
		String lastUpdUser = invFullInfoDto.getLastUpdUser();
		Date lastUpDate = invFullInfoDto.getLastUpDate();
		String chargeCompName = invFullInfoDto.getChargeCompName();
		String nettingFlag = invFullInfoDto.getNettingFlag();
		String invoiceNum = invFullInfoDto.getInvoiceNum();
		Date receiveDate = invFullInfoDto.getReceiveDate();
		Date dueDate = invFullInfoDto.getDueDate();
		String payToCode = invFullInfoDto.getPayTocode();
		String paymentCode = invFullInfoDto.getPaymentCode();
		String paymentFlag = invFullInfoDto.getNettingFlag();
		Date invoiceDate = invFullInfoDto.getInvoiceDate();

		// 4. Validate the invoice details
		InvHeaderDTO invHeaderDto = new InvHeaderDTO();
		// this.validateInvoiceHeader(invHeaderDto);
		invHeaderDto.setInvoiceNumber(invoiceNum);
		invHeaderDto.setReceiveDate(receiveDate);
		invHeaderDto.setInvoiceDate(invoiceDate);
		invHeaderDto.setPaymentDueDate(dueDate);
		invHeaderDto.setCurrency(currency);
		invHeaderDto.setInvoiceAmount(invoiceAmount);

		InvHeaderSignedCompanyDTO signedCompany = new InvHeaderSignedCompanyDTO();
		String signedCoId = null;
		if (signedCo != null) {
			signedCoId = String.valueOf(signedCo);
		}
		signedCompany.setId(signedCoId);
		signedCompany.setName(chargeCompName);
		invHeaderDto.setSignedCompany(signedCompany);
		invHeaderDto.setPayToCode(payToCode);
		invHeaderDto.setPaymentCode(paymentCode);
		invHeaderDto.setPaymentFlag(paymentFlag);

		this.validateInvoiceHeader(invHeaderDto);

		// 5.Verify whether the invoice can be submitted by the following the
		// following rules
		// 5.1 Check whether the scanned invoice image is upload in event log
		List<PCEventLogByInvIdDTO> eventLogDto = invoiceSettlementMapper.getPCEventLogByInvId(invoiceId);
		if (eventLogDto == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// 5.2 Check whether the values have been provided for all the required
		// fields in all line items
		InoiceLineSumAmtDTO invLineSumDto = invoiceSettlementMapper.getInvLineSumByInvId(invoiceId);
		BigDecimal sumInvLineAmt = invLineSumDto.getSumInvLineAmt();
		BigDecimal sumDisputeAmt = invLineSumDto.getSumDisputeAmt();

		// 5.3 Check whether all Cost Item
		List<InvoiceLineIdDTO> lineDTOList = invoiceSettlementMapper.getInvoiceLineId(invoiceId);

		if (!lineDTOList.isEmpty()) {
			for (InvoiceLineIdDTO lineId : lineDTOList) {
				List<MatchCIIdQtyByInvIdDTO> matchCIDTOList = invoiceSettlementMapper
						.getMatchCIIdQtyByInvId(lineId.getId());

				if (matchCIDTOList != null) {
					for (MatchCIIdQtyByInvIdDTO matchDto : matchCIDTOList) {

						BigDecimal matchCIQty = InvSettlementUtil.bigdecimalNullToZero(matchDto.getQuantity());
						BigDecimal receivingQty = InvSettlementUtil
								.bigdecimalNullToZero(invoiceSettlementMapper.getReceivingQtySum(matchDto.getId()));
						if (receivingQty.compareTo(matchCIQty) != 0) {
							Object[] arguments = { lineId.getId(), matchDto.getId() };
							throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
									messageSource.getMessage("IS.IS.E0052", arguments, null));
						}
					}
				}
			}
		}

		// 5.4 check invNum duplication
		Integer groupId = invoiceSettlementMapper.getGroupId(vendorCode);
		String invNumClean = invoiceNum.replaceAll("/[^A-Za-z0-9]/", "").toUpperCase();
		List<String> vendorCodeList = new ArrayList<String>();
		if (groupId == null) {
			vendorCodeList.add(vendorCode);
		} else {
			vendorCodeList = invoiceSettlementMapper.getEpicorCode(groupId);
		}

		CheckDupInvNumDTO checkDupInvNumInISOLD = invoiceSettlementMapper.checkDupInvNumInISOLD(invNumClean, vendorCode,
				invoiceNum);

		if (checkDupInvNumInISOLD != null) {
			Object[] arguments = { invoiceNum };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0508", arguments, null));
		}
		CheckDupInvNumDTO checkDupInvNumInIS = invoiceSettlementMapper.checkDupInvNumInIS(invNumClean, vendorCode,
				invoiceNum, invoiceId);
		if (checkDupInvNumInIS != null) {
			Object[] arguments = { invoiceNum, checkDupInvNumInIS.getId(), checkDupInvNumInIS.getVendorCode(),
					checkDupInvNumInIS.getSignedCo() };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0509", arguments, null));
		}
		CheckDupInvNumDTO checkDupNormInvNumInISOLD = invoiceSettlementMapper.checkDupNormInvNumInISOLD(invNumClean,
				vendorCodeList);
		if (checkDupNormInvNumInISOLD != null) {
			Object[] arguments = { invNumClean };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_WARNING,
					messageSource.getMessage("IS.IS.W0501", arguments, null));
		}

		CheckDupInvNumDTO checkDupNormInvNumInIS = invoiceSettlementMapper.checkDupNormInvNumInIS(invNumClean,
				vendorCodeList, invoiceId);
		if (checkDupNormInvNumInIS != null) {
			Object[] arguments = { invNumClean, checkDupNormInvNumInIS.getId(), checkDupNormInvNumInIS.getVendorCode(),
					checkDupNormInvNumInIS.getSignedCo() };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_WARNING,
					messageSource.getMessage("IS.IS.W0502", arguments, null));
		}

		// 6. Check whether the total tax amount = calculated tax amount
		Double totalInvChgTaxAmount = this.calTotalInvChgTaxAmount(invoiceId);
		Double totalInvTaxAmount = this.calTotalInvTaxAmount(invoiceId);

		if (totalInvTaxAmount > 0) {
			if (totalInvChgTaxAmount == 0) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0046", null, null));
			} else if (totalInvTaxAmount.doubleValue() != totalInvChgTaxAmount.doubleValue()) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0047", null, null));
			}
		}

	}

	@Override
	public void cancelInvoiceRevised(Integer invoiceId, String cancelReason, String username)
			throws InsightApplicationException {
		// TODO Auto-generated method stub
		LOGGER.debug("get into cancel invoice revised");

		// 1. Determine whether user/CurrentStep has rights to perform the
		// action:
		Integer currentStep = invoiceSettlementMapper.findInvoiceHeader(invoiceId).getInvcurrentstep();
		List<String> userGroupIds = invoiceSettlementMapper.getGroupIDList(username);
		if (!(userGroupIds != null && (userGroupIds.contains("ISC")) && currentStep == 1)) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// 2. Check whether the API caller has rights to call this service by
		// the following SQL

		InvoiceInfoRevisedDTO invFullInfoDto = invoiceSettlementMapper.getInvoiceInfoByIdUserFull(invoiceId, username);
		if (invFullInfoDto == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// 3. Update Invoice Status/Current Step and Line item Status/Current
		// Step
		updateInvoiceRevised(invoiceId, "Cancel", "ALL", "Cancel", username);

	}

	public void submitLineItemRevised(Integer lineItemId, String username) throws InsightApplicationException {
		LOGGER.debug("get into submit line item revised");

		// 1. Determine whether user/CurrentStep has rights to perform the
		// action:
		TblISInvLineDTO lineItemDetail = invoiceSettlementMapper.getLineItemDetailByLineItemId(lineItemId);

		if (lineItemDetail == null) {
			Object[] arguments = { lineItemId };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0518", arguments, null));
		}

		// get lineitem currentstep, role of lineitem
		Integer currentStep = lineItemDetail.getCurrentstep();
		List<String> codeValueList = new ArrayList<String>();
		codeValueList = invoiceSettlementMapper.selectLoginUserCodeValue(username); // role

		if (codeValueList.contains("ISC") && currentStep == 1) {
			// 3. Verify whether the invoice Line Item can be submitted
			validateSubmit(lineItemDetail.getInvoiceid(), username);

			// 4. Call Java function updateInvoice() with the following
			// parameters:
			updateInvoiceRevised(lineItemDetail.getInvoiceid(), "NextStep", lineItemId.toString(), "Submit", username);
		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

	}

	public void onHoldLineItemRevised(Integer lineItemId, String onHoldReason, String username)
			throws InsightApplicationException {
		LOGGER.debug("get into on hold line item revised");

		// 1. Determine whether user/CurrentStep has rights to perform the
		// action:
		TblISInvLineDTO lineItemDetail = invoiceSettlementMapper.getLineItemDetailByLineItemId(lineItemId);

		if (lineItemDetail == null) {
			Object[] arguments = { lineItemId };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0518", arguments, null));
		}

		// get lineitem currentstep, role of lineitem
		Integer currentStep = lineItemDetail.getCurrentstep();
		List<String> codeValueList = new ArrayList<String>();
		codeValueList = invoiceSettlementMapper.selectLoginUserCodeValue(username); // role

		if ((codeValueList.contains("ISC") && currentStep == 1) || (codeValueList.contains("ISV") && currentStep == 4)
				|| (codeValueList.contains("ISVC") && currentStep == 3)
				|| (codeValueList.contains("ISPP") && currentStep == 10)) {

			// 2. Check whether the API caller has rights to call this service
			// by the following SQL
			// checkAPICallerAccessRight(currentStep,
			// lineItemDetail.getInvoiceid(), username);

			switch (currentStep) {
			case 1:
				checkAPICallerAccessRight(lineItemDetail.getInvoiceid(), "Creator", username);
				break;
			case 4:
				checkAPICallerAccessRight(lineItemDetail.getInvoiceid(), "Functional Verifier", username);
				break;
			case 3:
				checkAPICallerAccessRight(lineItemDetail.getInvoiceid(), "CN Verifier", username);
				break;
			case 10:
				checkAPICallerAccessRight(lineItemDetail.getInvoiceid(), "Payment Processor", username);
				break;
			}

			// 3. Call Java function updateInvoice() with the following
			// parameters:
			updateInvoiceRevised(lineItemDetail.getInvoiceid(), "On-hold", lineItemId.toString(), "On-hold", username);// "On-hold
																														// for
																														// line
																														// status??

			// 4. Insert line item event log with DocType = "On-hold", Detail =
			// On-hold reason in input parameter
			InsertISLineItemEventLogDTO eventLogDto = new InsertISLineItemEventLogDTO();
			eventLogDto.setInvoiceLineItemId(lineItemId);
			eventLogDto.setEventType("HOLD"); // not "On-hold"
			eventLogDto.setEventDetail(onHoldReason);
			insertISLineItemEventLog(eventLogDto, username);

		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

	}

	@Override
	public void rejectInvoiceRevised(Integer invoiceId, String rejectReason, String username)
			throws InsightApplicationException {
		// TODO Auto-generated method stub
		LOGGER.debug("get into reject invoice revised");

		// 1. Determine whether user/CurrentStep has rights to perform the
		// action:
		Integer currentStep = invoiceSettlementMapper.findInvoiceHeader(invoiceId).getInvcurrentstep();
		List<String> userGroupIds = invoiceSettlementMapper.getGroupIDList(username);
		if (!(userGroupIds != null && (userGroupIds.contains("ISC")) && currentStep == 1)) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// 2. Check whether the API caller has rights to call this service by
		// the following SQL
		InvoiceInfoRevisedDTO invFullInfoDto = invoiceSettlementMapper.getInvoiceInfoByIdUserFull(invoiceId, username);
		if (invFullInfoDto == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// 3. Call Java function updateInvoice() with the following parameters:
		updateInvoiceRevised(invoiceId, "Reject", "ALL", "Reject", username);

	}

	public void denyLineItemRevised(Integer lineItemId, String denyReason, String username)
			throws InsightApplicationException {
		LOGGER.debug("get into deny line item revised");

		// 1. Determine whether user/CurrentStep has rights to perform the
		// action:
		TblISInvLineDTO lineItemDetail = invoiceSettlementMapper.getLineItemDetailByLineItemId(lineItemId);

		if (lineItemDetail == null) {
			Object[] arguments = { lineItemId };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0518", arguments, null));
		}

		// get lineitem currentstep, role of lineitem
		Integer currentStep = lineItemDetail.getCurrentstep();
		List<String> codeValueList = new ArrayList<String>();
		codeValueList = invoiceSettlementMapper.selectLoginUserCodeValue(username); // role

		if ((codeValueList.contains("ISV") && currentStep == 4) || (codeValueList.contains("ISVC") && currentStep == 3)
				|| (codeValueList.contains("ISPP") && currentStep == 10)) {

			// 2. Check whether the API caller has rights to call this service
			// by the following SQL
			switch (currentStep) {
			case 4:
				checkAPICallerAccessRight(lineItemDetail.getInvoiceid(), "Functional Verifier", username);
				break;
			case 3:
				checkAPICallerAccessRight(lineItemDetail.getInvoiceid(), "CN Verifier", username);
				break;
			case 10:
				checkAPICallerAccessRight(lineItemDetail.getInvoiceid(), "Payment Processor", username);
				break;
			}

			// 3. Call Java function updateInvoice() with the following
			// parameters:
			updateInvoiceRevised(lineItemDetail.getInvoiceid(), "Deny", lineItemId.toString(), "Deny", username);

			// 4. Insert line item event log with DocType = "Deny", Detail =
			// Deny reason in input parameter
			InsertISLineItemEventLogDTO eventLogDto = new InsertISLineItemEventLogDTO();
			eventLogDto.setInvoiceLineItemId(lineItemId);
			eventLogDto.setEventType("Deny");
			eventLogDto.setEventDetail(denyReason);
			insertISLineItemEventLog(eventLogDto, username);

		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

	}

	public void confirmLineItemRevised(Integer lineItemId, String username) throws InsightApplicationException {
		// 1. Determine whether user/CurrentStep has rights to perform the
		// action:
		TblISInvLineDTO lineItemDetail = invoiceSettlementMapper.getLineItemDetailByLineItemId(lineItemId);

		if (lineItemDetail == null) {
			Object[] arguments = { lineItemId };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0518", arguments, null));
		}

		// get lineitem currentstep, role of lineitem
		Integer currentStep = lineItemDetail.getCurrentstep();
		List<String> codeValueList = new ArrayList<String>();
		codeValueList = invoiceSettlementMapper.selectLoginUserCodeValue(username); // role

		if ((codeValueList.contains("ISV") && currentStep == 4)
				|| (codeValueList.contains("ISVC") && currentStep == 3)) {

			// 2. Check whether the API caller has rights to call this service
			// by the following SQL
			switch (currentStep) {
			case 4:
				checkAPICallerAccessRight(lineItemDetail.getInvoiceid(), "Functional Verifier", username);
				break;
			case 3:
				checkAPICallerAccessRight(lineItemDetail.getInvoiceid(), "CN Verifier", username);
				break;
			}

			// 3. Call Java function updateInvoice() with the following
			// parameters:
			updateInvoiceRevised(lineItemDetail.getInvoiceid(), "NextStep", lineItemId.toString(), "Confirm", username);

		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}
	}

	public void withdrawLineItemRevised(Integer lineItemId, String withdrawReason, String username)
			throws InsightApplicationException {
		// 1. Determine whether user/CurrentStep has rights to perform the
		// action:
		TblISInvLineDTO lineItemDetail = invoiceSettlementMapper.getLineItemDetailByLineItemId(lineItemId);

		if (lineItemDetail == null) {
			Object[] arguments = { lineItemId };
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0518", arguments, null));
		}

		// get lineitem currentstep, role of lineitem
		Integer currentStep = lineItemDetail.getCurrentstep();
		List<String> codeValueList = new ArrayList<String>();
		codeValueList = invoiceSettlementMapper.selectLoginUserCodeValue(username); // role

		if ((codeValueList.contains("ISV") && currentStep == 10)) {

			// 2. Check whether the API caller has rights to call this service
			// by the following SQL
			switch (currentStep) {
			case 10: // special handling , step 10 with Functional Verifier
				checkAPICallerAccessRight(lineItemDetail.getInvoiceid(), "Functional Verifier", username);
				break;
			}

			// 3. Call Java function updateInvoice() with the following
			// parameters:
			updateInvoiceRevised(lineItemDetail.getInvoiceid(), "Withdraw", lineItemId.toString(), "Withdraw",
					username);

			// 4. Insert line item event log with DocType = "Withdraw", Detail =
			// Withdraw reason in input parameter
			InsertISLineItemEventLogDTO eventLogDto = new InsertISLineItemEventLogDTO();
			eventLogDto.setInvoiceLineItemId(lineItemId);
			eventLogDto.setEventType("Withdraw");
			eventLogDto.setEventDetail(withdrawReason);
			insertISLineItemEventLog(eventLogDto, username);

		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}
	}

	private void checkAPICallerAccessRight(Integer invoiceId, String role, String username)
			throws InsightApplicationException {
		// TODO Auto-generated method stub
		TblPCActFlowDTO dto = invoiceSettlementMapper.checkAPICaller(invoiceId, role, username);
		if (dto == null) { // no access right
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}
	}

	@Override
	public void denyInvoiceRevised(Integer invoiceId, String denyReason, String username)
			throws InsightApplicationException {
		// TODO Auto-generated method stub
		// 1. Determine whether user/CurrentStep has rights to perform the
		// action
		InvoiceHeaderDTO invoiceHeader = invoiceSettlementMapper.findInvoiceHeader(invoiceId);
		Integer currentStep = invoiceHeader.getInvcurrentstep();
		List<String> userGroupIds = invoiceSettlementMapper.getGroupIDList(username);
		if (userGroupIds != null) {
			if (!((userGroupIds.contains("ISV") && currentStep == 4)
					|| (userGroupIds.contains("ISVC") && currentStep == 3)
					|| (userGroupIds.contains("ISPP") && currentStep == 10))) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0514", null, null));
			}
		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// 2. Check whether the API caller has rights to call this service
		if (currentStep == 4) {
			List<PCActFlowByFVRoleDTO> actFVDto = invoiceSettlementMapper.getPCActFlowByFVRole(invoiceId, username);
			if (actFVDto == null) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0514", null, null));
			}
		}

		if (currentStep == 3) {
			List<PCActFlowByFVRoleDTO> actCVDto = invoiceSettlementMapper.getPCActFlowByCVRole(invoiceId, username);
			if (actCVDto == null) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0514", null, null));
			}
		}

		if (currentStep == 10) {
			List<PCActFlowByFVRoleDTO> actPPDto = invoiceSettlementMapper.getPCActFlowByPPRole(invoiceId, username);
			if (actPPDto == null) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0514", null, null));
			}
		}

		// 3. Call Java function updateInvoice() with the following parameters:
		updateInvoiceRevised(invoiceId, "Deny", "ALL", "Deny", username);
	}

	@Override
	public void confirmInvoiceRevised(Integer invoiceId, String username) throws InsightApplicationException {
		// TODO Auto-generated method stub
		// 1.Determine whether user/CurrentStep has rights to perform the
		// action:
		InvoiceHeaderDTO invoiceHeader = invoiceSettlementMapper.findInvoiceHeader(invoiceId);
		Integer currentStep = invoiceHeader.getInvcurrentstep();
		List<String> userGroupIds = invoiceSettlementMapper.getGroupIDList(username);
		if (userGroupIds != null) {
			if (!((userGroupIds.contains("ISV") && currentStep == 4)
					|| (userGroupIds.contains("ISVC") && currentStep == 3))) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0514", null, null));
			}
		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// 2. Check whether the API caller has rights to call this service
		if (currentStep == 4) {
			List<PCActFlowByFVRoleDTO> actFVDto = invoiceSettlementMapper.getPCActFlowByFVRole(invoiceId, username);
			if (actFVDto == null) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0514", null, null));
			}
		}

		if (currentStep == 3) {
			List<PCActFlowByFVRoleDTO> actCVDto = invoiceSettlementMapper.getPCActFlowByCVRole(invoiceId, username);
			if (actCVDto == null) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0514", null, null));
			}
		}

		// 3. Call Java function updateInvoice() with the following parameters:
		updateInvoiceRevised(invoiceId, "NextStep", "ALL", "Confirm", username);
	}

	@Override
	public void finVerifyRevised(Integer invoiceId, String username) throws InsightApplicationException {
		// TODO Auto-generated method stub
		// 1.Determine whether user/CurrentStep has rights to perform the
		// action:
		InvoiceHeaderDTO invoiceHeader = invoiceSettlementMapper.findInvoiceHeader(invoiceId);
		Integer currentStep = invoiceHeader.getInvcurrentstep();
		List<String> userGroupIds = invoiceSettlementMapper.getGroupIDList(username);
		if (userGroupIds != null) {
			if (!((userGroupIds.contains("ISPP") && currentStep == 10))) {
				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
						messageSource.getMessage("IS.IS.E0514", null, null));
			}
		} else {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// 2. Check whether the API caller has rights to call this service
		List<PCActFlowByFVRoleDTO> actPPDto = invoiceSettlementMapper.getPCActFlowByPPRole(invoiceId, username);
		if (actPPDto == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
					messageSource.getMessage("IS.IS.E0514", null, null));
		}

		// 3. Retrieve invoice details using the invoice id in input parameter
		InvHeaderDTO invDto = invoiceSettlementMapper.getInvoiceInfoByIdRevised(invoiceId);

		// 4. Validate the invoice details
		validateInvoiceHeader(invDto);

		// 5. Call Java function updateInvoice() with the following parameters:
		updateInvoiceRevised(invoiceId, "NextStep", "ALL", "Verify", username);
	}

	// function calculateQuantityByPeriod(PeriodFrom_year, PeriodFrom_month,
	// PeriodFrom_day, PeriodTo_year, PeriodTo_month, PeriodTo_day) {
	//
	// var startdate = new Date();
	// var enddate = new Date();
	// startdate.setFullYear(PeriodFrom_year, PeriodFrom_month - 1,
	// PeriodFrom_day);
	//
	// enddate
	// .setFullYear(PeriodTo_year, PeriodTo_month - 1,
	// PeriodTo_day);
	// // enddate.setHours(23,59,59,0);
	// // var adjenddate = new Date();
	// // adjenddate.setTime(enddate.getTime() + 1);
	// // adjenddate.setTime(enddate.getTime());
	// // alert(adjenddate);
	// var st = startdate.valueOf();
	// var en = enddate.valueOf();
	// // en=adjenddate.valueOf();
	//
	// if (en >= st) {
	//
	// var yeardiff = PeriodTo_year - PeriodFrom_year;
	// var monthdiff = PeriodTo_month - PeriodFrom_month;
	// var daydiff = PeriodTo_day - PeriodFrom_day + 1;
	// var noofday = 32 - new Date(PeriodTo_year, PeriodTo_month - 1,
	// 32).getDate();
	//
	// if (monthdiff < 0) {
	// yeardiff = yeardiff - 1;
	// monthdiff = monthdiff + 12;
	// }
	//
	// if (daydiff < 0) {
	// monthdiff = monthdiff - 1;
	// daydiff = daydiff + noofday;
	// }
	//
	// // var noofday = 32 - new Date(PeriodTo_year, PeriodTo_month-1,
	// // 32).getDate();
	// var noofmonth = (monthdiff + yeardiff * 12 + daydiff / noofday)
	// .myToFixed(4);
	//
	// return noofmonth;
	// }
	// }

	private BigDecimal calculateQuantityByPeriod(Date periodFrom, Date periodTo) {

		System.out.println("periodFrom" + periodFrom);
		System.out.println("periodTo " + periodTo);
		BigDecimal periodQuantity = new BigDecimal(0);
		if(periodFrom != null && periodTo != null){
			Calendar cal = Calendar.getInstance();
			cal.setTime(periodFrom);
			int periodFromYear = cal.get(Calendar.YEAR);
			int periodFromMonth = cal.get(Calendar.MONTH);
			int periodFromDay = cal.get(Calendar.DAY_OF_MONTH);

			cal.setTime(periodTo);
			int periodToYear = cal.get(Calendar.YEAR);
			int periodToMonth = cal.get(Calendar.MONTH);
			int periodToDay = cal.get(Calendar.DAY_OF_MONTH);

			if(periodTo.compareTo(periodFrom) > 0){
				int yearDiff = periodToYear - periodFromYear;
				int monthDiff = periodToMonth -periodFromMonth;
				int dayDiff = periodToDay - periodFromDay;
				int noofDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
				if(monthDiff < 0){
					yearDiff = yearDiff -1;
					monthDiff = monthDiff + 12;
				}
				if(dayDiff <0){
					monthDiff = monthDiff -1;
					dayDiff = dayDiff + noofDay;
				}
				System.out.println("yearDiff " + yearDiff);
				System.out.println("monthDiff " + monthDiff);
				System.out.println("dayDiff " + dayDiff);
				System.out.println("noofDay " + noofDay);
				periodQuantity = new BigDecimal(monthDiff + yearDiff * 12 + dayDiff/noofDay).setScale(4, BigDecimal.ROUND_FLOOR);
		        System.out.println("periodQuantity " + periodQuantity);
		        return periodQuantity;
			}
		}
		
	  return periodQuantity;		
	}
	
	
	@Override
	public MatchCostItemSearchListResponse matchCostItemSearch(MatchCostItemSearchListDTO reqDTO, String username)
			throws InsightApplicationException {

		/*
		LOGGER.debug("point 1");

		if (reqDTO.getInvoiceID() != null && !reqDTO.getInvoiceID().equals("")) {
			List<Integer> idArray = InvSettlementUtil.idArray(reqDTO.getInvoiceID());
			LOGGER.debug("idArray: " + idArray);
			reqDTO.setIdArray(idArray);
		}

		if (reqDTO.getCostItemID() != null && !reqDTO.getCostItemID().equals("")) {
			reqDTO.setCostItemID(InvSettlementUtil.costItemId(reqDTO.getCostItemID()));
		}

		LOGGER.debug("point 2");

		List<InvoiceSearchResponse> list = new ArrayList<InvoiceSearchResponse>();
		List<String> role = (invoiceSettlementMapper.selectLoginUserRoles(username));

		if (reqDTO.getIsMyAction()) {
			reqDTO.setSequence(invoiceSettlementMapper.selectAllIsSequence(role));
		}

		LOGGER.debug("point 3");

		List<String> groupId = invoiceSettlementMapper.groupIdForNonViewOnlyRole(role);
		List<String> loginNames = invoiceSettlementMapper.loginNamesForNonViewOnlyRole(groupId, username);
		String filter1 = invoiceSettlementMapper.selectUserFilter(username);
		String[] filter1List = {};
		if (filter1 != null) {
			if (!("ALL").equalsIgnoreCase(filter1)) {
				filter1List = filter1.split(",", -1);
			}
		}

		LOGGER.debug("point 4");

		reqDTO.setFilter1List(filter1List);
		reqDTO.setLoginNames(loginNames);
		reqDTO.setRole(role);

	
		LOGGER.debug("point 5");

		if (reqDTO.getIsMyAction()) {
			reqDTO.setTotalCount(invoiceSettlementMapper.getMyActionInvoiceSearchCount(reqDTO));
		} else {
			reqDTO.setTotalCount(invoiceSettlementMapper.getInvoiceSearchCount(reqDTO));
		}

		LOGGER.debug("point 6");

		List<InvoiceSearchListDTO> invoiceSearchList = null;
		// if (!reqDTO.getCountOnly()) {
		if (reqDTO.getIsMyAction()) {
			invoiceSearchList = invoiceSettlementMapper.getMyActionInvoiceSearch(reqDTO);
		} else {
			invoiceSearchList = invoiceSettlementMapper.getInvoiceSearch(reqDTO);
		}

		LOGGER.debug("point 7");

		for (InvoiceSearchListDTO invoiceSearchDto : invoiceSearchList) {
			InvoiceSearchResponse obj = new InvoiceSearchResponse();

			LOGGER.debug("point 7.1");

			Double totalPaidOrPaymentAmount = invoiceSettlementMapper
					.totalPaidOrPaymentAmount(invoiceSearchDto.getInvoiceIDInt());
			totalPaidOrPaymentAmount = (totalPaidOrPaymentAmount != null) ? totalPaidOrPaymentAmount : 0;

			LOGGER.debug("point 7.2");
			Double totalPaidAmount = totalPaidOrPaymentAmount;

			Double chargeableItemAmt = invoiceSettlementMapper.chargeableItemAmt(invoiceSearchDto.getInvoiceIDInt());
			chargeableItemAmt = (chargeableItemAmt != null) ? chargeableItemAmt : 0;

			LOGGER.debug("point 7.3");
			Double creditNoteItemPaidAmt = invoiceSettlementMapper
					.creditNoteItemPaidAmt(invoiceSearchDto.getInvoiceIDInt());
			creditNoteItemPaidAmt = (creditNoteItemPaidAmt != null) ? creditNoteItemPaidAmt : 0;

			Double chargeAmt = invoiceSettlementMapper.chargeAmt(invoiceSearchDto.getInvoiceIDInt());
			chargeAmt = (chargeAmt != null) ? chargeAmt : 0;

			Double totalPaymentAmount = chargeableItemAmt + chargeAmt - creditNoteItemPaidAmt;

			Double totalInvAmount = invoiceSettlementMapper.totalInvAmount(invoiceSearchDto.getInvoiceIDInt());
			totalInvAmount = (totalInvAmount != null) ? totalInvAmount : 0;

			Double totaCNOffsetAmount = invoiceSettlementMapper.totaCNOffsetAmount(invoiceSearchDto.getInvoiceIDInt());
			totaCNOffsetAmount = (totaCNOffsetAmount != null) ? totaCNOffsetAmount : 0;

			Double totalWithholdAmount = totalInvAmount - totalPaidAmount - totalPaymentAmount;

			LOGGER.debug("point 7.4");

			obj.setInvoiceID(invoiceSearchDto.getInvoiceIDInt());
			obj.setInvoiceDisplayID(InvSettlementUtil.getISId(invoiceSearchDto.getInvoiceIDInt()));
			obj.setStatus(invoiceSearchDto.getStatus());

			InvoiceSearchListDTO actionUser = invoiceSettlementMapper
					.getISListActionUser(invoiceSearchDto.getInvoiceIDInt());
			if (actionUser != null) {
				obj.setCreator(getUserFullName(actionUser.getCreator()));
				obj.setCreatorLogin(actionUser.getCreator());
				obj.setCnVerifier(getUserFullName(actionUser.getCnVerifier()));
				obj.setCnVerifierLogin(actionUser.getCnVerifier());
				obj.setFunctionalVerifier(getUserFullName(actionUser.getFunctionalVerifier()));
				obj.setFunctionalVerifierLogin(actionUser.getFunctionalVerifier());
				obj.setPaymentProcessor(getUserFullName(actionUser.getPaymentProcessor()));
				obj.setPaymentProcessorLogin(actionUser.getPaymentProcessor());
				obj.setVoucherProcessor(getUserFullName(actionUser.getVoucherProcessor()));
				obj.setVoucherProcessorLogin(actionUser.getVoucherProcessor());
			}

			LOGGER.debug("point 7.5");

			obj.setCreateUser(getUserFullName(invoiceSearchDto.getCreateUser()));
			obj.setCreateDate(invoiceSearchDto.getCreateDate());
			obj.setLastUpdateUser(getUserFullName(invoiceSearchDto.getLastUpdateUser()));
			obj.setLastUpdateDate(invoiceSearchDto.getLastUpdateDate());
			obj.setSignedCompanyID(invoiceSearchDto.getSignedCompanyID());
			obj.setChargeToCompany(invoiceSearchDto.getChargeToCompany());
			if (obj.getSignedCompanyID() != null && obj.getSignedCompanyID().equals(0)) {
				obj.setSignedCompanyName(invoiceSearchDto.getChargeToCompany());
				obj.setChargeToCompany(invoiceSearchDto.getChargeToCompany());
			} else {
				String chargeToCompanyName = getSignedCoName(obj.getSignedCompanyID());
				obj.setSignedCompanyName(chargeToCompanyName);
				obj.setChargeToCompany(chargeToCompanyName);
			}

			LOGGER.debug("point 7.6");

			obj.setVendor(invoiceSearchDto.getVendorName());
			obj.setPayTo(invoiceSearchDto.getPayToCode());
			obj.setPaymentType(invoiceSearchDto.getPaymentType());
			obj.setInvoiceNumber(invoiceSearchDto.getInvoiceNo());
			obj.setInvoiceReceiveDate(invoiceSearchDto.getInvoiceReceivedDate());
			obj.setInvoiceDate(invoiceSearchDto.getInvoiceDate());
			obj.setPaymentDueDate(invoiceSearchDto.getPaymentDueDate());
			obj.setCurrency(invoiceSearchDto.getCurrency());
			obj.setInvoicedAmount(invoiceSearchDto.getInvAmount());

			if (obj.getCurrency() != null && !obj.getCurrency().equals("")) {
				Double rateCurrency = getRateCurrency(obj.getCurrency());
				if (rateCurrency != null) {
					obj.setInvoicedAmountUsd(invoiceSearchDto.getInvAmount() * rateCurrency);
				}
			}

			

			obj.setTotalPaidAmount(totalPaidAmount);
			obj.setTotalPaymentAmount(totalPaymentAmount);
			obj.setTotalCreditNoteOffsetAmount(totaCNOffsetAmount);
			obj.setTotalWithholdAmount(totalWithholdAmount);
			obj.setTotalChargedTaxAmount(
					invoiceSettlementMapper.calTotalInvTaxAmount(invoiceSearchDto.getInvoiceIDInt()));
			obj.setTotalCalculatedTaxAmount(
					invoiceSettlementMapper.calTotalInvChgTaxAmount(invoiceSearchDto.getInvoiceIDInt()));
			obj.setPaymentFlag(getDescriptionOfPaymentFlag(invoiceSearchDto.getPaymentFlag()));
			if (invoiceSearchDto.getVipVendorFlag() != null && invoiceSearchDto.getVipVendorFlag().equals("Y")) {
				obj.setVipVendor(true);
			} else {
				obj.setVipVendor(false);
			}

			LOGGER.debug("point 7.7");
			

			obj.setOverDue(false);
			if (invoiceSearchDto.getPaymentDueDate() != null) {
				Date dueDate = invoiceSearchDto.getPaymentDueDate();
				Date today = Calendar.getInstance().getTime();

				if (dueDate.getTime() <= today.getTime()) {

					if (invoiceSearchDto.getInvCurrentStep() != null) {
						int invCurrentStep = invoiceSearchDto.getInvCurrentStep().intValue();
						LOGGER.debug("invCurrentStep : " + invCurrentStep);
						if ((invCurrentStep > 0) && (invCurrentStep <= 10)) {
							obj.setOverDue(true);
						}
					}
				}
			}

			LOGGER.debug("point 7.8");

			obj.setCrFiltered(invoiceSearchDto.getCrFiltered());
			obj.setCurrentStep(invoiceSearchDto.getInvCurrentStep());
			obj.setCreatorRegion(invoiceSearchDto.getCreatorRegion());

			list.add(obj);
		}

		LOGGER.debug("point 8");


		LOGGER.debug("point 9");
		InvoiceSearchListResponse response = new InvoiceSearchListResponse();
		response.setCount(invoiceSearchList.size());
		response.setTotalCount(reqDTO.getTotalCount());
		response.setLimit(reqDTO.getLimit());
		response.setOffset(reqDTO.getOffset());
		response.setInvStatusList(list);
		return response;
   */
	
	  List<MatchCostItemSearchListDTO> matchCostItemSearchList = null;
	  matchCostItemSearchList = invoiceSettlementMapper.getMatchCostItemSearch(reqDTO);
	  
	  List<MatchCostItemSearchResponse> list = new ArrayList<MatchCostItemSearchResponse>();
	  
	  List<ReceivingMatchInfoSrhListDTO> infoSrhList = null;
	  ReceivingMatchInfoSrhListDTO reReqDTO = null;
	  
	  for (MatchCostItemSearchListDTO dto : matchCostItemSearchList) {
			MatchCostItemSearchResponse obj = new MatchCostItemSearchResponse();

		    obj.setId(dto.getId());
		    obj.setCostTypeDesc(dto.getCostTypeDesc());
		    obj.setFullCiId(dto.getFullCiId());
		    obj.setPonum(dto.getPonum());
			obj.setPoLineNum(dto.getPoLineNum());
			obj.setItemStatus(dto.getItemstatus());
			obj.setStartDate(dto.getStartdate());
			obj.setEndDate(dto.getEnddate());
		    obj.setPrevid(dto.getPrevid());
		    obj.setSignedCo(dto.getSignedCo());	
		    obj.setVendorCode(dto.getVendorCode());
		    obj.setGlCode(dto.getGlCode());
			obj.setSrNum(dto.getSrNum());
			obj.setDescription(dto.getDescription());
			obj.setVendorCircuitId(dto.getVendorCircuitId());	
			obj.setVendorDocNum(dto.getVendorDocNum());
			obj.setCurrency(dto.getCurrency());
			obj.setUnitCost(dto.getUnitCost());
			obj.setQuantity(dto.getQuantity());
			obj.setCiExchangeRate(dto.getCiExchangeRate());
			obj.setAmount(dto.getAmount());	
			obj.setUsdAmount(dto.getUsdAmount());
			obj.setReQuantity(dto.getReQuantity());
			obj.setReAmount(dto.getReAmount());
			obj.setReAmountUsd(dto.getReAmountUsd());
			obj.setSeQuantity(dto.getSeQuantity());
			obj.setSeAmount(dto.getSeAmount());
			obj.setSeAmountUsd(dto.getSeAmountUsd());
			obj.setRequestUser(dto.getRequestUser());
			obj.setReqId(dto.getReqId());
		    obj.setPccwgServiceId(dto.getPccwgServiceId());
		    obj.setCoName(dto.getCoName());
		    obj.setStaffName(dto.getStaffName());
		    
			  //get Receiving info  
			  //List<ReceivingMatchInfoSrhListDTO>infoSrhList = null;
			     reReqDTO = new ReceivingMatchInfoSrhListDTO();
				 
			     reReqDTO.setCostItemId(dto.getId()==null ? null : new Long(dto.getId().longValue() ) );
			     
				// if(dto.getMatchCiId()==null){
					 reReqDTO.setMatchCiId(new Long("-1")); 
				 //}else{
				//	 reReqDTO.setMatchCiId(dto.getMatchCiId());
				// }
			     infoSrhList = invoiceSettlementMapper.getReceivingMatchInfo(reReqDTO);
			  
			     List<ReceivingMatchInfoSrhResponse> relist = new ArrayList<ReceivingMatchInfoSrhResponse>();
			  
			  for (ReceivingMatchInfoSrhListDTO reDto : infoSrhList) {
					ReceivingMatchInfoSrhResponse reObj = new ReceivingMatchInfoSrhResponse();

				    reObj.setId(reDto.getId());
				    reObj.setReceiptId(reDto.getReceiptId());
				    reObj.setCostItemId(reDto.getCostItemId());
				    
					reObj.setReQuantity(reDto.getReQuantity());
					reObj.setSeQuantity(reDto.getSeQuantity());
					reObj.setRemainQty(reDto.getRemainQty());
					reObj.setPaQuantity(reDto.getPaQuantity());
				
					reObj.setReceiveDate(reDto.getReceiveDate());
					reObj.setConfirmDate(reDto.getConfirmDate());
		            reObj.setReDateFrom(reDto.getReDateFrom());
		            reObj.setReDateTo(reDto.getReDateTo());
					
				    reObj.setCreateUserName(reDto.getCreateUserName());
				    reObj.setUpdateUserName(reDto.getUpdateUserName());
				    reObj.setCreateDate(reDto.getCreateDate());
				    reObj.setLastUpdDate(reDto.getLastUpdDate());
				    
					relist.add(reObj);
					
				}
			  
			    obj.setReceivingInfoList(relist); 
			    //end get receiving Info
			    
			list.add(obj);
		}

		//LOGGER.debug("point 9");
		MatchCostItemSearchListResponse response = new MatchCostItemSearchListResponse();
		response.setCount(matchCostItemSearchList.size());
		response.setTotalCount(matchCostItemSearchList.size());
		response.setLimit(reqDTO.getLimit());
		response.setOffset(reqDTO.getOffset());
		response.setMatchCostItemSearchList(list);
		return response;
		
	}
	
	@Override
	public MatchCiInfoSrhListResponse matchCiInfoSrh(MatchCiInfoSrhListDTO reqDTO, String username)
			throws InsightApplicationException {
		
	  List<MatchCiInfoSrhListDTO> matchCiInfoSrhList = null;
	  matchCiInfoSrhList = invoiceSettlementMapper.getMatchCiInfoSrh(reqDTO);
	  
	  List<MatchCiInfoSrhResponse> list = new ArrayList<MatchCiInfoSrhResponse>();
	  
	  List<ReceivingMatchInfoSrhListDTO> infoSrhList = null;
	  ReceivingMatchInfoSrhListDTO reReqDTO = null;
	  
	  for (MatchCiInfoSrhListDTO dto : matchCiInfoSrhList) {
			MatchCiInfoSrhResponse obj = new MatchCiInfoSrhResponse();

		    obj.setId(dto.getId());
		    obj.setMatchCiId(dto.getMatchCiId());
		    obj.setInvLineId(dto.getInvLineId());
		    obj.setCostTypeDesc(dto.getCostTypeDesc());
		    obj.setFullCiId(dto.getFullCiId());
			obj.setPonum(dto.getPonum());
			obj.setPoLineNum(dto.getPoLineNum());
			obj.setItemStatus(dto.getItemstatus());
			obj.setStartDate(dto.getStartdate());
			obj.setEndDate(dto.getEnddate());
		    obj.setPrevid(dto.getPrevid());
		    obj.setSignedCo(dto.getSignedCo());	
		    obj.setVendorCode(dto.getVendorCode());
		    obj.setGlCode(dto.getGlCode());
			obj.setSrNum(dto.getSrNum());
			obj.setDescription(dto.getDescription());
			obj.setVendorCircuitId(dto.getVendorCircuitId());	
			obj.setVendorDocNum(dto.getVendorDocNum());
			obj.setCurrency(dto.getCurrency());
			obj.setUnitCost(dto.getUnitCost());
			obj.setQuantity(dto.getQuantity());
			obj.setCiExchangeRate(dto.getCiExchangeRate());
			obj.setAmount(dto.getAmount());
			obj.setUsdAmount(dto.getUsdAmount());
			obj.setReQuantity(dto.getReQuantity());
			obj.setReAmount(dto.getReAmount());
			obj.setReAmountUsd(dto.getReAmountUsd());
			obj.setSeQuantity(dto.getSeQuantity());
			obj.setSeAmount(dto.getSeAmount());
			obj.setSeAmountUsd(dto.getSeAmountUsd());
			
			obj.setPaQuantity(dto.getPaQuantity());
			obj.setPaAmount(dto.getPaAmount());
			obj.setPaAmountUsd(dto.getPaAmountUsd());
			
			obj.setVoucherId(dto.getVoucherId());
			obj.setVoucherLine(dto.getVoucherLine());
			
			obj.setRequestUser(dto.getRequestUser());
			obj.setReqId(dto.getReqId());
		    obj.setPccwgServiceId(dto.getPccwgServiceId());
		    obj.setCoName(dto.getCoName());
		    obj.setStaffName(dto.getStaffName());
		    obj.setCreateUserName(dto.getCreateUserName());
		    obj.setUpdateUserName(dto.getUpdateUserName());
		    obj.setCreateDate(dto.getCreateDate());
		    obj.setLastUpdDate(dto.getLastUpdDate());
		    
		    
		  //get Receiving info  
		  //List<ReceivingMatchInfoSrhListDTO>infoSrhList = null;
		     reReqDTO = new ReceivingMatchInfoSrhListDTO();
			 
		     reReqDTO.setCostItemId(dto.getId()==null ? null : new Long(dto.getId().longValue() ) );
		     
			 if(dto.getMatchCiId()==null){
				 reReqDTO.setMatchCiId(new Long("-1")); 
			 }else{
				 reReqDTO.setMatchCiId(dto.getMatchCiId());
			 }
		     infoSrhList = invoiceSettlementMapper.getReceivingMatchInfo(reReqDTO);
		  
		     List<ReceivingMatchInfoSrhResponse> relist = new ArrayList<ReceivingMatchInfoSrhResponse>();
		  
		  for (ReceivingMatchInfoSrhListDTO reDto : infoSrhList) {
				ReceivingMatchInfoSrhResponse reObj = new ReceivingMatchInfoSrhResponse();

			    reObj.setId(reDto.getId());
			    reObj.setReceiptId(reDto.getReceiptId());
			    reObj.setCostItemId(reDto.getCostItemId());
			    
				reObj.setReQuantity(reDto.getReQuantity());
				reObj.setSeQuantity(reDto.getSeQuantity());
				reObj.setRemainQty(reDto.getRemainQty());
				reObj.setPaQuantity(reDto.getPaQuantity());
			
				reObj.setReceiveDate(reDto.getReceiveDate());
				reObj.setConfirmDate(reDto.getConfirmDate());
	            reObj.setReDateFrom(reDto.getReDateFrom());
	            reObj.setReDateTo(reDto.getReDateTo());
				
			    reObj.setCreateUserName(reDto.getCreateUserName());
			    reObj.setUpdateUserName(reDto.getUpdateUserName());
			    reObj.setCreateDate(reDto.getCreateDate());
			    reObj.setLastUpdDate(reDto.getLastUpdDate());
			    
				relist.add(reObj);
				
			}
		  
		    obj.setReceivingInfoList(relist); 
		    //end get receiving Info
		   
			list.add(obj);
		}

		//LOGGER.debug("point 9");
		MatchCiInfoSrhListResponse response = new MatchCiInfoSrhListResponse();
		response.setCount(matchCiInfoSrhList.size());
		response.setTotalCount(matchCiInfoSrhList.size());
		response.setLimit(reqDTO.getLimit());
		response.setOffset(reqDTO.getOffset());
		response.setSrhList(list);
		return response;
		
	}
	
	
	@Override
	public CreateIsMatchCiResponse saveIsMatchCi(SaveIsMatchCiDTO reqDTO, String username)
			throws InsightApplicationException {
		
	  CreateIsMatchCiResponse response = new CreateIsMatchCiResponse();
	
	  List<CostItemMatchInfoSaveRequest> list = reqDTO.getCostItemList();
	  
	  Long invLineId = null;
		  
	  for(CostItemMatchInfoSaveRequest  req : list) {
	   invLineId=(req.getInvLineId());
	   break;
	  }
	  RematchMatchCiDTO remDTO =  invoiceSettlementMapper.getRematchableAmt( invLineId==null? -1 : invLineId.intValue());
	  
	  for(CostItemMatchInfoSaveRequest  req : list) {
		  
		  if(req.getMatchCiId()==null ){
			  
			  CreateIsMatchCiDTO ciDTO = new CreateIsMatchCiDTO();
				 
			  ciDTO.setCostItemId(req.getId());
			  ciDTO.setInvLineId(req.getInvLineId());
			  ciDTO.setGlCode(req.getGlCode());
			  
			  ciDTO.setPaQuantity(req.getPaQuantity());
			  ciDTO.setPaAmount(req.getPaAmount());
			  ciDTO.setReceivingInfoList(req.getReceivingInfoList());
				 
			  //todo - add status to decide what voucherLine to use
			  ciDTO.setVoucherId(remDTO.getVoucherId());
			  ciDTO.setVoucherLine(new Long("999999"));
			  
			  response = createIsMatchCi(ciDTO, username);
			  
		  }else{
			  
			  UpdateIsMatchCiDTO ciDTO = new UpdateIsMatchCiDTO();
				 
			  ciDTO.setMatchCiId(req.getMatchCiId());
			  
			  ciDTO.setPaQuantity(req.getPaQuantity());
			  ciDTO.setPaAmount(req.getPaAmount());
			  ciDTO.setReceivingInfoList(req.getReceivingInfoList());
				
			  //need to update the voucherLine if it is originally 0 or null
			  if(!"0".equals(req.getId()) //costItemId != 0
					 && (req.getVoucherId()==null  || (req.getVoucherId()!=null &&req.getVoucherId().intValue()==0 ))){
			    ciDTO.setVoucherId(remDTO.getVoucherId());
			    ciDTO.setVoucherLine(new Long("999999"));
			  }
			  
			  response = updateIsMatchCi(ciDTO, username);
			  
		  }
		  
	  }
	  
	  //delete matched cost item
	  if(reqDTO.getDeletedMatchCiIds()!=null){
	    for(Long mid : reqDTO.getDeletedMatchCiIds()){
	    	 DeleteIsMatchCiDTO dDTO = new DeleteIsMatchCiDTO();
	    	 dDTO.setMatchCiId(mid);
	    	 dDTO.setInvLineId(invLineId);
	    	 invoiceSettlementMapper.deleteIsMatchCi(dDTO);
	    	 invoiceSettlementMapper.deleteIsMatchReceipt(dDTO);	 
	    }
	  }
	  
	  //update remaining rematchable amount
	  UpdateRematchableAmtDTO uDTO = new UpdateRematchableAmtDTO();
	  uDTO.setInvLineId(invLineId);
	  uDTO.setRematchableAmt(remDTO.getRematchableAmt());
	  uDTO.setTotalPaAmount(reqDTO.getTotalPaAmount());
	  uDTO.setUsername(username);
	  invoiceSettlementMapper.updateRematchableAmt(uDTO );
	  
	  
	  String status = reqDTO.getMatchingStatus();
	  RematchStatusUpdateDTO reUpdDTO = new RematchStatusUpdateDTO();
	  reUpdDTO.setUsername(username);
	  reUpdDTO.setInvLineId(invLineId);
	  reUpdDTO.setVoucherLine(remDTO.getVoucherLine()==null? 0 : remDTO.getVoucherLine() );
	  reUpdDTO.setLinestatus(status);
	  
	  if("Fully Re-matched".equalsIgnoreCase(status)){
		  invoiceSettlementMapper.updateVoucherLine(reUpdDTO);
		  invoiceSettlementMapper.updateRematchStatus(reUpdDTO);
		  
		  TblPCEventLogDTO tblPCEventLog = new TblPCEventLogDTO();
		  tblPCEventLog.setLevelInd("ISInvLine");
		  tblPCEventLog.setReferenceID(invLineId.intValue());
		  tblPCEventLog.setLogDate(new Timestamp(System.currentTimeMillis()));
		  tblPCEventLog.setLogUser(username);
		  tblPCEventLog.setDocType("STATUS");
		  tblPCEventLog.setAction("Rematch");
	      tblPCEventLog.setDescription("Fully Rematched");
		  tblPCEventLog.setAttachment(null);
		  invoiceSettlementMapper.insertTblPCEventLog(tblPCEventLog);
		    
	  }else if( "Partially Re-matched".equalsIgnoreCase(status)){
		  invoiceSettlementMapper.updateRematchStatus(reUpdDTO);
	  }
	  
	  //Return RematchableAmount and invoice line status
	  BigDecimal rateByCurrency = null;
	  String hdrCurrency=  invoiceSettlementMapper.getCurrencyFromInvHeader( invLineId==null? -1 : invLineId.intValue());
	  rateByCurrency = invoiceSettlementMapper.getRateByCurrency(hdrCurrency);
	
	  remDTO =  invoiceSettlementMapper.getRematchableAmt( invLineId==null ? -1 : invLineId.intValue());
	  BigDecimal rematchableAmt = remDTO==null ? null : remDTO.getRematchableAmt();
	  BigDecimal remainingRematchAmt = invoiceSettlementMapper.getRemainingRematchAmt(invLineId==null ? -1 : invLineId.intValue());
	  
	  BigDecimal rematchableAmtUsd = null;
	  BigDecimal remainingRematchAmtUsd = null;
	  
	  if (rateByCurrency != null) {
			
			if (rematchableAmt!=null) {
				rematchableAmtUsd = rematchableAmt.multiply(rateByCurrency);
		    }
			
			if(remainingRematchAmt!=null){
				remainingRematchAmtUsd = remainingRematchAmt.multiply(rateByCurrency);
			}
	  }	
	  
	  String linestatus=invoiceSettlementMapper.getLineStatus(invLineId==null? -1 : invLineId.intValue());
	  
	  response.setRematchableAmt(rematchableAmt );
	  response.setRematchableAmtUsd(rematchableAmtUsd );
	  response.setRemainingRematchAmt(remainingRematchAmt);
	  response.setRemainingRematchAmtUsd(remainingRematchAmtUsd);
	  response.setLineStatusInDb(linestatus);
	  //response.setErrorMsg("");
		return response;
		
	}
	
	
	@Override
	public CreateIsMatchCiResponse createIsMatchCi(CreateIsMatchCiDTO reqDTO, String username)
			throws InsightApplicationException {
		
	 // List<CreateDTO> matchCiInfoSrhList = null;
	 //CreateIsMatchCiDTO createIsMatchCiDTO = 
		 reqDTO.setUsername(username);
		 invoiceSettlementMapper.createIsMatchCi(reqDTO);
	  
	  //List<MatchCiInfoSrhResponse> list = new ArrayList<MatchCiInfoSrhResponse>();
	  CreateIsMatchCiResponse response = new CreateIsMatchCiResponse();
		
	  
	  LOGGER.debug("****** created IS MATCH CI id: " + reqDTO.getId());
	 
	  LOGGER.debug("****** start ReceivingInfoUpdateRequest in createIsMatchCi");
	  List<ReceivingInfoUpdateRequest> reList = reqDTO.getReceivingInfoList();
	  
	  IsMatchReceiptDTO receDTO = null;
	  for(ReceivingInfoUpdateRequest re : reList){
		  LOGGER.debug("ID: "+re.getId()+ " Receiptid: "+re.getReceiptId()+ " Pa quantity" + re.getPaQuantity());
		  receDTO = new IsMatchReceiptDTO();
		  receDTO.setUsername(username);
		  receDTO.setMatchCiId(reqDTO.getId());
		  receDTO.setReceiptId(re.getReceiptId());
		  
		  if(re.getPaQuantity()==null || "".equals(re.getPaQuantity())){
			  receDTO.setPaQuantity("0");
		  }else{
		      receDTO.setPaQuantity(re.getPaQuantity());
		  }
		  invoiceSettlementMapper.createIsMatchReceipt(receDTO);
		  
	  }
	  LOGGER.debug("****** end ReceivingInfoUpdateRequest in createIsMatchCi  ");
	  
	  
	  
	  /*
		response.setCount(matchCiInfoSrhList.size());
		response.setTotalCount(matchCiInfoSrhList.size());
		response.setLimit(reqDTO.getLimit());
		response.setOffset(reqDTO.getOffset());
		response.setSrhList(list);
		*/
	  
	  response.setErrorMsg("");
		return response;
		
	}
	
	@Override
	public CreateIsMatchCiResponse updateIsMatchCi(UpdateIsMatchCiDTO reqDTO, String username)
			throws InsightApplicationException {
		
	 // List<CreateDTO> matchCiInfoSrhList = null;
	 //CreateIsMatchCiDTO createIsMatchCiDTO = 
		 reqDTO.setUsername(username);
		 invoiceSettlementMapper.updateIsMatchCi(reqDTO);
	  
	  //List<MatchCiInfoSrhResponse> list = new ArrayList<MatchCiInfoSrhResponse>();
	  CreateIsMatchCiResponse response = new CreateIsMatchCiResponse();
	  
	  LOGGER.debug("****** start ReceivingInfoUpdateRequest in updateIsMatchCi");
	  List<ReceivingInfoUpdateRequest> reList = reqDTO.getReceivingInfoList();
	  
	  IsMatchReceiptDTO receDTO = null;
	  for(ReceivingInfoUpdateRequest re : reList){
		  LOGGER.debug("ID: "+re.getId()+ " Receiptid: "+re.getReceiptId()+ " Pa quantity" + re.getPaQuantity());
		 
		   receDTO = new IsMatchReceiptDTO();
		   receDTO.setUsername(username);
		   if(re.getPaQuantity()==null || "".equals(re.getPaQuantity())){
				  receDTO.setPaQuantity("0");
		   }else{
			      receDTO.setPaQuantity(re.getPaQuantity());
		   }
		  
		   if(re.getId()!=null){
		    receDTO.setId(re.getId());
		    invoiceSettlementMapper.updateIsMatchReceipt(receDTO);
		   }else{
			receDTO.setMatchCiId( reqDTO.getMatchCiId() );
			receDTO.setReceiptId(re.getReceiptId());
			invoiceSettlementMapper.createIsMatchReceipt(receDTO);  
		   }
		  
	  }
	  LOGGER.debug("****** end ReceivingInfoUpdateRequest in updateIsMatchCi  ");
		
	  /*
		response.setCount(matchCiInfoSrhList.size());
		response.setTotalCount(matchCiInfoSrhList.size());
		response.setLimit(reqDTO.getLimit());
		response.setOffset(reqDTO.getOffset());
		response.setSrhList(list);
		*/
	  
	  response.setErrorMsg("");
		return response;
		
	}
	
	
	 @Override
		public ReceivingMatchInfoSrhListResponse receivingMatchInfoSrh(ReceivingMatchInfoSrhListDTO reqDTO, String username)
				throws InsightApplicationException {
			
		  List<ReceivingMatchInfoSrhListDTO>infoSrhList = null;
		  infoSrhList = invoiceSettlementMapper.getReceivingMatchInfo(reqDTO);
		  
		  List<ReceivingMatchInfoSrhResponse> list = new ArrayList<ReceivingMatchInfoSrhResponse>();
		  
		  for (ReceivingMatchInfoSrhListDTO dto : infoSrhList) {
				ReceivingMatchInfoSrhResponse obj = new ReceivingMatchInfoSrhResponse();

			    obj.setId(dto.getId());
			    obj.setReceiptId(dto.getReceiptId());
			    obj.setCostItemId(dto.getCostItemId());
			    
				obj.setReQuantity(dto.getReQuantity());
				obj.setSeQuantity(dto.getSeQuantity());
				obj.setRemainQty(dto.getRemainQty());
				obj.setPaQuantity(dto.getPaQuantity());
			
				obj.setReceiveDate(dto.getReceiveDate());
				obj.setConfirmDate(dto.getConfirmDate());
	            obj.setReDateFrom(dto.getReDateFrom());
	            obj.setReDateTo(dto.getReDateTo());
				
			    obj.setCreateUserName(dto.getCreateUserName());
			    obj.setUpdateUserName(dto.getUpdateUserName());
			    obj.setCreateDate(dto.getCreateDate());
			    obj.setLastUpdDate(dto.getLastUpdDate());
			    
				list.add(obj);
			}

			//LOGGER.debug("point 9");
			ReceivingMatchInfoSrhListResponse response = new ReceivingMatchInfoSrhListResponse();
			response.setCount(infoSrhList.size());
			response.setTotalCount(infoSrhList.size());
			//response.setLimit(reqDTO.getLimit());
			//response.setOffset(reqDTO.getOffset());
			response.setSrhList(list);
			return response;
			
		}
	 
	 
	 @Override
		public InvoiceSearchListResponse fullPaySearch(InvoiceSearchListDTO reqDTO, String username)
				throws InsightApplicationException {

			LOGGER.debug("point 1");

			if (reqDTO.getInvoiceID() != null && !reqDTO.getInvoiceID().equals("")) {
				List<Integer> idArray = InvSettlementUtil.idArray(reqDTO.getInvoiceID());
				LOGGER.debug("idArray: " + idArray);
				reqDTO.setIdArray(idArray);
			}

			if (reqDTO.getCostItemID() != null && !reqDTO.getCostItemID().equals("")) {
				reqDTO.setCostItemID(InvSettlementUtil.costItemId(reqDTO.getCostItemID()));
			}

			LOGGER.debug("point 2");

			List<InvoiceSearchResponse> list = new ArrayList<InvoiceSearchResponse>();
			List<String> role = (invoiceSettlementMapper.selectLoginUserRoles(username));

			if (reqDTO.getIsMyAction()) {
				reqDTO.setSequence(invoiceSettlementMapper.selectAllIsSequence(role));
			}

			LOGGER.debug("point 3");

			List<String> groupId = invoiceSettlementMapper.groupIdForNonViewOnlyRole(role);
			List<String> loginNames = invoiceSettlementMapper.loginNamesForNonViewOnlyRole(groupId, username);
			String filter1 = invoiceSettlementMapper.selectUserFilter(username);
			String[] filter1List = {};
			if (filter1 != null) {
				if (!("ALL").equalsIgnoreCase(filter1)) {
					filter1List = filter1.split(",", -1);
				}
			}

			LOGGER.debug("point 4");

			reqDTO.setFilter1List(filter1List);
			reqDTO.setLoginNames(loginNames);
			reqDTO.setRole(role);

			// List<String> idList =
			// invoiceSettlementMapper.selectDistinctId(filter1List, role,
			// loginNames);
			// if (idList.size() == 0) {
			// throw new
			// InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
			// messageSource.getMessage("IS.IS.E0514", null, null));
			// } else {
			// reqDTO.setIdList(idList);
			// }

			LOGGER.debug("point 5");

			if (reqDTO.getIsMyAction()) {
				reqDTO.setTotalCount(invoiceSettlementMapper.getMyActionInvoiceSearchCount(reqDTO));
			} else {
				reqDTO.setTotalCount(invoiceSettlementMapper.getFullPaySearchCount(reqDTO));
			}

			LOGGER.debug("point 6");

			List<InvoiceSearchListDTO> invoiceSearchList = null;
			// if (!reqDTO.getCountOnly()) {
			if (reqDTO.getIsMyAction()) {
				invoiceSearchList = invoiceSettlementMapper.getMyActionFullPaySearch(reqDTO);
			} else {
				invoiceSearchList = invoiceSettlementMapper.getFullPaySearch(reqDTO);
			}

			LOGGER.debug("point 7" );

			for (InvoiceSearchListDTO invoiceSearchDto : invoiceSearchList) {
				InvoiceSearchResponse obj = new InvoiceSearchResponse();

				LOGGER.debug("point 7.1");

				Double totalPaidOrPaymentAmount = invoiceSettlementMapper
						.totalPaidOrPaymentAmount(invoiceSearchDto.getInvoiceIDInt());
				totalPaidOrPaymentAmount = (totalPaidOrPaymentAmount != null) ? totalPaidOrPaymentAmount : 0;

				LOGGER.debug("point 7.2");
				Double totalPaidAmount = totalPaidOrPaymentAmount;

				Double chargeableItemAmt = invoiceSettlementMapper.chargeableItemAmt(invoiceSearchDto.getInvoiceIDInt());
				chargeableItemAmt = (chargeableItemAmt != null) ? chargeableItemAmt : 0;

				LOGGER.debug("point 7.3");
				Double creditNoteItemPaidAmt = invoiceSettlementMapper
						.creditNoteItemPaidAmt(invoiceSearchDto.getInvoiceIDInt());
				creditNoteItemPaidAmt = (creditNoteItemPaidAmt != null) ? creditNoteItemPaidAmt : 0;

				Double chargeAmt = invoiceSettlementMapper.chargeAmt(invoiceSearchDto.getInvoiceIDInt());
				chargeAmt = (chargeAmt != null) ? chargeAmt : 0;

				Double totalPaymentAmount = chargeableItemAmt + chargeAmt - creditNoteItemPaidAmt;

				Double totalInvAmount = invoiceSettlementMapper.totalInvAmount(invoiceSearchDto.getInvoiceIDInt());
				totalInvAmount = (totalInvAmount != null) ? totalInvAmount : 0;

				Double totaCNOffsetAmount = invoiceSettlementMapper.totaCNOffsetAmount(invoiceSearchDto.getInvoiceIDInt());
				totaCNOffsetAmount = (totaCNOffsetAmount != null) ? totaCNOffsetAmount : 0;

				Double totalWithholdAmount = totalInvAmount - totalPaidAmount - totalPaymentAmount;

				LOGGER.debug("point 7.4");

				obj.setInvoiceID(invoiceSearchDto.getInvoiceIDInt());
				obj.setInvoiceDisplayID(InvSettlementUtil.getISId(invoiceSearchDto.getInvoiceIDInt()));
				obj.setStatus(invoiceSearchDto.getStatus());

				InvoiceSearchListDTO actionUser = invoiceSettlementMapper
						.getISListActionUser(invoiceSearchDto.getInvoiceIDInt());
				if (actionUser != null) {
					obj.setCreator(getUserFullName(actionUser.getCreator()));
					obj.setCreatorLogin(actionUser.getCreator());
					obj.setCnVerifier(getUserFullName(actionUser.getCnVerifier()));
					obj.setCnVerifierLogin(actionUser.getCnVerifier());
					obj.setFunctionalVerifier(getUserFullName(actionUser.getFunctionalVerifier()));
					obj.setFunctionalVerifierLogin(actionUser.getFunctionalVerifier());
					obj.setPaymentProcessor(getUserFullName(actionUser.getPaymentProcessor()));
					obj.setPaymentProcessorLogin(actionUser.getPaymentProcessor());
					obj.setVoucherProcessor(getUserFullName(actionUser.getVoucherProcessor()));
					obj.setVoucherProcessorLogin(actionUser.getVoucherProcessor());
				}

				LOGGER.debug("point 7.5");

				obj.setCreateUser(getUserFullName(invoiceSearchDto.getCreateUser()));
				obj.setCreateDate(invoiceSearchDto.getCreateDate());
				obj.setLastUpdateUser(getUserFullName(invoiceSearchDto.getLastUpdateUser()));
				obj.setLastUpdateDate(invoiceSearchDto.getLastUpdateDate());
				obj.setSignedCompanyID(invoiceSearchDto.getSignedCompanyID());
				obj.setChargeToCompany(invoiceSearchDto.getChargeToCompany());
				if (obj.getSignedCompanyID() != null && obj.getSignedCompanyID().equals(0)) {
					obj.setSignedCompanyName(invoiceSearchDto.getChargeToCompany());
					obj.setChargeToCompany(invoiceSearchDto.getChargeToCompany());
				} else {
					String chargeToCompanyName = getSignedCoName(obj.getSignedCompanyID());
					obj.setSignedCompanyName(chargeToCompanyName);
					obj.setChargeToCompany(chargeToCompanyName);
				}

				LOGGER.debug("point 7.6");

				obj.setVendor(invoiceSearchDto.getVendorName());
				obj.setPayTo(invoiceSearchDto.getPayToCode());
				obj.setPaymentType(invoiceSearchDto.getPaymentType());
				obj.setInvoiceNumber(invoiceSearchDto.getInvoiceNo());
				obj.setInvoiceReceiveDate(invoiceSearchDto.getInvoiceReceivedDate());
				obj.setInvoiceDate(invoiceSearchDto.getInvoiceDate());
				obj.setPaymentDueDate(invoiceSearchDto.getPaymentDueDate());
				obj.setCurrency(invoiceSearchDto.getCurrency());
				obj.setInvoicedAmount(invoiceSearchDto.getInvAmount());

				if (obj.getCurrency() != null && !obj.getCurrency().equals("")) {
					Double rateCurrency = getRateCurrency(obj.getCurrency());
					if (rateCurrency != null) {
						obj.setInvoicedAmountUsd(invoiceSearchDto.getInvAmount() * rateCurrency);
					}
				}

				// if (obj.getCurrency() != null && !obj.getCurrency().equals("")
				// &&
				// invoiceSettlementMapper.getRateByCurrency(invoiceSearchDto.getCurrency())
				// != null) {
				// obj.setInvoicedAmountUsd(invoiceSearchDto.getInvAmount()
				// *
				// invoiceSettlementMapper.getRateByCurrency(invoiceSearchDto.getCurrency()).doubleValue());
				// }

				obj.setTotalPaidAmount(totalPaidAmount);
				obj.setTotalPaymentAmount(totalPaymentAmount);
				obj.setTotalCreditNoteOffsetAmount(totaCNOffsetAmount);
				obj.setTotalWithholdAmount(totalWithholdAmount);
				obj.setTotalChargedTaxAmount(
						invoiceSettlementMapper.calTotalInvTaxAmount(invoiceSearchDto.getInvoiceIDInt()));
				obj.setTotalCalculatedTaxAmount(
						invoiceSettlementMapper.calTotalInvChgTaxAmount(invoiceSearchDto.getInvoiceIDInt()));
				obj.setPaymentFlag(getDescriptionOfPaymentFlag(invoiceSearchDto.getPaymentFlag()));
				if (invoiceSearchDto.getVipVendorFlag() != null && invoiceSearchDto.getVipVendorFlag().equals("Y")) {
					obj.setVipVendor(true);
				} else {
					obj.setVipVendor(false);
				}

				LOGGER.debug("point 7.7");
				// obj.setRole(role);

				// $ListData[$j]["DueDate"] <= date("Y-m-d") &&
				// $ListData[$j]["DueDate"]!=""
				// && $ListData[$j]["InvCurrentStep"] >0 &&
				// $ListData[$j]["InvCurrentStep"] <=10

				obj.setOverDue(false);
				if (invoiceSearchDto.getPaymentDueDate() != null) {
					Date dueDate = invoiceSearchDto.getPaymentDueDate();
					Date today = Calendar.getInstance().getTime();

					if (dueDate.getTime() <= today.getTime()) {

						if (invoiceSearchDto.getInvCurrentStep() != null) {
							int invCurrentStep = invoiceSearchDto.getInvCurrentStep().intValue();
							LOGGER.debug("invCurrentStep : " + invCurrentStep);
							if ((invCurrentStep > 0) && (invCurrentStep <= 10)) {
								obj.setOverDue(true);
							}
						}
					}
				}

				LOGGER.debug("point 7.8");

				obj.setCrFiltered(invoiceSearchDto.getCrFiltered());
				obj.setCurrentStep(invoiceSearchDto.getInvCurrentStep());
				obj.setCreatorRegion(invoiceSearchDto.getCreatorRegion());

				list.add(obj);
			}

			LOGGER.debug("point 8");
			// } else {
			// invoiceSearchList = new ArrayList<InvoiceSearchListDTO>();
			// }

			LOGGER.debug("point 9");
			InvoiceSearchListResponse response = new InvoiceSearchListResponse();
			response.setCount(invoiceSearchList.size());
			response.setTotalCount(reqDTO.getTotalCount());
			response.setLimit(reqDTO.getLimit());
			response.setOffset(reqDTO.getOffset());
			response.setInvStatusList(list);
			return response;
		}
	 
	
	 @Override
	 public EventLogEmailListSrhResponse getEventLogEmailList(EventLogEmailSrhDTO reqDTO, String username){
		 
		  List<EventLogEmailSrhDTO> emailList = null;
		  emailList = invoiceSettlementMapper.getEmailGroupList(reqDTO);
		  
		  List<EventLogEmailSrhResponse> list = new ArrayList<EventLogEmailSrhResponse>();
		    
		  //Group Email
		  EventLogEmailSrhResponse caAllobj = new EventLogEmailSrhResponse();
		  caAllobj.setName("CA All");
		  caAllobj.setEmail("hca_all");
		  //obj.setLoginname(dto.getLoginName());
		  list.add(caAllobj);
		  
		    for (EventLogEmailSrhDTO dto : emailList) {
			    EventLogEmailSrhResponse obj = new EventLogEmailSrhResponse();

			    obj.setName(dto.getName());
			    obj.setEmail(dto.getEmail());
			    obj.setLoginname(dto.getLoginName());
			    
				list.add(obj);
			}
		    
		    EventLogEmailSrhResponse iphoneobj = new EventLogEmailSrhResponse();
		    iphoneobj.setName("IPPhonesGroup");
		    iphoneobj.setEmail("IPPhonesGroup");
			//obj.setLoginname(dto.getLoginName());
			list.add(iphoneobj);
			
			//Staff Email
			emailList = invoiceSettlementMapper.getStaffEmailList(reqDTO);
			
			for (EventLogEmailSrhDTO dto : emailList) {
			    EventLogEmailSrhResponse obj = new EventLogEmailSrhResponse();

			    obj.setName(dto.getName());
			    obj.setEmail(dto.getEmail());
			    obj.setLoginname(dto.getLoginName());
			    obj.setType("staff");
				list.add(obj);
			}
			  

			//LOGGER.debug("point 9");
		    EventLogEmailListSrhResponse response = new EventLogEmailListSrhResponse();
			response.setCount(emailList.size());
			response.setTotalCount(emailList.size());
			response.setLimit(reqDTO.getLimit());
			response.setOffset(reqDTO.getOffset());
			response.setSrhList(list);
			return response;
			
		}
}
