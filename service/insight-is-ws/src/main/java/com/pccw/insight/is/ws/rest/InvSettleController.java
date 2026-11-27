package com.pccw.insight.is.ws.rest;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import com.pccw.insight.is.util.ExposedResourceMessageBundleSource;
import com.pccw.insight.is.util.InsightPropertiesUtil;
import com.pccw.insight.is.util.exception.InsightApplicationException;
import com.pccw.insight.is.util.ws.BaseController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.FileCopyUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.pccw.insight.is.InvSettleConstants;
import com.pccw.insight.is.dto.BatchUpdateCostItemDTO;
import com.pccw.insight.is.dto.CNOriginalInvoiceInfoDTO;
import com.pccw.insight.is.dto.CNOriginalInvoiceReceivingInfoDTO;
import com.pccw.insight.is.dto.CNOriginalInvoicesDTO;
import com.pccw.insight.is.dto.CnCostItemsRequestDTO;
import com.pccw.insight.is.dto.CopyISRequestDTO;
import com.pccw.insight.is.dto.CostItemDTO;
import com.pccw.insight.is.dto.CostItemReceivingDTO;
import com.pccw.insight.is.dto.CrBatchPaymentDTO;
import com.pccw.insight.is.dto.CreateInvoiceRequestDTO;
import com.pccw.insight.is.dto.DeleteInvoiceItemDTO;
import com.pccw.insight.is.dto.EventLogEmailSrhDTO;
import com.pccw.insight.is.dto.ISVoucherDTO;
import com.pccw.insight.is.dto.ISVoucherMatchCiDTO;
import com.pccw.insight.is.dto.ImportLineItemDatabaseValueDTO;
import com.pccw.insight.is.dto.ImportLineItemsRequestDTO;
import com.pccw.insight.is.dto.InsertISEventLogDTO;
import com.pccw.insight.is.dto.InsertISLineItemEventLogDTO;
import com.pccw.insight.is.dto.InvHeaderDTO;
import com.pccw.insight.is.dto.InvHeaderSignedCompanyDTO;
import com.pccw.insight.is.dto.InvoiceSearchListDTO;
import com.pccw.insight.is.dto.LinkCostItemDTO;
import com.pccw.insight.is.dto.MatchCiInfoSrhListDTO;
import com.pccw.insight.is.dto.MatchCostItemSearchListDTO;
import com.pccw.insight.is.dto.MatchReceiptDTO;
import com.pccw.insight.is.dto.MatchedCostItemDTO;
import com.pccw.insight.is.dto.PurchaseDetailDTO;
import com.pccw.insight.is.dto.SaveIsMatchCiDTO;
import com.pccw.insight.is.dto.SelectedIdDTO;
import com.pccw.insight.is.dto.UpdateInvoiceLineItemDTO;
import com.pccw.insight.is.dto.UpdateInvoiceRequestDTO;
import com.pccw.insight.is.dto.ValidateInvoiceSubmitDTO;
import com.pccw.insight.is.dto.VendorListRequestDTO;
import com.pccw.insight.is.exchange.*;
import com.pccw.insight.is.service.CommonService;
import com.pccw.insight.is.service.CrService;
import com.pccw.insight.is.service.ImportPaymentReferenceService;
import com.pccw.insight.is.service.InvSettleSevice;

@RestController
@RequestMapping("is")
public class InvSettleController extends BaseController {
	private static final Logger LOGGER = LoggerFactory.getLogger(InvSettleController.class);

	@Autowired
	@Qualifier("importPaymentReferenceServiceImpl")
	private ImportPaymentReferenceService importPaymentReferenceService;

	@Autowired
	@Qualifier("invSettleServiceImpl")
	private InvSettleSevice invSettleService;

	@Autowired
	@Qualifier("commonServiceImpl")
	private CommonService commonService;

	@Autowired
	@Qualifier("crServiceImpl")
	private CrService crService;

	@Autowired
	transient private InsightPropertiesUtil insightPropertiesUtil;

	@Autowired
	transient private ExposedResourceMessageBundleSource messageSource;

	// IS Service Spec - 127. Validate Payment Reference
	@RequestMapping(value = "/validatePaymentReferences", method = RequestMethod.POST, produces = "application/json")
	public ValidatePaymentReferenceResponse validatePaymentReferences(
			@RequestHeader(value = "username", required = false) String username,
			@RequestBody UpdatePaymentReferencesRequest request) throws InsightApplicationException {
		return importPaymentReferenceService.validatePaymentReference(request);
	}

	// IS Service Spec - 128. Update Payment Reference
	@RequestMapping(value = "/updatePaymentReferences", method = RequestMethod.POST, produces = "application/json")
	public UpdatePaymentReferencesResponse updatePaymentReferences(
			@RequestHeader(value = "username", required = false) String username,
			@RequestBody UpdatePaymentReferencesRequest request) throws InsightApplicationException {

		// LOGGER.debug("WS 128 success!");
		//
		// List<DisbursementNumberListDTO> dtoArray = new
		// ArrayList<DisbursementNumberListDTO>();
		// DisbursementNumberListDTO dto = new DisbursementNumberListDTO();
		// dto.setDisbursementNumber(111);
		// dto.setDatabase("haha");
		// dtoArray.add(dto);
		//
		// UpdatePaymentReferencesResponse response = new
		// UpdatePaymentReferencesResponse();
		// response.setDisbursementNumberList(dtoArray);

		return importPaymentReferenceService.updatePaymentReferences(username, request);
	}

	// IS Service Spec - 145. Export Invoice
	@RequestMapping(value = "/invoice/export", method = RequestMethod.GET, produces = "application/json")
	public List<ExportCSVResponse> export(@RequestParam(value = "invoice_ids") List<Integer> invoiceIds)
			throws InsightApplicationException {

		return invSettleService.export(invoiceIds);
	}

	// IS Service Spec - 12. Generate PDF for Selected Invoice
	@RequestMapping(value = "/generatePDF", method = RequestMethod.GET, produces = "application/json")
	public GenerateInvoicePDFListResponse generatePDF(@RequestParam(value = "invoice_id") List<Integer> invoiceIds,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		LOGGER.debug("InvSettleController.generatePDF begin");
		LOGGER.debug("invoiceId.size : " + (invoiceIds != null ? invoiceIds.size() : ""));
		GenerateInvoicePDFListResponse response = invSettleService.generateInvoicePDF(invoiceIds, username);
		LOGGER.debug("InvSettleController.generatePDF end");
		return response;
//		String filename = "IS_Print.pdf";
//
//		String mimeType = URLConnection.guessContentTypeFromName(filename);
//		if (mimeType == null) {
//			LOGGER.debug("mimetype is not detectable, will take default");
//			mimeType = "application/octet-stream";
//		}
//
//		LOGGER.debug("mimetype : " + mimeType);
//
//		response.setContentType(mimeType);
//
//		/*
//		 * "Content-Disposition : inline" will show viewable types [like
//		 * images/text/pdf/anything viewable by browser] right on browser while
//		 * others(zip e.g) will be directly downloaded [may provide save as
//		 * popup, based on your browser setting.]
//		 */
//		response.setHeader("Content-Disposition", String.format("inline; filename=\"" + filename + "\""));
//
//		/*
//		 * "Content-Disposition : attachment" will be directly download, may
//		 * provide save as popup, based on your browser setting
//		 */
//		// response.setHeader("Content-Disposition", String.format("attachment;
//		// filename=\"%s\"", file.getName()));
//
//		response.setContentLength(report.length);
//
//		OutputStream output;
//		try {
//			output = response.getOutputStream();
//			output.write(report);
//			output.close();
//
//		} catch (IOException e) {
//			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
//					messageSource.getMessage("IS.IS.E0501", null, null));
//		}

	}

