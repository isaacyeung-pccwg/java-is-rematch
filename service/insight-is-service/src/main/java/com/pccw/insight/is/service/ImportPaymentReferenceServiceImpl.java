package com.pccw.insight.is.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.pccw.insight.is.InvSettleConstants;
import com.pccw.insight.is.dto.*;
import com.pccw.insight.is.exchange.*;
import com.pccw.insight.is.mapper.ImportPaymentReferenceMapper;
import com.pccw.insight.is.util.DozerHelper;
import com.pccw.insight.is.util.ExposedResourceMessageBundleSource;
import com.pccw.insight.is.util.InsightWsPathUtil;
import com.pccw.insight.is.util.exception.InsightApplicationException;
import com.pccw.insight.is.util.request.RestRequestClientFactory;
import com.sun.istack.logging.Logger;
import org.dozer.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@Service
public class ImportPaymentReferenceServiceImpl implements ImportPaymentReferenceService{

	@Autowired
	transient private InsightWsPathUtil insightWsPathUtil;

	@Autowired
	private Mapper dozerMapper;

	@Autowired
	private RestRequestClientFactory restClientFactory;

	@Autowired
	transient private ImportPaymentReferenceMapper importPaymentReferenceMapper;

	@Autowired
	@Qualifier("invSettleServiceImpl")
	private InvSettleSevice invSettleService;

	@Autowired
	transient private ExposedResourceMessageBundleSource messageSource;

	private static final Logger LOGGER = Logger.getLogger(ImportPaymentReferenceServiceImpl.class);

	@Override
	@Transactional(rollbackFor=Exception.class)
	public PaymentReferenceListResponse importPaymentReference(
			String userName, String action, List<PaymentReferenceRequestDTO> list) throws InsightApplicationException {
		PaymentReferenceListResponse response = new PaymentReferenceListResponse();
		if(action.equalsIgnoreCase("validate")){
			response = validatePaymentReference(list , userName);

		}else if(action.equalsIgnoreCase("import")){
			try{
				response = validatePaymentReference(list , userName);
				//response.setErrorCount(0);
				if(response.getErrorCount() > 0){
					throw new InsightApplicationException(-1, messageSource.getMessage("IS.IPR.E1501", null, null));
				}else{
					int loopCount = 0;
					for(PaymentReferenceRequestDTO dto : list){
						AddIsDisbursementDTO distDto = new AddIsDisbursementDTO();
						String invoiceDatabaseNo = dto.getCompanyDistNo().substring(0,3);
						Map<String,Object> companyInfoMap = importPaymentReferenceMapper.getCompanyInfoByInvoiceDb(invoiceDatabaseNo);
						distDto.setSignedCo((int) companyInfoMap.get("SignedCo"));
						distDto.setBankRef(dto.getBankRef()+"--"+dto.getPaymentMethod());
						distDto.setPaymentRef(dto.getPaymentRef());
						distDto.setPaymentMethod(dto.getPaymentMethod());
						distDto.setCurrency(dto.getCurrency());
						distDto.setDisbursementNo(dto.getCompanyDistNo().substring(3));
						distDto.setAmount(dto.getDistAmount());

						distDto.setPaymentDate(dto.getApplyDate());

						importPaymentReferenceMapper.addIsDisbursement(distDto);
						int distId = distDto.getId();
						LOGGER.info("Inserted id: "+distDto.getId());

						//Part 2 Insert is payment

						List<PaymentReferenceResponse> paymentList = response.getPaymentReferenceList();
						PaymentReferenceResponse paymentItem = paymentList.get(loopCount);
						List<VoucherDetailDTO> voucherList = paymentItem.getVoucherDetailList();
						List<BatchCreatePaymentDTO> batchPayment = new ArrayList<BatchCreatePaymentDTO>();
						String isId ="";
						for( VoucherDetailDTO voucherItem :voucherList){
							BatchCreatePaymentDTO payment = new BatchCreatePaymentDTO();
							payment.setDisbId(distId);
							payment.setDisbAmount(voucherItem.getApplyAmount());
							List<Map<String, Object>> isIdMap = getIsIdDetails(voucherItem.getVoucherNumber(),distDto.getSignedCo());
							if(isIdMap!= null && isIdMap.size() > 0){
								isId = String.valueOf(isIdMap.get(0).get("isId"));
							}

							List<Map<String, Object>> voucherInfoMap = importPaymentReferenceMapper.getVoucherInfo(voucherItem.getVoucherNumber(), isId);
							if(voucherInfoMap.size()>0){
								payment.setVoucherId( (int) (long) voucherInfoMap.get(0).get("id"));
								payment.setVoucherAmount(voucherItem.getVoucherAmount());
								payment.setCreateUser(userName);
								payment.setLastUpdateUser(userName);
								batchPayment.add(payment);
							}
						}

						//System.out.println(DozerHelper.objectPrinter(batchPayment));
						batchCreatePaymentList(userName, batchPayment);

						//Part 3 PC Event Log
						InsertISEventLogDTO eventLogDto = new InsertISEventLogDTO();
						eventLogDto.setEventType("STATUS");
						if("".equalsIgnoreCase(isId)){
							eventLogDto.setInvoiceId(0);
						}else{
							eventLogDto.setInvoiceId(Integer.parseInt(isId));
						}
						eventLogDto.setEventDetail("Imported disbursement "+ distId);
						invSettleService.insertISEventLog(eventLogDto, userName);

						//Part 4 update MSSQL apinppyt_all or appyhdr_all based on type
						try{
							UriComponentsBuilder builder = UriComponentsBuilder
									.fromHttpUrl(insightWsPathUtil.unholdEpicorDisbursementWsUrl());
							UnholdDisbursementRequest request = new UnholdDisbursementRequest();
							request.setDatabase("BTN"+invoiceDatabaseNo);
							request.setDisbNo(distDto.getDisbursementNo());

							if(paymentItem.getType().equalsIgnoreCase("unposted")){
								request.setPosted(false);
							}else{
								request.setPosted(true);
							}
							this.restClientFactory.put(userName, builder.toUriString(), request, null);
						}catch(Exception e){
							throw new InsightApplicationException(-1, e.getMessage().split("InsightWSException:")[1]);
						}

						loopCount++;
					}

				}
			}catch(Exception e){
				throw new InsightApplicationException(-1 , e.getMessage());
			}
		}else{
			throw new InsightApplicationException(-1 , messageSource.getMessage("IS.IPR.E1502", null, null));
		}

		return response;
	}