	// IS Service Spec - 21. Generate PR by invoice
	@RequestMapping(value = "/generatePR", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody GeneratePrResponse generatePR(@RequestBody GeneratePRRequest generatePRList,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		LOGGER.debug("InvSettleController.generatePR begin");
		LOGGER.debug("invoiceId : " + generatePRList.getInvoiceId());
		GeneratePrResponse response = invSettleService.generatePR(generatePRList.getInvoiceId(), username);
		LOGGER.debug("InvSettleController.generatePR end");
		return response;
	}

	// IS Service Spec - 32. List matched cost items
	@RequestMapping(value = "/invoice/lineitem/costItem/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody MatchedCostItemListResponse getCostItemList(
			@RequestParam(value = "invoice_id") Integer invoiceId,
			@RequestParam(value = "invoice_line_item_id") Integer invoiceLineItemId,
			@RequestParam(value = "invoice_print", required = false, defaultValue = "false") Boolean invoicePrint,
			@RequestHeader(value = "username", required = false) String username,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) int offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) int limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_MATCHED_COSTITEM_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false, defaultValue = InvSettleConstants.SORT_SEQ_DEFAULT) String sortSequence,
			@RequestParam(value = "all_data", required = false) Boolean allData) throws InsightApplicationException {
		LOGGER.debug("InvSettleController.getCostItemList begin");
		LOGGER.debug("invoiceLineitemId : " + invoiceLineItemId);
		MatchedCostItemListResponse response = invSettleService.getCostItemList(invoiceId, invoiceLineItemId,
				invoicePrint, offset, limit, sortBy, sortSequence, allData);
		LOGGER.debug("InvSettleController.getCostItemList end");
		return response;
	}

	// IS Service Spec - 35. Retrieve Line Item Detail
	@RequestMapping(value = "/lineItem/{invoiceLineItemId}", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody InvoiceLineItemResponse getInvoiceLineItem(@PathVariable Integer invoiceLineItemId,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		LOGGER.debug("InvSettleController.getInvoiceLineItem begin");
		LOGGER.debug("invoiceLineitemId : " + invoiceLineItemId);
		InvoiceLineItemResponse response = invSettleService.getInvoiceLineItem(invoiceLineItemId);
		LOGGER.debug("InvSettleController.getInvoiceLineItem end");
		return response;
	}

	// IS Service Spec - 33. Retrieve list of matched cost items receiving
	// information
	@RequestMapping(value = "/costItem/receiving/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CostItemReceivingListResponse getCostItemReceivingList(
			@RequestParam(value = "cost_item_id") Integer costItemId,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) int offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) int limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_CREATEDATE_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false, defaultValue = InvSettleConstants.SORT_SEQ_DEFAULT) String sortSequence,
			@RequestParam(value = "all_data", required = false) Boolean allData) throws InsightApplicationException {
		LOGGER.debug("InvSettleController.getCostItemReceivingList begin");
		CostItemReceivingListResponse response = invSettleService.getCostItemReceivingList(costItemId, offset, limit,
				sortBy, sortSequence, allData);
		LOGGER.debug("InvSettleController.getCostItemReceivingList end");
		return response;
	}

	// IS Service Spec - 38. Register Invoice(s)
	@RequestMapping(value = "/registerInvoices", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody RegisterInvoiceListResponse registerInvoices(
			@RequestBody RegisterInvoiceListRequest invoiceList,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		LOGGER.debug("InvSettleController.registerInvoices begin");
		LOGGER.debug("registerInvoiceList.size : " + invoiceList.getRegisterInvoiceList().size());
		RegisterInvoiceListResponse response = invSettleService.registerInvoices(invoiceList, username);
		LOGGER.debug("InvSettleController.registerInvoices end");
		return response;
	}
    
	// IS Service Spec - 5. List Invoice Status
	@RequestMapping(value = "/invoiceStatus/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody InvStatusListResponse getInvoiceStatus() throws InsightApplicationException {

		InvStatusListResponse response = invSettleService.getInvoiceStatus();

		return response;
	}
    
	// IS Service Spec - 7. List Payment Flag 
	@RequestMapping(value = "/paymentFlag/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody PaymentFlagListResponse getPaymentFlag() throws InsightApplicationException {

		PaymentFlagListResponse response = invSettleService.getPaymentFlag();

		return response;
	}
    
	// IS Service Spec - 15. List Currency
	@RequestMapping(value = "/currency/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CurrencyListResponse getCurrency() throws InsightApplicationException {

		CurrencyListResponse response = invSettleService.getCurrency();
		return response;
	}
 
	// IS Service Spec - 26. List Transation Code
	@RequestMapping(value = "/transactionCost/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody TransactionCostListResponse getTransactionCost() throws InsightApplicationException {
		TransactionCostListResponse response = invSettleService.getTransactionCost();
		return response;
	}
    
	// IS Service Spec - 28. List Line Item Requester
	// Waiting for moving to PCT project
	@RequestMapping(value = "/lineItemRequester/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody LineItemRequesterListResponse getLineItemRequester() throws InsightApplicationException {

		LineItemRequesterListResponse response = invSettleService.getLineItemRequester();
		return response;
	}

	// IS Service Spec - 27. List Tax Code
	@RequestMapping(value = "/taxCode/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody TaxCodeListResponse getTaxCode(
			@RequestParam(value = "sign_co_id", required = false) String signCoId,
			@RequestParam(value = "charge_type", required = false) String chargeType)
					throws InsightApplicationException {
		LOGGER.debug("Get Tax Code Controller");
		LOGGER.debug("Parameter signCoid " + signCoId + " ChargeType " + chargeType);

		TaxCodeListResponse response = new TaxCodeListResponse();
		try {
			response = invSettleService.getTaxCode(signCoId, chargeType);
		} catch (Exception ex) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, messageSource.getMessage("IS.IS.E0502", null, null));
		}
		return response;
	}

	// IS Service Spec - 34. List Invoice Payment History
	@RequestMapping(value = "/paymentHistory/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody PaymentHistoryListResponse getPaymentHistory(
			@RequestParam(value = "invoice_id", required = false) String invoiceId,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) int offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) int limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_CREATEDATE_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false, defaultValue = InvSettleConstants.SORT_SEQ_DEFAULT) String sortSequence)
					throws InsightApplicationException {
		LOGGER.debug("paymentHistory Controller");
		LOGGER.debug("Parameter invoiceId " + invoiceId);

		PaymentHistoryListResponse response = invSettleService.getPaymentHistory(invoiceId, offset, limit, sortBy,
				sortSequence);
		return response;

	}

	// IS Service Spec - 13. Copy Invoice
	@RequestMapping(value = "/invoice/copy", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody CopyISResponse copyIS(@RequestBody CopyISRequest req,
			@RequestHeader(value = "username") String username) throws InsightApplicationException {
		LOGGER.debug("Copy Controller");

		CopyISRequestDTO reqDTO = new CopyISRequestDTO();
		reqDTO.setInvoiceId(req.getInvoiceId());
		reqDTO.setPeriodFrom(req.getPeriodFrom());
		reqDTO.setPeriodTo(req.getPeriodTo());
		reqDTO.setUserName(username);

		CopyISResponse response = invSettleService.copyIS(reqDTO);

		return response;

	}

	// 6. List IS users added by yoelin
	@RequestMapping(value = "/userRole/list", method = RequestMethod.GET, produces = "application/json; charset=UTF-8")
	public @ResponseBody UserRoleListResponse getUserRole(
			@RequestParam(value = "invoice_id", required = false) Integer invoiceId,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		LOGGER.debug("Get User Role Controller");
		LOGGER.debug("Parameter invId " + invoiceId);
		LOGGER.debug("username : " + username);

		UserRoleListResponse response = invSettleService.getUserRole(invoiceId, username);
		// UserRoleResponse response =invSettleService.getUserList();
		return response;

	}

	// IS Service Spec - 121. Get Cost Item Info
	@RequestMapping(value = "/costItem/getCostItemInfo", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CostItemInfoListResponse getCostItemInfo(
			@RequestParam(value = "selected_id_list", required = true) List<Integer> sidList,
			@RequestParam(value = "period_quantity", required = true) BigDecimal periodQuantity)
					throws InsightApplicationException {

		CostItemInfoListResponse response = invSettleService.getCostItemInfo(sidList, periodQuantity);
		// UserRoleResponse response =invSettleService.getUserList();
		return response;

	}

	// IS Service Spec - 22. List Invoice Line Item
	@RequestMapping(value = "/invoice/lineItem/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody LineItemResponse getLineItem(@RequestParam(value = "invoice_id") int invoiceId,
			@RequestParam(value = "record_type", required = false) String recordType,
			@RequestParam(value = "line_status", required = false) String lineStatus,			
			@RequestParam(value = "vendor_ref", required = false) String vendorRef,
			@RequestParam(value = "po_no", required = false) String poNo,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) int offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) int limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false, defaultValue = InvSettleConstants.SORT_SEQ_DEFAULT) String sortSequence,
			@RequestParam(value = "all_data", required = false) Boolean allData) throws InsightApplicationException {

		LineItemResponse response = invSettleService.getLineItem(invoiceId, recordType, lineStatus,
				vendorRef, poNo, offset, limit, sortBy, sortSequence, allData);
		return response;

	}

	
	// 3. List vendor group added by yoelin
	// IS Service Spec - 03. List Vendor Group
	@RequestMapping(value = "/vendorGroup/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody VendorGroupListResponse getVendorGroup() throws InsightApplicationException {
		LOGGER.debug("Get Vendor Group Controller");

		VendorGroupListResponse response = invSettleService.getVendorGroup();

		return response;

	}

	
	// 4. List vendor type added by yoelin  
	// IS Service Spec - 04. List Vendor Type
	@RequestMapping(value = "/vendorType/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody VendorTypeListResponse getVendorType() throws InsightApplicationException {
		LOGGER.debug("Get Vendor Type Controller");

		VendorTypeListResponse response = invSettleService.getVendorType();

		return response;

	}
     
	// IS Service Spec - 29. List IS Line Item Event Log
	@RequestMapping(value = "/invoice/lineItem/eventLog/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody EventLogListResponse getIsLineItemEventLog(
			@RequestParam(value = "invoice_id", required = true) String invoiceId,
			@RequestParam(value = "lineItem_id", required = true) String lineItemId,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) int offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) int limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_LINEITEM_EVENTLOG_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false, defaultValue = InvSettleConstants.SORT_SEQ_DEFAULT) String sortSequence,
			@RequestParam(value = "all_data", required = false, defaultValue = "false") Boolean allData)
					throws InsightApplicationException {
		LOGGER.debug("Get Event Log Controller");

		EventLogListResponse response = invSettleService.getIsLineItemEventLog(invoiceId, lineItemId, offset, limit,
				sortBy, sortSequence, allData);

		return response;

	}

	@RequestMapping(value = "/eventLog/attachment/{id}", method = RequestMethod.GET)
	public void downloadEventLogAttachment(HttpServletResponse response, @PathVariable int id)
			throws IOException, InsightApplicationException {

		EventLogAttachedDocumentResponse attachmentResponse = invSettleService.getEventLogAttachedDocument(id, false);

		File file = new File(insightPropertiesUtil.getEventLogImageFileSourcePath() + File.separator
				+ attachmentResponse.getAttachmentFilename());

		if (!file.exists()) {
			String errorMessage = "Sorry. The file you are looking for does not exist";
			LOGGER.error(errorMessage);
			OutputStream outputStream = response.getOutputStream();
			outputStream.write(errorMessage.getBytes(Charset.forName("UTF-8")));
			outputStream.close();
			return;
		}

		String mimeType = URLConnection.guessContentTypeFromName(file.getName());
		if (mimeType == null) {
			LOGGER.debug("mimetype is not detectable, will take default");
			mimeType = "application/octet-stream";
		}

		LOGGER.debug("mimetype : " + mimeType);

		response.setContentType(mimeType);

		/*
		 * "Content-Disposition : inline" will show viewable types [like
		 * images/text/pdf/anything viewable by browser] right on browser while
		 * others(zip e.g) will be directly downloaded [may provide save as
		 * popup, based on your browser setting.]
		 */
		response.setHeader("Content-Disposition", String.format("inline; filename=\"" + file.getName() + "\""));

		/*
		 * "Content-Disposition : attachment" will be directly download, may
		 * provide save as popup, based on your browser setting
		 */
		// response.setHeader("Content-Disposition", String.format("attachment;
		// filename=\"%s\"", file.getName()));

		response.setContentLength((int) file.length());

		InputStream inputStream = new BufferedInputStream(new FileInputStream(file));

		// Copy bytes from source to destination(outputstream in this example),
		// closes both streams.
		FileCopyUtils.copy(inputStream, response.getOutputStream());
	}
    
	// IS Service Spec - 20. Retrieve IS Line Event Log Attached Document
	@RequestMapping(value = "/invoice/eventLog/{id}", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody EventLogAttachedDocumentResponse getEventLogAttachedDocument(@PathVariable int id,
			@RequestParam(value = "with_attachment", required = false) Boolean withAttachment)
					throws InsightApplicationException {

		LOGGER.debug("EventLogAttachedDocumentResponse");
		EventLogAttachedDocumentResponse response = invSettleService.getEventLogAttachedDocument(id, withAttachment);

		return response;
	}

	// IS Service Spec - 2. Search Vendor
	@RequestMapping(value = "/vendor/list", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody VendorListResponse getVendorList(@Valid @RequestBody VendorListRequest req,
			BindingResult result) throws InsightApplicationException {

		validateReqParams(result);

		LOGGER.debug("Vendor List");
		LOGGER.debug("limit :" + insightPropertiesUtil.getLimit());
		VendorListRequestDTO reqDTO = new VendorListRequestDTO();
		if (req != null) {
			if (req.getEpicorVendorCode() != null) {
				reqDTO.setEpicorCode(req.getEpicorVendorCode());
			}

			if (req.getVendorGroupId() != null) {
				reqDTO.setId(req.getVendorGroupId());
			}

			if (req.getVendorType() != null) {
				reqDTO.setType(req.getVendorType());
			}

			if (req.getVendorName() != null) {
				reqDTO.setCoName(req.getVendorName());
			}

			if (req.getVendorAddr() != null) {
				reqDTO.setAddress(req.getVendorAddr());
			}

			if (req.getLimit() != null) {
				reqDTO.setLimit(req.getLimit());
			} else {
				reqDTO.setLimit(insightPropertiesUtil.getLimit());
			}

			if (req.getOffset() != null) {
				reqDTO.setOffset(req.getOffset());
			} else {
				reqDTO.setOffset(new Integer(0));
			}

			if (req.getSortBy() != null) {
				reqDTO.setSortBy(req.getSortBy());
			} else {
				reqDTO.setSortBy("CoName");
			}

			if (req.getSortSequence() != null) {
				reqDTO.setSortSequence(req.getSortSequence());
			} else {
				reqDTO.setSortSequence("ASC");
			}
			
			if (req.getInclusive() != null) {
				reqDTO.setInclusive(req.getInclusive());
			} else {
				reqDTO.setInclusive(new Boolean(true));
			}

		} else {
			reqDTO.setLimit(insightPropertiesUtil.getLimit());
			reqDTO.setOffset(new Integer(0));
			reqDTO.setSortBy("CoName");
			reqDTO.setSortSequence("ASC");
			reqDTO.setInclusive(new Boolean(true));
		}
		VendorListResponse response = invSettleService.getVendorList(reqDTO);

		return response;

	}

//	@RequestMapping(value = "/lineItem", method = RequestMethod.POST, produces = "application/json")
//	public @ResponseBody CreateLineItemListResponse createLineItem(@RequestBody CreateLineItemRequest req,
//			@RequestHeader(value = "username") String username) throws InsightApplicationException {
//		Integer invoiceId = req.getInvoiceId();
//
//		List<LineItemListRequestDTO> lineItemList = new ArrayList<LineItemListRequestDTO>();
//		LineItemListRequest request = null;
//		for (int i = 0; i < req.getLineItemList().size(); i++) {
//			LineItemListRequestDTO dto = new LineItemListRequestDTO();
//			request = req.getLineItemList().get(i);
//			dto.setInvoiceAmt(request.getInvoiceAmt());
//			dto.setDisputeAmt(request.getDisputeAmt());
//			dto.setPaidAmt(request.getPaidAmt());
//			dto.setPaymentAmt(request.getPaymentAmt());
//			dto.setPeriodFrom(request.getPeriodFrom());
//			dto.setPeriodTo(request.getPeriodTo());
//			dto.setCnOffsetAmt(request.getCnOffsetAmt());
//			dto.setItemTaxAmt(request.getItemTaxAmt());
//			dto.setItemReverseTaxAmt(request.getItemReverseTaxAmt());
//			dto.setInvoiceLine(request.getInvoiceLine());
//			dto.setDescription(request.getDescription());
//			dto.setChargeQty(request.getChargeQty());
//			dto.setVendorRef(request.getVendorRef());
//			dto.setPoNum(request.getPoNum());
//			dto.setLineStatus(request.getLineStatus());
//			dto.setNettingFlag(request.getNettingFlag());
//
//			dto.setTaxFlag(request.getTaxFlag());
//			dto.setGlCode(request.getGlCode());
//			dto.setTaxCode(request.getTaxCode());
//			dto.setPrRequester(request.getPrRequester());
//			dto.setCurrentStep(request.getCurrentStep());
//			dto.setInvoiceStatus(request.getInvoiceStatus());
//			dto.setInvCurrentStep(request.getInvCurrentStep());
//			lineItemList.add(dto);
//
//		}
//		CreateLineItemListResponse response = invSettleService.createLineItem(invoiceId, lineItemList, username);
//
//		return response;
//
//	}

	// IS Service Spec - 11. Update Invoice Header Detail
	@Transactional(rollbackFor = Exception.class)
	@RequestMapping(value = "/updateInvoice", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody UpdateInvoiceResponse updateInvoice(@RequestBody UpdateInvoiceRequest req,
			@RequestHeader(value = "username") String username) throws InsightApplicationException {

		/*
		 * if (-1 == req.getInvoiceId() ||
		 * StringUtils.isEmpty(req.getInvoiceNo()) ||
		 * StringUtils.isEmpty(req.getCnVerifier()) ||
		 * StringUtils.isEmpty(req.getFunctionalVerifier()) ||
		 * StringUtils.isEmpty(req.getVoucherProcessor())) { throw new
		 * InsightApplicationException(InsightApplicationException.
		 * CUSTOM_EXCEPTION, "System Error"); }
		 */

		Calendar now = Calendar.getInstance();
		Timestamp nowTs = new Timestamp(now.getTimeInMillis());

		String nextAction = req.getNextAction();
		String nextActionParm = req.getNextActionParm();
		String nextActionObjStep = req.getNextActionObjStep();
		String invoiceStatusValue = req.getInvoiceStatusValue();
		Integer invCurrentStep = req.getInvCurrentStep();

		Boolean saveLineItemOnly = req.getSaveLineItemOnly();
		if (saveLineItemOnly == null) {
			saveLineItemOnly = new Boolean(false);
		}

		Integer saveLineItemLineNumber = req.getSaveLineItemLineNumber();
		if (saveLineItemLineNumber == null) {
			saveLineItemLineNumber = new Integer(-1);
		}

		List<DeleteInvoiceItemRequest> delItemRequestList = req.getDelItemList();
		List<DeleteInvoiceItemDTO> delItemList = new ArrayList<DeleteInvoiceItemDTO>();

		if (delItemRequestList != null && delItemRequestList.size() > 0) {
			for (DeleteInvoiceItemRequest delItemReq : delItemRequestList) {
				delItemList.add(new DeleteInvoiceItemDTO(delItemReq.getItemType(), delItemReq.getItemId()));
			}
		}

		List<InsertISEventLogRequest> eventLogList = req.getEventLogList();

		UpdateInvoiceRequestDTO reqDTO = new UpdateInvoiceRequestDTO();

		reqDTO.setInvoiceId(req.getInvoiceId());
		LOGGER.debug("invoiceId " + req.getInvoiceId());
		reqDTO.setSignedCompanyId(req.getSignedCompanyId());
		reqDTO.setVendorCode(req.getVendorCode());
		reqDTO.setInvoiceNo(req.getInvoiceNo());
		reqDTO.setNormalizedInvoiceNo(req.getNormalizedInvoiceNo());
		reqDTO.setReceiveDate(req.getReceiveDate());
		reqDTO.setInvoiceDate(req.getInvoiceDate());
		reqDTO.setPaymentDueDate(req.getPaymentDueDate());
		reqDTO.setCurrency(req.getCurrency());
		reqDTO.setInvoiceAmt(req.getInvoiceAmt());
		reqDTO.setOtherSignedCompany(req.getOtherSignedCompany());
		reqDTO.setPayToCode(req.getPayToCode());
		reqDTO.setPaymentCode(req.getPaymentCode());
		reqDTO.setNettingFlag(req.getNettingFlag());
		reqDTO.setCnVerifier(req.getCnVerifier());
		reqDTO.setFunctionalVerifier(req.getFunctionalVerifier());
		reqDTO.setPaymentProcesor(req.getPaymentProcessor());
		reqDTO.setVoucherProcessor(req.getVoucherProcessor());
		reqDTO.setUsername(username);

		List<UpdateInvoiceLineItemDTO> lineItemList = this.prepareLineItemDTOList(reqDTO, req.getLineItemList(),
				new Integer(req.getInvoiceId()), nowTs, username);

		UpdateInvoiceResponse response = invSettleService.updateInvoice(reqDTO, eventLogList, delItemList, lineItemList,
				nextAction, nextActionParm, nextActionObjStep, invoiceStatusValue, invCurrentStep, saveLineItemOnly,
				saveLineItemLineNumber, username);

		// LOGGER.debug("Success, manually roll back");
		// throw new
		// InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
		// "Manually roll back for testing");

		return response;

	}

	// IS Service Spec - 44. List Invoice Linked CN Detail
	@RequestMapping(value = "/invoice/linkedCreditNote/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CreditNoteDetailListResponse getLinkedCreditNoteDetail(
			@RequestParam(value = "invoice_id", required = true) Integer invoiceId,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) Integer offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) Integer limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false) String sortSequence)
					throws InsightApplicationException {

		LOGGER.debug("CreditNoteDetailListResponse");
		if (limit != null) {
			Integer systemLimit = Integer.valueOf(InvSettleConstants.LIMIT_MAX);
			if (limit > systemLimit) {
				limit = systemLimit;
			}
		}

		CreditNoteDetailListResponse response = invSettleService.getLinkedCreditNoteDetail(invoiceId, offset, limit,
				sortBy, sortSequence);

		return response;
	}
	
	// IS Service Spec - 16. Search Pay To 
	@RequestMapping(value = "/payTo/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody PayToListResponse getPayToCode(
			@RequestParam(value = "signed_company_id") Integer signedCompanyId,
			@RequestParam(value = "vendor_code") String vendorCode, @RequestHeader(value = "username") String username,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) Integer offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) Integer limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_PAYTOCODE_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false) String sortSequence)
					throws InsightApplicationException {
		LOGGER.debug("vendorCode: {}", vendorCode);
		LOGGER.debug("signed_company_id : " + signedCompanyId);
		if (limit != null) {
			Integer systemLimit = Integer.valueOf(InvSettleConstants.LIMIT_MAX);
			if (limit > systemLimit) {
				limit = systemLimit;
			}
		}
		return invSettleService.getPayToCode(signedCompanyId, vendorCode, username, offset, limit, sortBy,
				sortSequence);
	}

	// IS Service Spec - 17. List Payment Type
	@RequestMapping(value = "/paymentType/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody PaymentTypeListResponse getPaymentType(
			@RequestParam(value = "signed_company_id") Integer signedCompanyId,
			@RequestHeader(value = "username") String username) throws InsightApplicationException {

		LOGGER.debug("signed_company_id : " + signedCompanyId);

		return invSettleService.getPaymentType(signedCompanyId, username);
	}

	//IS Service Spec - 10. Insert Invoice Header detail
	@RequestMapping(value = "/createInvoice", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody CreateInvoiceResponse createInvoice(@RequestHeader(value = "username") String username,
			@Valid @RequestBody CreateInvoiceRequest req, BindingResult result) throws InsightApplicationException {

		validateReqParams(result);

		/*
		 * if (StringUtils.isEmpty(req.getInvoiceNo()) ||
		 * StringUtils.isEmpty(req.getNormalizedInvoiceNo())) { throw new
		 * InsightApplicationException(InsightApplicationException.
		 * CUSTOM_EXCEPTION, "System Error"); }
		 */

		CreateInvoiceRequestDTO reqDTO = new CreateInvoiceRequestDTO();

		reqDTO.setSignedCompanyId(req.getSignedCompanyId());
		LOGGER.debug("signed_company_id " + req.getSignedCompanyId());
		reqDTO.setVendorCode(req.getVendorCode());
		reqDTO.setInvoiceNo(req.getInvoiceNo());
		reqDTO.setNormalizedInvoiceNo(req.getNormalizedInvoiceNo());
		reqDTO.setReceiveDate(req.getReceiveDate());
		reqDTO.setInvoiceDate(req.getInvoiceDate());
		reqDTO.setPaymentDueDate(req.getPaymentDueDate());
		reqDTO.setCurrency(req.getCurrency());
		reqDTO.setInvoiceAmt(req.getInvoiceAmt());
		reqDTO.setOtherSignedCompany(req.getOtherSignedCompany());
		reqDTO.setPayToCode(req.getPayToCode());
		reqDTO.setPaymentCode(req.getPaymentCode());
		reqDTO.setNettingFlag(req.getNettingFlag());
		reqDTO.setCnVerifier(req.getCnVerifier());
		reqDTO.setFunctionalVerifier(req.getFunctionalVerifier());
		reqDTO.setPaymentProcesor(req.getPaymentProcessor());
		reqDTO.setVoucherProcessor(req.getVoucherProcessor());
		reqDTO.setUsername(username);
		reqDTO.setInvoiceStatus( (req.getInvoiceStatus()==null || "".equalsIgnoreCase(req.getInvoiceStatus())) ? "Saved" : req.getInvoiceStatus()  );   //Added by Alan Ko
				

		CreateInvoiceResponse response = invSettleService.createInvoice(reqDTO);

		InsertISEventLogResponse eventLogResponse = null;
		InsertISEventLogRequest eventLogRequest = null;

		// insert event Log

		List<InsertISEventLogRequest> eventLogList = req.getEventLogList();
		if (eventLogList != null && eventLogList.size() > 0) {
			for (int i = 0; i < eventLogList.size(); i++) {
				eventLogRequest = eventLogList.get(i);
				InsertISEventLogDTO reqEventLogDTO = new InsertISEventLogDTO();
				reqEventLogDTO.setInvoiceId(response.getInvoiceId());
				reqEventLogDTO.setEventType(eventLogRequest.getEventType());
				reqEventLogDTO.setEventDetail(eventLogRequest.getEventDetail());
				reqEventLogDTO.setAttachmentFilename(eventLogRequest.getAttachmentFilename());
				reqEventLogDTO.setAttachmentUploadContent(eventLogRequest.getAttachmentUploadContent());
				reqEventLogDTO.setEmailAddress(eventLogRequest.getEmailAddress());
				reqEventLogDTO.setFilter1(eventLogRequest.getFilter1()); //Added by Alan Ko

				eventLogResponse = invSettleService.insertISEventLog(reqEventLogDTO, username);

				if (!eventLogResponse.getSendEmailResult()) {
					response.setSendEmailResult(false);
				}

				LOGGER.debug("Event Log Inserted");
			}
		}

		return response;

	}

	// IS Service Spec - 8. Invoice Search Listing
	@RequestMapping(value = "/invoice/list", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody InvoiceSearchListResponse getInvoiceSearch(@RequestBody InvoiceSearchRequest req,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {

		InvoiceSearchListDTO reqDTO = new InvoiceSearchListDTO();

		reqDTO.setInvoiceID(req.getInvoiceID());
		reqDTO.setSignedCompanyID(req.getSignedCompanyID());
		reqDTO.setVendorCode(req.getVendorCode());
		reqDTO.setVendorGroup(req.getVendorGroup());
		reqDTO.setOverDue(req.getOverDue());
		reqDTO.setInvoiceIDFrom(req.getInvoiceIDFrom());
		reqDTO.setInvoiceIDTo(req.getInvoiceIDTo());
		reqDTO.setPaymentFlag(req.getPaymentFlag());
		reqDTO.setInvoiceNo(req.getInvoiceNo());
		reqDTO.setInvoiceDateFrom(req.getInvoiceDateFrom());
		reqDTO.setInvoiceDateTo(req.getInvoiceDateTo());
		reqDTO.setVipVendor(req.getVipVendor());
		reqDTO.setPaymentDueDateFrom(req.getPaymentDueDateFrom());
		reqDTO.setPaymentDueDateTo(req.getPaymentDueDateTo());
		reqDTO.setStatusChangeFrom(req.getStatusChangeFrom());
		reqDTO.setStatusChangeTo(req.getStatusChangeTo());
		if(req.getStatusList() != null && req.getStatusList().size() > 0){
			List<String> statusList = new ArrayList<String>();
			for(StatusRequest status : req.getStatusList()){
				statusList.add(status.getStatus());
			}
			reqDTO.setStatusList(statusList);
		}
		reqDTO.setCreator(req.getCreator());
		reqDTO.setCnVerifier(req.getCnVerifier());
		reqDTO.setFunctionalVerifier(req.getFunctionalVerifier());
		reqDTO.setCostItemID(req.getCostItemID());
		reqDTO.setVendorRef(req.getVendorRef());
		reqDTO.setPoNum(req.getPoNum());
		reqDTO.setProjectNum(req.getProjectNum());
		reqDTO.setSrNum(req.getSrNum());
		reqDTO.setPrID(req.getPrID());
		reqDTO.setOffset(req.getOffset());
		reqDTO.setVendorType(req.getVendorType());
		if (req.getOffset() != null && req.getOffset() > 0) {
			reqDTO.setOffset(req.getOffset());
		} else {
			reqDTO.setOffset(Integer.parseInt(InvSettleConstants.OFFSET_DEFAULT));
		}
		if (req.getLimit() != null && req.getLimit() > 0) {
			reqDTO.setLimit(req.getLimit());
		} else {
			reqDTO.setLimit(Integer.parseInt(InvSettleConstants.LIMIT_DEFAULT));
		}
		reqDTO.setSortBy(req.getSortBy());
		reqDTO.setSortSequence(req.getSortSequence());

		if (req.getIsMyAction() != null) {
			reqDTO.setIsMyAction(req.getIsMyAction());
		} else {
			reqDTO.setIsMyAction(new Boolean(false));
		}

		if (req.getPoNum() != null || req.getSrNum() != null || req.getProjectNum() != null
				|| req.getCostItemID() != null || req.getVendorRef() != null) {
			reqDTO.setCiFlag(true);
		}
		if (req.getPrID() != null) {
			reqDTO.setPrFlag(true);
		}
		if (req.getVendorName() != null) {
			reqDTO.setVendorName(req.getVendorName());
		}
		reqDTO.setUsername(username);
		InvoiceSearchListResponse response = invSettleService.invoiceSearch(reqDTO, username);

		return response;
	}

	// IS Service Spec - 14. Import Invoice Line Item
	@RequestMapping(value = "/lineItem/importLineItems", method = RequestMethod.POST, produces = "application/json")
	public void importLineItems(@RequestBody ImportLineItemsRequest req,
			@RequestHeader(value = "username") String username) throws InsightApplicationException {

		LOGGER.debug("ImportLineItemsResponse");

		if (-1 == req.getInvoiceId() || req.getImportLineItemsContent() == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, messageSource.getMessage("IS.IS.E0502", null, null));
		}

		int invoiceId = req.getInvoiceId();

		ImportLineItemsRequestDTO reqDTO = new ImportLineItemsRequestDTO();
		reqDTO.setInvoiceId(req.getInvoiceId());
		reqDTO.setImportLineItemsContent(req.getImportLineItemsContent());
		reqDTO.setUsername(username);

		ImportLineItemValidateListResponse importLineItemValidation = invSettleService.importLineItemsValidate(reqDTO);
		if (importLineItemValidation.isHasError()) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, 
					messageSource.getMessage("IS.IS.E0503", null, null));
		} else {
			List<ImportLineItemDatabaseValueResponse> importDataResponse = importLineItemValidation
					.getImportDatabaseList();
			List<ImportLineItemDatabaseValueDTO> importDataDTO = new ArrayList<ImportLineItemDatabaseValueDTO>();

			for (ImportLineItemDatabaseValueResponse responseRow : importDataResponse) {
				ImportLineItemDatabaseValueDTO importDataRow = new ImportLineItemDatabaseValueDTO();

				importDataRow.setDesc(responseRow.getDesc());
				importDataRow.setStartDate(responseRow.getStartDate());
				importDataRow.setEndDate(responseRow.getEndDate());
				importDataRow.setQty(responseRow.getQty());
				importDataRow.setVendorRef(responseRow.getVendorRef());
				importDataRow.setPoNumber(responseRow.getPoNumber());
				importDataRow.setInvoiceAmount(responseRow.getInvoiceAmount());
				importDataRow.setDisputedAmount(responseRow.getDisputedAmount());
				importDataRow.setPrRequester(responseRow.getPrRequester());
				importDataRow.setTaxInfo(responseRow.getTaxInfo());
				importDataRow.setGlCode(responseRow.getGlCode());
				importDataDTO.add(importDataRow);
			}
			invSettleService.importLineItems(invoiceId, importDataDTO, username);
		}
	}

	// IS Service Spec - 9. Retrieve Invoice Header Detail
	@RequestMapping(value = "/invoice", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody InvoiceHeaderDetailResponse getInvoiceHeaderDetail(@RequestParam(value = "id", required = true) int id)
			throws InsightApplicationException {

		LOGGER.debug("getInvoiceHeaderDetail");
		InvoiceHeaderDetailResponse response = null;

		try {
			response = invSettleService.getInvoiceHeaderDetail(id);
		} catch (Exception ex) {
			LOGGER.error("Exception thrown when get invoice header detail", ex);
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, messageSource.getMessage("IS.IS.E0504", null, null));
		}

		return response;
	}
	
//	@RequestMapping(value = "/invoice/{id}", method = RequestMethod.GET, produces = "application/json")
//	public @ResponseBody InvoiceHeaderDetailResponse getInvoiceHeaderDetail(@PathVariable int id)
//			throws InsightApplicationException {
//
//		LOGGER.debug("getInvoiceHeaderDetail");
//		InvoiceHeaderDetailResponse response = null;
//
//		try {
//			response = invSettleService.getInvoiceHeaderDetail(id);
//		} catch (Exception ex) {
//			LOGGER.error("Exception thrown when get invoice header detail", ex);
//			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, messageSource.getMessage("IS.IS.E0504", null, null));
//		}
//
//		return response;
//	}

	// IS Service Spec - 45. List Invoice Event Log Type
	@RequestMapping(value = "/invoiceEventLogType/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody EventLogTypeListResponse getEventLogTypeList() throws InsightApplicationException {

		EventLogTypeListResponse eventLogTypeList = commonService.getEventLogType(InvSettleConstants.INV_CODE_TYPE_DOC_TYPE,
				InvSettleConstants.INV_CODE_CAT_EVENT_IS_HDR, InvSettleConstants.SASEARCH_SORTBY_SEQUENCE,
				InvSettleConstants.SORT_SEQ_DEFAULT);

		EventLogTypeListResponse response = new EventLogTypeListResponse();
		List<EventLogTypeResponse> list = new ArrayList<EventLogTypeResponse>();
		for(EventLogTypeResponse type : eventLogTypeList.getEventLogTypeList()){
			if(!(type.getCode().equals("CANCEL") || type.getCode().equals("REJECT") || type.getCode().equals("DENY"))){
				list.add(type);
			}
		}
		response.setEventLogTypeList(list);
		return response;
	}

	// IS Service Spec - 46. List Invoice Line Item Event Log Type
	@RequestMapping(value = "/lineItemEventLogType/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody EventLogTypeListResponse getlineItemEventLogTypeList() throws InsightApplicationException {

		EventLogTypeListResponse response = commonService.getEventLogType(InvSettleConstants.INV_CODE_TYPE_DOC_TYPE,
				InvSettleConstants.INV_CODE_CAT_EVENT_IS_LIN, InvSettleConstants.SASEARCH_SORTBY_SEQUENCE,
				InvSettleConstants.SORT_SEQ_DEFAULT);

		return response;
	}

	// IS Service Spec - 19. Insert IS Event Log
	@RequestMapping(value = "/invoice/eventLog", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody InsertISEventLogResponse insertISEventLog(@RequestBody InsertISEventLogRequest req,
			@RequestHeader(value = "username") String username) throws InsightApplicationException {

		LOGGER.debug("InsertISEvent");

		InsertISEventLogDTO reqDTO = new InsertISEventLogDTO();
		reqDTO.setInvoiceId(req.getInvoiceId());
		reqDTO.setEventType(req.getEventType());
		reqDTO.setEventDetail(req.getEventDetail());
		reqDTO.setAttachmentFilename(req.getAttachmentFilename());
		reqDTO.setOriginalFile(req.getAttachmentFilename());
		reqDTO.setAttachmentUploadContent(req.getAttachmentUploadContent());
		reqDTO.setEmailAddress(req.getEmailAddress());

		InsertISEventLogResponse response = invSettleService.insertISEventLog(reqDTO, username);
		return response;
	}

	// IS Service Spec - 18. List IS Event Log
	@RequestMapping(value = "/invoice/eventLog/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody ISEventLogListResponse getISEventLogList(@RequestParam(value = "invoice_id") Integer invoiceId,
			@RequestParam(value = "type", required = false) String type,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) Integer offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) Integer limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false) String sortSequence,
			@RequestParam(value = "all_data", required = false, defaultValue = "false") Boolean allData)
					throws InsightApplicationException {

		LOGGER.debug("ISEventLogListResponse");
		LOGGER.debug("invoice_id " + invoiceId);
		LOGGER.debug("type " + type);
		if (limit != null) {
			Integer systemLimit = Integer.valueOf(InvSettleConstants.LIMIT_MAX);
			if (limit > systemLimit) {
				limit = systemLimit;
			}
		}

		CommonEventLogListResponse commonResponse = commonService.getCommonEventLogList(invoiceId, type, "ISInv",
				offset, limit, sortBy, sortSequence, allData);

		ISEventLogListResponse response = invSettleService.getISEventLogList(invoiceId, type, commonResponse, offset,
				limit, sortBy, sortSequence);

		return response;
	}
	
	// IS Service Spec - 50. Search Invoice Status
	@RequestMapping(value = "/getStatusStatistic ", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody SearchInvoiceStatusListResponse getSearchInvoiceStatus(@RequestBody InvoiceSearchRequest req,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {

		InvoiceSearchListDTO reqDTO = new InvoiceSearchListDTO();

		reqDTO.setInvoiceID(req.getInvoiceID());
		reqDTO.setSignedCompanyID(req.getSignedCompanyID());
		reqDTO.setVendorCode(req.getVendorCode());
		reqDTO.setVendorGroup(req.getVendorGroup());
		reqDTO.setOverDue(req.getOverDue());
		reqDTO.setInvoiceIDFrom(req.getInvoiceIDFrom());
		reqDTO.setInvoiceIDTo(req.getInvoiceIDTo());
		reqDTO.setPaymentFlag(req.getPaymentFlag());
		reqDTO.setInvoiceNo(req.getInvoiceNo());
		reqDTO.setInvoiceDateFrom(req.getInvoiceDateFrom());
		reqDTO.setInvoiceDateTo(req.getInvoiceDateTo());
		reqDTO.setVipVendor(req.getVipVendor());
		reqDTO.setPaymentDueDateFrom(req.getPaymentDueDateFrom());
		reqDTO.setPaymentDueDateTo(req.getPaymentDueDateTo());
		reqDTO.setStatusChangeFrom(req.getStatusChangeFrom());
		reqDTO.setStatusChangeTo(req.getStatusChangeTo());
		if(req.getStatusList() != null && req.getStatusList().size() > 0){
			List<String> statusList = new ArrayList<String>();
			for(StatusRequest status : req.getStatusList()){
				statusList.add(status.getStatus());
			}
			reqDTO.setStatusList(statusList);
		}
		reqDTO.setCreator(req.getCreator());
		reqDTO.setCnVerifier(req.getCnVerifier());
		reqDTO.setFunctionalVerifier(req.getFunctionalVerifier());
		reqDTO.setCostItemID(req.getCostItemID());
		reqDTO.setVendorRef(req.getVendorRef());
		reqDTO.setPoNum(req.getPoNum());
		reqDTO.setProjectNum(req.getProjectNum());
		reqDTO.setSrNum(req.getSrNum());
		reqDTO.setPrID(req.getPrID());
		reqDTO.setVendorType(req.getVendorType());
		if (req.getIsMyAction() != null) {
			reqDTO.setIsMyAction(req.getIsMyAction());
		} else {
			reqDTO.setIsMyAction(new Boolean(false));
		}

		if (req.getPoNum() != null || req.getSrNum() != null || req.getProjectNum() != null
				|| req.getCostItemID() != null || req.getVendorRef() != null) {
			reqDTO.setCiFlag(true);
		}
		if (req.getPrID() != null) {
			reqDTO.setPrFlag(true);
		}
		if (req.getVendorName() != null) {
			reqDTO.setVendorName(req.getVendorName());
		}
		reqDTO.setUsername(username);

		SearchInvoiceStatusListResponse response = invSettleService.getSearchInvoiceStatus(reqDTO, username);

		return response;
	}

	// IS Service Spec - 30. Insert IS Line Item Event Log
	@RequestMapping(value = "/invoice/lineItem/eventLog", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody InsertISEventLogResponse insertISLineItemEventLog(
			@RequestBody InsertISLineItemEventLogRequest req, @RequestHeader(value = "username") String username)
					throws InsightApplicationException {

		LOGGER.debug("InsertISLineItemEvent");

		InsertISLineItemEventLogDTO reqDTO = new InsertISLineItemEventLogDTO();
		reqDTO.setInvoiceLineItemId(req.getInvoiceLineItemId());
		reqDTO.setEventType(req.getEventType());
		reqDTO.setEventDetail(req.getEventDetail());
		reqDTO.setAttachmentFilename(req.getAttachmentFilename());
		reqDTO.setOriginalFile(req.getAttachmentFilename());
		reqDTO.setAttachmentUploadContent(req.getAttachmentUploadContent());
		reqDTO.setEmailAddress(req.getEmailAddress());

		InsertISEventLogResponse response = invSettleService.insertISLineItemEventLog(reqDTO, username);
		return response;

		// testing
	}

	// IS Service Spec - 110. List Invoice Line Item Status
	@RequestMapping(value = "/lineItem/status/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody LineItemStatusListResponse getInvoiceLineItemStatus(
			@RequestParam(value = "invoice_id") Integer invoiceId) throws InsightApplicationException {
		LOGGER.debug("InvSettleController.getInvoiceLineItemStatus begin");
		LOGGER.debug("invoiceId : " + invoiceId);
		LineItemStatusListResponse response = invSettleService.getInvoiceLineItemStatus(invoiceId);
		LOGGER.debug("InvSettleController.getInvoiceLineItemStatus end");
		return response;
	}

	// IS Service Spec - 109. Validate Invoice Submit
	@RequestMapping(value = "/validate", method = RequestMethod.POST, produces = "application/json")
	public void validateInvoiceSubmit(

	@RequestBody ValidateInvoiceSubmitListRequest reqList) throws InsightApplicationException {

		List<ValidateInvoiceSubmitDTO> dtoList = new ArrayList<ValidateInvoiceSubmitDTO>();
		Integer invoiceId = reqList.getInvoiceId();
		String invoiceStatus = reqList.getInvoiceStatus();
		String vendorCode = reqList.getVendorCode();
		String invoiceNum = reqList.getInvoiceNum();
		for (ValidateInvoiceSubmitRequest reqLineItemList : reqList.getLineItemList()) {
			ValidateInvoiceSubmitDTO reqDTO = new ValidateInvoiceSubmitDTO();

			reqDTO.setLineItemId(reqLineItemList.getLineItemId());
			reqDTO.setLineItemCurStep(reqLineItemList.getLineItemCurStep());
			reqDTO.setLineItemStatus(reqLineItemList.getLineItemStatus());

			dtoList.add(reqDTO);
		}
		Boolean documentChecking = reqList.getDocumentChecking();

		invSettleService.validateInvoiceSubmit(invoiceId, invoiceStatus, vendorCode, invoiceNum, dtoList,
				documentChecking);

	}

	// IS Service Spec - 24. Update Invoice Line Item
	@RequestMapping(value = "lineItem/updateLineItem", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody UpdateInvoiceLineItemListResponse updateInvoiceLineItem(
			@RequestBody UpdateInvoiceLineItemListRequest reqList, @RequestHeader(value = "username") String username)
					throws InsightApplicationException {

		List<UpdateInvoiceLineItemDTO> dtoList = new ArrayList<UpdateInvoiceLineItemDTO>();

		Calendar now = Calendar.getInstance();
		java.sql.Timestamp nowTs = new java.sql.Timestamp(now.getTime().getTime());

		Integer invoiceId = reqList.getInvoiceId();
		Integer signedCompId = reqList.getSignedCompId();
		String nextAction = reqList.getNextAction();
		String nextActionPara = reqList.getNextActionParm();
		String nextActionObjStep = reqList.getNextActionObjStep();
		String invoiceStatusValue = reqList.getInvoiceStatusValue();
		Integer invCurrentStep = reqList.getInvCurrentStep();

		List<DeleteInvoiceItemRequest> delItemRequestList = reqList.getDelItemList();
		List<DeleteInvoiceItemDTO> delItemList = new ArrayList<DeleteInvoiceItemDTO>();

		LOGGER.debug("delItemRequestList != null " + (delItemRequestList != null));

		if (delItemRequestList != null && delItemRequestList.size() > 0) {
			LOGGER.debug("size : " + delItemRequestList.size());
			for (DeleteInvoiceItemRequest delItemReq : delItemRequestList) {
				delItemList.add(new DeleteInvoiceItemDTO(delItemReq.getItemType(), delItemReq.getItemId()));
			}
		}

		dtoList = this.prepareLineItemDTOList(reqList.getLineItemList(), invoiceId, nowTs, username);

		// for (UpdateInvoiceLineItemRequest reqLineItemList :
		// reqList.getLineItemList()) {
		// UpdateInvoiceLineItemDTO reqDTO = new UpdateInvoiceLineItemDTO();
		//
		// reqDTO.setInvoiceId(reqList.getInvoiceId());
		// reqDTO.setLineItemId(reqLineItemList.getLineItemId());
		// if (reqLineItemList.getLineItemId() == null) {
		// reqDTO.setLineItemId(new Integer(0));
		// }
		// reqDTO.setInvoiceAmt(reqLineItemList.getInvoiceAmt());
		// reqDTO.setDisputeAmt(reqLineItemList.getDisputeAmt());
		// reqDTO.setPaidAmt(reqLineItemList.getPaidAmt());
		// reqDTO.setPaymentAmt(reqLineItemList.getPaymentAmt());
		// reqDTO.setCnOffsetAmt(reqLineItemList.getCnOffsetAmt());
		// reqDTO.setItemTaxAmt(reqLineItemList.getItemTaxAmt());
		// reqDTO.setReverseTaxAmt(reqLineItemList.getReverseTaxAmt());
		// reqDTO.setInvoiceLine(reqLineItemList.getInvoiceLine());
		// reqDTO.setDescription(reqLineItemList.getDescription().replaceAll("/[\'\"]/",
		// ""));
		// reqDTO.setPeriodFrom(reqLineItemList.getPeriodFrom());
		// reqDTO.setPeriodTo(reqLineItemList.getPeriodTo());
		// reqDTO.setChargeQty(reqLineItemList.getChargeQty());
		// reqDTO.setVendorRef(reqLineItemList.getVendorRef());
		// reqDTO.setPoNum(reqLineItemList.getPoNum());
		// reqDTO.setNettingFlag(reqLineItemList.getNettingFlag());
		// reqDTO.setTaxFlag(reqLineItemList.getTaxFlag());
		// reqDTO.setGlCode(reqLineItemList.getGlCode());
		// reqDTO.setTaxCode(reqLineItemList.getTaxCode());
		// if (reqLineItemList.getPrRequester() == null) {
		// reqDTO.setPrRequester("");
		// } else {
		// reqDTO.setPrRequester(reqLineItemList.getPrRequester());
		// }
		// reqDTO.setCurrentStep(reqLineItemList.getCurrentStep());
		// reqDTO.setInvCurrentStep(reqLineItemList.getInvCurrentStep());
		// reqDTO.setLineStatus(reqLineItemList.getLineStatus());
		//
		// // prepare Event Log update
		// // insert new line item event log
		//
		// LOGGER.debug("Insert IS Line Item Event Log");
		//
		// List<InsertISLineItemEventLogRequest> eventLogList =
		// reqLineItemList.getEventLogList();
		//
		// if (eventLogList != null && eventLogList.size() > 0) {
		// for (InsertISLineItemEventLogRequest eventLogReq : eventLogList) {
		// InsertISLineItemEventLogDTO eventLogReqDTO = new
		// InsertISLineItemEventLogDTO();
		// eventLogReqDTO.setInvoiceLineItemId(eventLogReq.getInvoiceLineItemId());
		// eventLogReqDTO.setEventType(eventLogReq.getEventType());
		// eventLogReqDTO.setEventDetail(eventLogReq.getEventDetail());
		// eventLogReqDTO.setAttachmentFilename(eventLogReq.getAttachmentFilename());
		// eventLogReqDTO.setAttachmentUploadContent(eventLogReq.getAttachmentUploadContent());
		// eventLogReqDTO.setEmailAddress(eventLogReq.getEmailAddress());
		//
		// reqDTO.addEventLogDto(eventLogReqDTO);
		// }
		// }
		//
		// // prepare Matched Cost Item update
		//
		// LOGGER.debug("Insert IS Line Item Cost Item");
		//
		// List<CostItemRequest> costItemList =
		// reqLineItemList.getCostItemList();
		//
		// if (costItemList != null && costItemList.size() > 0) {
		// for (CostItemRequest costItemReq : costItemList) {
		//
		// CostItemDTO costItemDto = new CostItemDTO();
		//
		// costItemDto.setId(costItemReq.getMatchedCostItemId());
		// costItemDto.setInvLineID(reqDTO.getLineItemId());
		// costItemDto.setCostType(costItemReq.getCostType());
		// costItemDto.setCostItemID(costItemReq.getCostItemID());
		// costItemDto.setVendorCircuitID(costItemReq.getVendorCircuitID());
		// costItemDto.setVendorRefNo(costItemReq.getVendorRefNo());
		// costItemDto.setPoNumber(costItemReq.getPoNumber());
		// costItemDto.setPoLineNum(costItemReq.getPoLineNum());
		// costItemDto.setOrCurrency(costItemReq.getOrCurrency());
		// costItemDto.setOrUnitPrice(costItemReq.getOrUnitPrice());
		// costItemDto.setOrQuantity(costItemReq.getOrQuantity());
		// costItemDto.setOrAmount(costItemReq.getOrAmount());
		// costItemDto.setOrAmountUSD(costItemReq.getOrAmountUSD());
		// costItemDto.setReQuantity(costItemReq.getReQuantity());
		// costItemDto.setReAmount(costItemReq.getReAmount());
		// costItemDto.setReAmountUSD(costItemReq.getReAmountUSD());
		// costItemDto.setPaQuantity(costItemReq.getPaQuantity());
		// costItemDto.setPaAmount(costItemReq.getPaAmount());
		// costItemDto.setPaAmountUSD(costItemReq.getPaAmountUSD());
		//
		// // Prepare cost item receiving information
		// List<CostItemReceivingRequest> receivingInfoList =
		// costItemReq.getReceivingInfoList();
		//
		// if (receivingInfoList != null && receivingInfoList.size() > 0) {
		// for (CostItemReceivingRequest receivingReq : receivingInfoList) {
		//
		// CostItemReceivingDTO receivingDto = new CostItemReceivingDTO();
		//
		// receivingDto.setId(receivingReq.getId());
		// receivingDto.setCiMatchID(receivingReq.getCiMatchID());
		// receivingDto.setCiMatchReceiptID(receivingReq.getCiMatchReceiptID());
		// receivingDto.setReceiptID(receivingReq.getReceiptID());
		// receivingDto.setCostItemID(receivingReq.getCostItemID());
		//
		// if (receivingReq.getReceiveDate() != null) {
		// receivingDto.setReceiveDate(new
		// Timestamp(receivingReq.getReceiveDate().getTime()));
		// } else {
		// receivingDto.setReceiveDate(null);
		// }
		//
		// receivingDto.setSeQuantity(receivingReq.getSettledQuantity());
		// receivingDto.setSeRemainingQuantity(receivingReq.getSettledRemainingQuantity());
		// receivingDto.setReQuantity(receivingReq.getSettledRemainingQuantity());
		// receivingDto.setPaQuantity(receivingReq.getPayQuantity());
		// receivingDto.setCreateUser(username);
		// receivingDto.setLastUpdUser(username);
		// receivingDto.setCreateDate(nowTs);
		// receivingDto.setLastUpdDate(nowTs);
		// if (receivingReq.getConfirmDate() != null) {
		// receivingDto.setConfirmDate(new
		// Timestamp(receivingReq.getConfirmDate().getTime()));
		// } else {
		// receivingDto.setConfirmDate(null);
		// }
		//
		// if (receivingReq.getDateFrom() != null) {
		// receivingDto.setReDateFrom(new
		// Timestamp(receivingReq.getDateFrom().getTime()));
		// } else {
		// receivingDto.setReDateFrom(null);
		// }
		//
		// if (receivingReq.getDateTo() != null) {
		// receivingDto.setReDateTo(new
		// Timestamp(receivingReq.getDateTo().getTime()));
		// } else {
		// receivingDto.setReDateTo(null);
		// }
		//
		// receivingDto.setConfirmFlag(receivingReq.getConfirmFlag());
		// receivingDto.setHandshakeFlag(receivingReq.getHandshakeFlag());
		// receivingDto.setEpicorReceiptID(receivingReq.getEpicorReceiptID());
		//
		// costItemDto.addReceiving(receivingDto);
		// }
		// }
		//
		// reqDTO.addCostItemDto(costItemDto);
		// }
		// }
		//
		// // prepare Credit Note Item
		//
		// LOGGER.debug("Insert IS Line Item Credit Note Item");
		//
		// List<CNOriginalDetailRequest> cnOrgDetailList =
		// reqLineItemList.getCnOrgDetailList();
		//
		// if (cnOrgDetailList != null && cnOrgDetailList.size() > 0) {
		// for (CNOriginalDetailRequest cnOrgDetailReq : cnOrgDetailList) {
		//
		// CNOriginalInvoiceInfoDTO cnOrgDetailDto = new
		// CNOriginalInvoiceInfoDTO();
		//
		// cnOrgDetailDto.setIsMatchCiId(cnOrgDetailReq.getIsMatchCiId());
		// cnOrgDetailDto.setInvLineID(cnOrgDetailReq.getInvoiceLineItemId());
		// cnOrgDetailDto.setOriginalInvoiceID(cnOrgDetailReq.getOrgInvoiceId());
		// cnOrgDetailDto.setOriginalInvLine(cnOrgDetailReq.getOrgInvLine());
		// cnOrgDetailDto.setOriginalInvLineID(cnOrgDetailReq.getOrgInvLineId());
		// cnOrgDetailDto.setWithholdAmount(cnOrgDetailReq.getWithHoldAmount());
		// cnOrgDetailDto.setCurrency(cnOrgDetailReq.getPaidCurrency());
		// cnOrgDetailDto.setGlCode(cnOrgDetailReq.getGlcode());
		// // cnOrgDetailDto.setId2(cnOrgDetailReq.getid);
		// cnOrgDetailDto.setCostItemID(cnOrgDetailReq.getCostItemId());
		// // cnOrgDetailDto.setoInvLineID(Integer oInvLineID);
		// cnOrgDetailDto.setVendorCircuitID(cnOrgDetailReq.getVendorCircuitId());
		// cnOrgDetailDto.setPoNumber(cnOrgDetailReq.getPoNum());
		// cnOrgDetailDto.setPaidCurrency(cnOrgDetailReq.getPaidCurrency());
		// cnOrgDetailDto.setVendorRefNo(cnOrgDetailReq.getVendorRefNo());
		// cnOrgDetailDto.setPoLineNum(cnOrgDetailReq.getPoLineNum());
		// cnOrgDetailDto.setPaidUnitPrice(cnOrgDetailReq.getPaidUnitPrice());
		// cnOrgDetailDto.setSignedCo(cnOrgDetailReq.getSignedCompanyId());
		// cnOrgDetailDto.setVendorCode(cnOrgDetailReq.getVendorCode());
		// cnOrgDetailDto.setReqDetailID(cnOrgDetailReq.getReqDetailId());
		// cnOrgDetailDto.setTermReqID(cnOrgDetailReq.getTermReqId());
		// cnOrgDetailDto.setWoNum(cnOrgDetailReq.getWoNum());
		// cnOrgDetailDto.setPaidQuantity(cnOrgDetailReq.getPaidQuantity());
		// cnOrgDetailDto.setPaidAmount(cnOrgDetailReq.getPaidAmt());
		// cnOrgDetailDto.setDebitMemoNo(cnOrgDetailReq.getDebitMemoNo());
		// cnOrgDetailDto.setCostType(cnOrgDetailReq.getCostType());
		// cnOrgDetailDto.setCrdQuantity(cnOrgDetailReq.getCrdQuantity());
		// cnOrgDetailDto.setCrdAmount(cnOrgDetailReq.getCrdAmount());
		// cnOrgDetailDto.setCrdAmountUSD(cnOrgDetailReq.getCrdAmtUsd());
		// cnOrgDetailDto.setPaidAmountUSD(cnOrgDetailReq.getPaidAmtUsd());
		// cnOrgDetailDto.setWithholdAmountUSD(cnOrgDetailReq.getWithHoldAmountUsd());
		// cnOrgDetailDto.setCnType(cnOrgDetailReq.getCnType());
		//
		// List<CNOriginalReceivingDetailRequest> cnReceivingInfoList =
		// cnOrgDetailReq
		// .getCnReceivingInfoList();
		//
		// if (cnReceivingInfoList != null && cnReceivingInfoList.size() > 0) {
		// for (CNOriginalReceivingDetailRequest cnReceivingReq :
		// cnReceivingInfoList) {
		//
		// CNOriginalInvoiceReceivingInfoDTO cnOrgInvReceivingDto = new
		// CNOriginalInvoiceReceivingInfoDTO();
		//
		// cnOrgInvReceivingDto.setCiMatchReceiptID(cnReceivingReq.getCiMatchReceiptID());
		// cnOrgInvReceivingDto.setCiMatchID(cnReceivingReq.getCiMatchID());
		// cnOrgInvReceivingDto.setOriginalInvoiceID(cnReceivingReq.getOriginalInvoiceId());
		// cnOrgInvReceivingDto.setReceiptID(cnReceivingReq.getReceiptId());
		// cnOrgInvReceivingDto.setCostItemID(cnReceivingReq.getCostItemId());
		//
		// if (cnReceivingReq.getReceiveDate() != null) {
		// cnOrgInvReceivingDto
		// .setReceiveDate(new
		// Timestamp(cnReceivingReq.getReceiveDate().getTime()));
		// } else {
		// cnOrgInvReceivingDto.setReceiveDate(null);
		// }
		//
		// if (cnReceivingReq.getReceiveDate() != null) {
		// cnOrgInvReceivingDto
		// .setConfirmDate(new
		// Timestamp(cnReceivingReq.getConfirmDate().getTime()));
		// } else {
		// cnOrgInvReceivingDto.setConfirmDate(null);
		// }
		//
		// if (cnReceivingReq.getDateFrom() != null) {
		// cnOrgInvReceivingDto
		// .setReDateFrom(new
		// Timestamp(cnReceivingReq.getDateFrom().getTime()));
		// } else {
		// cnOrgInvReceivingDto.setReDateFrom(null);
		// }
		//
		// if (cnReceivingReq.getDateTo() != null) {
		// cnOrgInvReceivingDto.setReDateTo(new
		// Timestamp(cnReceivingReq.getDateTo().getTime()));
		// } else {
		// cnOrgInvReceivingDto.setReDateTo(null);
		// }
		//
		// cnOrgInvReceivingDto.setConfirmFlag(String.valueOf(cnReceivingReq.getConfirmFlag()));
		// cnOrgInvReceivingDto.setHandShakeFlag(String.valueOf(cnReceivingReq.getHandshakeFlag()));
		// cnOrgInvReceivingDto.setEpicorReceiptID(cnReceivingReq.getEpicorReceiptId());
		// cnOrgInvReceivingDto.setmPaidQuantity(cnReceivingReq.getPaidQuautity());
		// cnOrgInvReceivingDto.setmCrdQuantity(cnReceivingReq.getCreditedQuantity());
		// cnOrgInvReceivingDto
		// .setmCrdRemainingQuantity(cnReceivingReq.getCreditedRemainingQuantity());
		//
		// cnOrgDetailDto.addCnReceivingInfo(cnOrgInvReceivingDto);
		// }
		// }
		//
		// reqDTO.addCnOrgDetailDto(cnOrgDetailDto);
		// }
		// }
		//
		// dtoList.add(reqDTO);
		// }

		UpdateInvoiceLineItemListResponse response = invSettleService.updateLineItem(invoiceId, signedCompId,
				delItemList, dtoList, nextAction, nextActionPara, nextActionObjStep, invoiceStatusValue, invCurrentStep,
				new Boolean(false), new Integer(-1), username);

		return response;
	}

	// IS Service Spec - 51. List Credit Note Invoice Information
	@RequestMapping(value = "/invoice/lineItem/creditNoteOriginalInvoice/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody LineItemCNOrgInvInfoListResponse getLineItemCNOrgInvInfoList(
			@RequestParam(value = "invoice_id") Integer invoiceId,
			@RequestParam(value = "invoice_line_item_id") Integer invoiceLineItemId,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) int offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) int limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASERCH_LINE_ORG_INVOICE_INFO_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false, defaultValue = InvSettleConstants.SORT_SEQ_DEFAULT) String sortSequence,
			@RequestParam(value = "all_data", required = true) Boolean allData) throws InsightApplicationException {
		LOGGER.debug("InvSettleController.getCNOrgInvInfoList begin");
		LOGGER.debug("invoiceLineitemId : " + invoiceLineItemId);

		//sortby mapping
		if(sortBy.equals("invoice_line_item_id")){
			sortBy = "InvLineID";
		}else if(sortBy.equals("org_inv_line_id")){
			sortBy = "OriginalInvLineID";
		}
		
		LineItemCNOrgInvInfoListResponse response = invSettleService.getLineItemCNOrgInvInfoList(invoiceId,
				invoiceLineItemId, offset, limit, sortBy, sortSequence, allData);
		LOGGER.debug("InvSettleController.getCostItemList end");
		return response;
	}

	private void validateReqParams(BindingResult result) throws InsightApplicationException {
		if (result.hasErrors()) {
			List<FieldError> lerr = result.getFieldErrors();
			for (FieldError err : lerr) {
				LOGGER.debug(err.getCode());
				LOGGER.debug(err.toString());

				String errorMsg = messageSource.getMessage(err.getCodes()[0], null, null);
				LOGGER.debug(errorMsg);

				throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, errorMsg);
			}
		}
	}

	// IS Service Spec - 113. Search CN Cost Items
	@RequestMapping(value = "/searchOriginalInvoice", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody CnCostItemListResponse searchCNCostItem(@RequestBody CnCostItemsRequest req)
			throws InsightApplicationException {
		LOGGER.debug("InvSettleController.searchCNCostItem begin");

		CnCostItemsRequestDTO reqDTO = new CnCostItemsRequestDTO();
		reqDTO.setSignedCompanyId(req.getSignedCompanyId());
		reqDTO.setInvoiceId(req.getInvoiceId());
		reqDTO.setInvoiceNum(req.getInvoiceNum());
		reqDTO.setCurrency(req.getCurrency());
		reqDTO.setVendorCode(req.getVendorCode());
		reqDTO.setVendorRef(req.getVendorRef());
		reqDTO.setPoNumber(req.getPoNumber());
		reqDTO.setCostItemId(req.getCostItemId());
		reqDTO.setPrId(req.getPrId());
		if (req.getLimit() == null) {
			reqDTO.setLimit(Integer.parseInt(InvSettleConstants.LIMIT_DEFAULT));
		} else {
			reqDTO.setLimit(req.getLimit());
		}
		if (req.getOffset() == null) {
			reqDTO.setOffset(Integer.parseInt(InvSettleConstants.OFFSET_DEFAULT));
		} else {
			reqDTO.setOffset(req.getOffset());
		}

		reqDTO.setSortBy(req.getSortBy());

		if (req.getSortSequence() == null) {
			reqDTO.setSortSequence(InvSettleConstants.SORT_SEQ_DEFAULT);
		} else {
			reqDTO.setSortSequence(req.getSortSequence());
		}
		if (req.getAllData() == null) {
			reqDTO.setAllData(false);
		} else {
			reqDTO.setAllData(req.getAllData());
		}
		CnCostItemListResponse cnCostItemList = invSettleService.getCnCostItemList(reqDTO);

		LOGGER.debug("InvSettleController.searchCNCostItem end");
		return cnCostItemList;
	}

//	@RequestMapping(value = "/validatePaymentRef", method = RequestMethod.POST, produces = "application/json")
//	@Transactional(rollbackFor = Exception.class)
//	public PaymentReferenceListResponse validatePaymentRef(@RequestBody ImportPaymentReferenceRequest req,
//			@RequestHeader(value = "username") String username) throws InsightApplicationException {
//		PaymentReferenceListResponse response = importPaymentReferenceService.validatePaymentRef(username,
//				req.getPaymentRefContent());
//		return response;
//	}

	// IS Service Spec - 112. Parse Payment Reference
	@RequestMapping(value = "/parsePaymentRef", method = RequestMethod.POST, produces = "application/json")
	@Transactional(rollbackFor = Exception.class)
	public ListPaymentRequest parsePaymentRef(@RequestBody ImportPaymentReferenceRequest req,
			@RequestHeader(value = "username") String username) throws InsightApplicationException {
		ListPaymentRequest response = importPaymentReferenceService.parsePaymentRef(username,
				req.getPaymentRefContent());
		return response;
	}

//	// IS Service Spec - 111. Submit Payment Reference
//	@RequestMapping(value = "/submitPaymentRef", method = RequestMethod.POST, produces = "application/json")
//	@Transactional(rollbackFor = Exception.class)
//	public PaymentReferenceListResponse submitPaymentRef(@RequestBody ImportPaymentReferenceRequest req,
//			@RequestHeader(value = "username") String username) throws InsightApplicationException {
//		PaymentReferenceListResponse response = importPaymentReferenceService.submitPaymentRef(username,
//				req.getPaymentRefContent());
//		return response;
//	}

//	@RequestMapping(value = "importPaymentReference", method = RequestMethod.POST, produces = "application/json")
//	@Transactional(rollbackFor = Exception.class)
//	public @ResponseBody PaymentReferenceListResponse importPaymentReference(
//			@RequestBody PaymentReferenceListRequest reqList, @RequestHeader(value = "username") String userName)
//					throws InsightApplicationException {
//
//		List<PaymentReferenceRequestDTO> dto = DozerHelper.map(dozerMapper, reqList.getPaymentReferenceList(),
//				PaymentReferenceRequestDTO.class);
//
//		return importPaymentReferenceService.importPaymentReference(userName, reqList.getAction(), dto);
//	}

//	@RequestMapping(value = "batchCreatePayment", method = RequestMethod.POST, produces = "application/json")
//	public BatchPaymentListResponse batchCreatePayment(@RequestBody BatchCreatePaymentListRequest reqList,
//			@RequestHeader(value = "username") String userName) throws InsightApplicationException {
//		if (reqList != null) {
//			List<BatchCreatePaymentDTO> dto = DozerHelper.map(dozerMapper, reqList.getPaymentList(),
//					BatchCreatePaymentDTO.class);
//
//			BatchPaymentResponseListDTO result = importPaymentReferenceService.batchCreatePaymentList(userName, dto);
//			BatchPaymentListResponse response = new BatchPaymentListResponse();
//			dozerMapper.map(result, response);
//			return response;
//		} else {
//			throw new InsightApplicationException(-1, "Please check inputed json");
//		}
//	}

	// IS Service Spec - 115. List Credit Not Receiving Information
	@RequestMapping(value = "/cncostItem/receiving/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CNReceivingInfoListResponse getCostItemReceivingList(
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) int offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) int limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = InvSettleConstants.SASEARCH_CREATEDATE_SORTBY_DEFAULT) String sortBy,
			@RequestParam(value = "sort_sequence", required = false, defaultValue = InvSettleConstants.SORT_SEQ_DEFAULT) String sortSequence,
			@RequestParam(value = "all_data", required = false) Boolean allData,
			@RequestParam(value = "cn_cost_item_id", required = true) Integer cnCostItemId)
					throws InsightApplicationException {
		LOGGER.debug("InvSettleController.getCNReceivingInfoList begin");
		CNReceivingInfoListResponse response = invSettleService.getCNReceivingInfoList(offset, limit, sortBy,
				sortSequence, allData, cnCostItemId);
		LOGGER.debug("InvSettleController.getCNReceivingInfoList end");
		return response;
	}
	
	// IS Service Spec - 117. Get Original Invoice Info revised
		@RequestMapping(value = "/cncostItem/getOriginalInvoices", method = RequestMethod.POST, produces = "application/json")
		public @ResponseBody CNOriginalDetailListResponse getCNOriginalDetailList(@RequestBody CNOriginalInvoicesRequest request,
				@RequestHeader(value = "username") String userName) throws InsightApplicationException {
			LOGGER.debug("InvSettleController.getCNOriginalDetailList begin");
			
			CNOriginalInvoicesDTO dto = new CNOriginalInvoicesDTO();
			
			dto.setLineItemId(request.getLineItemId());
			
			dto.setSignedCompanyId(request.getSignedCompanyId());
			
			List <SelectedIdDTO> idDtoList = new ArrayList<SelectedIdDTO>();
			if(request.getSelectedIdList() != null && request.getSelectedIdList().size() > 0){
				for(SelectedIdRequest idReq : request.getSelectedIdList()){
					SelectedIdDTO idDto = new SelectedIdDTO();
					idDto.setCostItemId(idReq.getCostItemId());
					idDto.setInvoiceId(idReq.getInvoiceId());
					idDto.setType(idReq.getType());
					idDtoList.add(idDto);
				}
			}
			dto.setSelectedIdList(idDtoList);
			
			CNOriginalDetailListResponse response = invSettleService.getCNOriginalDetailList(dto);
			LOGGER.debug("InvSettleController.getCNOriginalDetailList end");
			return response;
		}
	

	// @RequestMapping(value = "/cr/requester/list", method = RequestMethod.GET,
	// produces = "application/json")
	// public @ResponseBody GetAvaliableRequesterResponse
	// getAvaliableRequester() throws InsightApplicationException {
	// return invSettleService.getAvaliableRequester();
	// }