	private PaymentReferenceListResponse validatePaymentReference (
			List<PaymentReferenceRequestDTO> list , String userName) throws InsightApplicationException{
		List<PaymentReferenceResponseDTO> resultList = new ArrayList<PaymentReferenceResponseDTO>();

		// Import payment reference have two actions , validate and import
		BigDecimal dataTotalAmount = new BigDecimal(0);
		int disbCount = 0;
		int errorCount = 0;
		for(PaymentReferenceRequestDTO dto : list){

			//Create result object
			PaymentReferenceResponseDTO responseDto = new PaymentReferenceResponseDTO();
			//reset Amount 
			BigDecimal dbTotalAmount = new BigDecimal(0);

			String invoiceDatabaseNo = dto.getCompanyDistNo().substring(0,3);
			String epicorDatabase = InvSettleConstants.EPICOR_DB_PREFIX + invoiceDatabaseNo;
			String disbursementNo =  dto.getCompanyDistNo().substring(3);
			List<UnpostedPaymentDetailResponse> unpostedPaymentResponse = new ArrayList<UnpostedPaymentDetailResponse>() ;
			List<PostedPaymentDetailResponse> postedPaymentResponse = new ArrayList<PostedPaymentDetailResponse>() ;
			try{
				unpostedPaymentResponse = getEpicorUnpostedPaymentDetail(userName,epicorDatabase,disbursementNo);
				postedPaymentResponse = getEpicorPostedPaymentDetail(userName,epicorDatabase,disbursementNo);
			}catch(InsightApplicationException ex){
				responseDto.setRemark("Error: " +ex.getMessage());
				errorCount ++;
			}
			String type = "posted";

			//Get Company Name , Code from MYSQL
			Map<String,Object> companyInfoMap = importPaymentReferenceMapper.getCompanyInfoByInvoiceDb(invoiceDatabaseNo);
			responseDto.setCompanyName(String.valueOf(companyInfoMap.get("CoName")));
			int signedCo = (int) companyInfoMap.get("SignedCo");
			//System.out.println("unposted: " + unpostedPaymentResponse.size() + " posted: "+ postedPaymentResponse.size());
			if(unpostedPaymentResponse.size() > 0){
				type ="unposted";
			}else if(postedPaymentResponse.size() > 0){
				type = "posted";
			}
			//			else {
			//				throw new InsightApplicationException(-1,"Invalid disbursement number");
			//			}
			//System.out.println("type: "+ type);

			//Initialize Variables
			String applyToNum = "";
			BigDecimal amountApplied = new BigDecimal(0);
			BigDecimal voucherAmount = new BigDecimal(0);
			dbTotalAmount = new BigDecimal(0);
			String naturalCurrencyCode =""; 

			//set response value
			responseDto.setDisbNumber(disbursementNo);
			responseDto.setDisbAmount(dto.getDistAmount());
			responseDto.setBankRef(dto.getBankRef()+"--"+dto.getPaymentMethod());
			responseDto.setPaymentRef(dto.getPaymentRef());
			//responseDto.setPaymentMethod(dto.getPaymentMethod());
			responseDto.setCurrency(dto.getCurrency());

			dataTotalAmount = dataTotalAmount.add(dto.getDistAmount());
			List<VoucherDetailDTO> voucherList = new ArrayList<VoucherDetailDTO>();

			for(UnpostedPaymentDetailResponse item: unpostedPaymentResponse){
				applyToNum = item.getApplyToNum();
				amountApplied = item.getAmount();
				voucherAmount = item.getVoucherAmount();
				naturalCurrencyCode = item.getNatCurCode();
				dbTotalAmount = dbTotalAmount.add(amountApplied);

				VoucherDetailDTO voucherDetail = new VoucherDetailDTO();
				voucherDetail.setApplyAmount(amountApplied);
				voucherDetail.setVoucherNumber(applyToNum);
				voucherDetail.setVoucherAmount(voucherAmount);
				//voucherDetail.setVoucherCurrency(naturalCurrencyCode);
				voucherDetail.setVoucherCurrency(dto.getCurrency());
				if(importPaymentReferenceMapper.checkVoucherExist(applyToNum)== 0){
					voucherDetail.setVoucherMessage("Warning: Non-IS voucher");
				}
				List<Map<String, Object>> isIdMap = importPaymentReferenceMapper.getInvCurrentStep(applyToNum,signedCo);
				if(isIdMap.size() > 0){
					int isStatus = (int) (long)isIdMap.get(0).get("InvCurrentStep");
					//if status not 12 and 13
					if(isStatus!= 4 && isStatus!= 12 && isStatus != 13){ //is 4 or 12 or 13
						responseDto.setRemark("Warning: Disbursement is Posted");
						voucherDetail.setVoucherMessage("Error: IS not in Pre-processed/Processed status");
						errorCount ++;
					}
				}
				voucherList.add(voucherDetail);
			}

			for(PostedPaymentDetailResponse item: postedPaymentResponse){
				applyToNum = item.getApplyToNum();
				amountApplied = item.getAmount();
				voucherAmount = item.getVoucherAmount();
				naturalCurrencyCode = dto.getCurrency();
				dbTotalAmount = dbTotalAmount.add(amountApplied);

				VoucherDetailDTO voucherDetail = new VoucherDetailDTO();
				voucherDetail.setApplyAmount(amountApplied);
				voucherDetail.setVoucherNumber(applyToNum);
				voucherDetail.setVoucherAmount(voucherAmount);
				//voucherDetail.setVoucherCurrency(naturalCurrencyCode);
				voucherDetail.setVoucherCurrency(dto.getCurrency());
				if(importPaymentReferenceMapper.checkVoucherExist(applyToNum)== 0){
					voucherDetail.setVoucherMessage("Warning: Non-IS voucher");
				}

				List<Map<String, Object>> isIdMap = importPaymentReferenceMapper.getInvCurrentStep(applyToNum,signedCo);
				if(isIdMap.size() > 0){
					int isStatus = (int) (long)isIdMap.get(0).get("InvCurrentStep");
					//if status not 12 and 13
					if(isStatus!= 12 && isStatus != 13){
						responseDto.setRemark("Warning: Disbursement is Posted");
						voucherDetail.setVoucherMessage("Error: IS not in Pre-processed/Processed status");
						errorCount ++;
					}
				}
				voucherList.add(voucherDetail);
			}
			responseDto.setVoucherDetailList(voucherList);




			//List<ApVocherHeaderResponse> headerResponse = getEpicorApVoucherHeader(userName,epicorDatabase,applyToNum);
			List<UnpostedPaymentHeaderResponse> headerList = new ArrayList<UnpostedPaymentHeaderResponse>();
			List<PostedPaymentHeaderResponse> postHeaderList = new ArrayList<PostedPaymentHeaderResponse>();
			//Find disb no in MSSQL
			try{
				headerList = getEpicorUnpostedPaymentHeader(userName,epicorDatabase,disbursementNo);
				postHeaderList = getEpicorPostedPaymentHeader(userName,epicorDatabase,disbursementNo);
			}catch(InsightApplicationException ex){
				responseDto.setRemark("Error: " +ex.getMessage());
				errorCount ++;
			}

			String vendorCode ="";
			int holdFlag = 0;
			String natCurrency ="";
			BigDecimal paymentAmount = new BigDecimal(0);

			if(type.equalsIgnoreCase("posted")){
				if( postHeaderList.size()== 0){
					if(errorCount == 0){
						responseDto.setRemark("Error: Invalid disbursement number");
					}
					errorCount ++;
				}else{
					vendorCode = postHeaderList.get(0).getVendorCode();
					holdFlag = postHeaderList.get(0).getStateFlag();
					natCurrency= postHeaderList.get(0).getNatCurCode();
					paymentAmount = postHeaderList.get(0).getAmount();
					responseDto.setPaymentCode(postHeaderList.get(0).getPaymentCode());
					responseDto.setPaymentMethod(postHeaderList.get(0).getPaymentCode());
					responseDto.setPayToCode(postHeaderList.get(0).getPayToCode());
					responseDto.setVendor(vendorCode);
				}
			}else{
				if( headerList.size()== 0){
					if(errorCount == 0){
						responseDto.setRemark("Error: Invalid disbursement number");
					}
					errorCount ++;
				}else{
					vendorCode = headerList.get(0).getVendorCode();
					holdFlag = headerList.get(0).getHoldFlag();
					natCurrency= headerList.get(0).getNatCurCode();
					paymentAmount = headerList.get(0).getAmount();
					responseDto.setPaymentCode(headerList.get(0).getPaymentCode());
					responseDto.setPaymentMethod(headerList.get(0).getPaymentCode());
					responseDto.setPayToCode(headerList.get(0).getPayToCode());
					responseDto.setVendor(vendorCode);
				}
			}

			//Update Currency 
			//			List<VoucherDetailDTO> tempList = new ArrayList<VoucherDetailDTO>(); 
			//			for(VoucherDetailDTO voucher: voucherList){
			//				voucher.setVoucherCurrency(natCurrency);
			//				tempList.add(voucher);
			//			}
			//			System.out.println("natCurrency"+natCurrency);
			//			responseDto.setVoucherDetailList(tempList);

			String coName = importPaymentReferenceMapper.checkVendorCodeExist(vendorCode);
			if(coName == null){
				if(errorCount == 0){
					responseDto.setRemark("Error: Disbursement Vendor not match with voucher & IS");
				}
				errorCount ++;
			}else{
				responseDto.setVendor(coName);
			}
			//Check if disb is hold
			if(holdFlag != 1 && type.equalsIgnoreCase("unposted")){
				responseDto.setRemark("Warning: Disbursement is not on-hold");
			}
			//Check Currency
			if(!dto.getCurrency().equalsIgnoreCase(natCurrency)){
				if(errorCount == 0){
					responseDto.setRemark("Error: Disbursement currency not match with imported record");
				}
				errorCount ++;
			}
			//Check Payment Amount
			//System.out.println(paymentAmount.setScale(0, RoundingMode.HALF_UP) +" vs "+dto.getDistAmount().setScale(0, RoundingMode.HALF_UP) );
			if(paymentAmount.setScale(0, RoundingMode.HALF_UP).compareTo(dto.getDistAmount().setScale(0, RoundingMode.HALF_UP))!=0){
				if(errorCount == 0){
					responseDto.setRemark("Error: Disbursement amount not match with imported record");
				}
				errorCount ++;
			}

			//Check if payment Reference has imported
			if(checkDistImported(disbursementNo,signedCo) > 0){
				if(errorCount == 0){
					responseDto.setRemark("Error: Payment Reference already imported");
				}
				errorCount ++;
			}

			//Get IS ID from MYSQL
			String isStatus;
			if(applyToNum != null){
				List<Map<String, Object>> isIdMap = getIsIdDetails(applyToNum,signedCo);
				if(isIdMap!= null && isIdMap.size() > 0){
					String isId = String.valueOf(isIdMap.get(0).get("isId"));
					isStatus =String.valueOf(isIdMap.get(0).get("invoiceStatus"));
					isId = "IS" +String.format("%08d", Integer.parseInt(isId));
					responseDto.setIsId(isId);
					//if status not 12 and 13
					//					if(!isStatus.equalsIgnoreCase("12") && !isStatus.equalsIgnoreCase("13")){
					//						//System.out.println("Error: IS not in Pre-processed/Processed status");
					//						responseDto.setRemark("Error: IS not in Pre-processed/Processed status");
					//						errorCount ++;
					//					}
				}
				responseDto.setType(type);
			}

			LOGGER.info("DB Total Amount: " +dbTotalAmount);		
			LOGGER.info("Row Amount:" + dto.getDistAmount());
			if(dbTotalAmount.setScale(0, RoundingMode.HALF_UP).compareTo(dto.getDistAmount().setScale(0, RoundingMode.HALF_UP))!=0){
				if(errorCount == 0){
					responseDto.setRemark("Error: Disbursement not fully settled!");
				}
				errorCount ++;
			}
			if(errorCount == 0  && !("Warning: Disbursement is not on-hold").equalsIgnoreCase(responseDto.getRemark())){
				responseDto.setRemark("Warning: Disbursement is Posted");
			}
			resultList.add(responseDto);
			disbCount ++;
		}
		PaymentReferenceListResponse response = new PaymentReferenceListResponse();
		List<PaymentReferenceResponse> listresponse = DozerHelper.map(dozerMapper, resultList, PaymentReferenceResponse.class);
		response.setPaymentReferenceList(listresponse);
		response.setTotalDisbAmount(dataTotalAmount);
		response.setDisbCount(disbCount);
		response.setErrorCount(errorCount);
		return response;
	}