//	@RequestMapping(value = "/cr/{crId}", method = RequestMethod.GET, produces = "application/json")
//	public @ResponseBody PaymentRequisitionDetailResponse getPaymentRequisitionDetail(@PathVariable Integer crId,
//			@RequestHeader(value = "username") String userName) throws InsightApplicationException {
//		// LOGGER.debug("InvSettleController.getInvoiceLineItem begin");
//		LOGGER.debug("crId : " + crId);
//		PaymentRequisitionDetailResponse response = invSettleService.getPaymentRequisitionDetail(userName, crId);
//		// LOGGER.debug("InvSettleController.getInvoiceLineItem end");
//
//		return response;
//	}

	// @RequestMapping(value = "/cr/list", method = RequestMethod.GET, produces
	// = "application/json")
	// public @ResponseBody ListPaymentRequisitionResponse
	// listPaymentRequisition(
	// @RequestParam(value = "status", required = false) String status,
	// @RequestParam(value = "region", required = false) String region,
	// @RequestParam(value = "requester", required = false) String requester,
	// @RequestParam(value = "month", required = false) Integer month,
	// @RequestParam(value = "vendor_id", required = false) Integer vendorId,
	// @RequestParam(value = "cr_ref", required = false) Integer crRef,
	// @RequestParam(value = "offset", required = false, defaultValue =
	// InvSettleConstants.OFFSET_DEFAULT) int offset,
	// @RequestParam(value = "limit", required = false, defaultValue =
	// InvSettleConstants.LIMIT_DEFAULT) int limit,
	// @RequestParam(value = "is_myaction", required = false, defaultValue =
	// "false") Boolean isMyAction,
	// @RequestParam(value = "is_me", required = false, defaultValue = "false")
	// Boolean isMe,
	// @RequestParam(value = "sort_by", required = false, defaultValue =
	// InvSettleConstants.SASEARCH_SORTBY_DEFAULT) String sortBy,
	// @RequestParam(value = "sort_sequence", required = false, defaultValue =
	// InvSettleConstants.SORT_SEQ_DEFAULT) String sortSeq,
	// @RequestHeader(value = "username") String userName) throws
	// InsightApplicationException {
	// return invSettleService.listPaymentRequisition(userName, status, region,
	// month, vendorId, crRef, offset, limit,
	// isMyAction, isMe, sortBy, sortSeq , requester);
	//
	// }

	// IS Service Spec - 52. List Payment Requisition
	@RequestMapping(value = "/cr/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody ListPaymentRequisitionResponse listPaymentRequisition(
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "region", required = false) String region,
			@RequestParam(value = "requester", required = false) String requester,
			@RequestParam(value = "month", required = false) Integer month,
			@RequestParam(value = "vendor_id", required = false) Integer vendorId,
			@RequestParam(value = "cr_ref", required = false) Integer crRef,
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) int offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) int limit,
			@RequestParam(value = "is_myaction", required = false, defaultValue = "false") Boolean isMyAction,
			@RequestParam(value = "is_me", required = false, defaultValue = "false") Boolean isMe,
			@RequestParam(value = "sort_by", required = false, defaultValue = "tblChqReq.ID") String sortBy,
			@RequestParam(value = "sort_sequence", required = false, defaultValue = InvSettleConstants.SORT_SEQ_DEFAULT) String sortSeq,
			@RequestHeader(value = "username") String userName) throws InsightApplicationException {
		return invSettleService.listPaymentRequisition(userName, status, region, month, vendorId, crRef, offset, limit,
				isMyAction, isMe, sortBy, sortSeq , requester);

	}
	// IS Service Spec - 69. List Payment Requisition v03
	@RequestMapping(value = "/cr/deleteAttachement", method = RequestMethod.POST, produces = "application/json")
	public CrIdResponse deleteAttachment(@RequestBody DeleteAttachmentRequest request,
			@RequestHeader(value = "username") String userName) throws InsightApplicationException {
		return invSettleService.deleteAttachment(userName, request);
	};

	// IS Service Spec - 69. List Payment Requisition v04
	@RequestMapping(value = "/cr/attachlink/delete", method = RequestMethod.POST, produces = "application/json")
	public CrIdResponse deleteAttachmentLink(@RequestBody DeleteAttachmentLinkRequest request,
			@RequestHeader(value = "username") String userName) throws InsightApplicationException {
		return invSettleService.deleteAttachmentLink(userName, request);
	};

	// IS Service Spec - 82. Hold Payment Requisition
	@RequestMapping(value = "/cr/hold", method = RequestMethod.POST, produces = "application/json")
	public void holdPaymentRequisition(@RequestBody CrReasonRequest request,
			@RequestHeader(value = "username") String userName) throws InsightApplicationException {
		invSettleService.holdPaymentRequisition(userName, request);
	}
	// IS Service Spec - 83. Verify Payment Requisition
	@RequestMapping(value = "/cr/verify", method = RequestMethod.POST, produces = "application/json")
	public void verifyPaymentRequisition(@RequestBody VerifyPaymentRequisitionRequest request,
			@RequestHeader(value = "username") String userName) throws InsightApplicationException {
		crService.verifyPaymentRequisition(userName, request);
	}