	private List<PostedPaymentHeaderResponse> getEpicorPostedPaymentHeader(
			String userName, String epicorDatabase, String disbursementNo)  throws InsightApplicationException{
		try{
			UriComponentsBuilder builder = UriComponentsBuilder
					.fromHttpUrl(insightWsPathUtil.getEpicorPostedPaymentHeaderWsUrl());
			builder.queryParam("database", epicorDatabase);
			builder.queryParam("disbursement_number", disbursementNo);

			List<PostedPaymentHeaderResponse> headerResponse = this.restClientFactory.get(userName, builder.toUriString(), null,
					new TypeReference<List<PostedPaymentHeaderResponse>>() {
			});
			return headerResponse;
		}catch(Exception e){
			throw new InsightApplicationException(-1, e.getMessage().split("InsightWSException:")[1]);
		}
	}

	private List<PostedPaymentDetailResponse> getEpicorPostedPaymentDetail(
			String userName, String epicorDatabase, String disbursementNo)  throws InsightApplicationException {
		try{
			UriComponentsBuilder builder = UriComponentsBuilder
					.fromHttpUrl(insightWsPathUtil.getEpicorPostedPaymentDetailWsUrl());
			builder.queryParam("database", epicorDatabase);
			builder.queryParam("disbursement_number", disbursementNo);

			List<PostedPaymentDetailResponse> paymentResponse = this.restClientFactory.get(userName, builder.toUriString(), null,
					new TypeReference<List<PostedPaymentDetailResponse>>() {
			});
			return paymentResponse;
		}catch(Exception e){
			throw new InsightApplicationException(-1, e.getMessage().split("InsightWSException:")[1]);
		}
	}

	private List<Map<String, Object>> getIsIdDetails(String applyToNum, int signedCo)  throws InsightApplicationException{
		return importPaymentReferenceMapper.getIsIdStatusByVoucher(applyToNum,signedCo);
	}

	private int checkDistImported(String disbursementNo, int signedCo)  throws InsightApplicationException{
		int count =  importPaymentReferenceMapper.checkDisbNumExist(disbursementNo, signedCo);
		//LOGGER.info(Integer.toString(count));
		return count;
	}

	/**
	 * Get Voucher Header from Epicor by Transaction control number.
	 * @param userName
	 * @param epicorDatabase
	 * @param applyToNum
	 * @return
	 */
	private List<ApVocherHeaderResponse> getEpicorApVoucherHeader(
			String userName, String epicorDatabase, String applyToNum)  throws InsightApplicationException{
		try{
			UriComponentsBuilder builder = UriComponentsBuilder
					.fromHttpUrl(insightWsPathUtil.getEpicorApVoucherHeaderWsUrl());
			builder.queryParam("database", epicorDatabase);
			builder.queryParam("transaction_ctrl_number", applyToNum);

			List<ApVocherHeaderResponse> paymentResponse = this.restClientFactory.get(userName, builder.toUriString(), null,
					new TypeReference<List<ApVocherHeaderResponse>>() {
			});
			return paymentResponse;
		}catch(Exception e){
			throw new InsightApplicationException(-1, e.getMessage().split("InsightWSException:")[1]);
		}
	}