//	// IS Service Spec - 146. List Registered Company
//	@RequestMapping(value = "/registeredCo/list", method = RequestMethod.GET, produces = "application/json")
//	public List<RegisteredCoResponse> getRegisteredCoDbName() throws InsightApplicationException {
//		return invSettleService.getRegisteredCoDbName();
//	}

	private List<UpdateInvoiceLineItemDTO> prepareLineItemDTOList(List<UpdateInvoiceLineItemRequest> reqList,
			Integer invoiceId, Timestamp nowTs, String username) {
		return prepareLineItemDTOList(null, reqList, invoiceId, nowTs, username);
	}

	private List<UpdateInvoiceLineItemDTO> prepareLineItemDTOList(UpdateInvoiceRequestDTO invoiceDTO,
			List<UpdateInvoiceLineItemRequest> reqList, Integer invoiceId, Timestamp nowTs, String username) {

		List<UpdateInvoiceLineItemDTO> dtoList = new ArrayList<UpdateInvoiceLineItemDTO>();

		if (reqList == null) {
			return dtoList;
		}

		for (UpdateInvoiceLineItemRequest reqLineItemList : reqList) {
			UpdateInvoiceLineItemDTO reqDTO = new UpdateInvoiceLineItemDTO();

			reqDTO.setInvoiceId(invoiceId);
			reqDTO.setLineItemId(reqLineItemList.getLineItemId());
			if (reqLineItemList.getLineItemId() == null) {
				reqDTO.setLineItemId(new Integer(0));
			}
			reqDTO.setInvoiceAmt(reqLineItemList.getInvoiceAmt());
			reqDTO.setDisputeAmt(reqLineItemList.getDisputeAmt());
			reqDTO.setPaidAmt(reqLineItemList.getPaidAmt());
			reqDTO.setPaymentAmt(reqLineItemList.getPaymentAmt());
			reqDTO.setCnOffsetAmt(reqLineItemList.getCnOffsetAmt());
			reqDTO.setItemTaxAmt(reqLineItemList.getItemTaxAmt());
			reqDTO.setReverseTaxAmt(reqLineItemList.getReverseTaxAmt());
			reqDTO.setInvoiceLine(reqLineItemList.getInvoiceLine());
			if (reqLineItemList.getDescription() != null) {
				reqDTO.setDescription(reqLineItemList.getDescription().replaceAll("/[\'\"]/", ""));
			} else {
				reqDTO.setDescription(null);
			}
			reqDTO.setPeriodFrom(reqLineItemList.getPeriodFrom());
			reqDTO.setPeriodTo(reqLineItemList.getPeriodTo());
			reqDTO.setChargeQty(reqLineItemList.getChargeQty());
			reqDTO.setVendorRef(reqLineItemList.getVendorRef());
			reqDTO.setPoNum(reqLineItemList.getPoNum());

			if (invoiceDTO != null) {
				// Get the netting flag from invoice DTO
				reqDTO.setNettingFlag(invoiceDTO.getNettingFlag());
			} else {
				reqDTO.setNettingFlag(reqLineItemList.getNettingFlag());
			}
			reqDTO.setTaxFlag(reqLineItemList.getTaxFlag());
			reqDTO.setGlCode(reqLineItemList.getGlCode());
			reqDTO.setTaxCode(reqLineItemList.getTaxCode());
			if (reqLineItemList.getPrRequester() == null) {
				reqDTO.setPrRequester("");
			} else {
				reqDTO.setPrRequester(reqLineItemList.getPrRequester());
			}
			reqDTO.setCurrentStep(reqLineItemList.getCurrentStep());
			reqDTO.setInvCurrentStep(reqLineItemList.getInvCurrentStep());
			reqDTO.setLineStatus(reqLineItemList.getLineStatusIndb());

			// prepare Event Log update
			// insert new line item event log

			LOGGER.debug("Insert IS Line Item Event Log");

			List<InsertISLineItemEventLogRequest> eventLogList = reqLineItemList.getEventLogList();

			LOGGER.debug("testing");
			LOGGER.debug("eventLogList != null : " + (eventLogList != null));
			// LOGGER.debug("eventLogList size : " + (eventLogList.size()));

			if (eventLogList != null && eventLogList.size() > 0) {
				LOGGER.debug("eventLogList.size() : " + eventLogList.size());
				for (InsertISLineItemEventLogRequest eventLogReq : eventLogList) {
					InsertISLineItemEventLogDTO eventLogReqDTO = new InsertISLineItemEventLogDTO();
					eventLogReqDTO.setInvoiceLineItemId(eventLogReq.getInvoiceLineItemId());
					eventLogReqDTO.setEventType(eventLogReq.getEventType());
					eventLogReqDTO.setEventDetail(eventLogReq.getEventDetail());
					eventLogReqDTO.setAttachmentFilename(eventLogReq.getAttachmentFilename());
					eventLogReqDTO.setAttachmentUploadContent(eventLogReq.getAttachmentUploadContent());
					eventLogReqDTO.setEmailAddress(eventLogReq.getEmailAddress());

					reqDTO.addEventLogDto(eventLogReqDTO);
				}
			}

			// prepare Matched Cost Item update

			LOGGER.debug("Insert IS Line Item Cost Item");

			List<CostItemRequest> costItemList = reqLineItemList.getCostItemList();
//			LOGGER.debug(reqLineItemList.getLineItemId() + "costItemList: " + costItemList.size());
			if (costItemList != null && costItemList.size() > 0) {
				for (CostItemRequest costItemReq : costItemList) {

					CostItemDTO costItemDto = new CostItemDTO();

					costItemDto.setId(costItemReq.getMatchedCostItemId());
					costItemDto.setInvLineID(reqDTO.getLineItemId());
					costItemDto.setCostType(costItemReq.getCostType());
					costItemDto.setCostItemID(costItemReq.getCostItemID());
					costItemDto.setVendorCircuitID(costItemReq.getVendorCircuitID());
					costItemDto.setVendorRefNo(costItemReq.getVendorRefNo());
					costItemDto.setPoNumber(costItemReq.getPoNumber());
					costItemDto.setPoLineNum(costItemReq.getPoLineNum());
					costItemDto.setOrCurrency(costItemReq.getOrCurrency());
					costItemDto.setOrUnitPrice(costItemReq.getOrUnitPrice());
					costItemDto.setOrQuantity(costItemReq.getOrQuantity());
					costItemDto.setOrAmount(costItemReq.getOrAmount());
					costItemDto.setOrAmountUSD(costItemReq.getOrAmountUSD());
					costItemDto.setReQuantity(costItemReq.getReQuantity());
					costItemDto.setReAmount(costItemReq.getReAmount());
					costItemDto.setReAmountUSD(costItemReq.getReAmountUSD());
					costItemDto.setPaQuantity(costItemReq.getPaQuantity());
					costItemDto.setPaAmount(costItemReq.getPaAmount());
					costItemDto.setPaAmountUSD(costItemReq.getPaAmountUSD());
					costItemDto.setGlCode(costItemReq.getGlCode());

					LOGGER.debug(
							reqLineItemList.getLineItemId() + "costItemReq.getGlCode(): " + costItemReq.getGlCode());

					// Prepare cost item receiving information
					List<CostItemReceivingRequest> receivingInfoList = costItemReq.getReceivingInfoList();

					if (receivingInfoList != null && receivingInfoList.size() > 0) {
						for (CostItemReceivingRequest receivingReq : receivingInfoList) {

							CostItemReceivingDTO receivingDto = new CostItemReceivingDTO();

							receivingDto.setId(receivingReq.getId());
							receivingDto.setCiMatchID(receivingReq.getCiMatchID());
							receivingDto.setCiMatchReceiptID(receivingReq.getCiMatchReceiptID());
							receivingDto.setReceiptID(receivingReq.getReceiptID());
							receivingDto.setCostItemID(receivingReq.getCostItemID());

							if (receivingReq.getReceiveDate() != null) {
								receivingDto.setReceiveDate(new Timestamp(receivingReq.getReceiveDate().getTime()));
							} else {
								receivingDto.setReceiveDate(null);
							}

							receivingDto.setSeQuantity(receivingReq.getSettledQuantity());
							receivingDto.setSeRemainingQuantity(receivingReq.getSettledRemainingQuantity());
							receivingDto.setReQuantity(receivingReq.getSettledRemainingQuantity());
							receivingDto.setPaQuantity(receivingReq.getPayQuantity());
							receivingDto.setCreateUser(username);
							receivingDto.setLastUpdUser(username);
							receivingDto.setCreateDate(nowTs);
							receivingDto.setLastUpdDate(nowTs);
							if (receivingReq.getConfirmDate() != null) {
								receivingDto.setConfirmDate(new Timestamp(receivingReq.getConfirmDate().getTime()));
							} else {
								receivingDto.setConfirmDate(null);
							}

							if (receivingReq.getDateFrom() != null) {
								receivingDto.setReDateFrom(new Timestamp(receivingReq.getDateFrom().getTime()));
							} else {
								receivingDto.setReDateFrom(null);
							}

							if (receivingReq.getDateTo() != null) {
								receivingDto.setReDateTo(new Timestamp(receivingReq.getDateTo().getTime()));
							} else {
								receivingDto.setReDateTo(null);
							}

							receivingDto.setConfirmFlag(receivingReq.getConfirmFlag());
							receivingDto.setHandshakeFlag(receivingReq.getHandshakeFlag());
							receivingDto.setEpicorReceiptID(receivingReq.getEpicorReceiptID());

							costItemDto.addReceiving(receivingDto);
						}
					}

					reqDTO.addCostItemDto(costItemDto);
				}
			}

			// prepare Credit Note Item

			LOGGER.debug("Insert IS Line Item Credit Note Item");

			List<CNOriginalDetailRequest> cnOrgDetailList = reqLineItemList.getCnOrgDetailList();
		//	LOGGER.debug(reqLineItemList.getLineItemId() + "cnOrgDetailList: " + cnOrgDetailList.size());
			if (cnOrgDetailList != null && cnOrgDetailList.size() > 0) {
				for (CNOriginalDetailRequest cnOrgDetailReq : cnOrgDetailList) {

					CNOriginalInvoiceInfoDTO cnOrgDetailDto = new CNOriginalInvoiceInfoDTO();

					cnOrgDetailDto.setIsMatchCiId(cnOrgDetailReq.getIsMatchCiId());
					cnOrgDetailDto.setInvLineID(cnOrgDetailReq.getInvoiceLineItemId());
					cnOrgDetailDto.setOriginalInvoiceID(cnOrgDetailReq.getOrgInvoiceId());
					cnOrgDetailDto.setOriginalInvLine(cnOrgDetailReq.getOrgInvLine());
					cnOrgDetailDto.setOriginalInvLineID(cnOrgDetailReq.getOrgInvLineId());
					cnOrgDetailDto.setWithholdAmount(cnOrgDetailReq.getWithHoldAmount());
					cnOrgDetailDto.setCurrency(cnOrgDetailReq.getPaidCurrency());
					cnOrgDetailDto.setGlCode(cnOrgDetailReq.getGlcode());
					LOGGER.debug(reqLineItemList.getLineItemId() + "cnOrgDetailReq.getGlcode(): "
							+ cnOrgDetailReq.getGlcode());
					// cnOrgDetailDto.setId2(cnOrgDetailReq.getid);
					cnOrgDetailDto.setCostItemID(cnOrgDetailReq.getCostItemId());
					// cnOrgDetailDto.setoInvLineID(Integer oInvLineID);
					cnOrgDetailDto.setVendorCircuitID(cnOrgDetailReq.getVendorCircuitId());
					cnOrgDetailDto.setPoNumber(cnOrgDetailReq.getPoNum());
					cnOrgDetailDto.setPaidCurrency(cnOrgDetailReq.getPaidCurrency());
					cnOrgDetailDto.setVendorRefNo(cnOrgDetailReq.getVendorRefNo());
					cnOrgDetailDto.setPoLineNum(cnOrgDetailReq.getPoLineNum());
					cnOrgDetailDto.setPaidUnitPrice(cnOrgDetailReq.getPaidUnitPrice());
					cnOrgDetailDto.setSignedCo(cnOrgDetailReq.getSignedCompanyId());
					cnOrgDetailDto.setVendorCode(cnOrgDetailReq.getVendorCode());
					cnOrgDetailDto.setReqDetailID(cnOrgDetailReq.getReqDetailId());
					cnOrgDetailDto.setTermReqID(cnOrgDetailReq.getTermReqId());
					cnOrgDetailDto.setWoNum(cnOrgDetailReq.getWoNum());
					cnOrgDetailDto.setPaidQuantity(cnOrgDetailReq.getPaidQuantity());
					cnOrgDetailDto.setPaidAmount(cnOrgDetailReq.getPaidAmt());
					cnOrgDetailDto.setDebitMemoNo(cnOrgDetailReq.getDebitMemoNo());
					cnOrgDetailDto.setCostType(cnOrgDetailReq.getCostType());
					cnOrgDetailDto.setCrdQuantity(cnOrgDetailReq.getCrQuantity());
					cnOrgDetailDto.setCrdAmount(cnOrgDetailReq.getCrAmount());
					cnOrgDetailDto.setPaidAmountUSD(cnOrgDetailReq.getPaidAmtUsd());
					cnOrgDetailDto.setWithholdAmountUSD(cnOrgDetailReq.getWithHoldAmountUsd());
					cnOrgDetailDto.setCnType(cnOrgDetailReq.getCnType());

					List<CNOriginalReceivingDetailRequest> cnReceivingInfoList = cnOrgDetailReq
							.getCnReceivingInfoList();

					if (cnReceivingInfoList != null && cnReceivingInfoList.size() > 0) {
						for (CNOriginalReceivingDetailRequest cnReceivingReq : cnReceivingInfoList) {

							CNOriginalInvoiceReceivingInfoDTO cnOrgInvReceivingDto = new CNOriginalInvoiceReceivingInfoDTO();

							cnOrgInvReceivingDto.setCiMatchReceiptID(cnReceivingReq.getCiMatchReceiptID());
							cnOrgInvReceivingDto.setCiMatchID(cnReceivingReq.getCiMatchID());
							cnOrgInvReceivingDto.setOriginalInvoiceID(cnReceivingReq.getOriginalInvoiceId());
							cnOrgInvReceivingDto.setReceiptID(cnReceivingReq.getReceiptId());
							cnOrgInvReceivingDto.setCostItemID(cnReceivingReq.getCostItemId());

							if (cnReceivingReq.getReceiveDate() != null) {
								cnOrgInvReceivingDto
										.setReceiveDate(new Timestamp(cnReceivingReq.getReceiveDate().getTime()));
							} else {
								cnOrgInvReceivingDto.setReceiveDate(null);
							}

							if (cnReceivingReq.getConfirmDate() != null) {
								cnOrgInvReceivingDto
										.setConfirmDate(new Timestamp(cnReceivingReq.getConfirmDate().getTime()));
							} else {
								cnOrgInvReceivingDto.setConfirmDate(null);
							}

							if (cnReceivingReq.getDateFrom() != null) {
								cnOrgInvReceivingDto
										.setReDateFrom(new Timestamp(cnReceivingReq.getDateFrom().getTime()));
							} else {
								cnOrgInvReceivingDto.setReDateFrom(null);
							}

							if (cnReceivingReq.getDateTo() != null) {
								cnOrgInvReceivingDto.setReDateTo(new Timestamp(cnReceivingReq.getDateTo().getTime()));
							} else {
								cnOrgInvReceivingDto.setReDateTo(null);
							}

							cnOrgInvReceivingDto.setConfirmFlag(String.valueOf(cnReceivingReq.getConfirmFlag()));
							cnOrgInvReceivingDto.setHandShakeFlag(String.valueOf(cnReceivingReq.getHandshakeFlag()));
							cnOrgInvReceivingDto.setEpicorReceiptID(cnReceivingReq.getEpicorReceiptId());
							cnOrgInvReceivingDto.setmPaidQuantity(cnReceivingReq.getPaidQuautity());
							cnOrgInvReceivingDto.setmCrdQuantity(cnReceivingReq.getCreditedQuantity());
							cnOrgInvReceivingDto
									.setmCrdRemainingQuantity(cnReceivingReq.getCreditedRemainingQuantity());

							cnOrgDetailDto.addCnReceivingInfo(cnOrgInvReceivingDto);
						}
					}

					reqDTO.addCnOrgDetailDto(cnOrgDetailDto);
				}
			}

			dtoList.add(reqDTO);
		}

		return dtoList;
	}

	// IS Service Spec - 147. Count Invoice Matched Cost Item
	@RequestMapping(value = "/countInvoiceMatchedCI", method = RequestMethod.GET, produces = "application/json")
	public MatchedCIResponse invoiceMatchedCI(@RequestParam(value = "invoice_id") int invoiceId)
			throws InsightApplicationException {
		return invSettleService.countInvoiceMatchedCI(invoiceId);
	}

	// IS Service Spec - 148. Validate Import Line Items
	@RequestMapping(value = "/lineItem/importLineItems/validate", method = RequestMethod.POST, produces = "application/json")
	public ImportLineItemValidateListResponse importLineItemsValidate(@RequestBody ImportLineItemsRequest req,
			@RequestHeader(value = "username") String username) throws InsightApplicationException {
		LOGGER.debug("ImportLineItemsValidate");

		if (-1 == req.getInvoiceId() || req.getImportLineItemsContent() == null) {
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, messageSource.getMessage("IS.IS.E0502", null, null));
		}

		ImportLineItemsRequestDTO reqDTO = new ImportLineItemsRequestDTO();
		reqDTO.setInvoiceId(req.getInvoiceId());
		reqDTO.setImportLineItemsContent(req.getImportLineItemsContent());
		reqDTO.setUsername(username);

		ImportLineItemValidateListResponse response = invSettleService.importLineItemsValidate(reqDTO);
		return response;
	}

	// IS Service Spec - 149. List Tax Rate
	@RequestMapping(value = "/taxRate", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody TaxRateFromTaxCodeResponse getTaxRateFromTaxCode(
			@RequestParam(value = "tax_code", required = false) String taxCode,
			@RequestParam(value = "signed_co", required = false) Integer signedCo,
			@RequestHeader(value = "username") String userName) throws InsightApplicationException {
		return invSettleService.getTaxRateFromTaxCode(taxCode, signedCo);
	}

	@RequestMapping(value = "/pccw-insight-security-rest/app/common/notification", method = RequestMethod.GET, produces = "application/json")
	public void sendEmailDummyWs() throws InsightApplicationException {
		LOGGER.debug("Dummy Send Email WS called");
	}

	// IS Service Spec - 137.Prepare Voucher Handshake
	// same response with ws 138
	@RequestMapping(value = "/prepareVoucherHandshake", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody PrepareVoucherHandshakeResponse postPrepareVoucherHandshake(
			@RequestBody PrepareVoucherHandshakeRequest request,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		LOGGER.debug("Prepare Voucher Handshake begin");

		PrepareVoucherHandshakeResponse response = invSettleService.postPrepareVoucherHandshake(request.getInvoiceId(),
				username);

		return response;

	}

	// IS Service Spec - 138.Prepare Debit Memo Handshare 
	// same response with ws 137
	@RequestMapping(value = "/prepareDebitMemoHandshake", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody PrepareDebitMemoHandshakeResponse postPrepareDebitMemoHandshake(
			@RequestBody PrepareDebitMemoHandshakeRequest request,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		LOGGER.debug("Prepare Debit Memo Handshake begin");

		PrepareDebitMemoHandshakeResponse response = invSettleService
				.postPrepareDebitMemoHandshake(request.getInvoiceId(), username);
		return response;
	}

	// IS Service Spec - 135. Update Voucher
	@Transactional(rollbackFor = Exception.class)
	@RequestMapping(value = "/voucher", method = RequestMethod.PUT, produces = "application/json")
	public void putVoucher(@RequestBody ISVoucherListRequest reqList,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {

		LOGGER.debug("is voucher begin");

		List<ISVoucherRequest> voucherList = reqList.getVoucherList();
		List<ISVoucherDTO> voucherDtoList = new ArrayList<ISVoucherDTO>();
		ISVoucherDTO tmpDto = null;

		if (voucherList != null && voucherList.size() > 0) {
			for (ISVoucherRequest voucherRequest : voucherList) {
				tmpDto = new ISVoucherDTO();
				tmpDto.setBudgetHeaderId(voucherRequest.getBudgetHeaderId());
				tmpDto.setDateApplied(voucherRequest.getDateApplied());
				tmpDto.setDmTotalAmount(voucherRequest.getDmTotalAmount());
				tmpDto.setEpicorNextDmNo(voucherRequest.getEpicorNextDmNo());
				tmpDto.setEpicorNextVoucherNo(voucherRequest.getEpicorNextVoucherNo());
				tmpDto.setHandshakeType(voucherRequest.getHandshakeType());
				tmpDto.setVoucherTotalAmount(voucherRequest.getVoucherTotalAmount());

				List<ISVoucherMatchCiRequest> matchCiList = voucherRequest.getMatchCiList();
				ISVoucherMatchCiRequest tmpMatchCiReq = null;

				List<ISVoucherMatchCiDTO> tmoDtoMatchCiList = new ArrayList<ISVoucherMatchCiDTO>();
				ISVoucherMatchCiDTO tmpDtoMatchCi = null;

				if (matchCiList != null) {
					for (int i = 0; i < matchCiList.size(); i++) {
						tmpMatchCiReq = matchCiList.get(i);

						tmpDtoMatchCi = new ISVoucherMatchCiDTO();
						tmpDtoMatchCi.setInvLineId(tmpMatchCiReq.getInvLineId());
						tmpDtoMatchCi.setMatchCiId(tmpMatchCiReq.getMatchCiId());
						tmpDtoMatchCi.setVoucherLine(tmpMatchCiReq.getVoucherLine());

						tmoDtoMatchCiList.add(tmpDtoMatchCi);
					}
				}
				tmpDto.setMatchCiList(tmoDtoMatchCiList);

				voucherDtoList.add(tmpDto);
			}
		}

		invSettleService.putVoucher(voucherDtoList, reqList.getInvoiceId());
	}

	@RequestMapping(value = "/cr/chargeMapping/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody ChargeMappingListResponse listChargeMapping(
			@RequestParam(value = "cr_id", required = false) int crId,
			@RequestHeader(value = "username") String userName) throws InsightApplicationException {
		LOGGER.debug("crId : " + crId);
		ChargeMappingListResponse response = crService.listChargeMapping(crId);
		return response;
	}

	@RequestMapping(value = "/cr/process", method = RequestMethod.POST, produces = "application/json")
	public void batchProcessPaymentRequisition(@RequestBody ProcessPaymentRequisitionRequest request,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		// LOGGER.debug("Prepare Debit Memo Handshake begin");
		crService.batchProcessPaymentRequisition(username, request.getPaymentProcessList());

	}

	// IS Service Spec - 150. Perform Dispute Reason Checking v0.1
	@RequestMapping(value = "/disputeReasonValidation", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody DisputeReasonValidationListResponse disputeReasonChecking(
			@RequestParam(value = "invoice_id", required = true) Integer invoiceId,
			@RequestHeader(value = "username") String userName) throws InsightApplicationException {
		return invSettleService.disputeReasonChecking(invoiceId, userName);
	}

//	@RequestMapping(value = "/cr/list", method = RequestMethod.GET, produces = "application/json")
//	public @ResponseBody PaymentRequisitionListResponse getPaymentRequisitionStatus(
//			@RequestParam(value = "status", required = false) String status,
//			@RequestParam(value = "region", required = false) String region,
//			@RequestParam(value = "month", required = false) Integer month,
//			@RequestParam(value = "vendor_id", required = false) Integer vendorId,
//			@RequestParam(value = "cr_ref", required = false) Integer crRef,
//			@RequestParam(value = "is_myaction", required = false) Boolean isMyAction,
//			@RequestParam(value = "is_me", required = false) Boolean isMe,
//			@RequestHeader(value = "username", required = false) String username,
//			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) Integer offset,
//			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) Integer limit,
//			@RequestParam(value = "sort_by", required = false) String sortBy,
//			@RequestParam(value = "sort_sequence", required = false) String sortSequence)
//					throws InsightApplicationException {
//		LOGGER.debug("PaymentRequisitionListResponse");
//		if (limit != null) {
//			Integer systemLimit = Integer.valueOf(InvSettleConstants.LIMIT_MAX);
//			if (limit > systemLimit) {
//				limit = systemLimit;
//			}
//		}
//		PaymentRequisitionListResponse response = crService.getPaymentRequisitionStatus(status, region, month, vendorId,
//				crRef, isMyAction, isMe, username, offset, limit, sortBy, sortSequence);
//		return response;
//	}

	@RequestMapping(value = "/cr/userrole", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody UserCrPrivilegesListResponse getUserCrPrivileges(
			@RequestParam(value = "cr_list", required = true) List<Integer> crList,
			@RequestHeader(value = "username", required = true) String username) throws InsightApplicationException {
		LOGGER.debug("UserCrPrivilegesListResponse");
		UserCrPrivilegesListResponse response = crService.getUserCrPrivileges(crList, username);
		return response;
	}

	@RequestMapping(value = "/cr/cancel", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody CancelPaymentRequisitionResponse cancelPaymentRequisition(
			@RequestHeader(value = "username", required = false) String username,
			@RequestBody ProcessCancelCrRequest request) throws InsightApplicationException {
		CancelPaymentRequisitionResponse response = crService.cancelPaymentRequisition(username, request.getCrId());
		return response;
	}

	@RequestMapping(value = "/cr/submit", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody SubmitPaymentRequisitionResponse submitPaymentRequisition(
			@RequestParam(value = "id", required = true) Integer id) throws InsightApplicationException {
		SubmitPaymentRequisitionResponse response = crService.submitPaymentRequisition(id);
		return response;
	}

	@RequestMapping(value = "/cr/attachlink/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody AttachLinkListResponse getAttachLink(
			@RequestParam(value = "role_user", required = true) String roleUser,
			@RequestHeader(value = "username", required = true) String username) throws InsightApplicationException {
		LOGGER.debug("AttachLinkListResponse");
		AttachLinkListResponse response = crService.getAttachLink(roleUser, username);
		return response;
	}

	@RequestMapping(value = "/cr/debtor/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrDebtorListResponse getCrDebtor(

	@RequestHeader(value = "username", required = true) String username) throws InsightApplicationException {
		LOGGER.debug("CrDebtorListResponse");
		CrDebtorListResponse response = crService.getCrDebtor(username);
		return response;
	}

	@RequestMapping(value = "/cr/chargeID/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody ChargeIdReferrenceListResponse getChargeId(
			@RequestParam(value = "company_code", required = true) String companyCode,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		LOGGER.debug("ChargeIdReferrenceListResponse");
		ChargeIdReferrenceListResponse response = crService.getChargeId(companyCode);
		return response;
	}

	@RequestMapping(value = "/cr/getStatusStatistic", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrStatusListResponse getCrStatus(
			@RequestParam(value = "search_type", required = true) String searchType,
			@RequestParam(value = "cr_ref", required = false) String crRef,
			@RequestParam(value = "requester", required = false) String requester,
			@RequestParam(value = "month", required = false) Integer month,
			@RequestParam(value = "region", required = false) String region,
			@RequestParam(value = "vendor_id", required = false) Integer vendorId,
			@RequestHeader(value = "username", required = true) String username) throws InsightApplicationException {
		LOGGER.debug("CrStatusListResponse");
		CrStatusListResponse response = crService.getCrStatus(searchType, crRef, requester, month, region, vendorId,
				username);
		return response;
	}

	@RequestMapping(value = "/cr/checklist", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody VerifierChecklistListResponse getVerifierChecklist(
	@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		LOGGER.debug("VerifierChecklistListResponse");
		VerifierChecklistListResponse response = crService.getVerifierChecklist();
		return response;
	}

	@RequestMapping(value = "/cr/purchase/detail", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody PurchaseDetailListResponse getPurchaseDetail(
			@RequestParam(value = "cr_id", required = true) Integer crId,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		LOGGER.debug("UserCrPrivilegesListResponse");
		PurchaseDetailListResponse response = crService.getPurchaseDetail(crId, username);
		return response;
	}

	// 124 Save PUT
	@RequestMapping(value = "/cr", method = RequestMethod.PUT, consumes = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody SavelPaymentRequisitionResponse savelPaymentRequisition(
			@RequestBody SavelPaymentRequisitionListRequest crList,
			@RequestHeader(value = "username", required = true) String username) throws InsightApplicationException {
		SavelPaymentRequisitionResponse response = crService.savelPaymentRequisition(crList, username);
		return response;
	}

	// 124 New POST
	@RequestMapping(value = "/cr", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody SavelPaymentRequisitionResponse newPaymentRequisition(
			@RequestBody SavelPaymentRequisitionListRequest crList,
			@RequestHeader(value = "username", required = true) String username) throws InsightApplicationException {
		SavelPaymentRequisitionResponse response = crService.savelPaymentRequisition(crList, username);
		return response;
	}

	@RequestMapping(value = "/cr/{cr_id}", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody ViewPaymentRequisitionDetailResponse ViewCrDetail(@PathVariable(value = "cr_id") String pathVariable,
			@RequestHeader(value = "username", required = true) String username) throws InsightApplicationException {
		LOGGER.debug("ViewPaymentRequisitionDetailResponse");
		int crId = Integer.parseInt(pathVariable);
		ViewPaymentRequisitionDetailResponse response = crService.ViewCrDetail(crId, username);
		return response;
	}

	@RequestMapping(value = "/cr/requester/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrRequesterListResponse getCrRequester() throws InsightApplicationException {
		LOGGER.debug("CrRequesterListResponse");
		CrRequesterListResponse response = crService.getCrRequester();
		return response;
	}

	@RequestMapping(value = "/cr/invoice/check", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrCheckInvoiceResponse crCheckInvoice(
			@RequestParam(value = "vendor_id", required = true) Integer vendorId,
			@RequestParam(value = "invoice_number", required = true) String invoiceNumber)
					throws InsightApplicationException {
		LOGGER.debug("CrCheckInvoiceResponse");
		CrCheckInvoiceResponse response = crService.crCheckInvoice(vendorId, invoiceNumber);
		return response;
	}

	@RequestMapping(value = "/cr/verifier", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrVerifierInfoListResponse getCrVerifierInfo() throws InsightApplicationException {

		LOGGER.debug("CrVerifierInfoListResponse");

		CrVerifierInfoListResponse response = crService.getCrVerifierInfo("CRV");

		return response;
	}

	@RequestMapping(value = "/cr/financialVerifier", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrVerifierInfoListResponse getCrFinVerifierInfo() throws InsightApplicationException {

		LOGGER.debug("CrVerifierInfoListResponse");

		CrVerifierInfoListResponse response = crService.getCrVerifierInfo("CRVF");

		return response;
	}

	@RequestMapping(value = "/cr/approver", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrApproverInfoListResponse getCrApproverInfo(

	@RequestParam(value = "approve_amount", required = true) Double approveAmount,
			@RequestParam(value = "currency", required = true) String currency) throws InsightApplicationException {

		LOGGER.debug("CrApproverInfoListResponse");

		CrApproverInfoListResponse response = crService.getCrApproverInfo("CR", approveAmount, currency);

		return response;
	}

	@RequestMapping(value = "/cr/financialApprover", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrApproverInfoListResponse getCrFinApproverInfo(
			@RequestParam(value = "approve_amount", required = true) Double approveAmount,
			@RequestParam(value = "currency", required = true) String currency) throws InsightApplicationException {

		LOGGER.debug("CrApproverInfoListResponse");

		CrApproverInfoListResponse response = crService.getCrApproverInfo("CRF", approveAmount, currency);

		return response;
	}

	@RequestMapping(value = "/cr/processor", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrProcessorInfoListResponse getCrProcessorInfo(
			@RequestParam(value = "group_id", required = true) String groupId) throws InsightApplicationException {

		LOGGER.debug("CrProcessorInfoListResponse");

		CrProcessorInfoListResponse response = crService.getCrProcessorInfo(groupId);

		return response;
	}
	@RequestMapping(value = "/cr/regionCode/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrRegionCodeListResponse getCrRegionCodes() throws InsightApplicationException {

		LOGGER.debug("CrRegionCodeListResponse");

		CrRegionCodeListResponse response = crService.getCrRegionCodes();

		return response;
	}
	@RequestMapping(value = "/cr/undoPreprocess", method = RequestMethod.POST, produces = "application/json")
	public void undoCrPreprocess(@RequestParam(value = "cr_id", required = true) Integer crId)
			throws InsightApplicationException {
		LOGGER.debug("undoPreprocess");
		crService.undoCrPreprocess(crId);
	}

	@RequestMapping(value = "/cr/preprocess", method = RequestMethod.POST, produces = "application/json")
	public void undoCrPreprocess(@RequestParam(value = "cr_list", required = true) List<Integer> crIdList)
			throws InsightApplicationException {
		LOGGER.debug("preprocess");
		crService.updateCrPreprocess(crIdList);

	}

	@RequestMapping(value = "/cr/defaultApprover", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrDefaultApproverListResponse getCrDefaultApprover() throws InsightApplicationException {
		LOGGER.debug("CrDefaultApproverListResponse");
		CrDefaultApproverListResponse response = crService.getCrDefaultApprover();
		return response;
	}

	@RequestMapping(value = "/cr/paymentReference", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody CrPaymentReferenceListResponse getCrPaymentReference(
			@RequestParam(value = "cr_id", required = true) Integer crId) throws InsightApplicationException {
		LOGGER.debug("CrPaymentReferenceListResponse");
		CrPaymentReferenceListResponse response = crService.getCrPaymentReference(crId);
		return response;
	}

	@RequestMapping(value = "/cr/batchUpdatePayment", method = RequestMethod.PUT)
	public CrBatchPaymentListResponse batchUpdatePayment(@RequestBody CrBatchPaymentRequestList request,
			@RequestHeader(value = "username") String username) throws InsightApplicationException {
		String type = request.getType();
		List<CrBatchPaymentDTO> dtoList = new ArrayList<CrBatchPaymentDTO>();
		for (CrBatchPaymentRequest req : request.getPaymentRef()) {
			CrBatchPaymentDTO dto = new CrBatchPaymentDTO();
			dto.setCrID(req.getCrId());
			dto.setProcessDate(req.getProcessDate());
			dto.setProdessDetail(req.getReference());
			dtoList.add(dto);
		}

		CrBatchPaymentListResponse response = crService.batchUpdatePayment(type, dtoList, username);
		return response;
	}

	@RequestMapping(value = "/cr/purchaseDetail", method = RequestMethod.POST, produces = "application/json")
	public void savePurchaseDetails(@RequestBody(required = true) CrSavePurchaseDetailRequestList request)
			throws InsightApplicationException {

		LOGGER.debug("purchaseDetail");
		Integer crId = request.getCrId();
		String roleUser = request.getRoleUser();
		String coEntity = request.getCoEntity();
		List<PurchaseDetailDTO> dtoList = new ArrayList<PurchaseDetailDTO>();
		for (CrPurchaseDetailRequest req : request.getPurchaseDetails()) {
			PurchaseDetailDTO dto = new PurchaseDetailDTO();
			dto.setAmount(req.getAmount());
			dto.setChargeDesc(req.getChargeDescription());
			dto.setRegionCode(dto.getRegionCode());
			dto.setChargeId(req.getChargeId());
			dto.setId(req.getDetailId());
			dto.setSalesId(req.getSrNumber());
			dtoList.add(dto);
		}
		crService.savePurchaseDetails(crId, roleUser, coEntity, dtoList);

	}

	@RequestMapping(value = "/cr/paymentReference", method = RequestMethod.POST, produces = "application/json")
	public void savePaymentReference(@RequestBody SavePaymentReferenceRequest req) throws InsightApplicationException {

		crService.savePaymentReference(req);

	}

	@RequestMapping(value = "/cr/finverifier", method = RequestMethod.PUT, produces = "application/json")
	public void changeFinancialVerifier(@RequestParam(value = "cr_id", required = true) Integer crId,
			@RequestParam(value = "fin_verifier", required = true) String finVerifier,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {

		crService.changeFinancialVerifier(crId, finVerifier);

	}

	@RequestMapping(value = "/cr/deny", method = RequestMethod.POST, produces = "application/json")
	public CrDenyResponse denyPaymentRequisition(@RequestParam(value = "cr_id", required = true) Integer crId,
			@RequestParam(value = "comment", required = true) String comment,
			@RequestHeader(value = "username", required = true) String username) throws InsightApplicationException {

		CrDenyResponse response = crService.denyPaymentRequisition(crId, comment, username);
		return response;
	}
	@RequestMapping(value = "/cr/approve", method = RequestMethod.POST, produces = "application/json")
	public CrApproveResponse approvePaymentRequisition(@RequestParam(value = "cr_id", required = true) Integer crId,
			@RequestParam(value = "comment", required = true) String comment,
			@RequestHeader(value = "username", required = true) String username) throws InsightApplicationException {

		CrApproveResponse response = crService.approvePaymentRequisition(crId, comment, username);
		return response;
	}
	
	// IS Service Spec - 154. List Signed Company for tax reporting
	@RequestMapping(value = "/taxReporting/signedCompany/list", method = RequestMethod.GET, produces = "application/json")
	public ListSignedCompanyCollectionResponse getSignedCompanyForTaxReporting(
				@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		return invSettleService.getSignedCompanyForTaxReporting();
	}
	
	// IS Service Spec - 155. List Reference VAT Code
	@RequestMapping(value = "/refVatCode/list", method = RequestMethod.GET, produces = "application/json")
	public @ResponseBody RefVatCodeListResponse getRefVatCodeList(
			@RequestParam(value = "offset", required = false, defaultValue = InvSettleConstants.OFFSET_DEFAULT) int offset,
			@RequestParam(value = "limit", required = false, defaultValue = InvSettleConstants.LIMIT_DEFAULT) int limit,
			@RequestParam(value = "sort_by", required = false, defaultValue = "ID") String sortBy,
			@RequestParam(value = "sort_sequence", required = false, defaultValue = InvSettleConstants.SORT_SEQ_DEFAULT) String sortSequence,
			@RequestParam(value = "all_data", required = false, defaultValue = "true") Boolean allData) throws InsightApplicationException {
		LOGGER.debug("InvSettleController.getRefVatCodeList begin");
		RefVatCodeListResponse response = invSettleService.getRefVatCodeList(limit, offset, sortBy, sortSequence, allData);
		LOGGER.debug("InvSettleController.getRefVatCodeList end");
		return response;
	}
	
	// IS Service Spec - 202. New Invoice Line Item
	@RequestMapping(value = "/invoice/lineItem", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody InvoiceLineItemRevisedResponse newInvoiceLineItem(
			@RequestBody InvoiceLineItemRevisedRequest req, @RequestHeader(value = "username") String username)
					throws InsightApplicationException {

		LOGGER.debug("InvoiceLineItemRevisedResponse");

		InvoiceLineItemRevisedResponse response = invSettleService.newInvoiceLineItem(req, username);
		return response;

	}

	// IS Service Spec - 200. Register New Invoice 
	@RequestMapping(value = "/invoice", method = RequestMethod.POST, produces = "application/json")
	public RegisterNewInvoiceResponse registerNewInvoice(
				@RequestHeader(value = "username", required = false) String username,
				@RequestBody RegisterNewInvoiceRequest req) throws InsightApplicationException {

		InvHeaderDTO dto = new InvHeaderDTO();
		dto.setVendorCode(req.getVendorCode());
		dto.setInvoiceNumber(req.getInvoiceNumber());
		dto.setReceiveDate(req.getReceiveDate());
		dto.setInvoiceDate(req.getInvoiceDate());
		dto.setPaymentDueDate(req.getPaymentDueDate());
		dto.setCurrency(req.getCurrency());
		dto.setInvoiceAmount(req.getInvoiceAmount());
		
		InvHeaderSignedCompanyDTO signedCompany = new InvHeaderSignedCompanyDTO();
		if(req.getSignedCompany() != null){
			signedCompany.setId(req.getSignedCompany().getId());
			signedCompany.setName(req.getSignedCompany().getName());
		}
		dto.setSignedCompany(signedCompany);
		
		dto.setPayToCode(req.getPayToCode());
		dto.setPaymentCode(req.getPaymentCode());
		dto.setPaymentFlag(req.getPaymentFlag());
		dto.setCnVerifier(req.getCnVerifier());
		dto.setFunctionalVerifier(req.getFunctionalVerifier());
		dto.setPaymentProcessor(req.getPaymentProcessor());
		dto.setVoucherProcessor(req.getVoucherProcessor());
		
		invSettleService.validateInvoiceHeader(dto);
		RegisterNewInvoiceResponse response = invSettleService.registerNewInvoice(username, dto);
		return response;
	}

	@RequestMapping(value = "/invoice", method = RequestMethod.PUT, produces = "application/json")
    public void updateInvoiceHeader(@RequestParam(value = "invoice_id", required = true)Integer invoiceId,
			@RequestHeader(value = "username", required = false) String username,
			@RequestBody UpdateInvoiceHeaderRequest req)
			throws InsightApplicationException {

		LOGGER.debug("updateInvoiceHeader");
		
		InvHeaderDTO dto = new InvHeaderDTO();
		dto.setInvoiceId(req.getInvoiceId());
		dto.setVendorCode(req.getVendorCode());
		dto.setInvoiceNumber(req.getInvoiceNumber());
		dto.setReceiveDate(req.getReceiveDate());
		dto.setInvoiceDate(req.getInvoiceDate());
		dto.setPaymentDueDate(req.getPaymentDueDate());
		dto.setCurrency(req.getCurrency());
		dto.setInvoiceAmount(req.getInvoiceAmount());
		
		InvHeaderSignedCompanyDTO signedCompany = new InvHeaderSignedCompanyDTO();
		if(req.getSignedCompany() != null){
			signedCompany.setId(req.getSignedCompany().getId());
     		signedCompany.setName(req.getSignedCompany().getName());
		}
		dto.setSignedCompany(signedCompany);
		
		dto.setPayToCode(req.getPayToCode());
		dto.setPaymentCode(req.getPaymentCode());
		dto.setPaymentFlag(req.getPaymentFlag());
		dto.setCnVerifier(req.getCnVerifier());
		dto.setFunctionalVerifier(req.getFunctionalVerifier());
    	dto.setPaymentProcessor(req.getPaymentProcessor());
		dto.setVoucherProcessor(req.getVoucherProcessor());
		
		invSettleService.validateInvoiceHeader(dto);
		invSettleService.updateInvoiceHeader(username, dto);
	}
	
//	// IS Service Spec - 201. Update Invoice 
//	@RequestMapping(value = "/invoice/{invoice_id}", method = RequestMethod.PUT, produces = "application/json")
//	public void updateInvoiceHeader(@PathVariable int invoice_id,
//			@RequestHeader(value = "username", required = false) String username,
//			@RequestBody UpdateInvoiceHeaderRequest req)
//			throws InsightApplicationException {
//
//		LOGGER.debug("updateInvoiceHeader");
//		
//		InvHeaderDTO dto = new InvHeaderDTO();
//		dto.setInvoiceId(req.getInvoiceId());
//		dto.setVendorCode(req.getVendorCode());
//		dto.setInvoiceNumber(req.getInvoiceNumber());
//		dto.setReceiveDate(req.getReceiveDate());
//		dto.setInvoiceDate(req.getInvoiceDate());
//		dto.setPaymentDueDate(req.getPaymentDueDate());
//		dto.setCurrency(req.getCurrency());
//		dto.setInvoiceAmount(req.getInvoiceAmount());
//		
//		InvHeaderSignedCompanyDTO signedCompany = new InvHeaderSignedCompanyDTO();
//		if(req.getSignedCompany() != null){
//			signedCompany.setId(req.getSignedCompany().getId());
//			signedCompany.setName(req.getSignedCompany().getName());
//		}
//		dto.setSignedCompany(signedCompany);
//		
//		dto.setPayToCode(req.getPayToCode());
//		dto.setPaymentCode(req.getPaymentCode());
//		dto.setPaymentFlag(req.getPaymentFlag());
//		dto.setCnVerifier(req.getCnVerifier());
//		dto.setFunctionalVerifier(req.getFunctionalVerifier());
//		dto.setPaymentProcessor(req.getPaymentProcessor());
//		dto.setVoucherProcessor(req.getVoucherProcessor());
//		
//		invSettleService.validateInvoiceHeader(dto);
//		invSettleService.updateInvoiceHeader(username, dto);
//	}
	
	// IS Service Spec - 230. List Invoice Creator
	@RequestMapping(value = "/creator/list", method = RequestMethod.GET, produces = "application/json")
	public CreatorListResponse getCreatorList(@RequestParam(value = "invoice_id" , required = false) Integer invoiceId,
			@RequestParam(value = "login_name" , required = false) String loginName,
			@RequestHeader(value = "username", required = false) String username)
			throws InsightApplicationException {

		return invSettleService.getCreatorList(invoiceId, username, loginName);
	}

	// IS Service Spec - 231. List Invoice Functional Verifier
	@RequestMapping(value = "/functionalVerifier/list", method = RequestMethod.GET, produces = "application/json")
	public FunctionalVerifierListResponse getFunctionalVerifierList(@RequestParam(value = "invoice_id" , required = false) Integer invoiceId,
			@RequestParam(value = "login_name" , required = false) String loginName,
			@RequestHeader(value = "username", required = false) String username)
			throws InsightApplicationException {

		return invSettleService.getFunctionalVerifierList(invoiceId, username, loginName);
	}
	
	// IS Service Spec - 232. List Invoice Credit Note Verifier
	@RequestMapping(value = "/creditNoteVerifier/list", method = RequestMethod.GET, produces = "application/json")
	public CreditNoteVerifierListResponse getCreditNoteVerifierList(@RequestParam(value = "invoice_id" , required = false) Integer invoiceId,
			@RequestParam(value = "login_name" , required = false) String loginName,
			@RequestHeader(value = "username", required = false) String username)
			throws InsightApplicationException {

		return invSettleService.getCreditNoteVerifierList(invoiceId, username, loginName);
	}
	
	// IS Service Spec - 233. List Invoice Payment Processor
	@RequestMapping(value = "/paymentProcessor/list", method = RequestMethod.GET, produces = "application/json")
	public PaymentProcessorListResponse getPaymentProcessorList(@RequestParam(value = "invoice_id" , required = false) Integer invoiceId,
			@RequestParam(value = "login_name" , required = false) String loginName,
			@RequestHeader(value = "username", required = false) String username)
			throws InsightApplicationException {

		return invSettleService.getPaymentProcessorList(invoiceId, username, loginName);
	}
	
	// IS Service Spec - 234. List Invoice Voucher Processor
	@RequestMapping(value = "/voucherProcessor/list", method = RequestMethod.GET, produces = "application/json")
	public VoucherProcessorListResponse getVoucherProcessorList(@RequestParam(value = "invoice_id" , required = false) Integer invoiceId,
			@RequestParam(value = "login_name" , required = false) String loginName,
			@RequestHeader(value = "username", required = false) String username)
			throws InsightApplicationException {

		return invSettleService.getVoucherProcessorList(invoiceId, username, loginName);
	}
	
	// IS Service Spec - 235. List Historical Invoice Creator
	@RequestMapping(value = "/historicalCreator/list", method = RequestMethod.GET, produces = "application/json")
	public CreatorListResponse getHistoricalCreatorList(@RequestParam(value = "invoice_id" , required = false) Integer invoiceId,
			@RequestHeader(value = "username", required = false) String username)
			throws InsightApplicationException {

		return invSettleService.getHistoricalCreatorList(invoiceId, username);
	}
	
	// IS Service Spec - 236. List Historical Invoice Functional Verifier
	@RequestMapping(value = "/historicalFunctionalVerifier/list", method = RequestMethod.GET, produces = "application/json")
	public FunctionalVerifierListResponse getHistoricalFunctionalVerifierList(@RequestParam(value = "invoice_id" , required = false) Integer invoiceId,
			@RequestHeader(value = "username", required = false) String username)
			throws InsightApplicationException {

		return invSettleService.getHistoricalFunctionalVerifierList(invoiceId, username);
	}
	
	// IS Service Spec - 237. List Historical Invoice Credit Note Verifier
	@RequestMapping(value = "/historicalCreditNoteVerifier/list", method = RequestMethod.GET, produces = "application/json")
	public CreditNoteVerifierListResponse getHistoricalCreditNoteVerifierList(@RequestParam(value = "invoice_id" , required = false) Integer invoiceId,
			@RequestHeader(value = "username", required = false) String username)
			throws InsightApplicationException {

		return invSettleService.getHistoricalCreditNoteVerifierList(invoiceId, username);
	}
	
	// IS Service Spec - 238. List Historical Invoice Payment Processor
	@RequestMapping(value = "/historicalPaymentProcessor/list", method = RequestMethod.GET, produces = "application/json")
	public PaymentProcessorListResponse getHistoricalPaymentProcessorList(@RequestParam(value = "invoice_id" , required = false) Integer invoiceId,
			@RequestHeader(value = "username", required = false) String username)
			throws InsightApplicationException {

		return invSettleService.getHistoricalPaymentProcessorList(invoiceId, username);
	}
	
	// IS Service Spec - 239. List Historical Invoice Voucher Processor
	@RequestMapping(value = "/historicalVoucherProcessor/list", method = RequestMethod.GET, produces = "application/json")
	public VoucherProcessorListResponse getHistoricalVoucherProcessorList(@RequestParam(value = "invoice_id" , required = false) Integer invoiceId,
			@RequestHeader(value = "username", required = false) String username)
			throws InsightApplicationException {

		return invSettleService.getHistoricalVoucherProcessorList(invoiceId, username);
	}
	
	// IS Service Spec - 203. Update Invoice Line Item
	@RequestMapping(value = "/invoice/lineItem/{line_item_id}", method = RequestMethod.PUT, produces = "application/json")
	public void updateInvoiceLineItemRevised(
			@RequestBody UpdateInvoiceLineItemRevisedRequest req, @RequestHeader(value = "username") String username, @PathVariable(value="line_item_id") Integer lineItemId)
					throws InsightApplicationException {

		LOGGER.debug("UpdateInvoiceLineItemRevised");		
		LOGGER.debug("lineItemId " + lineItemId);
		invSettleService.updateInvoiceLineItemRevised(req, username,lineItemId);
		
	}
		
	// IS Service Spec - 205. Link Cost Item to Line Item
	@RequestMapping(value = "/invoice/lineItem/costItem/link", method = RequestMethod.POST, produces = "application/json")
	public LinkCostItemResponse linkCostItemToLineItem(
			@RequestBody LinkCostItemRequest req, @RequestHeader(value = "username") String username)
					throws InsightApplicationException {
		
		LinkCostItemDTO dto = new LinkCostItemDTO();
		
		dto.setLineItemId(req.getLineItemId());
		
		List<SelectedIdDTO> costItemList = new ArrayList<SelectedIdDTO>();
		
		if(req.getCostItemList() != null && req.getCostItemList().size() > 0){
			for(int i=0; i<req.getCostItemList().size(); i++){
				SelectedIdDTO idDto = new SelectedIdDTO();
				idDto.setInvoiceId(req.getCostItemList().get(i).getInvoiceId());
				idDto.setCostItemId(req.getCostItemList().get(i).getCostItemId());
				idDto.setType(req.getCostItemList().get(i).getType());
				costItemList.add(idDto);
			}
		}
		dto.setCostItemList(costItemList);
		
		LinkCostItemResponse response = new LinkCostItemResponse();
		response = invSettleService.linkCostItemToLineItem(dto, username);
		return response;
	}
	
	// IS Service Spec - 206. Unlink Matched Cost Item
	@RequestMapping(value = "/invoice/lineItem/costItem/unlink", method = RequestMethod.DELETE, produces = "application/json")
	public void unlinkCostItemToLineItem(
			@RequestParam(value = "cost_item_matching_id" , required = true) Integer costItemMatchingId,
			@RequestHeader(value = "username") String username)
					throws InsightApplicationException {
		
		invSettleService.unlinkCostItemToLineItem(costItemMatchingId, username);
	}

	// IS Service Spec - 207. Batch update Cost Item list
	@RequestMapping(value = "/invoice/lineItem/costItem/batchUpdate", method = RequestMethod.PUT, produces = "application/json")
	public void batchUpdateCostItem(
			@RequestBody BatchUpdateCostItemRequest req, @RequestHeader(value = "username") String username)
					throws InsightApplicationException {
		
		BatchUpdateCostItemDTO dto = new BatchUpdateCostItemDTO();
		dto.setLineItemId(req.getLineItemId());
		
		List<MatchedCostItemDTO> costItemList = new ArrayList<MatchedCostItemDTO>();
		for(MatchedCostItemRequest costItem : req.getCostItemList()){
			MatchedCostItemDTO costItemDto = new MatchedCostItemDTO();
			costItemDto.setCostItemMatchingId(costItem.getCostItemMatchingId());
			costItemDto.setQuantity(costItem.getQuantity());
			costItemDto.setAmount(costItem.getAmount());
			
			List<MatchReceiptDTO> receivingList = new ArrayList<MatchReceiptDTO>();
			for(MatchedCostItemReceivingRequest rece : costItem.getReceivingList()){
				MatchReceiptDTO receDto = new MatchReceiptDTO();
				receDto.setReceiptId(rece.getId());
				receDto.setMatchQty(rece.getQuantity());
				receivingList.add(receDto);
			}
			costItemDto.setReceivingList(receivingList);
		}
		dto.setCostItemList(costItemList);

		invSettleService.batchUpdateCostItem(dto, username);
	}
	
	// IS Service Spec - 204. Delete Invoice Line Item
	@RequestMapping(value = "/invoice/lineItem/{line_item_id}", method = RequestMethod.DELETE, produces = "application/json")
	public void deleteLineItem(
			@PathVariable(value = "line_item_id") Integer lineItemId,
			@RequestHeader(value = "username") String username)
					throws InsightApplicationException {
		
		LOGGER.debug("get into deletelineitem contrller");
		invSettleService.deleteLineItemRevised(lineItemId, username);
	}
	
	// IS Service Spec - 212. Submit Invoice
	@RequestMapping(value = "/invoice/submit", method = RequestMethod.POST, produces = "application/json")
	public void submitInvoice(
			@RequestParam(value = "invoice_id") Integer invoiceId,
			@RequestHeader(value = "username") String username)
					throws InsightApplicationException {
		
		LOGGER.debug("get into submitinvoice contrller");
		invSettleService.submitInvoiceRevised(invoiceId, username);
	}
	
	// IS Service Spec - 220. Submit Invoice Line Item
	@RequestMapping(value = "/invoice/lineItem/submit", method = RequestMethod.POST, produces = "application/json")
	public void submitLineItem(
			@RequestBody LineItemIdRequest req,
			@RequestHeader(value = "username") String username)
					throws InsightApplicationException {
		
		LOGGER.debug("get into submitlineitem contrller");
		invSettleService.submitLineItemRevised(req.getLineItemId(), username);
	}
	
	// IS Service Spec - 221. On-Hold Invoice Line Item
	@RequestMapping(value = "/invoice/lineItem/onHold", method = RequestMethod.POST, produces = "application/json")
	public void onHoldLineItem(
			@RequestBody LineItemOnHoldRequest req,
			@RequestHeader(value = "username") String username)
					throws InsightApplicationException {
		
		LOGGER.debug("get into onHoldlineitem contrller");
		invSettleService.onHoldLineItemRevised(req.getLineItemId(), req.getOnHoldReason(), username);
	}
	
	// IS Service Spec - 222. Deny Invoice Line Item
	@RequestMapping(value = "/invoice/lineItem/deny", method = RequestMethod.POST, produces = "application/json")
	public void denyLineItem(
			@RequestBody LineItemDenyRequest req,
			@RequestHeader(value = "username") String username)
					throws InsightApplicationException {
		
		LOGGER.debug("get into denylineitem contrller");
		invSettleService.denyLineItemRevised(req.getLineItemId(), req.getDenyReason(), username);
	}
	
	// IS Service Spec - 223. Confirm Invoice Line Item
	@RequestMapping(value = "/invoice/lineItem/confirm", method = RequestMethod.POST, produces = "application/json")
	public void confirmLineItem(
			@RequestBody LineItemIdRequest req,
			@RequestHeader(value = "username") String username)
					throws InsightApplicationException {
		
		LOGGER.debug("get into confirmlineitem contrller");
		invSettleService.confirmLineItemRevised(req.getLineItemId(), username);
	}
	
	// IS Service Spec - 224. Withdraw Invoice Line Item
	@RequestMapping(value = "/invoice/lineItem/withdraw", method = RequestMethod.POST, produces = "application/json")
	public void withdrawLineItem(
			@RequestBody LineItemWithdrawRequest req,
			@RequestHeader(value = "username") String username)
					throws InsightApplicationException {
		
		LOGGER.debug("get into withdrawlineitem contrller");
		invSettleService.withdrawLineItemRevised(req.getLineItemId(), req.getWithdrawReason(), username);
	}
	
	// IS Service Spec - 211. Reject Invoice
	@RequestMapping(value = "/invoice/reject", method = RequestMethod.POST, produces = "application/json")
	public void rejectInvoice(
			@RequestParam(value = "invoice_id") Integer invoiceId,
			@RequestParam(value = "reject_reason") String rejectReason,
			@RequestHeader(value = "username") String username)throws InsightApplicationException {
		LOGGER.debug("get into invoice reject  contrller");
		invSettleService.rejectInvoiceRevised(invoiceId, rejectReason, username);
	}
	
	// IS Service Spec - 213. Deny Invoice
	@RequestMapping(value = "/invoice/deny", method = RequestMethod.POST, produces = "application/json")
	public void denyInvoice(@RequestHeader(value = "username") String username, 
			@RequestParam(value = "invoice_id") Integer invoiceId,
			@RequestParam(value = "deny_reason") String denyReason)throws InsightApplicationException {
		LOGGER.debug("get into invoice deny contrller");
		invSettleService.denyInvoiceRevised(invoiceId, denyReason, username);
	}
	
	// IS Service Spec - 210. Cancel Invoice
	@RequestMapping(value = "/invoice/cancel", method = RequestMethod.POST, produces = "application/json")
	public void cancelInvoice(@RequestHeader(value = "username") String username, 
			@RequestParam(value = "invoice_id") Integer invoiceId,
			@RequestParam(value = "cancel_reason") String cancelReason)throws InsightApplicationException {
		LOGGER.debug("get into invoice cancel contrller");
		invSettleService.cancelInvoiceRevised(invoiceId, cancelReason, username);
	}
	
	// IS Service Spec - 214. Confirm Invoice
	@RequestMapping(value = "/invoice/confirm", method = RequestMethod.POST, produces = "application/json")
	public void confirmInvoice(@RequestHeader(value = "username") String username, 
			@RequestParam(value = "invoice_id") Integer invoiceId)throws InsightApplicationException {
		LOGGER.debug("get into invoice confirm contrller");
		invSettleService.confirmInvoiceRevised(invoiceId, username);
	}
	
	// IS Service Spec - 215. Fin. Verify Invoice
	@RequestMapping(value = "/invoice/finVerify", method = RequestMethod.POST, produces = "application/json")
	public void finVerifyInvoice(@RequestHeader(value = "username") String username, 
			@RequestParam(value = "invoice_id") Integer invoiceId)throws InsightApplicationException {
		LOGGER.debug("get into invoice confirm contrller");
		invSettleService.finVerifyRevised(invoiceId, username);
	}
	
	@RequestMapping(value = "/matchCostItem/list", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody MatchCostItemSearchListResponse getMatchCostItemSearch(@RequestBody MatchCostItemSearchRequest req,
		   @RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
	
		//public @ResponseBody InvoiceSearchListResponse getInvoiceSearch(@RequestBody InvoiceSearchRequest req,
	//		@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {		
		
		 MatchCostItemSearchListDTO reqDTO = new MatchCostItemSearchListDTO();
		 
		 reqDTO.setPonum(req.getPonum()); 
		 reqDTO.setSrNum(req.getSrnum());
		 reqDTO.setReqId(req.getPrid());
		 reqDTO.setPccwgServiceId(req.getPccwgServiceId());
		 reqDTO.setCostItemId(req.getCostItemId());
		 reqDTO.setVendorRef(req.getVendorRef());
		 
		 reqDTO.setInvCurrency(req.getInvCurrency());
		 reqDTO.setInvVendorCode(req.getInvVendorCode());
		 reqDTO.setInvSignedCoId(req.getInvSignedCoId());
		 
		 reqDTO.setOffset(req.getOffset());
		 reqDTO.setLimit(req.getLimit());
		 reqDTO.setSortBy(req.getSortBy());
		 reqDTO.setSortSequence(req.getSortSequence());
		 
		 
		 
		/*
		InvoiceSearchListDTO reqDTO = new InvoiceSearchListDTO();

       

		reqDTO.setInvoiceID(req.getInvoiceID());
		reqDTO.setSignedCompanyID(req.getSignedCompanyID());
		reqDTO.setVendorCode(req.getVendorCode());
		reqDTO.setVendorGroup(req.getVendorGroup());
		reqDTO.setOverDue(req.getOverDue());
		reqDTO.setInvoiceIDFrom(req.getInvoiceIDFrom());
		reqDTO.setInvoiceIDTo(req.getInvoiceIDTo());
		reqDTO.setPaymentFlag(req.getPaymentFlag());
		reqDTO.setInvoiceNo(req.getInvoiceNo());
		reqDTO.setInvoiceDateFrom(req.getInvoiceDateFrom());
		reqDTO.setInvoiceDateTo(req.getInvoiceDateTo());
		reqDTO.setVipVendor(req.getVipVendor());
		reqDTO.setPaymentDueDateFrom(req.getPaymentDueDateFrom());
		reqDTO.setPaymentDueDateTo(req.getPaymentDueDateTo());
		reqDTO.setStatusChangeFrom(req.getStatusChangeFrom());
		reqDTO.setStatusChangeTo(req.getStatusChangeTo());
		if(req.getStatusList() != null && req.getStatusList().size() > 0){
			List<String> statusList = new ArrayList<String>();
			for(StatusRequest status : req.getStatusList()){
				statusList.add(status.getStatus());
			}
			reqDTO.setStatusList(statusList);
		}
		reqDTO.setCreator(req.getCreator());
		reqDTO.setCnVerifier(req.getCnVerifier());
		reqDTO.setFunctionalVerifier(req.getFunctionalVerifier());
		reqDTO.setCostItemID(req.getCostItemID());
		reqDTO.setVendorRef(req.getVendorRef());
		reqDTO.setPoNum(req.getPoNum());
		reqDTO.setProjectNum(req.getProjectNum());
		reqDTO.setSrNum(req.getSrNum());
		reqDTO.setPrID(req.getPrID());
		reqDTO.setOffset(req.getOffset());
		reqDTO.setVendorType(req.getVendorType());
		if (req.getOffset() != null && req.getOffset() > 0) {
			reqDTO.setOffset(req.getOffset());
		} else {
			reqDTO.setOffset(Integer.parseInt(InvSettleConstants.OFFSET_DEFAULT));
		}
		if (req.getLimit() != null && req.getLimit() > 0) {
			reqDTO.setLimit(req.getLimit());
		} else {
			reqDTO.setLimit(Integer.parseInt(InvSettleConstants.LIMIT_DEFAULT));
		}
		reqDTO.setSortBy(req.getSortBy());
		reqDTO.setSortSequence(req.getSortSequence());

		if (req.getIsMyAction() != null) {
			reqDTO.setIsMyAction(req.getIsMyAction());
		} else {
			reqDTO.setIsMyAction(new Boolean(false));
		}

		if (req.getPoNum() != null || req.getSrNum() != null || req.getProjectNum() != null
				|| req.getCostItemID() != null || req.getVendorRef() != null) {
			reqDTO.setCiFlag(true);
		}
		if (req.getPrID() != null) {
			reqDTO.setPrFlag(true);
		}
		if (req.getVendorName() != null) {
			reqDTO.setVendorName(req.getVendorName());
		}
		reqDTO.setUsername(username);
	
		InvoiceSearchListResponse response = invSettleService.invoiceSearch(reqDTO, username);
*/
		MatchCostItemSearchListResponse response = invSettleService.matchCostItemSearch(reqDTO, username);
		return response;
	
	}
	
	
	@RequestMapping(value = "/costItemInfoForMatching/list", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody MatchCiInfoSrhListResponse getMatchCiInfoSrh(@RequestBody MatchCiInfoSrhRequest req,
		   @RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		
		 MatchCiInfoSrhListDTO reqDTO = new MatchCiInfoSrhListDTO();
		 
		 reqDTO.setCostItemId(req.getCostItemId());
		 reqDTO.setInvLineId(req.getInvLineId());
		 
		 reqDTO.setPonum(req.getPonum()); 
		 reqDTO.setSrNum(req.getSrnum());
		 reqDTO.setReqId(req.getPrid());
		 reqDTO.setPccwgServiceId(req.getPccwgServiceId());
		 reqDTO.setVendorRef(req.getVendorRef());
		 
		 reqDTO.setOffset(req.getOffset());
		 reqDTO.setLimit(req.getLimit());
		 reqDTO.setSortBy(req.getSortBy());
		 reqDTO.setSortSequence(req.getSortSequence());
		 
		 MatchCiInfoSrhListResponse response = invSettleService.matchCiInfoSrh(reqDTO, username);
		 return response;
	
	}
	
	
	@RequestMapping(value = "/saveIsMatchCi", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody CreateIsMatchCiResponse saveMatchCi(@RequestBody SaveIsMatchCiRequest req,
		   @RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		
		 SaveIsMatchCiDTO reqDTO = new SaveIsMatchCiDTO();
		 reqDTO.setCostItemList(req.getCostItemList());
		 reqDTO.setTotalPaAmount(req.getTotalPaAmount());
		 reqDTO.setMatchingStatus(req.getMatchingStatus());
		 reqDTO.setInvoiceId(req.getInvoiceId());
		 reqDTO.setDeletedMatchCiIds(req.getDeletedMatchCiIds());
		 
		 CreateIsMatchCiResponse response = invSettleService.saveIsMatchCi(reqDTO, username);
		 return response;
	
	}
	
	
	@RequestMapping(value = "/fullpay/list", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody InvoiceSearchListResponse getFullPaySearch(@RequestBody InvoiceSearchRequest req,
			@RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {

		InvoiceSearchListDTO reqDTO = new InvoiceSearchListDTO();

		reqDTO.setInvoiceID(req.getInvoiceID());
		reqDTO.setRematchStatus(req.getRematchStatus());
		reqDTO.setSignedCompanyID(req.getSignedCompanyID());
		reqDTO.setVendorCode(req.getVendorCode());
		reqDTO.setVendorGroup(req.getVendorGroup());
		reqDTO.setOverDue(req.getOverDue());
		reqDTO.setInvoiceIDFrom(req.getInvoiceIDFrom());
		reqDTO.setInvoiceIDTo(req.getInvoiceIDTo());
		reqDTO.setPaymentFlag(req.getPaymentFlag());
		reqDTO.setInvoiceNo(req.getInvoiceNo());
		reqDTO.setInvoiceDateFrom(req.getInvoiceDateFrom());
		reqDTO.setInvoiceDateTo(req.getInvoiceDateTo());
		reqDTO.setVipVendor(req.getVipVendor());
		reqDTO.setPaymentDueDateFrom(req.getPaymentDueDateFrom());
		reqDTO.setPaymentDueDateTo(req.getPaymentDueDateTo());
		reqDTO.setStatusChangeFrom(req.getStatusChangeFrom());
		reqDTO.setStatusChangeTo(req.getStatusChangeTo());
		reqDTO.setCurrency(req.getCurrency());
		if(req.getStatusList() != null && req.getStatusList().size() > 0){
			List<String> statusList = new ArrayList<String>();
			for(StatusRequest status : req.getStatusList()){
			 if(status.getStatus() !=null && !"".equals(status.getStatus())){	
				statusList.add(status.getStatus());
			 }
			}
			
			if(statusList.size()==0){
			  statusList=null;
			}
			reqDTO.setStatusList(statusList);
		}
		reqDTO.setCreator(req.getCreator());
		reqDTO.setCnVerifier(req.getCnVerifier());
		reqDTO.setFunctionalVerifier(req.getFunctionalVerifier());
		reqDTO.setCostItemID(req.getCostItemID());
		reqDTO.setVendorRef(req.getVendorRef());
		reqDTO.setPoNum(req.getPoNum());
		reqDTO.setProjectNum(req.getProjectNum());
		reqDTO.setSrNum(req.getSrNum());
		reqDTO.setPrID(req.getPrID());
		reqDTO.setOffset(req.getOffset());
		reqDTO.setVendorType(req.getVendorType());
		if (req.getOffset() != null && req.getOffset() > 0) {
			reqDTO.setOffset(req.getOffset());
		} else {
			reqDTO.setOffset(Integer.parseInt(InvSettleConstants.OFFSET_DEFAULT));
		}
		if (req.getLimit() != null && req.getLimit() > 0) {
			reqDTO.setLimit(req.getLimit());
		} else {
			reqDTO.setLimit(Integer.parseInt(InvSettleConstants.LIMIT_DEFAULT));
		}
		reqDTO.setSortBy(req.getSortBy());
		reqDTO.setSortSequence(req.getSortSequence());

		if (req.getIsMyAction() != null) {
			reqDTO.setIsMyAction(req.getIsMyAction());
		} else {
			reqDTO.setIsMyAction(new Boolean(false));
		}

		/*
		if (req.getPoNum() != null || req.getSrNum() != null || req.getProjectNum() != null
				|| req.getCostItemID() != null || req.getVendorRef() != null) {
			reqDTO.setCiFlag(true);
		}
		*/
		reqDTO.setCiFlag(false);
		
		if (req.getPrID() != null) {
			reqDTO.setPrFlag(true);
		}
		if (req.getVendorName() != null) {
			reqDTO.setVendorName(req.getVendorName());
		}
		reqDTO.setUsername(username);
		InvoiceSearchListResponse response = invSettleService.fullPaySearch(reqDTO, username);

		return response;
	}
	

	@RequestMapping(value = "/eventlog/email/list", method = RequestMethod.POST, produces = "application/json")
	/*
	public @ResponseBody MatchCiInfoSrhListResponse getMatchCiInfoSrh(@RequestBody MatchCiInfoSrhRequest req,
		   @RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
	*/	
	public @ResponseBody EventLogEmailListSrhResponse getEventLogEmailList(@RequestBody EventLogEmailSrhRequest req,
		   @RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {	
		
		 //MatchCiInfoSrhListDTO reqDTO = new MatchCiInfoSrhListDTO();
		 EventLogEmailSrhDTO reqDTO = new EventLogEmailSrhDTO();
		
		 reqDTO.setOffset(req.getOffset());
		 reqDTO.setLimit(req.getLimit());
		 reqDTO.setSortBy(req.getSortBy());
		 reqDTO.setSortSequence(req.getSortSequence());
		 
		 //MatchCiInfoSrhListResponse response = invSettleService.matchCiInfoSrh(reqDTO, username);
		 EventLogEmailListSrhResponse response = invSettleService.getEventLogEmailList(reqDTO, username);
		 
		 return response;
	
	}
	/*
	@RequestMapping(value = "/createIsMatchCi", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody CreateIsMatchCiResponse createMatchCi(@RequestBody CreateIsMatchCiRequest req,
		   @RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		
		CreateIsMatchCiDTO reqDTO = new CreateIsMatchCiDTO();
		 
		 reqDTO.setCostItemId(req.getCostItemId());
		 reqDTO.setInvLineId(req.getInvLineId());
		 reqDTO.setPaQuantity(req.getPaQuantity());
		 reqDTO.setPaAmount(req.getPaAmount());
		 reqDTO.setGlCode(req.getGlCode());
		 
		 reqDTO.setReceivingInfoList(req.getReceivingInfoList());
		 
		 Response response = invSettleService.(reqDTO, username);
		 return response;
	
	}
	
	@RequestMapping(value = "/updateIsMatchCi", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody Response updateMatchCi(@RequestBody UpdateIsMatchCiRequest req,
		   @RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		
		UpdateIsMatchCiDTO reqDTO = new UpdateIsMatchCiDTO();
		 
		 reqDTO.setMatchCiId(req.getMatchCiId());
		 reqDTO.setPaQuantity(req.getPaQuantity());
		 reqDTO.setPaAmount(req.getPaAmount());
	
		 reqDTO.setReceivingInfoList(req.getReceivingInfoList());
		
		 CreateIsMatchCiResponse response = invSettleService.updateIsMatchCi(reqDTO, username);
		 return response;
	
	}
	
	
	@RequestMapping(value = "/receivingInfoForMatching/list", method = RequestMethod.POST, produces = "application/json")
	public @ResponseBody ReceivingMatchInfoSrhListResponse getReceivingMatchInfoSrh(@RequestBody ReceivingMatchInfoSrhRequest req,
		   @RequestHeader(value = "username", required = false) String username) throws InsightApplicationException {
		
		 ReceivingMatchInfoSrhListDTO reqDTO = new ReceivingMatchInfoSrhListDTO();
		 
		 reqDTO.setCostItemId(req.getCostItemId());
		 if(req.getMatchCiId()==null){
		   reqDTO.setMatchCiId(new Long("-1")); 
		 }else{
		   reqDTO.setMatchCiId(req.getMatchCiId());
		 }
		
		 
		 ReceivingMatchInfoSrhListResponse response = invSettleService.receivingMatchInfoSrh(reqDTO, username);
		 return response;
	
	}
	*/
	
	
}