	/**
	 * Get Unposted Payment Detail from epicor by Rest Client factory. <br>
	 * Details please refer to war.epicor.ws Service unpostedPaymentDetail.
	 * @param userName String
	 * @param epicorDatabase String
	 * @param disbursementNo String
	 * @return List of UnpostedPaymentDetailResponse
	 */
	private List<UnpostedPaymentDetailResponse> getEpicorUnpostedPaymentDetail(
			String userName, String epicorDatabase, String disbursementNo)  throws InsightApplicationException{
		try{
			UriComponentsBuilder builder = UriComponentsBuilder
					.fromHttpUrl(insightWsPathUtil.getEpicorUnpostPaymentDetailWsUrl());
			builder.queryParam("database", epicorDatabase);
			builder.queryParam("disbursement_number", disbursementNo);

			List<UnpostedPaymentDetailResponse> paymentResponse = this.restClientFactory.get(userName, builder.toUriString(), null,
					new TypeReference<List<UnpostedPaymentDetailResponse>>() {
			});
			return paymentResponse;
		}catch(Exception e){
			throw new InsightApplicationException(-1, e.getMessage());
			//throw new InsightApplicationException(-1, e.getMessage().split("InsightWSException:")[1]);
		}
	}



	/**
	 * Get Unposted Payment Header from epicor by Rest Client factory. <br>
	 * Details please refer to war.epicor.ws Service unpostedPaymentDetail.
	 * @param userName String
	 * @param epicorDatabase String
	 * @param disbursementNo String
	 * @return List of UnpostedPaymentHeaderResponse
	 */
	private List<UnpostedPaymentHeaderResponse> getEpicorUnpostedPaymentHeader(
			String userName, String epicorDatabase, String disbursementNo)  throws InsightApplicationException{
		try{
			UriComponentsBuilder builder = UriComponentsBuilder
					.fromHttpUrl(insightWsPathUtil.getEpicorUnpostPaymentHeaderWsUrl());
			builder.queryParam("database", epicorDatabase);
			builder.queryParam("disbursement_number", disbursementNo);

			List<UnpostedPaymentHeaderResponse> headerResponse = this.restClientFactory.get(userName, builder.toUriString(), null,
					new TypeReference<List<UnpostedPaymentHeaderResponse>>() {
			});
			return headerResponse;
		}catch(Exception e){
			throw new InsightApplicationException(-1, e.getMessage());
			//throw new InsightApplicationException(-1, e.getMessage().split("InsightWSException:")[1]);
		}
	}

	@Override
	@Transactional(rollbackFor=Exception.class)
	/**
	 * Batch Create Payment involved two parts, part one is to insert into isPayment table<br>
	 * Second part is to update status to Processed in tblISVoucher.
	 */
	public BatchPaymentResponseListDTO batchCreatePaymentList(String userName,
			List<BatchCreatePaymentDTO> dto) throws InsightApplicationException {
		BatchPaymentResponseListDTO response = new BatchPaymentResponseListDTO();
		List<BatchPaymentResponseDTO> responseDto = new ArrayList<BatchPaymentResponseDTO>();
		for(BatchCreatePaymentDTO item :dto){
			BatchPaymentResponseDTO result = new BatchPaymentResponseDTO();
			importPaymentReferenceMapper.createIsPayment(item);
			importPaymentReferenceMapper.updateVoucherNotes(item);
			result.setDisbId(item.getDisbId());
			result.setPaymentId(item.getId());
			responseDto.add(result);
		}
		response.setPaymentList(responseDto);
		return response;
	}

	@Override
	public PaymentReferenceListResponse validatePaymentRef(String username,
			String paymentRefContent) throws InsightApplicationException {
		PaymentReferenceListRequest result = readData(paymentRefContent);
		result.setAction("validate");
		List<PaymentReferenceRequestDTO> dto = DozerHelper.map(dozerMapper, result.getPaymentReferenceList(),
				PaymentReferenceRequestDTO.class);
		return importPaymentReference(username ,"validate" , dto);
	}



	private PaymentReferenceListRequest readData(String fileData) throws InsightApplicationException{
		PaymentReferenceListRequest result = new PaymentReferenceListRequest();

		byte[] tmpBytesArr = null;
		String fileContent = fileData.split(",")[1];
		String fileExt = fileData.split(",")[0];
		if(!fileExt.contains("excel")){
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, messageSource.getMessage("IS.IPR.E1503", null, null));
		}
		try {
			tmpBytesArr = Base64.getDecoder().decode(fileContent);

			String content = new String(tmpBytesArr);
			LOGGER.info(content);
			//Handling rows of data
			List<PaymentReferenceRequest> refList = new ArrayList<PaymentReferenceRequest>();

			String[] rowsData = content.split("\n");
			for(String row : rowsData){
				PaymentReferenceRequest item = new PaymentReferenceRequest();
				String[] data = row.split(",");
				item.setCompanyDistNo(data[2]);
				item.setPaymentMethod(data[3]);
				item.setApplyDate(data[4]);
				item.setStatus(data[5]);
				item.setCurrency(data[6]);
				item.setDistAmount(new BigDecimal(data[7]));
				item.setIsId(data[8]);
				item.setBankRef(data[9]);
				item.setVendorCode(data[10]);
				item.setPaymentRef(data[12]);
				if(data.length >= 15){
					item.setVoucherNumber(data[14]);
					item.setVoucherAmount(data[15]);
					item.setVoucherDate(data[16]);
				}
				refList.add(item);
			}

			LOGGER.info(DozerHelper.objectPrinter(refList));
			result.setPaymentReferenceList(refList);
			return result;
		}catch (Exception ex) {
			LOGGER.info("Error: The uploaded csv does not follow content format. Please download the csv template for reference.");
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, messageSource.getMessage("IS.IPR.E1504", null, null));
		}
	}

	@Override
	public PaymentReferenceListResponse submitPaymentRef(String username,
			String paymentRefContent) throws InsightApplicationException {
		PaymentReferenceListRequest result = readData(paymentRefContent);
		result.setAction("import");
		List<PaymentReferenceRequestDTO> dto = DozerHelper.map(dozerMapper, result.getPaymentReferenceList(),
				PaymentReferenceRequestDTO.class);
		return importPaymentReference(username ,"import" , dto);
	}

	@Override
	@Transactional(rollbackFor=Exception.class)
	public UpdatePaymentReferencesResponse updatePaymentReferences(
			String userName, UpdatePaymentReferencesRequest request)
					throws InsightApplicationException {
		UpdatePaymentReferencesResponse response = new UpdatePaymentReferencesResponse();
		List<DisbursementNumberListDTO> responseList = new ArrayList<DisbursementNumberListDTO>();
		ValidatePaymentReferenceResponse validateResult = new ValidatePaymentReferenceResponse();
		validateResult = validatePaymentReference(request);
		if(validateResult.getErrorCount() == 0){
			try{
				for(PaymentReferenceListDTO dto : request.getPaymentReferenceList()){
					AddIsDisbursementDTO distDto = new AddIsDisbursementDTO();
					String invoiceDatabaseNo = dto.getDisbursementNumber().substring(0,3);
					String disbNumber = dto.getDisbursementNumber().substring(3);
					Map<String,Object> companyInfoMap = importPaymentReferenceMapper.getCompanyInfoByInvoiceDb(invoiceDatabaseNo);
					distDto.setSignedCo((int) companyInfoMap.get("SignedCo"));
					distDto.setBankRef(dto.getBankReference());
					distDto.setPaymentRef(dto.getPaymentReference());
					distDto.setPaymentMethod(dto.getPaymentMethod());
					distDto.setCurrency(dto.getCurrency());
					distDto.setDisbursementNo(disbNumber);
					distDto.setAmount(new BigDecimal (dto.getDisbursementAmount()));
					distDto.setUserName(userName);

					distDto.setPaymentDate(dto.getApplyDate());

					importPaymentReferenceMapper.addIsDisbursement(distDto);
					int distId = distDto.getId();
					LOGGER.info("Inserted id: "+distDto.getId());

					//Part 2 Insert is payment

					PaymentReferenceListPaymentDTO paymentDTO =  dto.getPayment();
					if(paymentDTO != null){
						List<PaymentDetailDTO> voucherList = paymentDTO.getPaymentDetail();
						List<BatchCreatePaymentDTO> batchPayment = new ArrayList<BatchCreatePaymentDTO>();
						String isId ="";
						for( PaymentDetailDTO voucherItem :voucherList){
							BatchCreatePaymentDTO payment = new BatchCreatePaymentDTO();
							payment.setDisbId(distId);
							payment.setDisbAmount(new BigDecimal(voucherItem.getAppliedAmount()));
							List<Map<String, Object>> isIdMap = getIsIdDetails(voucherItem.getApplyToNum(),distDto.getSignedCo());
							if(isIdMap!= null && isIdMap.size() > 0){
								isId = String.valueOf(isIdMap.get(0).get("isId"));
							}

							List<Map<String, Object>> voucherInfoMap = importPaymentReferenceMapper.getVoucherInfo(voucherItem.getApplyToNum(), isId);
							if(voucherInfoMap.size()>0){
								payment.setVoucherId( (int) (long) voucherInfoMap.get(0).get("id"));
								payment.setVoucherAmount(new BigDecimal(voucherItem.getVoucherAmount()));
								payment.setCreateUser(userName);
								payment.setLastUpdateUser(userName);
								batchPayment.add(payment);
							}
						}

						//System.out.println(DozerHelper.objectPrinter(batchPayment));
						batchCreatePaymentList(userName, batchPayment);

						//Part 3 PC Event Log
						InsertISEventLogDTO eventLogDto = new InsertISEventLogDTO();
						eventLogDto.setEventType("STATUS");
						if("".equalsIgnoreCase(isId)){
							eventLogDto.setInvoiceId(0);
						}else{
							eventLogDto.setInvoiceId(Integer.parseInt(isId));
						}
						eventLogDto.setEventDetail("Imported disbursement "+ distId);
						invSettleService.insertISEventLog(eventLogDto, userName);

						//Part 4 create return result 
						DisbursementNumberListDTO responseDTO = new DisbursementNumberListDTO();
						responseDTO.setDatabase(InvSettleConstants.EPICOR_DB_PREFIX  + invoiceDatabaseNo);
						responseDTO.setDisbursementNumber(disbNumber);
						responseList.add(responseDTO);
					}
				}
			}catch(Exception e){
				throw new InsightApplicationException(-1 , e.getMessage());
			}
		}else{
			throw new InsightApplicationException(-1, messageSource.getMessage("IS.IPR.E1501", null, null));
		}
		response.setDisbursementNumberList(responseList);
		return response;
	}

	@Transactional(rollbackFor=Exception.class)
	public ValidatePaymentReferenceResponse  validatePaymentReference(UpdatePaymentReferencesRequest request) throws InsightApplicationException{
		ValidatePaymentReferenceResponse response = new ValidatePaymentReferenceResponse();
		List<ValidatePaymentResponse> list = new ArrayList<ValidatePaymentResponse>();
		BigDecimal dataTotalAmount = new BigDecimal(0);
		BigDecimal dbTotalAmount = new BigDecimal(0);
		int disbCount = 0;
		int errorCount = 0;
		int totalErrorCount = 0;

		for(PaymentReferenceListDTO dto : request.getPaymentReferenceList()){
			ValidatePaymentResponse paymentresponse = new ValidatePaymentResponse();
			errorCount = 0;
			dbTotalAmount = new BigDecimal(0);
			System.out.println(dto.getPayment());
			if(dto.getPayment() == null){
				if(errorCount == 0){
					paymentresponse.setRemark("Error: Invalid disbursement number");
				}
				errorCount ++;
			}

			String invoiceDatabaseNo = dto.getDisbursementNumber().substring(0,3);
			String disbursementNo =  dto.getDisbursementNumber().substring(3);

			paymentresponse.setBankReference(dto.getBankReference()+"--"+dto.getPaymentMethod());
			paymentresponse.setDisbursementNumber(disbursementNo);
			paymentresponse.setPaymentReference(dto.getPaymentReference());
			paymentresponse.setCurrency(dto.getCurrency());
			paymentresponse.setType(dto.getStatus());
			List<PaymentVoucherList> voucherList = new ArrayList<PaymentVoucherList>();
			try{
				paymentresponse.setDisbursementAmount((dto.getDisbursementAmount()));
				dataTotalAmount = dataTotalAmount.add(new BigDecimal(dto.getDisbursementAmount()));
				//paymentresponse.setDatabase(dto.getDatabase());

				Map<String,Object> companyInfoMap = importPaymentReferenceMapper.getCompanyInfoByInvoiceDb(invoiceDatabaseNo);
				if(companyInfoMap != null){
					paymentresponse.setCompanyName(String.valueOf(companyInfoMap.get("CoName")));
					int signedCo = (int) companyInfoMap.get("SignedCo");

					if(dto.getPayment() != null ){
						for( PaymentDetailDTO paymentDetail: dto.getPayment().getPaymentDetail()){
							PaymentVoucherList voucher = new PaymentVoucherList();
							paymentresponse.setVendor(dto.getPayment().getVendorCode());
							paymentresponse.setPayToCode(dto.getPayment().getPayToCode());
							paymentresponse.setIsId(dto.getIsId());

							voucher.setApplyAmount(paymentDetail.getAppliedAmount());
							voucher.setApplyCurrency(paymentDetail.getCurrency());
							voucher.setVoucherNumber(paymentDetail.getApplyToNum());
							dbTotalAmount = dbTotalAmount.add(new BigDecimal(paymentDetail.getAppliedAmount()));
							if(importPaymentReferenceMapper.checkVoucherExist(paymentDetail.getApplyToNum())== 0){
								voucher.setVoucherMessage("Warning: Non-IS voucher");
							}
							List<Map<String, Object>> isIdMap = importPaymentReferenceMapper.getInvCurrentStep(paymentDetail.getApplyToNum(),signedCo);
							if(isIdMap.size() > 0){
								int isStatus = (int) (long)isIdMap.get(0).get("InvCurrentStep");
								//if status not 12 and 13
								if(isStatus!= 12 && isStatus != 13){ //is 12 or 13
									paymentresponse.setRemark("Warning: Disbursement is Posted");
									voucher.setVoucherMessage("Error: IS not in Pre-processed/Processed status");
									errorCount ++;
								}
							}
							voucherList.add(voucher);
						}



						String coName = importPaymentReferenceMapper.checkVendorCodeExist(dto.getPayment().getVendorCode());
						if(coName == null){
							if(errorCount == 0){
								paymentresponse.setRemark("Error: Disbursement Vendor not match with voucher & IS");
							}
							errorCount ++;
						}else{
							paymentresponse.setVendor(coName);
						}
						//Check if disb is hold
						if(dto.getPayment().getStateFlag() != 1 && ("unposted").equalsIgnoreCase(dto.getPayment().getStatus())){
							paymentresponse.setRemark("Warning: Disbursement is not on-hold");
						}
						//Check Currency
						if(!dto.getCurrency().equalsIgnoreCase(dto.getPayment().getCurrency())){
							if(errorCount == 0){
								paymentresponse.setRemark("Error: Disbursement currency not match with imported record");
							}
							errorCount ++;
						}
						//Check Payment Amount
						if(new BigDecimal(dto.getPayment().getAmount()).setScale(0, RoundingMode.HALF_UP).compareTo(new BigDecimal(dto.getDisbursementAmount()).setScale(0, RoundingMode.HALF_UP))!=0){
							if(errorCount == 0){
								paymentresponse.setRemark("Error: Disbursement amount not match with imported record");
							}
							errorCount ++;
						}

						//Check if payment Reference has imported
						if(checkDistImported(disbursementNo,signedCo) > 0){
							if(errorCount == 0){
								paymentresponse.setRemark("Error: Payment Reference already imported");
							}
							errorCount ++;
						}

						LOGGER.info("DB Total Amount: " +dbTotalAmount);		
						LOGGER.info("Row Amount:" + dto.getDisbursementAmount());
						if(dbTotalAmount.setScale(0, RoundingMode.HALF_UP).compareTo(new BigDecimal(dto.getDisbursementAmount()).setScale(0, RoundingMode.HALF_UP))!=0){
							if(errorCount == 0){
								paymentresponse.setRemark("Error: Disbursement not fully settled!");
							}
							errorCount ++;
						}
						if(errorCount == 0  && !("Warning: Disbursement is not on-hold").equalsIgnoreCase(paymentresponse.getRemark())){
							paymentresponse.setRemark("Warning: Disbursement is Posted");
						}
					}
				}else{
					if(errorCount == 0){
						paymentresponse.setRemark("Error: Invalid disbursement number");
					}
					errorCount ++;
				}
			}catch(NumberFormatException e){
				paymentresponse.setRemark("Error: Disbursement amount format error");
				errorCount ++;
			}
			paymentresponse.setPaymentVoucherList(voucherList);
			totalErrorCount += errorCount;
			list.add(paymentresponse);
		}

		response.setTotalAmount(dataTotalAmount.doubleValue());
		response.setErrorCount(totalErrorCount);
		response.setValidatePaymentList(list);
		response.setTotalCount(request.getPaymentReferenceList().size());
		return response;
	}

	@Override
	public ListPaymentRequest parsePaymentRef(String username,
			String paymentRefContent) throws InsightApplicationException {
		ListPaymentRequest result = parsePaymentData(paymentRefContent);
		return result;
	}

	@SuppressWarnings("deprecation")
	private ListPaymentRequest parsePaymentData(String fileData) throws InsightApplicationException{
		ListPaymentRequest result = new ListPaymentRequest();
		//List<PaymentReferenceList> refList = new ArrayList<PaymentReferenceList>();
		byte[] tmpBytesArr = null;
		String fileContent = fileData.split(",")[1];
		String fileExt = fileData.split(",")[0];
		if(!fileExt.contains("excel")){
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, messageSource.getMessage("IS.IPR.E1503", null, null));
		}
		try {
			tmpBytesArr = Base64.getDecoder().decode(fileContent);

			String content = new String(tmpBytesArr);
			//	LOGGER.info(content);
			//Handling rows of data
			List<PaymentReferenceList> refList = new ArrayList<PaymentReferenceList>();
			content = content.replaceAll("\r", "");
			String[] rowsData = content.split("\n");		
			for(String row : rowsData){
				PaymentReferenceList item = new PaymentReferenceList();
				String[] data = row.split(",");
				int i = 0;
				if(data[0].length() == 0){
					i = 2;
				}
				item.setCoDistNumber(data[i]);
				item.setPaymentMethod(data[i+1]);
				String[] datepart = null;
				if(data[i+2].length() != 0){
					datepart = data[i+2].split("/");
					//String newDate = datepart[2]+"-"+ datepart[1] +"-"+ datepart[0];
					item.setApplyDate(datepart[2]+"-"+ datepart[1] +"-"+ datepart[0]);
				}else{
					item.setApplyDate("");
				}
				item.setStatus(data[i+3]);
				item.setCurrency(data[i+4]);
				//item.setDisbursementAmount(new Double(data[i+5]));
				item.setDisbursementAmount(new Double(data[i+5]));
				item.setIsId(data[i+6]);
				item.setBankReference(data[i+7]);
				item.setVendorCode(data[i+8]);
				item.setPaymentReference(data[i+10]);
				System.out.println(data.length);
				item.setVoucherNumber("");
				item.setVoucherAmount(new Double(0));
				item.setVoucherDate("");
				if(data.length >= i+13){
					if(data[i+12].length() > 0){
						item.setVoucherNumber(data[i+12]);
					}
				}
				if(data.length >= i+14){
					if(data[i+13].length() > 0){
						item.setVoucherAmount(new Double(data[i+13]));
					}
				}
				if(data.length >= i+15){
					if(data[i+14].length() > 0){
						item.setVoucherDate(data[i+14].replace('/', '-'));
					}
				}
				refList.add(item);
			}

			LOGGER.info(DozerHelper.objectPrinter(refList));
			result.setPaymentReferenceList(refList);
			return result;
		}catch (Exception ex) {
			System.out.println(ex.getMessage());
			LOGGER.info("Error: The uploaded csv does not follow content format. Please download the csv template for reference.");
			throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION, messageSource.getMessage("IS.IPR.E1504", null, null));
		}
	}

}
