package com.pccw.insight.is.service;

import com.pccw.insight.is.InvSettleConstants;
import com.pccw.insight.is.dto.*;
import com.pccw.insight.is.email.util.EmailContent;
import com.pccw.insight.is.email.util.EmailDeliveryUtil;
import com.pccw.insight.is.exchange.*;
import com.pccw.insight.is.mapper.CrMapper;
import com.pccw.insight.is.mapper.InvoiceSettlementMapper;
import com.pccw.insight.is.util.ExposedResourceMessageBundleSource;
import com.pccw.insight.is.util.InsightPropertiesUtil;
import com.pccw.insight.is.util.InsightWsPathUtil;
import com.pccw.insight.is.util.InvSettlementUtil;
import com.pccw.insight.is.util.exception.InsightApplicationException;
import com.pccw.insight.is.util.velocity.VelocityFormatter;
import org.dozer.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class CrServiceImpl implements CrService {

	@Autowired
	transient private InvoiceSettlementMapper invoiceSettlementMapper;

	@Autowired
	transient private CrMapper crMapper;

	@Autowired
	transient private EmailDeliveryUtil sendEmail;
	private static final Logger LOGGER = LoggerFactory.getLogger(CrServiceImpl.class);

	@Autowired
	private Mapper dozerMapper;

	@Autowired
	transient private InsightWsPathUtil insightWsPathUtil;

	@Autowired
	transient private InsightPropertiesUtil insightPropertiesUtil;

	@Autowired
	transient private ExposedResourceMessageBundleSource messageSource;

	// @Override
	// public PaymentRequisitionListResponse getPaymentRequisitionStatus(String
	// status, String region, Integer month,
	// Integer vendorId, Integer crRef, Boolean isMyAction, Boolean isMe, String
	// username, Integer offset,
	// Integer limit, String sortBy, String sortSequence) throws
	// InsightApplicationException {
	//
	// PaymentRequisitionListResponse response = new
	// PaymentRequisitionListResponse();
	//
	// List<PaymentRequisitionResponse> crList = new
	// ArrayList<PaymentRequisitionResponse>();
	//
	// String regionStmt = null;
	// if(region != null){
	// List<String> regionList = new ArrayList<String>();
	// regionList.add(region);
	// regionList = findSubRegion(region, regionList);
	// int count = 0;
	// for (String re : regionList) {
	// if (count != 0) {
	// regionStmt += ",";
	// }
	// regionStmt += "'" + re + "'";
	// count++;
	// }
	// if (count == 0) {
	// regionStmt = "";
	// }
	// }
	// System.out.println(regionStmt);
	//
	//
	// // List<String> subRegion = null;
	//// if (region != null && !region.equals("")) {
	//// subRegion = invoiceSettlementMapper.getSubRegion(region);
	//// }
	//// if(subRegion.size()==0){
	//// subRegion = null;
	//// }
	// Integer totalCount =
	// invoiceSettlementMapper.getPaymentRequisitionTotalCount(status,
	// regionStmt, month, vendorId,
	// crRef, isMyAction, isMe, username);
	// LOGGER.debug("totalcount: " + totalCount);
	//
	// List<PaymentRequisitionDTO> crDTOList =
	// invoiceSettlementMapper.getPaymentRequisition(status, regionStmt, month,
	// vendorId, crRef, isMyAction, isMe, username, offset, limit, sortBy,
	// sortSequence);
	// // Query event log from database
	//
	// if (crDTOList != null) {
	// LOGGER.debug("crDTOList length : " + crDTOList.size());
	// }
	//
	// for (int i = 0; i < crDTOList.size(); i++) {
	//
	// PaymentRequisitionDTO dto = crDTOList.get(i);
	// PaymentRequisitionResponse rspObj = new PaymentRequisitionResponse();
	// rspObj.setId(dto.getId());
	// rspObj.setStatus(dto.getStatus());
	// rspObj.setCrRef(dto.getCrRef());
	// rspObj.setRequestDate(dto.getRequestDate());
	// rspObj.setVendor(dto.getVendorName());
	// rspObj.setVendorId(dto.getVendorId());
	// rspObj.setVip(dto.getVip());
	// rspObj.setCurrency(dto.getCurrency());
	// rspObj.setPaymentAmount(dto.getPaymentAmount());
	// rspObj.setInvoiceAmount(dto.getInvoiceAmount());
	// rspObj.setInvoiceNo(dto.getInvoiceNo());
	// rspObj.setCompanyName(dto.getCompanyName());
	// rspObj.setCompanyId(dto.getCompanyId());
	// rspObj.setType(dto.getType());
	// rspObj.setRequester(dto.getRequester());
	// rspObj.setStaffRegion(dto.getStaffRegion());
	// rspObj.setApprover1(dto.getApprover1());
	// rspObj.setApprover1Status(dto.getApprover1Status());
	// rspObj.setApprover2(dto.getApprover2());
	// rspObj.setApprover2Status(dto.getApprover2Status());
	// rspObj.setApprover3(dto.getApprover3());
	// rspObj.setApprover3Status(dto.getApprover3Status());
	// rspObj.setCfoApprover(dto.getCfoApprover());
	// rspObj.setCfoApproverStatus(dto.getCfoAppStatus());
	// rspObj.setCeoApprover(dto.getCeoApprover());
	// rspObj.setCeoApproverStatus(dto.getCeoAppStatus());
	// rspObj.setCrDescription(dto.getCrDescription());
	// rspObj.setEpicorCode(dto.getEpicorCode());
	// rspObj.setUrgentReason(dto.getUrgentReason());
	// crList.add(rspObj);
	// }
	//
	// response.setCrList(crList);
	// response.setOffset(offset);
	// response.setLimit(limit);
	// response.setCount(crList.size());
	// response.setTotalCount(totalCount);
	// return response;
	// }
	//
	// private List<String> findSubRegion(String region, List<String>
	// regionList) {
	// List<String> list = invoiceSettlementMapper.findSubRegion(region);
	// for (String re : list) {
	// regionList.add(re);
	// regionList = findSubRegion(re, regionList);
	// }
	// return regionList;
	// }

	@Override
	public UserCrPrivilegesListResponse getUserCrPrivileges(List<Integer> crList, String username)
			throws InsightApplicationException {

		UserCrPrivilegesListResponse response = new UserCrPrivilegesListResponse();
		List<UserCrPrivilegesResponse> userCrList = new ArrayList<UserCrPrivilegesResponse>();
		if (crList.size() > 0) {
			List<UserCrPrivilegesDTO> crDTOList = invoiceSettlementMapper.getUserCrPrivileges(crList, username);

			for (UserCrPrivilegesDTO dto : crDTOList) {
				UserCrPrivilegesResponse rspObj = new UserCrPrivilegesResponse();
				rspObj.setCrNo(dto.getId());
				String role = "";
				int roleCount = 0;
				if (dto.getVerifier().equals(true)) {
					if (roleCount > 0) {
						role += ",";
					}
					role += "Verifier";
					roleCount++;
				}
				if (dto.getFinVerifier().equals(true)) {
					if (roleCount > 0) {
						role += ",";
					}
					role += "FinVerifier";
					roleCount++;
				}
				if (dto.getUser().equals(true)) {
					if (roleCount > 0) {
						role += ",";
					}
					role += "Requester";
					roleCount++;
				}
				if (dto.getApprover().equals(true)) {
					if (roleCount > 0) {
						role += ",";
					}
					role += "Approver";
					roleCount++;
				}
				if (dto.getFinApprover().equals(true)) {
					if (roleCount > 0) {
						role += ",";
					}
					role += "FinApprover";
					roleCount++;
				}
				if (dto.getCeoApprover().equals(true)) {
					if (roleCount > 0) {
						role += ",";
					}
					role += "CeoApprover";
					roleCount++;
				}
				if (dto.getCfoApprover().equals(true)) {
					if (roleCount > 0) {
						role += ",";
					}
					role += "CfoApprover";
					roleCount++;
				}
				if (dto.getProcessor().equals(true)) {
					if (roleCount > 0) {
						role += ",";
					}
					role += "Processor";
					roleCount++;
				}
				rspObj.setRole(role);
				userCrList.add(rspObj);
			}
		}
		response.setCrList(userCrList);
		return response;

	}

	@Override
	public CancelPaymentRequisitionResponse cancelPaymentRequisition(String username, Integer id)
			throws InsightApplicationException {

		List<Map<String, Object>> emailMap = invoiceSettlementMapper.getEmailInfo(username, id);
		for (Map<String, Object> map : emailMap) {
			// System.out.println(String.valueOf(map.get("FormStatus")));
			if (username.equalsIgnoreCase(String.valueOf(map.get("requester")))
					&& !"R".equalsIgnoreCase(String.valueOf(map.get("FormStatus")))) {
				invoiceSettlementMapper.cancelPaymentRequisition(id, "requester", username);
				// System.out.println("requester");
			}
			if (username.equalsIgnoreCase(String.valueOf(map.get("ProcessedBy")))
					|| (username.equalsIgnoreCase(String.valueOf(map.get("ProcessedBy_2"))))) {
				invoiceSettlementMapper.cancelPaymentRequisition(id, "processor", username);
				String subject = "";
				EmailContent dto = new EmailContent();
				dto.setToEmail(String.valueOf(map.get("requesterEmail")));
				dto.setFromEmail(InvSettleConstants.IS_SENDER_EMAIL);
				subject += "Your Payment Requisition : " + id + " is cancelled";
				dto.setSubject(subject);
				String content = "";
				Map<String, Object> params = new HashMap<String, Object>();
				params.put("Type", "cancelled");
				params.put("userLastName", String.valueOf(map.get("userLastName")));
				params.put("userFirstName", String.valueOf(map.get("userFirstName")));
				params.put("userNickName", String.valueOf(map.get("userNickName")));
				params.put("CRRefNo", id);
				params.put("HoldReason", "");
				params.put("comments", "");

				if ("Cost".equalsIgnoreCase(String.valueOf(map.get("Type")))) {
					params.put("TypeUrl",
							insightPropertiesUtil.getOldSmBasePath() + "/eForm/Finance/CR/Cost_ShowRec.php?ID==");
				} else {
					params.put("TypeUrl", insightPropertiesUtil.getOldSmBasePath()
							+ "/eForm/Finance/CR/CostR_Details.php?ID=$id&Act=can");
				}
				params.put("Action", "&Action=can\r\n\n");
				content = VelocityFormatter.mapString(params, "/com/pccw/insight/is/service/emailAppr.vm");
				dto.setContent(content);
				sendEmail.send(username, dto);

			}
		}
		CancelPaymentRequisitionResponse response = new CancelPaymentRequisitionResponse();
		response.setId(id);
		return response;

	}

	@Override
	public SubmitPaymentRequisitionResponse submitPaymentRequisition(Integer id) throws InsightApplicationException {
		// 1. Update Table tblChqReq for Submit
		invoiceSettlementMapper.updateCrStatus(id);
		// 2. Determine the Type of CR ID
		String type = invoiceSettlementMapper.getCrType(id);
		// 3. Send Email to Verifier

		// For Type = Cost_R
		if (type.equals("Cost_R")) {
			FullPaymentRequisitionDTO detailForEmail = invoiceSettlementMapper.getDetailForCrCostEmail(id);
			String approver1 = detailForEmail.getApprover1();
			String approver2 = detailForEmail.getApprover2();
			String approver3 = detailForEmail.getApprover3();
			String verifier = detailForEmail.getVerifiedBy();
			String verifier2 = detailForEmail.getVerifiedBy2();
			String verifier3 = detailForEmail.getVerifiedBy3();
			String finVerifier = detailForEmail.getFinVerifiedBy();
			Integer noOfApprover = detailForEmail.getNoOfApprover();
			String requester = detailForEmail.getRequester();
			UserDTO dto = new UserDTO();
			dto = invoiceSettlementMapper.getUserFullName(requester);
			String headers = invoiceSettlementMapper.findRecipientEmailsByLoginName(requester).get(0);
			String nickName = dto.getStaffNickname();
			String fromTitle = null;
			if (nickName != null && !nickName.equals("")) {
				fromTitle = nickName + " " + dto.getStaffNameLast();
			} else {
				fromTitle = dto.getStaffNameLast() + " " + dto.getStaffNameFirst();
			}
			String ccy = null;
			String currency = detailForEmail.getCurrency();
			if (currency != null && !currency.equals("")) {
				ccy = currency;
			} else {
				ccy = invoiceSettlementMapper.getCrCcy(requester);
			}
			String purchaseType = detailForEmail.getAcName();
			Double chqAmt = detailForEmail.getChqAmt();
			String description = detailForEmail.getCrDescription();
			String vendor = detailForEmail.getVendorName();
			String payee = detailForEmail.getPayee();
			String tmpVeri = null;
			if (verifier != null && !verifier.equals("")) {
				tmpVeri = verifier;
			} else {
				tmpVeri = finVerifier;
			}
			dto = invoiceSettlementMapper.getUserFullName(tmpVeri);
			List<String> recipient = invoiceSettlementMapper.findRecipientEmailsByLoginName(tmpVeri);
			String veriEmail = recipient.get(0);
			String subject = null;
			if (detailForEmail.getUrgentReason() != null && !detailForEmail.getUrgentReason().equals("")) {
				subject = "*** URGENT CASE *** ";
			}
			subject += "Payment Requisition : CR" + String.format("%06d", id) + " is waiting for your verification";
			if (verifier != null && !verifier.equals("")) {
				subject += " (Financial)";
			}
			String message = null;
			if (detailForEmail.getUrgentReason() != null && !detailForEmail.getUrgentReason().equals("")) {
				message = "********************" + System.getProperty("line.separator") + " Urgent Case !!!!!!!"
						+ System.getProperty("line.separator") + "********************"
						+ System.getProperty("line.separator");
			}
			message += "This is the email application from " + fromTitle + " who is waiting for your ";
			if (verifier != null && !verifier.equals("")) {
				message += "verification" + System.getProperty("line.separator");

			} else {
				message += "(Financial) verification" + System.getProperty("line.separator");

			}
			message += "Reference number : CR" + String.format("%06d", id) + System.getProperty("line.separator")
					+ "Request Date : " + detailForEmail.getRequestDate() + System.getProperty("line.separator")
					+ "Requester : " + detailForEmail.getRequesterName() + System.getProperty("line.separator")
					+ "Type : " + type;
			if (type.equals("Cost") || type.equals("Cost_R")) {
				message += " (" + purchaseType + ")";
			}
			message += System.getProperty("line.separator") + "Amount : " + ccy + " " + chqAmt
					+ System.getProperty("line.separator") + "Payment Description : "
					+ detailForEmail.getCrDescription() + System.getProperty("line.separator");
			List<CrCostDetailDTO> crCostDetail = invoiceSettlementMapper.getCrCostDetail(id);
			if (crCostDetail.size() > 0) {
				message += System.getProperty("line.separator") + " Details:" + System.getProperty("line.separator")
						+ "=========" + System.getProperty("line.separator");
				String tmpCustID = null;
				Integer tmpCirID = null;
				String tmpFormatCirID = null;
				Integer tmpChargeID = null;
				Date tmpCoverFrm = null;
				Date tmpCoverTo = null;
				String tmpCcy = null;
				Double tmpOutStand = null;
				Double tmpPayment = null;
				String tmpJustification = null;
				for (CrCostDetailDTO costDto : crCostDetail) {
					tmpCustID = costDto.getCustomerId();
					tmpCirID = costDto.getCircuitId();
					tmpFormatCirID = costDto.getFormatCircuitId();
					tmpChargeID = costDto.getChargeId();
					tmpCoverFrm = costDto.getPayFrm();
					tmpCoverTo = costDto.getPayTo();
					tmpCcy = costDto.getCcy();
					tmpOutStand = costDto.getAmount();
					tmpPayment = costDto.getAmount();
					tmpJustification = costDto.getJustification();
					message += "Customer: " + invoiceSettlementMapper.getCrCustomerName(tmpCustID)
							+ System.getProperty("line.separator") + "CircuitID: " + tmpFormatCirID
							+ System.getProperty("line.separator") + "Description: "
							+ invoiceSettlementMapper.getPayDescACName(tmpChargeID)
							+ System.getProperty("line.separator") + "Cover Period: " + tmpCoverFrm + " to "
							+ tmpCoverTo + System.getProperty("line.separator") + "Outstanding: " + tmpCcy + " "
							+ tmpOutStand + System.getProperty("line.separator") + "Payment: " + tmpCcy + " "
							+ tmpPayment + System.getProperty("line.separator");
					if (tmpJustification != null && !tmpJustification.equals("")) {
						message += "Justification: " + tmpJustification + System.getProperty("line.separator");
					}
				}
			}
			message += "Vendor : " + vendor + System.getProperty("line.separator");
			if (payee != null && !payee.equals("")) {
				message += "Payee : " + payee + System.getProperty("line.separator");
			}
			message += "Payment Due Date : " + detailForEmail.getDueDate() + System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator") + "Please Note: If clicking on the URL does not work, "
					+ System.getProperty("line.separator")
					+ "please copy and paste the entire URL in your browser window"
					+ System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator");
			String serverPath = null;
			if (verifier != null && !verifier.equals("")) {
				message += serverPath + "/eForm/Finance/CR/CostR_ShowSubmit.php?Veri=1&ID=" + id
						+ "&Act=view&Frm=Outlook&New=1" + System.getProperty("line.separator");
			} else {
				message += serverPath + "/eForm/Finance/CR/CostR_ShowSubmit.php?ID=" + id
						+ "&Act=view&Frm=Outlook&New=1" + System.getProperty("line.separator")
						+ "For BlackBerry / Pocket PC user, please click below :" + System.getProperty("line.separator")
						+ serverPath + "/eForm/Finance/CR/PktPC/CostR_ShowSubmit.php?ID=" + id + "&Action=new";
			}
			EmailContent costrEmail = new EmailContent();
			costrEmail.setContent(message);
			costrEmail.setFromEmail(headers);
			costrEmail.setSubject(subject);
			costrEmail.setToEmail(veriEmail);
			sendEmail.send(fromTitle, costrEmail);
		} else {
			// For Type NOT COST_R
			// Preparing details for email , recipients etc
			FullPaymentRequisitionDTO detailForEmail = invoiceSettlementMapper.getDetailForEmail(id);
			Integer noOfApprover = detailForEmail.getNoOfApprover();
			String approver1 = detailForEmail.getApprover1();
			String approver2 = detailForEmail.getApprover2();
			String approver3 = detailForEmail.getApprover3();
			String requester = detailForEmail.getRequester();
			String crRef = detailForEmail.getCrRef();
			String verifier = detailForEmail.getVerifiedBy();
			String verifier2 = detailForEmail.getVerifiedBy2();
			String verifier3 = detailForEmail.getVerifiedBy3();
			String finVerifier = detailForEmail.getFinVerifiedBy();
			String finApprover = detailForEmail.getFinApprover();
			String ccy = null;
			String currency = detailForEmail.getCurrency();
			if (currency != null && !currency.equals("")) {
				ccy = currency;
			} else {
				ccy = invoiceSettlementMapper.getCrCcy(requester);
			}
			String purchaseId = detailForEmail.getPurchaseID();
			String purchaseType = detailForEmail.getAcName();
			Double chqAmt = detailForEmail.getChqAmt();
			String description = detailForEmail.getCrDescription();
			String vendor = detailForEmail.getVendorName();
			String payee = detailForEmail.getPayee();
			UserDTO dto = null;
			dto = invoiceSettlementMapper.getUserFullName(requester);
			String email = invoiceSettlementMapper.findRecipientEmailsByLoginName(requester).get(0);
			String nickName = dto.getStaffNickname();
			String fromTitle = null;
			if (nickName != null && !nickName.equals("")) {
				fromTitle = nickName + " " + dto.getStaffNameLast();
			} else {
				fromTitle = dto.getStaffNameLast() + " " + dto.getStaffNameFirst();
			}
			String tmpVeri = null;
			if (verifier != null && !verifier.equals("")) {
				tmpVeri = verifier;
			} else {
				tmpVeri = finVerifier;
			}
			dto = invoiceSettlementMapper.getUserFullName(tmpVeri);
			List<String> recipient = invoiceSettlementMapper.findRecipientEmailsByLoginName(tmpVeri);
			String veriEmail = recipient.get(0);
			String subject = null;
			if (detailForEmail.getUrgentReason() != null && !detailForEmail.getUrgentReason().equals("")) {
				subject = "*** URGENT CASE *** ";
			}
			subject += "Payment Requisition : " + crRef + " is waiting for your verification";
			if (verifier != null && !verifier.equals("")) {
				subject += " (Financial)";
			}
			String headers = email;
			String message = null;
			if (detailForEmail.getUrgentReason() != null && !detailForEmail.getUrgentReason().equals("")) {
				message = "********************" + System.getProperty("line.separator") + " Urgent Case !!!!!!!"
						+ System.getProperty("line.separator") + "********************"
						+ System.getProperty("line.separator");
			}
			message += "This is the email application from ";
			if (verifier != null && !verifier.equals("")) {
				message += headers + " who is waiting for your verification" + System.getProperty("line.separator");

			} else {
				message += headers + " who is waiting for your (Financial) verification"
						+ System.getProperty("line.separator");

			}
			message += "Reference number : " + crRef + System.getProperty("line.separator") + "Request Date : "
					+ detailForEmail.getRequestDate() + System.getProperty("line.separator") + "Requester : "
					+ fromTitle + System.getProperty("line.separator") + "Type : " + type;
			if (type.equals("Cost") || type.equals("General")) {
				message += " (" + purchaseType + ")";
			} else if (type.equals("Capex")) {
				message += invoiceSettlementMapper.getCrName(purchaseId);
			}
			message += System.getProperty("line.separator") + "Amount : " + ccy + " " + chqAmt
					+ System.getProperty("line.separator") + "Payment Description : "
					+ detailForEmail.getCrDescription() + System.getProperty("line.separator");
			if (detailForEmail.getCircuitInfo().equals("Y")) {
				List<CrDetailDTO> crDetailList = invoiceSettlementMapper.getCrDetail(id);
				if (crDetailList.size() > 0) {
					message += "\nDestails: " + System.getProperty("line.separator") + "============"
							+ System.getProperty("line.separator");
				}
				String circuitName = null;
				for (CrDetailDTO detailDto : crDetailList) {
					if (detailDto.getCustomer().equals("CA_USE")) {
						circuitName = invoiceSettlementMapper.getIntUseDescription(detailDto.getCircuitId());
					} else {
						SaleDetailDTO saleDto = invoiceSettlementMapper.getSaleInfo(detailDto.getCircuitId());
						if (invoiceSettlementMapper.getProductId().contains(saleDto.getProductId())) {
							Integer padsite = 4;
							Integer padsrv = 2;
							String srvId = detailDto.getCustomer();
							String strNo = saleDto.getSiteserial().toString();
							String serialNo = strNo;
							for (int z = strNo.length(); z < padsite; z++) {
								serialNo = "0" + serialNo;
							}
							srvId += "." + serialNo + "." + saleDto.getServiceid();
							strNo = saleDto.getServiceserial().toString();
							serialNo = strNo;
							for (int z = strNo.length(); z < padsrv; z++) {
								serialNo = "0" + serialNo;
							}
							srvId += "." + serialNo;
							circuitName = srvId;
						} else {
							circuitName = detailDto.getCustomer() + "-" + detailDto.getCircuitId() + "-"
									+ detailDto.getCircuitPrefix();
						}

					}
					message += "Customer: " + detailDto.getCustomerName() + " : " + circuitName
							+ System.getProperty("line.separator") + "Charge: " + ccy + " " + detailDto.getAmount()
							+ System.getProperty("line.separator");
				}
			}
			Integer vipCount = invoiceSettlementMapper.getVipCount(id).get(0);
			if (vipCount > 0) {
				message += "Vendor : " + vendor + " VIP " + System.getProperty("line.separator");
			} else {
				message += "Vendor : " + vendor + System.getProperty("line.separator");
			}
			if (payee != null && !payee.equals("")) {
				message += "Payee : " + payee + System.getProperty("line.separator");
			}
			message += "Payment Due Date : " + detailForEmail.getDueDate() + System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator") + "Please Note: If clicking on the URL does not work, "
					+ System.getProperty("line.separator")
					+ "please copy and paste the entire URL in your browser window"
					+ System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator");
			String serverPath = null;
			if (type.equals("Cost")) {
				message += serverPath + "/eForm/Finance/CR/Cost_ShowSubmit.php?Veri=1&ID=";
			} else {
				message += serverPath + "/eForm/Finance/CR/ShowSubmit.php?Veri=1&ID=";
			}
			message += id + "&Action=new&Frm=Outlook" + System.getProperty("line.separator");
			EmailContent costrEmail = new EmailContent();
			costrEmail.setContent(message);
			costrEmail.setFromEmail(headers);
			costrEmail.setSubject(subject);
			costrEmail.setToEmail(veriEmail);
			sendEmail.send(fromTitle, costrEmail);
		}
		SubmitPaymentRequisitionResponse response = new SubmitPaymentRequisitionResponse();
		response.setId(id);
		return response;
	}

	@Override
	public AttachLinkListResponse getAttachLink(String roleUser, String username) throws InsightApplicationException {

		AttachLinkListResponse response = new AttachLinkListResponse();
		List<AttachLinkResponse> attachLinkList = new ArrayList<AttachLinkResponse>();
		List<AttachLinkDTO> attachDTOList = invoiceSettlementMapper.getAttachLink(roleUser, username);

		for (AttachLinkDTO dto : attachDTOList) {
			AttachLinkResponse rspObj = new AttachLinkResponse();
			rspObj.setCrId(dto.getCrRefNo());
			rspObj.setFileName(dto.getAttachment());
			rspObj.setVendor(dto.getCoName());
			attachLinkList.add(rspObj);
		}
		response.setAttachLinkList(attachLinkList);
		return response;

	}

	@Override
	public CrStatusListResponse getCrStatus(String searchType, String crRef, String requester, Integer month,
			String region, Integer vendorId, String username) throws InsightApplicationException {

		CrStatusListResponse response = new CrStatusListResponse();
		List<CrStatusResponse> statusList = new ArrayList<CrStatusResponse>();
		Hashtable<Object, Object> crStatusTable = new Hashtable<Object, Object>();
		crStatusTable.put("S", "Saved");
		crStatusTable.put("W", "Awaiting Approval");
		crStatusTable.put("A", "Approved");
		crStatusTable.put("P", "Processed");
		crStatusTable.put("D", "Denied");
		crStatusTable.put("C", "Cancelled");
		crStatusTable.put("R", "Pre Process");
		crStatusTable.put("V", "Awaiting Verification");
		crStatusTable.put("F", "Verified");
		crStatusTable.put("H", "On Hold");
		crStatusTable.put("VF", "Awaiting Fin. Verification");
		crStatusTable.put("FF", "Fin. Verified");
		crStatusTable.put("WF", "Awaiting Fin. Approval");
		crStatusTable.put("AF", "Fin. Approved");
		crStatusTable.put("WC", "Awaiting CEO Approval");
		crStatusTable.put("AC", "CEO Approved");
		crStatusTable.put("TC", "Termination Completed");
		crStatusTable.put("WO", "Awaiting BU CFO approval");
		crStatusTable.put("AO", "BU CFO approved");
		if (searchType.equals("is_me_action") || searchType.equals("search")) {
			List<CrStatusDTO> statusDTOList = invoiceSettlementMapper.getCrMeStatus(searchType, crRef, requester, month,
					region, vendorId, username);

			for (CrStatusDTO dto : statusDTOList) {

				CrStatusResponse rspObj = new CrStatusResponse();
				rspObj.setStatus((String) crStatusTable.get(dto.getFormStatus()));

				rspObj.setCount(dto.getCount());
				statusList.add(rspObj);
			}
		} else if (searchType.equals("is_my_action")) {
			CrMyStatusDTO dto = invoiceSettlementMapper.getCrMyStatus(searchType, username);
			Hashtable<Object, Object> crMyStatusTable = new Hashtable<Object, Object>();
			crMyStatusTable.put("S", dto.getScount());
			crMyStatusTable.put("V", dto.getVcount());
			crMyStatusTable.put("W", dto.getWcount());
			crMyStatusTable.put("VF", dto.getVfcount());
			crMyStatusTable.put("WF", dto.getWfcount());
			crMyStatusTable.put("WC", dto.getWccount());
			crMyStatusTable.put("WO", dto.getWocount());
			crMyStatusTable.put("A", dto.getAcount());
			crMyStatusTable.put("H", dto.getHcount());
			//crMyStatusTable.put("D", dto.getDcount());
			crMyStatusTable.put("R", dto.getRcount());
			//crMyStatusTable.put("C", dto.getCcount());
			//crMyStatusTable.put("P", dto.getPcount());
			LOGGER.debug("size: " + crMyStatusTable.size());
			Enumeration e = crMyStatusTable.keys();
			while (e.hasMoreElements()) {
				String key = (String) e.nextElement();
				CrStatusResponse rspObj = new CrStatusResponse();
				rspObj.setStatus((String) crStatusTable.get(key));
				rspObj.setCount((Integer) crMyStatusTable.get(key));
				statusList.add(rspObj);
			}
		}
		response.setStatusList(statusList);
		return response;

	}

	@Override
	public CrDebtorListResponse getCrDebtor(String username) throws InsightApplicationException {

		CrDebtorListResponse response = new CrDebtorListResponse();
		List<CrDebtorResponse> debtorList = new ArrayList<CrDebtorResponse>();
		String userType = invoiceSettlementMapper.getCrUserType(username);
		List<CrDebtorDTO> debtorDTOList = invoiceSettlementMapper.getCrDebtor(userType);

		for (CrDebtorDTO dto : debtorDTOList) {
			CrDebtorResponse rspObj = new CrDebtorResponse();
			rspObj.setId(dto.getDebtorID());
			;
			rspObj.setCompanyName(dto.getCoName());
			;
			debtorList.add(rspObj);
		}
		response.setDebtorList(debtorList);
		;
		return response;

	}

	@Override
	public ChargeIdReferrenceListResponse getChargeId(String companyCode) throws InsightApplicationException {

		ChargeIdReferrenceListResponse response = new ChargeIdReferrenceListResponse();
		List<ChargeIdReferrenceResponse> chargeIdList = new ArrayList<ChargeIdReferrenceResponse>();

		List<ChargeIdDTO> chargeIdDTOList = invoiceSettlementMapper.getChargeId(companyCode);

		for (ChargeIdDTO dto : chargeIdDTOList) {
			ChargeIdReferrenceResponse rspObj = new ChargeIdReferrenceResponse();
			rspObj.setChargeId(dto.getChargeID());
			rspObj.setEpicorCode(dto.getEpicorCode());
			rspObj.setChargeType(dto.getChargeType());
			rspObj.setPurchaseType(dto.getPurchaseType());
			rspObj.setSubType(dto.getSubType());
			chargeIdList.add(rspObj);
		}
		response.setChargeIdList(chargeIdList);
		;
		return response;

	}

	@Override
	public VerifierChecklistListResponse getVerifierChecklist() throws InsightApplicationException {

		VerifierChecklistListResponse response = new VerifierChecklistListResponse();
		List<VerifierChecklistResponse> checklist = new ArrayList<VerifierChecklistResponse>();

		List<VerifierCheckListDTO> checklistDTOList = invoiceSettlementMapper.getVerifierChecklist();

		for (VerifierCheckListDTO dto : checklistDTOList) {
			VerifierChecklistResponse rspObj = new VerifierChecklistResponse();
			rspObj.setChecklistId(dto.getId());
			rspObj.setDescription(dto.getDescription());

			checklist.add(rspObj);
		}
		response.setChecklist(checklist);
		;
		return response;

	}

	@Override
	public PurchaseDetailListResponse getPurchaseDetail(Integer crId, String username)
			throws InsightApplicationException {

		PurchaseDetailListResponse response = new PurchaseDetailListResponse();
		List<PurchaseDetailResponse> purchaseDetailList = new ArrayList<PurchaseDetailResponse>();
		List<PurchaseDetailDTO> purchaseDetailDTOList = invoiceSettlementMapper.getPurchaseDetail(crId);

		for (PurchaseDetailDTO dto : purchaseDetailDTOList) {
			PurchaseDetailResponse rspObj = new PurchaseDetailResponse();
			rspObj.setDetailId(dto.getId());
			rspObj.setChargeId(dto.getChargeId());
			rspObj.setSalesId(dto.getSalesId());
			rspObj.setRegionCode(dto.getRegionCode());
			rspObj.setChargeDescription(dto.getChargeDesc());
			rspObj.setAmount(dto.getAmount());
			purchaseDetailList.add(rspObj);
		}
		response.setCrDetail(purchaseDetailList);
		return response;

	}

	@Override
	public SavelPaymentRequisitionResponse savelPaymentRequisition(SavelPaymentRequisitionListRequest crList,
			String username) throws InsightApplicationException {
		Integer crId = crList.getCrId();
		Date reqDate = crList.getRequestDate();
		String requester = crList.getRequester();
		String position = "";
		String department = "";
		String type = "";
		String payType = crList.getPayType();
		String ccy = crList.getPayCurrency();
		Double rate = InvSettlementUtil.doubleNullToZero(crList.getRate());
		Date dueDate = crList.getPaymentDueDate();
		String purchaseType = "";
		Double chqAmt = InvSettlementUtil.doubleNullToZero(crList.getChequeAmount());
		String description = crList.getDescription();
		Integer vendor = crList.getVendorId();
		String payee = crList.getPayee();
		String offSet = "";
		String invoiceNo = crList.getInvoiceNo();
		Date invoiceDate = crList.getInvoiceDate();
		Integer payMethod = crList.getPaymentMethod();
		String payDesc = crList.getPaymentDescription();
		String coEntity = "";
		String urgentReason = crList.getUrgentReason();
		Double invoiceAmt = InvSettlementUtil.doubleNullToZero(crList.getInvoiceAmount());
		Double pmtAfterOffset = null;
		String attachment = crList.getSupportingDoc();
		String verifiedBy = "";
		String verifiedBy2 = "";
		String verifiedBy3 = "";
		Integer noOfVerifier = crList.getVerifiers().size();
		if (noOfVerifier > 0) {
			for (ApproverslRequest dto : crList.getVerifiers()) {
				if (dto.getNumber().equals("1")) {
					verifiedBy = dto.getLoginName();
				} else if (dto.getNumber().equals("2")) {
					verifiedBy2 = dto.getLoginName();
				} else if (dto.getNumber().equals("3")) {
					verifiedBy3 = dto.getLoginName();
				}
			}
		}
		String approver1 = "";
		String approver2 = "";
		String approver3 = "";
		Integer noOfApprover = crList.getApprovers().size();
		if (noOfApprover > 0) {
			for (ApproverslRequest dto : crList.getApprovers()) {
				if (dto.getNumber().equals("1")) {
					approver1 = dto.getLoginName();
				} else if (dto.getNumber().equals("2")) {
					approver2 = dto.getLoginName();
				} else if (dto.getNumber().equals("3")) {
					approver3 = dto.getLoginName();
				}
			}
		}
		String finApprover = crList.getFinApprover();
		String finVerifier = crList.getFinVerifier();
		String cfoApprover = crList.getCfoApproverName();
		String ceoApprover = "";
		String processedBy = crList.getProcessor();
		String processedBy2 = crList.getPaymentProcessor();
		String attachmentLink = crList.getAttachmentLink();
		String formStatus = "";
		if (crId == null) {
			// Insert record to tblChqReq:

			Map<String, Object> insertCrMapper = new HashMap<String, Object>();
			insertCrMapper.put("createdBy", username);
			insertCrMapper.put("reqDate", reqDate);
			insertCrMapper.put("requester", requester);
			insertCrMapper.put("position", position);
			insertCrMapper.put("department", department);
			insertCrMapper.put("type", type);
			insertCrMapper.put("ccy", ccy);
			insertCrMapper.put("rate", rate);
			insertCrMapper.put("dueDate", dueDate);
			insertCrMapper.put("payType", payType);
			insertCrMapper.put("purchaseType", purchaseType);
			insertCrMapper.put("chqAmt", chqAmt);
			insertCrMapper.put("description", description);
			insertCrMapper.put("vendor", vendor);
			insertCrMapper.put("payee", payee);
			insertCrMapper.put("offSet", offSet);
			insertCrMapper.put("invoiceNo", invoiceNo);
			insertCrMapper.put("invoiceDate", invoiceDate);
			insertCrMapper.put("payMethod", payMethod);
			insertCrMapper.put("payDesc", payDesc);
			insertCrMapper.put("coEntity", coEntity);
			insertCrMapper.put("urgentReason", urgentReason);
			insertCrMapper.put("invoiceAmt", invoiceAmt);
			insertCrMapper.put("pmtAfterOffset", pmtAfterOffset);
			insertCrMapper.put("attachment", attachment);
			insertCrMapper.put("noOfVerifier", noOfVerifier);
			insertCrMapper.put("verifiedBy", verifiedBy);
			insertCrMapper.put("verifiedBy2", verifiedBy2);
			insertCrMapper.put("verifiedBy3", verifiedBy3);
			insertCrMapper.put("noOfApprover", noOfApprover);
			insertCrMapper.put("approver1", approver1);
			insertCrMapper.put("approver2", approver2);
			insertCrMapper.put("approver3", approver3);
			insertCrMapper.put("finVerifiedBy", finVerifier);
			insertCrMapper.put("finApprover", finApprover);
			insertCrMapper.put("cfoApprover", cfoApprover);
			insertCrMapper.put("ceoApprover", ceoApprover);
			insertCrMapper.put("processedBy", processedBy);
			insertCrMapper.put("processedBy2", processedBy2);
			insertCrMapper.put("attachmentLink", attachmentLink);
			insertCrMapper.put("formStatus", formStatus);

			invoiceSettlementMapper.insertPaymentRequisition(insertCrMapper);
			// Update the CRRefNo fields in the just inserted record
			crId = Integer.valueOf(String.valueOf(insertCrMapper.get("returnedId")));
			String refNo = "CR";
			if (crId < 10) {
				refNo += "00000" + crId;
			} else if (crId >= 10 && crId < 100) {
				refNo += "0000" + crId;
			} else if (crId >= 100 && crId < 1000) {
				refNo += "000" + crId;
			} else if (crId >= 1000 && crId < 10000) {
				refNo += "00" + crId;
			} else if (crId >= 10000 && crId < 100000) {
				refNo += "0" + crId;
			} else if (crId >= 100000) {
				refNo += crId;
			}
			Map<String, Object> updateCrRefNoMapper = new HashMap<String, Object>();
			updateCrRefNoMapper.put("id", crId);
			updateCrRefNoMapper.put("crRefNo", refNo);

			invoiceSettlementMapper.updateCrRefNo(updateCrRefNoMapper);
			// insert records to tblChqReq_Details for each payment detail rows
			Map<String, Object> insertPaymentDetailMapper = new HashMap<String, Object>();

			for (PaymentDetailsResponse respObj : crList.getPaymentDetail()) {
				insertPaymentDetailMapper.put("chqReqId", crId);
				insertPaymentDetailMapper.put("chargeDesc", respObj.getChargeDesc());
				insertPaymentDetailMapper.put("amount", respObj.getAmount());
				insertPaymentDetailMapper.put("regionCode", respObj.getRegionCode());
				invoiceSettlementMapper.insertPaymentDetail(insertPaymentDetailMapper);

			}
			// Handle offset
			Map<String, Object> insertOffsetDetailMapper = new HashMap<String, Object>();

			for (OffsetDetailRequest respObj : crList.getOffsetDetail()) {
				insertOffsetDetailMapper.put("chqReqId", crId);
				insertOffsetDetailMapper.put("offSetAmt", respObj.getOffsetAmt());
				insertOffsetDetailMapper.put("invoicePaymentId", respObj.getOffsetTo());
				String staffRegionId = invoiceSettlementMapper.getCrStaffRegionId(username);
				String userType = findStaffMainRegion(staffRegionId);
				String debtorId = invoiceSettlementMapper.getCrDebtorTo(userType, respObj.getOffsetTo());

				insertOffsetDetailMapper.put("debtorId", debtorId);
				invoiceSettlementMapper.insertOffsetDetail(insertOffsetDetailMapper);

			}
		} else {

			Map<String, Object> updateCrMapper = new HashMap<String, Object>();
			updateCrMapper.put("createdBy", username);
			updateCrMapper.put("reqDate", reqDate);
			updateCrMapper.put("requester", requester);
			updateCrMapper.put("position", position);
			updateCrMapper.put("department", department);
			updateCrMapper.put("type", type);
			updateCrMapper.put("ccy", ccy);
			updateCrMapper.put("rate", rate);
			updateCrMapper.put("dueDate", dueDate);
			updateCrMapper.put("payType", payType);
			updateCrMapper.put("purchaseType", purchaseType);
			updateCrMapper.put("chqAmt", chqAmt);
			updateCrMapper.put("description", description);
			updateCrMapper.put("vendor", vendor);
			updateCrMapper.put("payee", payee);
			updateCrMapper.put("offSet", offSet);
			updateCrMapper.put("invoiceNo", invoiceNo);
			updateCrMapper.put("invoiceDate", invoiceDate);
			updateCrMapper.put("payMethod", payMethod);
			updateCrMapper.put("payDesc", payDesc);
			updateCrMapper.put("coEntity", coEntity);
			updateCrMapper.put("urgentReason", urgentReason);
			updateCrMapper.put("invoiceAmt", invoiceAmt);
			updateCrMapper.put("attachment", attachment);
			updateCrMapper.put("noOfVerifier", noOfVerifier);
			updateCrMapper.put("verifiedBy", verifiedBy);
			updateCrMapper.put("verifiedBy2", verifiedBy2);
			updateCrMapper.put("verifiedBy3", verifiedBy3);
			updateCrMapper.put("noOfApprover", noOfApprover);
			updateCrMapper.put("approver1", approver1);
			updateCrMapper.put("approver2", approver2);
			updateCrMapper.put("approver3", approver3);
			updateCrMapper.put("finVerifiedBy", finVerifier);
			updateCrMapper.put("finApprover", finApprover);
			updateCrMapper.put("cfoApprover", cfoApprover);
			updateCrMapper.put("ceoApprover", ceoApprover);
			updateCrMapper.put("processedBy", processedBy);
			updateCrMapper.put("processedBy2", processedBy2);

			updateCrMapper.put("attachmentLink", attachmentLink);
			updateCrMapper.put("formStatus", formStatus);
			updateCrMapper.put("id", crId);

			invoiceSettlementMapper.updatePaymentRequisition(updateCrMapper);
			invoiceSettlementMapper.deleteCrOffset(crId);
			Map<String, Object> insertOffsetDetailMapper = new HashMap<String, Object>();

			for (OffsetDetailRequest respObj : crList.getOffsetDetail()) {
				insertOffsetDetailMapper.put("chqReqId", crId);
				insertOffsetDetailMapper.put("offSetAmt", respObj.getOffsetAmt());
				insertOffsetDetailMapper.put("invoicePaymentId", respObj.getOffsetTo());
				String staffRegionId = invoiceSettlementMapper.getCrStaffRegionId(username);
				String userType = findStaffMainRegion(staffRegionId);
				String debtorId = invoiceSettlementMapper.getCrDebtorTo(userType, respObj.getOffsetTo());

				insertOffsetDetailMapper.put("debtorId", debtorId);
				invoiceSettlementMapper.insertOffsetDetail(insertOffsetDetailMapper);

			}
		}
		SavelPaymentRequisitionResponse response = new SavelPaymentRequisitionResponse();
		response.setCrId(crId);
		return response;

	}

	@Override
	public ViewPaymentRequisitionDetailResponse ViewCrDetail(Integer crId, String username)
			throws InsightApplicationException {
		// check whether user has LG rights
		Integer num = invoiceSettlementMapper.getCrNum(username);
		Boolean lgRight = false;
		if (num != null && !num.equals(0)) {
			lgRight = true;
		}
		ViewPaymentRequisitionDetailResponse response = new ViewPaymentRequisitionDetailResponse();
		List<CrPurchaseDetailsResponse> purchaseDetails = new ArrayList<CrPurchaseDetailsResponse>();
		List<OffsetResponse> offsetList = new ArrayList<OffsetResponse>();
		List<ChecklistDetailsResponse> checklistDetailsList = new ArrayList<ChecklistDetailsResponse>();
		// Get record from tblChqReq
		ViewPaymentRequisitionDTO crDTO = invoiceSettlementMapper.viewCrDetail(crId);

		// check whether the user has rights to view the PR, if no, this service
		// should return 400

		// Temp Comment outdue to permission
		String requester = crDTO.getRequester();
		String verifiedBy = crDTO.getVerifiedBy();
		// String appr1 = crDTO.getApprover1();
		// String appr2 = crDTO.getApprover2();
		// String appr3 = crDTO.getApprover3();
		// String veri2 = crDTO.getVerifiedBy2();
		// String veri3 = crDTO.getVerifiedBy3();
		// String proc1 = crDTO.getProcessedBy();
		// String proc2 = crDTO.getProcessedBy2();
		// String ceoAppr = crDTO.getCeoApprover();
		//
		// if (!(username.equalsIgnoreCase(requester) ||
		// username.equalsIgnoreCase(verifiedBy) || lgRight)) {
		// throw new
		// InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
		// "Your input is wrong or do not have the right to view the
		// application! Please try again!!");
		// }

		response.setCrId(crDTO.getId());
		response.setRequester(getUserFullName(requester));
		response.setRequesterLogin(requester);
		response.setReqDate(crDTO.getReqDate());
		response.setCreatedBy(getUserFullName(crDTO.getCreatedBy()));
		response.setPosition(crDTO.getPosition());
		response.setDepartment(crDTO.getDepartment());
		response.setCompanyCode(crDTO.getCoEntity());
		response.setCompany(crDTO.getCoName());
		response.setUrgentReason(crDTO.getUrgentReason());
		response.setLocalCurrency(invoiceSettlementMapper.getCrCcy(requester));
		response.setCurrency(crDTO.getCcy());
		response.setRate(crDTO.getRate());
		// find out offset rows related to this CR
		String offset = crDTO.getOffset();
		if (offset.equals("Y")) {
			String staffRegionId = invoiceSettlementMapper.getCrStaffRegionId(requester);
			String userType = findStaffMainRegion(staffRegionId);
			LOGGER.debug("usertype: " + userType);

			List<ViewPaymentRequisitionDTO> offsetDtoList = invoiceSettlementMapper.getOffsetDetail(userType, crId);
			Integer offsetNum = offsetDtoList.size();

			for (ViewPaymentRequisitionDTO dto : offsetDtoList) {
				OffsetResponse obj = new OffsetResponse();
				obj.setCoName(dto.getCoName());
				obj.setOffsetAmt(dto.getOffsetAmt());
				offsetList.add(obj);
			}

		}
		response.setOffsetDetailsList(offsetList);

		// retrieve all payment details from tblChqReq_Details and load data
		// from tblChqReq_ChargeMapping

		List<ViewPaymentRequisitionDTO> paymentDetailDtoList = invoiceSettlementMapper.getCrPaymentDetail(crId);
		Double recurTotal = InvSettlementUtil.doubleNullToZero(null);

		for (ViewPaymentRequisitionDTO dto : paymentDetailDtoList) {
			CrPurchaseDetailsResponse obj = new CrPurchaseDetailsResponse();
			Integer id = dto.getId();
			Integer chargeId = dto.getChargeId();

			Integer salesId = dto.getSalesId();

			String regionCode = dto.getRegionCode();
			Double amount = InvSettlementUtil.doubleNullToZero(dto.getAmount());
			String chargeDesc = dto.getChargeDesc().replaceAll("\'", "'");
			recurTotal += amount;
			obj.setChargeDescription(chargeDesc);
			obj.setRegionCode(regionCode);
			ViewPaymentRequisitionDTO chargeMappingsDto = invoiceSettlementMapper.getChargeMappings(chargeId);
			if (chargeMappingsDto != null) {
				obj.setPurchaseType(chargeMappingsDto.getPurchaseType());
				obj.setSubType(chargeMappingsDto.getSubType());
				// obj.setEpicorCode(chargeMappingsDto.getEpicorCode());
				obj.setChargeType(chargeMappingsDto.getChargeType());
			}
			obj.setAmount(amount);
			purchaseDetails.add(obj);
			/*
			 * String epicorRegionCode = ""; String subRegion = ""; if (salesId
			 * != null && !salesId.equals("")) { ViewPaymentRequisitionDTO
			 * salesDto =
			 * invoiceSettlementMapper.getChargeMappingsSales(salesId); if
			 * (salesDto != null) { String segment = salesDto.getSegment();
			 * String subRegionId = salesDto.getSubRegionId(); if (subRegionId
			 * != null && !subRegionId.equals("")) { if (segment != null &&
			 * !segment.equals("")) { subRegion =
			 * invoiceSettlementMapper.getChargeSubRegion(segment, subRegionId);
			 * epicorRegionCode = subRegion; // obj.setSubRegion(subRegion); }
			 * 
			 * } } }
			 */
			// chargeMappingsList.add(obj);
		}
		// response.setChargeMappings(chargeMappingsList);
		response.setPurchaseDetails(purchaseDetails);
		response.setPayType(crDTO.getPayType());
		response.setInvoiceAmount(crDTO.getInvoiceAmt());
		response.setChequeAmount(crDTO.getChqAmt());
		response.setDescription(crDTO.getDescription());
		response.setVendorName(crDTO.getVendorName());
		response.setVendorId(crDTO.getVendorId());
		response.setPayee(crDTO.getPayee());
		response.setInvoiceNo(crDTO.getInvoiceNo());
		response.setInvoiceNoLog(crDTO.getInvoiceNoLog());
		response.setInvoiceDate(crDTO.getInvoiceDate());
		response.setPmtAfterOffset(crDTO.getPmtAfterOffset());
		response.setPayMethod(crDTO.getPayMethod());
		response.setPayDescription(crDTO.getPayDesc());
		response.setDueDate(crDTO.getDueDate());
		response.setAttachment(crDTO.getAttachment());
		response.setAttachmentLink(crDTO.getAttachmentLink());
//		response.setPmtReference(crDTO.getPmtReference());
		// prepare status array for later use
		List<ViewPaymentRequisitionDTO> crStatusDtoList = invoiceSettlementMapper.getCrStatus();
		// prepare a collection staff Login Name, English name etc
		List<ViewPaymentRequisitionDTO> crStaffInfoDtoList = invoiceSettlementMapper.getCrStaffInfo();
		String englishName = "";
		String loginName = "";
		String deptId = "";
		String deptName = "";
		String positionId = "";
		String position = "";
		String currency = "";
		String creator = "";
		for (ViewPaymentRequisitionDTO staffInfoDto : crStaffInfoDtoList) {
			englishName = staffInfoDto.getStaffNameLast() + ", " + staffInfoDto.getStaffNameFirst();
			if (staffInfoDto.getStaffNickName() != null && !staffInfoDto.getStaffNickName().equals("")) {
				englishName += ", " + staffInfoDto.getStaffNickName();
			}
			loginName = staffInfoDto.getLoginName();
			deptId = staffInfoDto.getDepartment();
			deptName = staffInfoDto.getDeptName();
			positionId = staffInfoDto.getTitle();
			position = staffInfoDto.getTitleName();
			currency = staffInfoDto.getCcy();
			if (loginName.equals(crDTO.getCreatedBy())) {
				creator = englishName;
			}
			if (loginName.equals(requester)) {
				requester = englishName;
			}
			// find out the English Name for Verifier, Approver, Processor
			// use function getuserfullname instead
		}
		// find out Requester's exchange rate
		String ccy = "";
		crDTO.getCcy();
		if (crDTO.getCcy() != null && !crDTO.getCcy().equals("")) {
			ccy = currency;
		} else {
			ccy = invoiceSettlementMapper.getCrCcy(crDTO.getRequester());
		}
		Double rate = InvSettlementUtil.bigdecimalNullToZero(invoiceSettlementMapper.getRateByCurrency(ccy))
				.doubleValue();
		response.setRate(rate);

		Double usdTol = InvSettlementUtil.doubleNullToZero(crDTO.getChqAmt()) * rate;
		// find out whether the vendor is VIP
		Integer vipCount = invoiceSettlementMapper.getVipCount(crId).get(0);
		// get checklist for verifier
		List<ViewPaymentRequisitionDTO> crCheckListDtoList = invoiceSettlementMapper.getCrCheckList(crId);
		for (ViewPaymentRequisitionDTO dto : crCheckListDtoList) {
			ChecklistDetailsResponse obj = new ChecklistDetailsResponse();
			obj.setDescription(dto.getDescription());
			obj.setId(dto.getCheckListId());
			obj.setOption(dto.getOptions());
			checklistDetailsList.add(obj);
		}
		response.setChecklistDetailsList(checklistDetailsList);
		CrVoucherResponse voucher = new CrVoucherResponse();
		voucher.setName(getUserFullName(crDTO.getVoucherProcBy()));
		voucher.setLoginName(crDTO.getVoucherProcBy());
		voucher.setReference(crDTO.getVoucherReference());
		voucher.setProcessDate(crDTO.getVoucherProc());
		voucher.setProcessLog(crDTO.getVoucherProcLog());
		response.setVoucher(voucher);

		ChequeDeliveryResponse chequeDelivery = new ChequeDeliveryResponse();
		chequeDelivery.setPmtReference(crDTO.getPmtReference());
		chequeDelivery.setName(getUserFullName(crDTO.getChqDeliverBy()));
		chequeDelivery.setLoginName(crDTO.getChqDeliverBy());
		chequeDelivery.setLog(crDTO.getChqDeliveryLog());
		chequeDelivery.setDate(crDTO.getChqDelivery());
		response.setChequeDelivery(chequeDelivery);

		List<CrVerifierResponse> verifiers = new ArrayList<CrVerifierResponse>();
		Integer noOfVerifiers = crDTO.getNoOfVerifier();
		if (noOfVerifiers.equals(1)) {
			CrVerifierResponse obj = new CrVerifierResponse();
			obj.setName(getUserFullName(crDTO.getVerifiedBy()));
			obj.setLoginName(crDTO.getVerifiedBy());
			obj.setStatus(crDTO.getVerifiedStatus());
			obj.setVerifiedDate(crDTO.getVerifiedDate());
			obj.setComment(crDTO.getVeriComment1());
			verifiers.add(obj);
		}
		if (noOfVerifiers.equals(2)) {
			CrVerifierResponse obj = new CrVerifierResponse();
			obj.setName(getUserFullName(crDTO.getVerifiedBy2()));
			obj.setLoginName(crDTO.getVerifiedBy2());
			obj.setStatus(crDTO.getVerifiedStatus2());
			obj.setVerifiedDate(crDTO.getVerifiedDate2());
			obj.setComment(crDTO.getVeriComment2());
			verifiers.add(obj);

		}
		if (noOfVerifiers.equals(3)) {
			CrVerifierResponse obj = new CrVerifierResponse();
			obj.setName(getUserFullName(crDTO.getVerifiedBy3()));
			obj.setLoginName(crDTO.getVerifiedBy3());
			obj.setStatus(crDTO.getVerifiedStatus3());
			obj.setVerifiedDate(crDTO.getVerifiedDate3());
			obj.setComment(crDTO.getVeriComment3());
			verifiers.add(obj);

		}
		response.setVerifiers(verifiers);

		List<CrApproverResponse> approvers = new ArrayList<CrApproverResponse>();
		Integer noOfApprover = crDTO.getNoOfApprover();
		if (noOfApprover.equals(1)) {
			CrApproverResponse obj = new CrApproverResponse();
			obj.setApprovedDate(crDTO.getDate1());
			obj.setComment(crDTO.getApprComment1());
			obj.setLoginName(crDTO.getApprover1());
			obj.setName(getUserFullName(crDTO.getApprover1()));
			obj.setStatus(crDTO.getStatus1());
			approvers.add(obj);
		}
		if (noOfApprover.equals(2)) {
			CrApproverResponse obj = new CrApproverResponse();
			obj.setApprovedDate(crDTO.getDate2());
			obj.setComment(crDTO.getApprComment2());
			obj.setLoginName(crDTO.getApprover2());
			obj.setName(getUserFullName(crDTO.getApprover2()));
			obj.setStatus(crDTO.getStatus2());
			approvers.add(obj);

		}
		if (noOfApprover.equals(3)) {
			CrApproverResponse obj = new CrApproverResponse();
			obj.setApprovedDate(crDTO.getDate3());
			obj.setComment(crDTO.getApprComment3());
			obj.setLoginName(crDTO.getApprover3());
			obj.setName(getUserFullName(crDTO.getApprover3()));
			obj.setStatus(crDTO.getStatus3());
			approvers.add(obj);

		}
		response.setApprovers(approvers);

		FinVerifierResponse finVerifier = new FinVerifierResponse();
		finVerifier.setAttachment(crDTO.getFinVeriAttachment());
		finVerifier.setAttachmentLink(crDTO.getFinVeriAttachmentLink());
		finVerifier.setComment(crDTO.getFinVeriComment());
		finVerifier.setLoginName(crDTO.getFinVerifiedBy());
		finVerifier.setName(getUserFullName(crDTO.getFinVerifiedBy()));
		finVerifier.setNoDocReason(crDTO.getFinVeriNoDocReason());
		finVerifier.setStatus(crDTO.getFinVerifiedStatus());
		finVerifier.setVerifiedDate(crDTO.getFinVerifiedDate());
		response.setFinVerifier(finVerifier);

		FinApproverResponse finApprover = new FinApproverResponse();
		finApprover.setApprovedDate(crDTO.getFinApprDate());
		finApprover.setAttachment(crDTO.getFunVeriAttachment());
		finApprover.setAttachmentLink(crDTO.getFunVeriAttachmentLink());
		finApprover.setComment(crDTO.getFinApprComment());
		finApprover.setLoginName(crDTO.getFinApprover());
		finApprover.setName(getUserFullName(crDTO.getFinApprover()));
		finApprover.setNoDocReason(crDTO.getFunVeriNoDocReason());
		finApprover.setStatus(crDTO.getFinApprStatus());
		response.setFinApprover(finApprover);

		CfoApproverResponse cfoApprover = new CfoApproverResponse();
		cfoApprover.setApprovedDate(crDTO.getCfoApprDate());
		cfoApprover.setComment(crDTO.getCfoApprComment());
		cfoApprover.setLoginName(crDTO.getCfoApprover());
		cfoApprover.setName(getUserFullName(crDTO.getCfoApprover()));
		cfoApprover.setStatus(crDTO.getCfoAppStatus());
		response.setCfoApprover(cfoApprover);

		CeoApproverResponse ceoApprover = new CeoApproverResponse();
		ceoApprover.setApprovedDate(crDTO.getCeoApprDate());
		ceoApprover.setComment(crDTO.getCeoApprComment());
		ceoApprover.setLoginName(crDTO.getCeoApprover());
		ceoApprover.setName(getUserFullName(crDTO.getCeoApprover()));
		ceoApprover.setStatus(crDTO.getCeoAppStatus());
		response.setCeoApprover(ceoApprover);

		response.setProcessorName(getUserFullName(crDTO.getProcessedBy()));
		response.setProcessorLoginName(crDTO.getProcessedBy());
		response.setPaymentProcessorLoginName(crDTO.getProcessedBy2());
		response.setPaymentProcessorName(getUserFullName(crDTO.getProcessedBy2()));
		response.setProcessDate(crDTO.getProcessDate());

		response.setProcessStatus(crDTO.getProcessStatus());
		response.setFormStatus(crDTO.getFormStatus());
		response.setHoldReason(crDTO.getHoldReason());
		return response;

	}

	@Override
	public CrRequesterListResponse getCrRequester() throws InsightApplicationException {

		CrRequesterListResponse response = new CrRequesterListResponse();
		List<CrRequesterResponse> crRequesterList = new ArrayList<CrRequesterResponse>();
		List<CrRequesterDTO> crRequesterDTOList = invoiceSettlementMapper.getCrRequester();

		for (CrRequesterDTO dto : crRequesterDTOList) {
			CrRequesterResponse rspObj = new CrRequesterResponse();
			/*
			 * rspObj.setFirstName(dto.getStaffNameFirst());
			 * rspObj.setLastName(dto.getStaffNameLast());
			 * rspObj.setNickName(dto.getStaffNickName());
			 */
			rspObj.setLoginName(dto.getLoginName());
			/*
			 * rspObj.setDepartmentName(dto.getDeptName());
			 * rspObj.setDepartmentShortName(dto.getDepartment());
			 * rspObj.setCompanyName(dto.getCoName());
			 */
			rspObj.setCurrency(dto.getCurrency());
			/*
			 * rspObj.setOfficeLocation(dto.getOfficeLocation());
			 * rspObj.setTitleName(dto.getTitleName());
			 * rspObj.setTitleShortName(dto.getTitle());
			 */
			rspObj.setEnglishName(
					dto.getStaffNameLast() + " " + dto.getStaffNameFirst() + " " + dto.getStaffNickName());
			crRequesterList.add(rspObj);
		}
		response.setRequester(crRequesterList);
		return response;

	}

	@Override
	public CrCheckInvoiceResponse crCheckInvoice(Integer vendorId, String invoiceNumber)
			throws InsightApplicationException {

		CrCheckInvoiceResponse response = new CrCheckInvoiceResponse();

		Integer count = invoiceSettlementMapper.crCheckInvoice(vendorId, invoiceNumber);
		Boolean found = null;
		if (count != null && count > 0) {
			found = true;
		} else {
			found = false;
		}
		response.setFound(found);
		return response;

	}

	@Override
	public CrVerifierInfoListResponse getCrVerifierInfo(String type) throws InsightApplicationException {

		CrVerifierInfoListResponse response = new CrVerifierInfoListResponse();

		List<CrVerifierInfoResponse> verifier = new ArrayList<CrVerifierInfoResponse>();
		List<CrRequesterDTO> verifierDTOList = invoiceSettlementMapper.getCrVerifierInfo(type);
		for (CrRequesterDTO dto : verifierDTOList) {
			CrVerifierInfoResponse obj = new CrVerifierInfoResponse();
			obj.setLastName(dto.getStaffNameLast());
			obj.setFirstName(dto.getStaffNameFirst());
			obj.setLoginName(dto.getLoginName());
			obj.setNickName(dto.getStaffNickName());
			verifier.add(obj);
		}
		response.setVerifier(verifier);
		return response;

	}

	@Override
	public CrApproverInfoListResponse getCrApproverInfo(String groupId, Double approveAmount, String currency)
			throws InsightApplicationException {

		CrApproverInfoListResponse response = new CrApproverInfoListResponse();

		List<CrApproverInfoResponse> approvers = new ArrayList<CrApproverInfoResponse>();
		// 2 - get USD rate
		Double rate = InvSettlementUtil.bigdecimalNullToZero(invoiceSettlementMapper.getRateByCurrency(currency))
				.doubleValue();
		// 3 - calculate the tol in USD
		Double tolUsd = InvSettlementUtil.doubleNullToZero(approveAmount) * rate;

		List<CrApproverDTO> approverDTOList = invoiceSettlementMapper.getCrApproverInfo(groupId, tolUsd);
		for (CrApproverDTO dto : approverDTOList) {
			CrApproverInfoResponse obj = new CrApproverInfoResponse();
			obj.setBudgetFrom(dto.getBudgetFrm());
			obj.setBudgetTo(dto.getBudgetTo());
			obj.setFirstName(dto.getStaffNameFirst());
			obj.setLastName(dto.getStaffNameLast());
			obj.setLoginName(dto.getLoginName());
			obj.setNickName(dto.getStaffNickName());
			approvers.add(obj);
		}
		response.setApprovers(approvers);
		return response;

	}

	@Override
	public CrProcessorInfoListResponse getCrProcessorInfo(String groupId) throws InsightApplicationException {

		CrProcessorInfoListResponse response = new CrProcessorInfoListResponse();

		List<CrProcessorInfoResponse> processors = new ArrayList<CrProcessorInfoResponse>();
		List<CrRequesterDTO> processorsDTOList = invoiceSettlementMapper.getCrProcessorInfo(groupId);
		for (CrRequesterDTO dto : processorsDTOList) {
			CrProcessorInfoResponse obj = new CrProcessorInfoResponse();
			obj.setLastName(dto.getStaffNameLast());
			obj.setFirstName(dto.getStaffNameFirst());
			obj.setLoginName(dto.getLoginName());
			obj.setNickName(dto.getStaffNickName());
			processors.add(obj);
		}
		response.setProcessors(processors);
		return response;

	}

	@Override
	public void undoCrPreprocess(Integer crId) throws InsightApplicationException {

		invoiceSettlementMapper.undoCrPreprocess(crId);

	}

	@Override
	public void updateCrPreprocess(List<Integer> crIdList) throws InsightApplicationException {

		invoiceSettlementMapper.updateCrPreprocess(crIdList);

	}

	@Override
	public CrDefaultApproverListResponse getCrDefaultApprover() throws InsightApplicationException {

		CrDefaultApproverListResponse response = new CrDefaultApproverListResponse();

		List<CrDefaultCeoApproverResponse> ceo = new ArrayList<CrDefaultCeoApproverResponse>();
		List<CrDefaultCfoApproverResponse> cfo = new ArrayList<CrDefaultCfoApproverResponse>();

		List<String> ceoLoginNameList = invoiceSettlementMapper.getLoginName("PRCFO");

		for (String dto : ceoLoginNameList) {
			CrDefaultCeoApproverResponse obj = new CrDefaultCeoApproverResponse();

			obj.setDefaultCeoLogin(dto);
			obj.setDefaultCeoName(getUserFullName(dto));
			ceo.add(obj);
		}
		response.setCeo(ceo);
		List<String> cfoLoginNameList = invoiceSettlementMapper.getLoginName("PRCA");
		for (String dto : cfoLoginNameList) {
			CrDefaultCfoApproverResponse obj = new CrDefaultCfoApproverResponse();

			obj.setDefaultCfoLogin(dto);
			obj.setDefaultCfoName(getUserFullName(dto));
			cfo.add(obj);
		}
		response.setCfo(cfo);
		return response;

	}

	@Override
	public CrPaymentReferenceListResponse getCrPaymentReference(Integer crId) throws InsightApplicationException {

		CrPaymentReferenceListResponse response = new CrPaymentReferenceListResponse();

		voucherResponse voucher = new voucherResponse();
		CrPaymentResponse payment = new CrPaymentResponse();

		CrPaymentReferenceDTO dto = invoiceSettlementMapper.getCrPaymentReference(crId);
		response.setCrId(crId);
		response.setCompany(dto.getCoName());
		response.setRequester(getUserFullName(dto.getRequester()));
		response.setPayee(dto.getPayee());
		response.setVendor(dto.getVendor());

		voucher.setProcessDate(dto.getVoucherProc());
		voucher.setProcessLog(dto.getVoucherProcLog());
		voucher.setProcessor(getUserFullName(dto.getVoucherProcBy()));
		voucher.setReference(dto.getVoucherReference());
		response.setVoucher(voucher);
		payment.setDeliverer(getUserFullName(dto.getChqDeliverBy()));
		payment.setDeliveryDate(dto.getChqDelivery());
		payment.setDeliveryLog(dto.getChqDeliveryLog());
		payment.setReference(dto.getPmtReference());
		response.setPayment(payment);
		return response;

	}

	@Override
	public CrRegionCodeListResponse getCrRegionCodes() throws InsightApplicationException {

		CrRegionCodeListResponse response = new CrRegionCodeListResponse();

		List<CrRegionCodeResponse> regionCodes = new ArrayList<CrRegionCodeResponse>();
		List<String> codes = invoiceSettlementMapper.getCrRegionCodes();
		for (String regionCode : codes) {
			CrRegionCodeResponse obj = new CrRegionCodeResponse();
			obj.setRegionCode(regionCode);
			regionCodes.add(obj);
		}
		response.setRegionCodes(regionCodes);
		return response;

	}

	@Override
	public CrBatchPaymentListResponse batchUpdatePayment(String type, List<CrBatchPaymentDTO> dtoList, String username)
			throws InsightApplicationException {

		CrBatchPaymentListResponse response = new CrBatchPaymentListResponse();

		List<CrBatchPaymentResponse> paymentRefResult = new ArrayList<CrBatchPaymentResponse>();
		String errorMessage = "";

		for (CrBatchPaymentDTO dto : dtoList) {
			Integer crId = dto.getCrID();
			ViewPaymentRequisitionDTO paymentRef = invoiceSettlementMapper.viewCrDetail(crId);
			// validation
			if (paymentRef == null) {
				errorMessage += "Invalid CR number!";
			} else {
				DateFormat df = new SimpleDateFormat("yyyy-mm-dd HH:mm:ss");

				String procdate = df.format(dto.getProcessDate());
				LOGGER.debug("procdate: " + procdate);
				if (!procdate.substring(4, 5).equals("-") || !procdate.substring(7, 8).equals("-")) {
					errorMessage += "Date format is not yyyy-mm-dd!";
				} else if (!paymentRef.getFormStatus().equals("R")) {
					errorMessage += crId + " : CR is not pre-processed status!";
				} else if (type.equals("Voucher") && !paymentRef.getProcessedBy().equals(username)) {
					errorMessage += crId + " : You are not the processor of this record!";

				} else if (type.equals("Payment") && !paymentRef.getProcessedBy2().equals(username)) {
					errorMessage += crId + " : You are not the payment processor of this record!";

				} else if (type.equals("Voucher") && (!paymentRef.getVoucherProc().toString().equals("0000-00-00")
						|| !paymentRef.getVoucherReference().equals("") || !paymentRef.getVoucherProcBy().equals(""))) {
					errorMessage += crId + " : Voucher details already exist!";

				} else if (type.equals("Payment") && (!paymentRef.getChqDelivery().toString().equals("0000-00-00")
						|| !paymentRef.getPmtReference().equals("") || !paymentRef.getChqDeliverBy().equals(""))) {
					errorMessage += crId + " : Payment details already exist!";

				}
				// update tblCR_PaymentBatch
				Map<String, Object> insertBatchPaymentMapper = new HashMap<String, Object>();
				insertBatchPaymentMapper.put("crId", crId);
				insertBatchPaymentMapper.put("uploadType", type);
				insertBatchPaymentMapper.put("procdate", dto.getProcessDate());
				insertBatchPaymentMapper.put("ref", dto.getProdessDetail());
				insertBatchPaymentMapper.put("username", username);

				invoiceSettlementMapper.insertBatchPayment(insertBatchPaymentMapper);
				// Update tblChqReq
				Map<String, Object> updateBatchPaymentMapper = new HashMap<String, Object>();
				updateBatchPaymentMapper.put("crId", crId);
				updateBatchPaymentMapper.put("type", type);
				updateBatchPaymentMapper.put("procdate", dto.getProcessDate());
				updateBatchPaymentMapper.put("ref", dto.getProdessDetail());
				updateBatchPaymentMapper.put("username", username);

				invoiceSettlementMapper.updateBatchPayment(updateBatchPaymentMapper);

				// send email function
				String emailType = "processed";
				CrRequesterEmailDTO requesterEmail = invoiceSettlementMapper.getCrRequesterEmail(crId);
				String formType = requesterEmail.getType();
				String recipient = requesterEmail.getEmail();
				UserDTO emailDto = null;
				emailDto = invoiceSettlementMapper.getUserFullName(username);
				String headers = invoiceSettlementMapper.findRecipientEmailsByLoginName(username).get(0);
				String nickName = emailDto.getStaffNickname();
				String fromTitle = null;
				if (nickName != null && !nickName.equals("")) {
					fromTitle = nickName + " " + emailDto.getStaffNameLast();
				} else {
					fromTitle = emailDto.getStaffNameLast() + " " + emailDto.getStaffNameFirst();
				}
				String subject = "Your Payment Requisition : " + requesterEmail.getCrRefNo() + " is " + emailType;
				String message = "This is to notify you that your payment requisition is " + emailType
						+ System.getProperty("line.separator") + "Reference number : " + requesterEmail.getCrRefNo()
						+ System.getProperty("line.separator");
				String serverPath = "";
				if (formType.equals("Cost_R")) {
					message += serverPath + "/eForm/Finance/CR/CostR_Details.php?ID=" + crId + "&Act=view";
				} else {
					if (formType.equals("Cost")) {
						message += serverPath + "/eForm/Finance/CR/Cost_ShowRec.php?ID=";
					} else {
						message += serverPath + "/eForm/Finance/CR/ShowRec.php?ID=";
					}
					message += crId;
					if (emailType.equals("processed")) {
						message += "&Action=proc";
					} else if (emailType.equals("denied")) {
						message += "&Action=den";
					} else if (emailType.equals("cancelled")) {
						message += "&Action=can";
					}
				}
				message += "************************************************************"
						+ System.getProperty("line.separator") + "Please Note: If clicking on the URL does not work, "
						+ System.getProperty("line.separator")
						+ "please copy and paste the entire URL in your browser window"
						+ System.getProperty("line.separator")
						+ "************************************************************"
						+ System.getProperty("line.separator");
				EmailContent reqEmail = new EmailContent();
				reqEmail.setContent(message);
				reqEmail.setFromEmail(headers);
				reqEmail.setSubject(subject);
				reqEmail.setToEmail(recipient);
				try {
					sendEmail.send(fromTitle, reqEmail);
					ViewPaymentRequisitionDTO procRecord = invoiceSettlementMapper.viewCrDetail(crId);

					if (!df.format(procRecord.getVoucherProc()).equals("0000-00-00")
							&& !procRecord.getVoucherReference().equals("") && !procRecord.getVoucherProcBy().equals("")
							&& !df.format(procRecord.getChqDelivery()).equals("0000-00-00")
							&& !procRecord.getPmtReference().equals("") && !procRecord.getChqDeliverBy().equals("")) {
						invoiceSettlementMapper.updateCrProcess(crId);
						// Update tblPtnrPaymentLog as well if Type=Cost_R
						if (procRecord.getType().equals("Cost_R")) {
							List<CrRcostDetailDTO> rcostDetailDtoList = invoiceSettlementMapper.getCrRcostDetail(crId);
							for (CrRcostDetailDTO rcostDto : rcostDetailDtoList) {
								Double payment = InvSettlementUtil.doubleNullToZero(
										invoiceSettlementMapper.getCrRcostPayment(rcostDto.getPtnrPayLogID()));
								payment += InvSettlementUtil.doubleNullToZero(rcostDto.getAmount());
								// update tblPtnrPaymentLog
								Map<String, Object> updateRcostPaymentMapper = new HashMap<String, Object>();
								updateRcostPaymentMapper.put("payment", payment);
								updateRcostPaymentMapper.put("payAll", rcostDto.getPayAll());
								updateRcostPaymentMapper.put("id", rcostDto.getPtnrPayLogID());

								invoiceSettlementMapper.updateCrRcostPayment(updateRcostPaymentMapper);

							}
						}
					}
				} catch (Exception e) {
					LOGGER.error("error: ", e);
				}

			}
			CrBatchPaymentResponse obj = new CrBatchPaymentResponse();
			obj.setCrId(crId);
			obj.setProcessDate(dto.getProcessDate());
			obj.setReference(dto.getProdessDetail());
			obj.setRemark(errorMessage);
			paymentRefResult.add(obj);

		}
		response.setPaymentRefResult(paymentRefResult);
		return response;

	}

	@Override
	public void savePurchaseDetails(Integer crId, String roleUser, String coEntity, List<PurchaseDetailDTO> dtoList)
			throws InsightApplicationException {
		if (roleUser.equals("Verifier")) {
			// If user = "Verifier", verify the uploaded data and UPDATE
			// tblChqReq_Details
			for (PurchaseDetailDTO dto : dtoList) {
				PurchaseDetailDTO purchaseDetailDTO = invoiceSettlementMapper.getCrPurchaseDetail(dto.getId());
				if (!purchaseDetailDTO.getChqReqId().equals(crId)) {
					throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
							messageSource.getMessage("IS.CR.E3501", null, null));
				} else {
					Integer mappingRec = invoiceSettlementMapper.getCrChargeMappingRec(coEntity, dto.getChargeId());
					if (mappingRec >= 1) {
						Integer regionCodeRec = invoiceSettlementMapper.getCrRegionCodeRec(dto.getRegionCode());
						if (regionCodeRec >= 1) {
							if (dto.getChargeId().equals(12) || dto.getChargeId().equals(85)) {
								if (dto.getSalesId().equals(0) || dto.getSalesId() == null) {
									throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
											messageSource.getMessage("IS.CR.E3502", null, null));
								} else {
									if (invoiceSettlementMapper.getCrSaleId(dto.getSalesId()) == null) {
										throw new InsightApplicationException(
												InsightApplicationException.CUSTOM_EXCEPTION,
												messageSource.getMessage("IS.CR.E3503", null, null));
									}
								}
							} else {
								if (dto.getSalesId() > 0) {
									throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
											messageSource.getMessage("IS.CR.E3504", null, null));
								}
							}
							String chargeDesc = dto.getChargeDesc().replaceAll("\'", "'");
							Map<String, Object> updatePurchaseDetailMapper = new HashMap<String, Object>();
							updatePurchaseDetailMapper.put("chargeId", dto.getChargeId());
							updatePurchaseDetailMapper.put("regionCode", dto.getRegionCode());
							updatePurchaseDetailMapper.put("id", dto.getId());
							updatePurchaseDetailMapper.put("salesId", dto.getSalesId());
							updatePurchaseDetailMapper.put("chargeDesc", chargeDesc);

							invoiceSettlementMapper.updatePurchaseDetail(updatePurchaseDetailMapper);
						} else {
							throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
									messageSource.getMessage("IS.CR.E3505", null, null));
						}
					} else {
						throw new InsightApplicationException(InsightApplicationException.CUSTOM_EXCEPTION,
								messageSource.getMessage("IS.CR.E3506", null, null));
					}
				}
			}

		} else if (roleUser.equals("Purchase")) {
			// If user = "Purchase, DELETE existing data from tblChqReq_Details,
			// INSERT the uploaded data
			for (PurchaseDetailDTO dto : dtoList) {
				invoiceSettlementMapper.deleteCrPurchaseDetail(crId);
				Integer regionCodeRec = invoiceSettlementMapper.getCrRegionCodeRec(dto.getRegionCode());
				if (regionCodeRec >= 1) {
					String chargeDesc = dto.getChargeDesc();
					Map<String, Object> insertPurchaseDetailMapper = new HashMap<String, Object>();
					insertPurchaseDetailMapper.put("chqReqId", crId);
					insertPurchaseDetailMapper.put("regionCode", dto.getRegionCode());
					insertPurchaseDetailMapper.put("amount", dto.getAmount());
					insertPurchaseDetailMapper.put("chargeDesc", chargeDesc);

					invoiceSettlementMapper.insertCrPurchaseDetail(insertPurchaseDetailMapper);
				}
			}
		}
	}

	@Override
	public void savePaymentReference(SavePaymentReferenceRequest req) throws InsightApplicationException {
		Integer crId = req.getCrId();
		ViewPaymentRequisitionDTO crDto = invoiceSettlementMapper.getCrVoucherChq(crId);
		String prevVoucherProcLog = crDto.getVoucherProcLog();
		Date prevVoucherProc = crDto.getVoucherProc();
		String prevChqDeliveryLog = crDto.getChqDeliveryLog();
		Date prevChqDelivery = crDto.getChqDelivery();
		String prevVoucherProcBy = crDto.getVoucherProcBy();
		String voucherProcBy = req.getVoucher().getProcessor();
		String prevChqDeliverBy = crDto.getChqDeliverBy();
		String chqDeliverBy = req.getPayment().getDeliverer();
		String tmpVoucherProcLog = "";
		String tmpChqDeliveryLog = "";

		if (prevVoucherProcBy != null && !prevVoucherProcBy.equals("") && voucherProcBy != null
				&& !voucherProcBy.equals("") && !voucherProcBy.equals(prevVoucherProcBy)) {
			tmpVoucherProcLog = prevVoucherProcLog + System.getProperty("line.separator")
					+ "Payment voucher processed by " + prevVoucherProcBy + " on " + prevVoucherProc;
		} else {
			tmpVoucherProcLog = prevVoucherProcLog;
		}
		if (prevChqDeliverBy != null && !prevChqDeliverBy.equals("") && chqDeliverBy != null && !chqDeliverBy.equals("")
				&& !chqDeliverBy.equals(prevChqDeliverBy)) {
			tmpChqDeliveryLog = prevChqDeliveryLog + System.getProperty("line.separator") + "Cheque delivered by "
					+ prevChqDeliverBy + " on " + prevChqDelivery;

		} else {
			tmpChqDeliveryLog = prevChqDeliveryLog;
		}
		Map<String, Object> updateCrPaymentReferenceMapper = new HashMap<String, Object>();
		updateCrPaymentReferenceMapper.put("crId", crId);
		updateCrPaymentReferenceMapper.put("voucherProcBy", voucherProcBy);
		updateCrPaymentReferenceMapper.put("chqDeliverBy", chqDeliverBy);
		updateCrPaymentReferenceMapper.put("voucherProc", req.getVoucher().getProcessDate());

		updateCrPaymentReferenceMapper.put("chqDelivery", req.getPayment().getDeliveryDate());
		updateCrPaymentReferenceMapper.put("voucherProcLog", tmpVoucherProcLog);
		updateCrPaymentReferenceMapper.put("chqDeliveryLog", tmpChqDeliveryLog);
		updateCrPaymentReferenceMapper.put("pmtReference", req.getPayment().getReference());
		updateCrPaymentReferenceMapper.put("voucherReference", req.getVoucher().getReference());
		invoiceSettlementMapper.updateCrPaymentReference(updateCrPaymentReferenceMapper);

	}

	@Override
	public void changeFinancialVerifier(Integer crId, String finVerifier) throws InsightApplicationException {
		// Update tblChqReq, set FinVerifiedBy to new Financial Verifier
		Map<String, Object> updateCrFinVerifierMapper = new HashMap<String, Object>();
		updateCrFinVerifierMapper.put("crId", crId);
		updateCrFinVerifierMapper.put("finVerifier", finVerifier);
		invoiceSettlementMapper.updateCrFinVerifier(updateCrFinVerifierMapper);
		// Retrieve data from DB, prepare for send email
		ViewPaymentRequisitionDTO emailDetail = invoiceSettlementMapper.getFinVeifierInfo(crId);
		String requester = emailDetail.getRequester();
		String crRef = emailDetail.getCrRefNo();
		String formType = emailDetail.getType();
		String offset = emailDetail.getOffset();
		Integer noOfApprover = emailDetail.getNoOfApprover();
		String approver1 = emailDetail.getApprover1();
		String approver2 = emailDetail.getApprover2();
		String approver3 = emailDetail.getApprover3();
		Date reqDate = emailDetail.getReqDate();
		String finVerifiedBy = emailDetail.getFinVerifiedBy();
		String verifier = emailDetail.getVerifiedBy();
		String ceoApprover = emailDetail.getCeoApprover().trim();
		String ccy = "";
		if (emailDetail.getCcy() == null || emailDetail.getCcy().equals("")) {
			ccy = invoiceSettlementMapper.getCrCcy(requester);
		} else {
			ccy = emailDetail.getCcy();
		}
		String purchaseId = emailDetail.getPurchaseType();
		String purchaseType = emailDetail.getAcName();
		Double chqAmt = InvSettlementUtil.doubleNullToZero(emailDetail.getChqAmt());
		String description = emailDetail.getDescription();
		String vendor = emailDetail.getVendorName();
		String payee = emailDetail.getPayee();
		Date dueDate = emailDetail.getDueDate();
		String circuitInfo = emailDetail.getCircuitInfo();
		String finApprover = emailDetail.getFinApprover();
		String processor = emailDetail.getProcessedBy();
		String processor2 = emailDetail.getProcessedBy2();
		String serverPath = "";
		// EmailToVeri()
		UserDTO dto = new UserDTO();
		dto = invoiceSettlementMapper.getUserFullName(requester);
		String headers = invoiceSettlementMapper.findRecipientEmailsByLoginName(requester).get(0);
		String nickName = dto.getStaffNickname();
		String fromTitle = "";
		if (nickName != null && !nickName.equals("")) {
			fromTitle = nickName + " " + dto.getStaffNameLast();
		} else {
			fromTitle = dto.getStaffNameLast() + " " + dto.getStaffNameFirst();
		}

		UserDTO veriDto = new UserDTO();
		veriDto = invoiceSettlementMapper.getUserFullName(finVerifiedBy);
		String recipient = invoiceSettlementMapper.findRecipientEmailsByLoginName(finVerifiedBy).get(0);
		String subject = "";
		String message = "";
		if (emailDetail.getUrgentReason() != null && !emailDetail.getUrgentReason().equals("")) {
			subject += "*** URGENT CASE *** ";
			message += "********************" + System.getProperty("line.separator") + "Urgent Case !!!!!!!"
					+ System.getProperty("line.separator") + "********************"
					+ System.getProperty("line.separator");
		}
		subject += "Payment Requisition : " + crRef + " is waiting for your verification (Financial)";
		message += "This is the email application from " + headers + " who is waiting for your (Financial) verification"
				+ System.getProperty("line.separator") + "Reference number : " + crRef
				+ System.getProperty("line.separator") + "Request Date : " + reqDate.toString()
				+ System.getProperty("line.separator") + "Requester : " + fromTitle
				+ System.getProperty("line.separator") + "Type : " + formType;
		if (formType.equals("Cost") || formType.equals("Cost_R") || formType.equals("General")) {
			message += "(" + purchaseType + ")";

		} else if (formType.equals("Capex")) {
			String name = invoiceSettlementMapper.getCrName(purchaseId);
			message += "(" + name + ")";
		}
		message += System.getProperty("line.separator") + "Amount : " + ccy + " " + chqAmt
				+ System.getProperty("line.separator") + "Payment Description : " + description
				+ System.getProperty("line.separator");
		if (circuitInfo.equals("Y")) {
			List<CrDetailDTO> crDetailList = invoiceSettlementMapper.getCrDetail(crId);
			if (crDetailList.size() > 0) {
				message += "\nDestails: " + System.getProperty("line.separator") + "============"
						+ System.getProperty("line.separator");
			}
			String circuitName = null;
			for (CrDetailDTO detailDto : crDetailList) {
				if (detailDto.getCustomer().equals("CA_USE")) {
					circuitName = invoiceSettlementMapper.getIntUseDescription(detailDto.getCircuitId());
				} else {
					SaleDetailDTO saleDto = invoiceSettlementMapper.getSaleInfo(detailDto.getCircuitId());
					if (saleDto.getSiteserial() != null && saleDto.getServiceid() != null
							&& !saleDto.getServiceid().equals("") && saleDto.getServiceserial() != null) {
						Integer padsite = 4;
						Integer padsrv = 2;
						String srvId = detailDto.getCustomer();
						String strNo = saleDto.getSiteserial().toString();
						String serialNo = strNo;
						for (int z = strNo.length(); z < padsite; z++) {
							serialNo = "0" + serialNo;
						}
						srvId += "." + serialNo + "." + saleDto.getServiceid();
						strNo = saleDto.getServiceserial().toString();
						serialNo = strNo;
						for (int z = strNo.length(); z < padsrv; z++) {
							serialNo = "0" + serialNo;
						}
						srvId += "." + serialNo;
						circuitName = srvId;
					} else {
						circuitName = detailDto.getCustomer() + "-" + detailDto.getCircuitId() + "-"
								+ detailDto.getCircuitPrefix();
					}

				}
				message += "Customer: " + detailDto.getCustomerName() + " : " + circuitName
						+ System.getProperty("line.separator") + "Charge: " + ccy + " " + detailDto.getAmount()
						+ System.getProperty("line.separator");
			}
		}
		message += "Vendor : " + vendor + System.getProperty("line.separator");
		if (payee != null && !payee.equals("")) {
			message += "Payee : " + payee + System.getProperty("line.separator");

		}
		message += "Payment Due Date : " + dueDate + System.getProperty("line.separator");
		String veriComments = emailDetail.getVeri_Comments();
		String veriComments2 = emailDetail.getVeri_Comments2();
		String veriComments3 = emailDetail.getVeri_Comments3();
		String appr1Comments = emailDetail.getAppr1_Comments();
		String appr2Comments = emailDetail.getAppr2_Comments();
		String appr3Comments = emailDetail.getAppr3_Comments();
		String finVeriComments = emailDetail.getFinVeri_Comments();
		String finApprComments = emailDetail.getFinAppr_Comments();
		if (veriComments != null && !veriComments.equals("")) {
			message += "Comments from verifier 1: " + veriComments + System.getProperty("line.separator");
		}
		if (veriComments2 != null && !veriComments2.equals("")) {
			message += "Comments from verifier 2: " + veriComments2 + System.getProperty("line.separator");
		}
		if (veriComments3 != null && !veriComments3.equals("")) {
			message += "Comments from verifier 3: " + veriComments3 + System.getProperty("line.separator");
		}
		if (finVeriComments != null && !finVeriComments.equals("")) {
			message += "Comments from financial verifier : " + finVeriComments + System.getProperty("line.separator");
		}
		if (appr1Comments != null && !appr1Comments.equals("")) {
			message += "Comments from approver 1: " + appr1Comments + System.getProperty("line.separator");
		}
		if (appr2Comments != null && !appr2Comments.equals("")) {
			message += "Comments from approver 2: " + appr2Comments + System.getProperty("line.separator");
		}
		if (appr3Comments != null && !appr3Comments.equals("")) {
			message += "Comments from approver 3: " + appr3Comments + System.getProperty("line.separator");
		}
		if (finApprComments != null && !finApprComments.equals("")) {
			message += "Comments from financial approver : " + finApprComments + System.getProperty("line.separator");
		}
		message += "************************************************************" + System.getProperty("line.separator")
				+ "Please Note: If clicking on the URL does not work, " + System.getProperty("line.separator")
				+ "please copy and paste the entire URL in your browser window" + System.getProperty("line.separator")
				+ "************************************************************" + System.getProperty("line.separator");
		if (formType.equals("Cost")) {
			message += serverPath + "/eForm/Finance/CR/Cost_ShowSubmit.php?FinVeri=1&ID=";
		} else if (formType.equals("Cost_R")) {
			message += serverPath + "/eForm/Finance/CR/CostR_ShowSubmit.php?FinVeri=1&Act=view&New=1&ID=";
		} else {
			message += serverPath + "/eForm/Finance/CR/ShowSubmit.php?FinVeri=1&ID=";
		}
		message += crId + "&Action=new&Frm=Outlook" + System.getProperty("line.separator");
		EmailContent costrEmail = new EmailContent();
		costrEmail.setContent(message);
		costrEmail.setFromEmail(headers);
		costrEmail.setSubject(subject);
		costrEmail.setToEmail(recipient);
		sendEmail.send(fromTitle, costrEmail);

	}

	@Override
	public CrDenyResponse denyPaymentRequisition(Integer crId, String comment, String username)
			throws InsightApplicationException {

		// get data from tblChqReq
		ViewPaymentRequisitionDTO crInfo = invoiceSettlementMapper.getFinVeifierInfo(crId);
		String formStatus = crInfo.getFormStatus();
		String requester = crInfo.getRequester();
		String crRef = crInfo.getCrRefNo();
		String formType = crInfo.getType();
		String serverPath = "";
		String holdReason = crInfo.getHoldReason();
		Date reqDate = crInfo.getReqDate();
		String finVerifiedBy = crInfo.getFinVerifiedBy();
		String finApprover = crInfo.getFinApprover();
		String ceoApprover = crInfo.getCeoApprover();

		String verifiedBy = crInfo.getVerifiedBy();
		String verifiedStatus = crInfo.getVerifiedStatus();

		String verifiedBy2 = crInfo.getVerifiedBy2();
		String verifiedStatus2 = crInfo.getVerifiedStatus2();

		String verifiedBy3 = crInfo.getVerifiedBy3();
		String verifiedStatus3 = crInfo.getVerifiedStatus3();
		String veriComments = crInfo.getVeri_Comments();
		String veriComments2 = crInfo.getVeri_Comments2();
		String veriComments3 = crInfo.getVeri_Comments3();
		String appr1Comments = crInfo.getAppr1_Comments();
		String appr2Comments = crInfo.getAppr2_Comments();
		String appr3Comments = crInfo.getAppr3_Comments();
		String finVeriComments = crInfo.getFinVeri_Comments();
		String finApprComments = crInfo.getFinAppr_Comments();
		String ccy = "";
		if (crInfo.getCcy() == null || crInfo.getCcy().equals("")) {
			ccy = invoiceSettlementMapper.getCrCcy(requester);
		} else {
			ccy = crInfo.getCcy();
		}
		String purchaseId = crInfo.getPurchaseType();
		String purchaseType = crInfo.getAcName();
		String description = crInfo.getDescription();
		String vendor = crInfo.getVendorName();
		String payee = crInfo.getPayee();
		Date dueDate = crInfo.getDueDate();
		String circuitInfo = crInfo.getCircuitInfo();
		String offset = crInfo.getOffset();
		Integer noOfApprover = crInfo.getNoOfApprover();
		String approver1 = crInfo.getApprover1();
		String approver2 = crInfo.getApprover2();
		String approver3 = crInfo.getApprover3();
		String cfoApprover = crInfo.getCeoApprover().trim();
		Double chqAmt = InvSettlementUtil.doubleNullToZero(crInfo.getChqAmt());

		String processor = crInfo.getProcessedBy();
		String processor2 = crInfo.getProcessedBy_2();
		UserDTO dto = new UserDTO();
		dto = invoiceSettlementMapper.getUserFullName(username);
		String headers = invoiceSettlementMapper.findRecipientEmailsByLoginName(username).get(0);
		String nickName = dto.getStaffNickname();
		String fromTitle = null;
		if (nickName != null && !nickName.equals("")) {
			fromTitle = nickName + " " + dto.getStaffNameLast();
		} else {
			fromTitle = dto.getStaffNameLast() + " " + dto.getStaffNameFirst();
		}

		String recipient = invoiceSettlementMapper.findRecipientEmailsByLoginName(requester).get(0);
		CrDenyResponse response = new CrDenyResponse();
		// Deny in Verify State

		// update tblChqReq
		if (formStatus.equals("V") || formStatus.equals("VF")) {
			String updateVerifyState = "";
			if (formStatus.equals("VF")) {
				updateVerifyState = "FinVeri_Comments=#{comment},FinVerifiedStatus='D', FinVerifiedBy=#{username},FinVerifiedDate=";
			} else {
				if (username.equals(verifiedBy)) {
					updateVerifyState = "Veri_Comments=#{comment}, VerifiedStatus='D', VerifiedBy=#{username}, VerifiedDate=";
				} else if (username.equals(verifiedBy2)) {
					updateVerifyState = "Veri_Comments2=#{comment}, VerifiedStatus2='D', VerifiedBy2=#{username}, VerifiedDate2=";
				} else if (username.equals(verifiedBy3)) {
					updateVerifyState = "Veri_Comments3=#{comment}, VerifiedStatus3='D', VerifiedBy3=#{username}, VerifiedDate3=";
				}
			}
			Map<String, Object> updateVerifyStateMapper = new HashMap<String, Object>();
			updateVerifyStateMapper.put("crId", crId);
			updateVerifyStateMapper.put("updateVerifyState", updateVerifyState);

			updateVerifyStateMapper.put("username", username);
			updateVerifyStateMapper.put("comment", comment);
			if (!updateVerifyState.equals("")) {
				invoiceSettlementMapper.updateVerifyState(updateVerifyStateMapper);
			}
			// send email

			List<String> toList = new ArrayList();
			toList.add(recipient);
			String veriName = "";
			if (formStatus.equals("VF")) {
				UserDTO vfDto = new UserDTO();
				vfDto = invoiceSettlementMapper.getUserFullName(verifiedBy);

				toList.add(invoiceSettlementMapper.findRecipientEmailsByLoginName(verifiedBy).get(0));
				String vfNickName = vfDto.getStaffNickname();
				if (vfNickName != null && !vfNickName.equals("")) {
					veriName = vfNickName + " " + vfDto.getStaffNameLast();
				} else {
					veriName = vfDto.getStaffNameLast() + " " + vfDto.getStaffNameFirst();
				}
			}
			String veriSubject = "Your Payment Requisition Application : " + crRef + " is denied";
			String veriMessage = "To : " + recipient;
			if (formStatus.equals("VF")) {
				veriMessage += System.getProperty("line.separator") + "Copy to : " + veriName
						+ System.getProperty("line.separator");
			} else {
				veriMessage += System.getProperty("line.separator");
			}
			veriMessage += "This is to notify you that your payment requisition application is denied."
					+ System.getProperty("line.separator") + "Reference number : " + crRef
					+ System.getProperty("line.separator");
			if (veriComments != null && !veriComments.equals("")) {
				veriMessage += "Comments from verifier 1: " + veriComments + System.getProperty("line.separator");
			}
			if (veriComments2 != null && !veriComments2.equals("")) {
				veriMessage += "Comments from verifier 2: " + veriComments2 + System.getProperty("line.separator");
			}
			if (veriComments3 != null && !veriComments3.equals("")) {
				veriMessage += "Comments from verifier 3: " + veriComments3 + System.getProperty("line.separator");
			}
			if (finVeriComments != null && !finVeriComments.equals("")) {
				veriMessage += "Comments from financial verifier : " + finVeriComments
						+ System.getProperty("line.separator");
			}
			veriMessage += "************************************************************"
					+ System.getProperty("line.separator") + "Please Note: If clicking on the URL does not work, "
					+ System.getProperty("line.separator")
					+ "please copy and paste the entire URL in your browser window"
					+ System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator");
			if (formType.equals("Cost")) {
				veriMessage += serverPath + "/eForm/Finance/CR/Cost_ShowRec.php?ID=";
			} else if (formType.equals("Cost_R")) {
				veriMessage += serverPath + "/eForm/Finance/CR/CostR_Details.php?Act=view&Veri=1&ID=";
			} else {
				veriMessage += serverPath + "/eForm/Finance/CR/ShowRec.php?ID=";
			}
			veriMessage += crId + "&Action=den";
			EmailContent veriEmail = new EmailContent();
			veriEmail.setContent(veriMessage);
			veriEmail.setFromEmail(headers);
			veriEmail.setSubject(veriSubject);
			veriEmail.setToEmailList(toList);
			;
			try {
				sendEmail.send(fromTitle, veriEmail);
			} catch (Exception e) {
				LOGGER.error("Exception thrown when sending email", e);

				response.setSendEmailResult(false);
			}

		}
		// Deny in Approve State
		// get data from tblChqReq
		if (formStatus.equals("W") || formStatus.equals("WF") || formStatus.equals("WC") || formStatus.equals("WO")) {

			// update tblChqReq
			String updateApproveState = "";
			if (formStatus.equals("WF")) {
				updateApproveState = "FinAppr_Comments=#{comment}, FinApprStatus='D', FinApprDate=";
			} else if (formStatus.equals("WC")) {
				updateApproveState = "CEOAppStatus ='D',CEOAppr_Comments=#{comment},CEOApprDate =";

			} else if (formStatus.equals("WO")) {
				updateApproveState = "CFOAppStatus ='D',CFOAppr_Comments=#{comment},CFOApprDate =";

			} else {
				if (username.equals(approver1)) {
					updateApproveState = "Appr1_Comments=#{comment}, Status1='D', Date1=";

				} else if (username.equals(approver2)) {
					updateApproveState = "Appr2_Comments=#{comment}, Status2='D', Date2=";

				} else if (username.equals(approver3)) {
					updateApproveState = "Appr3_Comments=#{comment}, Status3='D', Date3=";

				}
			}
			Map<String, Object> updateApproveStateMapper = new HashMap<String, Object>();
			updateApproveStateMapper.put("crId", crId);
			updateApproveStateMapper.put("updateApproveState", updateApproveState);

			updateApproveStateMapper.put("username", username);
			updateApproveStateMapper.put("comment", comment);
			if (!updateApproveState.equals("")) {
				invoiceSettlementMapper.updateApproveState(updateApproveStateMapper);
			}
			// send email
			List<String> ccList = new ArrayList();
			String noRecReason = crInfo.getNoRecReason();
			if (noRecReason != null && !noRecReason.equals("")) {
				List<String> lgEmail = invoiceSettlementMapper.getLogisticOffcerEmail();
				for (String cc : lgEmail) {
					ccList.add(cc);
				}
			}
			String veriEmail = invoiceSettlementMapper.findRecipientEmailsByLoginName(verifiedBy).get(0);
			if (veriEmail != null && !veriEmail.equals("")) {
				ccList.add(veriEmail);
			}
			String veriEmail2 = invoiceSettlementMapper.findRecipientEmailsByLoginName(verifiedBy2).get(0);
			if (veriEmail2 != null && !veriEmail2.equals("")) {
				ccList.add(veriEmail2);
			}
			String veriEmail3 = invoiceSettlementMapper.findRecipientEmailsByLoginName(verifiedBy3).get(0);
			if (veriEmail3 != null && !veriEmail3.equals("")) {
				ccList.add(veriEmail3);
			}
			String finVeriEmail = invoiceSettlementMapper.findRecipientEmailsByLoginName(finVerifiedBy).get(0);
			if (finVeriEmail != null && !finVeriEmail.equals("")) {
				ccList.add(finVeriEmail);
			}
			String appr1Email = invoiceSettlementMapper.findRecipientEmailsByLoginName(approver1).get(0);
			if (appr1Email != null && !appr1Email.equals("") && crInfo.getStatus1().equals("A")
					&& !username.equals(approver1)) {
				ccList.add(appr1Email);
			}
			String appr2Email = invoiceSettlementMapper.findRecipientEmailsByLoginName(approver2).get(0);
			if (appr2Email != null && !appr2Email.equals("") && crInfo.getStatus2().equals("A")
					&& !username.equals(approver2)) {
				ccList.add(appr2Email);
			}
			String appr3Email = invoiceSettlementMapper.findRecipientEmailsByLoginName(approver3).get(0);
			if (appr3Email != null && !appr3Email.equals("") && crInfo.getStatus3().equals("A")
					&& !username.equals(approver3)) {
				ccList.add(appr3Email);
			}
			String apprSubject = "Your Payment Requisition : " + crRef + " is denied";
			String apprMessage = "his is to notify you that your payment requisition application is denied by "
					+ fromTitle + System.getProperty("line.separator") + "Reference number : " + crRef
					+ System.getProperty("line.separator");

			if (veriComments != null && !veriComments.equals("")) {
				apprMessage += "Comments from verifier 1: " + veriComments + System.getProperty("line.separator");
			}
			if (veriComments2 != null && !veriComments2.equals("")) {
				apprMessage += "Comments from verifier 2: " + veriComments2 + System.getProperty("line.separator");
			}
			if (veriComments3 != null && !veriComments3.equals("")) {
				apprMessage += "Comments from verifier 3: " + veriComments3 + System.getProperty("line.separator");
			}
			if (finVeriComments != null && !finVeriComments.equals("")) {
				apprMessage += "Comments from financial verifier : " + finVeriComments
						+ System.getProperty("line.separator");
			}
			if (appr1Comments != null && !appr1Comments.equals("")) {
				apprMessage += "Comments from approver 1: " + appr1Comments + System.getProperty("line.separator");
			}
			if (appr2Comments != null && !appr2Comments.equals("")) {
				apprMessage += "Comments from approver 2: " + appr2Comments + System.getProperty("line.separator");
			}
			if (appr3Comments != null && !appr3Comments.equals("")) {
				apprMessage += "Comments from approver 3: " + appr3Comments + System.getProperty("line.separator");
			}
			if (finApprComments != null && !finApprComments.equals("")) {
				apprMessage += "Comments from financial approver : " + finApprComments
						+ System.getProperty("line.separator");
			}
			apprMessage += "************************************************************"
					+ System.getProperty("line.separator") + "Please Note: If clicking on the URL does not work, "
					+ System.getProperty("line.separator")
					+ "please copy and paste the entire URL in your browser window"
					+ System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator");
			if (formType.equals("Cost")) {
				apprMessage += serverPath + "/eForm/Finance/CR/Cost_ShowRec.php?show=1&ID=";
			} else {
				apprMessage += serverPath + "/eForm/Finance/CR/ShowRec.php?show=1&ID=";

			}
			apprMessage += crId + "&Action=den";
			EmailContent apprEmail = new EmailContent();
			apprEmail.setContent(apprMessage);
			apprEmail.setFromEmail(headers);
			apprEmail.setSubject(apprSubject);
			apprEmail.setToEmail(recipient);
			apprEmail.setCcEmailList(ccList);
			try {
				sendEmail.send(fromTitle, apprEmail);
			} catch (Exception e) {
				LOGGER.error("Exception thrown when sending email", e);

				response.setSendEmailResult(false);
			}
		}
		// Deny in Process State
		// update tblChqReq and update Offset table
		if (formStatus.equals("R")) {
			Map<String, Object> updateProcessStateMapper = new HashMap<String, Object>();
			updateProcessStateMapper.put("crId", crId);

			updateProcessStateMapper.put("username", username);
			invoiceSettlementMapper.updateProcessState(updateProcessStateMapper);
			if (offset.equals("Y")) {
				List<CrOffsetDTO> offsetInfoList = invoiceSettlementMapper.getCrOffsetInfo(crId);
				for (CrOffsetDTO offsetDto : offsetInfoList) {
					String type = invoiceSettlementMapper.getCrDebtorType(offsetDto.getDebtorID());
					Map<String, Object> deleteCrInvoiceReceiptMapper = new HashMap<String, Object>();
					deleteCrInvoiceReceiptMapper.put("receiptId", offsetDto.getReceiptID());

					deleteCrInvoiceReceiptMapper.put("type", type);
					invoiceSettlementMapper.deleteCrInvoiceReceipt(deleteCrInvoiceReceiptMapper);
					invoiceSettlementMapper.updateCrOffsetDeny(offsetDto.getId());

				}
			}
			// send email

			String subject = "Your Cheque Requisition : " + crRef + " is denied";
			String message = "This is to notify you that your cheque requisition is denied."
					+ System.getProperty("line.separator") + "Reference number : " + crRef
					+ System.getProperty("line.separator");
			if (formType.equals("Cost_R")) {
				message += serverPath + "/eForm/Finance/CR/Cost_ShowRec.php?ID=";
			} else {
				if (formType.equals("Cost")) {
					message += serverPath + "/eForm/Finance/CR/Cost_ShowRec.php?ID=";
				} else {
					message += serverPath + "/eForm/Finance/CR/ShowRec.php?ID=";
				}
				message += crId + "&Action=den";
			}
			message += System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator") + "Please Note: If clicking on the URL does not work, "
					+ System.getProperty("line.separator")
					+ "please copy and paste the entire URL in your browser window"
					+ System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator");
			EmailContent procEmail = new EmailContent();
			procEmail.setContent(message);
			procEmail.setFromEmail(headers);
			procEmail.setSubject(subject);
			procEmail.setToEmail(recipient);
			try {
				sendEmail.send(fromTitle, procEmail);
			} catch (Exception e) {
				LOGGER.error("Exception thrown when sending email", e);

				response.setSendEmailResult(false);
			}
		}
		return response;
	}

	@Override
	public CrApproveResponse approvePaymentRequisition(Integer crId, String comment, String username)
			throws InsightApplicationException {

		// 2. Retrieve the FormStatus from tblChqReq
		ViewPaymentRequisitionDTO crInfo = invoiceSettlementMapper.getFinVeifierInfo(crId);
		String formStatus = crInfo.getFormStatus();
		String ceoApprover = crInfo.getCeoApprover();
		String cfoApprover = crInfo.getCfoApprover();
		String approver1 = crInfo.getApprover1();
		String approver2 = crInfo.getApprover2();

		String approver3 = crInfo.getApprover3();
		String offset = crInfo.getOffset();
		CrApproveResponse response = new CrApproveResponse();
		// 3. if FormStatus = WO (Awaiting CFO Approval)
		if (formStatus.equals("WO")) {
			// Update comment and status... etc fields in tblChqReq, Email to
			// Processor or CEO Approver, depends on whether the CR require CEO
			// approval, the logic should keep going even send email failed
			Map<String, Object> updateCrApproveWoMapper = new HashMap<String, Object>();
			updateCrApproveWoMapper.put("crId", crId);
			updateCrApproveWoMapper.put("comment", comment);
			if (ceoApprover != null && !ceoApprover.equals("")) {

				updateCrApproveWoMapper.put("ceoStatus", "AO");

				updateCrApproveWoMapper.put("formStatus", "WC");
				invoiceSettlementMapper.updateCrApproveWo(updateCrApproveWoMapper);
				// EmailToCEOApprover()
				response.setSendEmailResult(EmailToCEOApprover(crId));

			} else {
				updateCrApproveWoMapper.put("ceoStatus", null);

				updateCrApproveWoMapper.put("formStatus", "A");
				invoiceSettlementMapper.updateCrApproveWo(updateCrApproveWoMapper);

				response.setSendEmailResult(EmailToProc(crId));
			}
		}
		// 4. if FormStatus = WC (Awaiting CEO Approval)
		else if (formStatus.equals("WC")) {
			// Update comment and status... etc fields in tblChqReq
			Map<String, Object> updateCrApproveWcMapper = new HashMap<String, Object>();
			updateCrApproveWcMapper.put("crId", crId);
			updateCrApproveWcMapper.put("comment", comment);
			invoiceSettlementMapper.updateCrApproveWc(updateCrApproveWcMapper);
			// EmailToProc()
			response.setSendEmailResult(EmailToProc(crId));

		}
		// 5. if FormStatus = WF (Awaiting Fin. Approval)
		else if (formStatus.equals("WF")) {
			Map<String, Object> updateCrApproveWfMapper = new HashMap<String, Object>();
			updateCrApproveWfMapper.put("crId", crId);
			updateCrApproveWfMapper.put("comment", comment);
			if (cfoApprover != null && !cfoApprover.equals("")) {
				List<ViewPaymentRequisitionDTO> crCfoApprInfo = invoiceSettlementMapper.HitCFOApprover(crId);
				if (crCfoApprInfo.size() > 0) {
					ViewPaymentRequisitionDTO dto = crCfoApprInfo.get(0);
					String cfo = dto.getCfoApprover();
					Date tempDate = null;
					if (dto.getApprover1().equals(cfo) && dto.getDate1() != null) {
						tempDate = dto.getDate1();
					}
					if (dto.getApprover2().equals(cfo) && dto.getDate2() != null) {
						tempDate = dto.getDate2();
					}
					if (dto.getApprover3().equals(cfo) && dto.getDate3() != null) {
						tempDate = dto.getDate3();
					}
					if (dto.getVerifiedBy().equals(cfo) && dto.getVerifiedDate() != null) {
						tempDate = dto.getVerifiedDate();
					}
					if (dto.getVerifiedBy2().equals(cfo) && dto.getVerifiedDate2() != null) {
						tempDate = dto.getVerifiedDate2();
					}
					if (dto.getVerifiedBy3().equals(cfo) && dto.getVerifiedDate3() != null) {
						tempDate = dto.getVerifiedDate3();
					}
					updateCrApproveWfMapper.put("cfoStatus", "AO");
					updateCrApproveWfMapper.put("cfoDate", tempDate);
					if (ceoApprover != null && !ceoApprover.equals("")) {

						updateCrApproveWfMapper.put("ceoStatus", "WC");

						updateCrApproveWfMapper.put("formStatus", "WC");
						invoiceSettlementMapper.updateCrApproveWf(updateCrApproveWfMapper);
						// EmailToCEOApprover()
						response.setSendEmailResult(EmailToCEOApprover(crId));

					} else if (ceoApprover == null || ceoApprover.equals("")) {
						updateCrApproveWfMapper.put("formStatus", "A");
						invoiceSettlementMapper.updateCrApproveWf(updateCrApproveWfMapper);
						// EmailToProc()
						response.setSendEmailResult(EmailToProc(crId));

					}
				} else {
					updateCrApproveWfMapper.put("cfoStatus", "WO");
					updateCrApproveWfMapper.put("formStatus", "WO");
					invoiceSettlementMapper.updateCrApproveWf(updateCrApproveWfMapper);
					// EmailToCFOApprover()
					response.setSendEmailResult(EmailToCFOApprover(crId));
				}
			} else if ("".equals(cfoApprover) || cfoApprover == null) {
				if (ceoApprover != null && !ceoApprover.equals("")) {

					updateCrApproveWfMapper.put("ceoStatus", "WC");

					updateCrApproveWfMapper.put("formStatus", "WC");
					invoiceSettlementMapper.updateCrApproveWf(updateCrApproveWfMapper);
					// EmailToCEOApprover()
					response.setSendEmailResult(EmailToCEOApprover(crId));

				} else {
					updateCrApproveWfMapper.put("formStatus", "A");
					invoiceSettlementMapper.updateCrApproveWf(updateCrApproveWfMapper);
					// EmailToProc()
					response.setSendEmailResult(EmailToProc(crId));

				}
			} else if (ceoApprover != null && !ceoApprover.equals("")) {
				updateCrApproveWfMapper.put("ceoStatus", "WC");

				updateCrApproveWfMapper.put("formStatus", "WC");
				invoiceSettlementMapper.updateCrApproveWf(updateCrApproveWfMapper);
				// EmailToCEOApprover()
				response.setSendEmailResult(EmailToCEOApprover(crId));

			} else if (ceoApprover == null || ceoApprover.equals("")) {
				updateCrApproveWfMapper.put("formStatus", "A");
				invoiceSettlementMapper.updateCrApproveWf(updateCrApproveWfMapper);
				// EmailToProc()
				response.setSendEmailResult(EmailToProc(crId));

			}
		} else if (formStatus.equals("W")) {
			Map<String, Object> updateCrApproveWMapper = new HashMap<String, Object>();
			updateCrApproveWMapper.put("crId", crId);
			updateCrApproveWMapper.put("comment", comment);

			String setSql = "";
			if (approver1.equals(username)) {

				setSql += "Appr1_Comments=#{comment}, Status1='A', Date1=Now(),";
				if (approver2 != null && !approver2.equals("") && crInfo.getStatus2().equals("0")) {

					setSql += "Status2='W', FormStatus='W'";
					// EmailToAppr()
					response.setSendEmailResult(EmailToAppr(crId, username));
				} else if (approver3 != null && !approver3.equals("") && crInfo.getStatus3().equals("0")) {

					setSql += "Status3='W', FormStatus='W'";
					// EmailToAppr()
					response.setSendEmailResult(EmailToAppr(crId, username));

				} else {
					setSql += "FormStatus='W'";
				}
			} else if (approver2.equals(username)) {

				setSql += "Appr2_Comments=#{comment}, Status2='A', Date2=Now(),";

				if (approver3 != null && !approver3.equals("") && crInfo.getStatus3().equals("0")) {

					setSql += "Status3='W', FormStatus='W'";
					// EmailToAppr()
					response.setSendEmailResult(EmailToAppr(crId, username));

				} else {
					setSql += "FormStatus='W'";
				}
			} else if (approver3.equals(username)) {

				setSql += "Appr3_Comments=#{comment}, Status3='A', Date3=Now(),";

				setSql += "FormStatus='W'";

			}
			updateCrApproveWMapper.put("setSql", setSql);
			invoiceSettlementMapper.updateCrApproveW(updateCrApproveWMapper);
			ViewPaymentRequisitionDTO dto = invoiceSettlementMapper.getFinVeifierInfo(crId);
			Integer noOfApprover = dto.getNoOfApprover();
			Integer allAppr = 0;
			String status1 = dto.getStatus1();
			String status2 = dto.getStatus2();

			String status3 = dto.getStatus3();
			Map<String, Object> updateCrApproveWformstatusMapper = new HashMap<String, Object>();
			updateCrApproveWformstatusMapper.put("crId", crId);
			if (noOfApprover.equals(1)) {
				if (status1.equals("A")) {

					invoiceSettlementMapper.updateCrApproveWFormStatus(updateCrApproveWformstatusMapper);
					allAppr = 1;
					if (offset.equals("Y")) {
						Create_Receipt_during_ApproveCR(crId);

					}
					// EmailToVeri()
					response.setSendEmailResult(EmailToVeri(crId));
				}
			} else if (noOfApprover.equals(2)) {
				if (status1.equals("A") && status2.equals("A")) {

					invoiceSettlementMapper.updateCrApproveWFormStatus(updateCrApproveWformstatusMapper);
					allAppr = 1;
					if (offset.equals("Y")) {
						Create_Receipt_during_ApproveCR(crId);

					}
					// EmailToVeri()
					response.setSendEmailResult(EmailToVeri(crId));
				}
			} else if (noOfApprover.equals(3)) {
				if (status1.equals("A") && status2.equals("A") && status3.equals("A")) {

					invoiceSettlementMapper.updateCrApproveWFormStatus(updateCrApproveWformstatusMapper);
					allAppr = 1;
					if (offset.equals("Y")) {
						Create_Receipt_during_ApproveCR(crId);

					}
					// EmailToVeri()
					response.setSendEmailResult(EmailToVeri(crId));
				}
			}
		}
		return response;

	}

	private Boolean EmailToProc(Integer crId) throws InsightApplicationException {
		Boolean sendEmailResult = true;
		ViewPaymentRequisitionDTO emailDetail = invoiceSettlementMapper.getFinVeifierInfo(crId);
		String requester = emailDetail.getRequester();
		String crRef = emailDetail.getCrRefNo();
		String formType = emailDetail.getType();
		String offset = emailDetail.getOffset();
		Integer noOfApprover = emailDetail.getNoOfApprover();
		String approver1 = emailDetail.getApprover1();
		String approver2 = emailDetail.getApprover2();
		String approver3 = emailDetail.getApprover3();
		Date reqDate = emailDetail.getReqDate();
		String finVerifiedBy = emailDetail.getFinVerifiedBy();
		String verifier = emailDetail.getVerifiedBy();
		String ceoApprover = emailDetail.getCeoApprover().trim();
		String ccy = emailDetail.getCcy();
		/*
		 * if (emailDetail.getCcy() == null || emailDetail.getCcy().equals(""))
		 * { ccy = invoiceSettlementMapper.getCrCcy(requester); } else { ccy =
		 * emailDetail.getCcy(); }
		 */
		String purchaseId = emailDetail.getPurchaseType();
		String purchaseType = emailDetail.getAcName();
		Double chqAmt = InvSettlementUtil.doubleNullToZero(emailDetail.getChqAmt());
		String description = emailDetail.getDescription();
		String vendor = emailDetail.getVendorName();
		String payee = emailDetail.getPayee();
		Date dueDate = emailDetail.getDueDate();
		String circuitInfo = emailDetail.getCircuitInfo();
		String finApprover = emailDetail.getFinApprover();
		String processor = emailDetail.getProcessedBy();
		String processor2 = emailDetail.getProcessedBy2();
		String serverPath = "";
		UserDTO dto = new UserDTO();
		dto = invoiceSettlementMapper.getUserFullName(requester);
		String headers = invoiceSettlementMapper.findRecipientEmailsByLoginName(requester).get(0);
		String nickName = dto.getStaffNickname();
		String fromTitle = "";
		if (nickName != null && !nickName.equals("")) {
			fromTitle = nickName + " " + dto.getStaffNameLast();
		} else {
			fromTitle = dto.getStaffNameLast() + " " + dto.getStaffNameFirst();
		}

		UserDTO procDto = new UserDTO();
		procDto = invoiceSettlementMapper.getUserFullName(processor);
		String recipientProc = invoiceSettlementMapper.findRecipientEmailsByLoginName(processor).get(0);
		List<String> toList = new ArrayList();
		if (recipientProc != null && !recipientProc.equals("")) {
			toList.add(recipientProc);
		}
		UserDTO proc2Dto = new UserDTO();
		proc2Dto = invoiceSettlementMapper.getUserFullName(processor2);
		String recipientProc2 = invoiceSettlementMapper.findRecipientEmailsByLoginName(processor2).get(0);
		if (recipientProc2 != null && !recipientProc2.equals("")) {
			toList.add(recipientProc2);
		}
		String subject = "";
		String message = "";
		if (emailDetail.getUrgentReason() != null && !emailDetail.getUrgentReason().equals("")) {
			subject += "*** URGENT CASE *** ";
			message += "********************" + System.getProperty("line.separator") + "Urgent Case !!!!!!!"
					+ System.getProperty("line.separator") + "********************"
					+ System.getProperty("line.separator");
		}
		subject += "Payment Requisition : " + crRef + " is waiting for your process";
		message += "This is the email application from " + headers + " who is waiting for your process"
				+ System.getProperty("line.separator") + "Reference number : " + crRef
				+ System.getProperty("line.separator") + "Request Date : " + reqDate.toString()
				+ System.getProperty("line.separator") + "Requester : " + fromTitle
				+ System.getProperty("line.separator") + "Type : " + formType;
		if (formType.equals("Cost") || formType.equals("Cost_R") || formType.equals("General")) {
			message += "(" + purchaseType + ")";

		} else if (formType.equals("Capex")) {
			String name = invoiceSettlementMapper.getCrName(purchaseId);
			message += " (" + name + ")";
		}
		message += System.getProperty("line.separator") + "Amount : " + ccy + " " + chqAmt
				+ System.getProperty("line.separator") + "Payment Description : " + description
				+ System.getProperty("line.separator");
		if (circuitInfo.equals("Y")) {
			List<CrDetailDTO> crDetailList = invoiceSettlementMapper.getCrDetail(crId);
			if (crDetailList.size() > 0) {
				message += "Destails: " + System.getProperty("line.separator") + "============"
						+ System.getProperty("line.separator");
			}
			String circuitName = null;
			for (CrDetailDTO detailDto : crDetailList) {
				if (detailDto.getCustomer().equals("CA_USE")) {
					circuitName = invoiceSettlementMapper.getIntUseDescription(detailDto.getCircuitId());
				} else {
					SaleDetailDTO saleDto = invoiceSettlementMapper.getSaleInfo(detailDto.getCircuitId());
					if (saleDto.getSiteserial() != null && saleDto.getServiceid() != null
							&& !saleDto.getServiceid().equals("") && saleDto.getServiceserial() != null) {
						Integer padsite = 4;
						Integer padsrv = 2;
						String srvId = detailDto.getCustomer();
						String strNo = saleDto.getSiteserial().toString();
						String serialNo = strNo;
						for (int z = strNo.length(); z < padsite; z++) {
							serialNo = "0" + serialNo;
						}
						srvId += "." + serialNo + "." + saleDto.getServiceid();
						strNo = saleDto.getServiceserial().toString();
						serialNo = strNo;
						for (int z = strNo.length(); z < padsrv; z++) {
							serialNo = "0" + serialNo;
						}
						srvId += "." + serialNo;
						circuitName = srvId;
					} else {
						circuitName = detailDto.getCustomer() + "-" + detailDto.getCircuitId() + "-"
								+ detailDto.getCircuitPrefix();
					}

				}
				message += "Customer: " + detailDto.getCustomerName() + " : " + circuitName
						+ System.getProperty("line.separator") + "Charge: " + ccy + " " + detailDto.getAmount()
						+ System.getProperty("line.separator");
			}
		}
		message += "Vendor : " + vendor + System.getProperty("line.separator");
		if (payee != null && !payee.equals("")) {
			message += "Payee : " + payee + System.getProperty("line.separator");

		}
		message += "Payment Due Date : " + dueDate + System.getProperty("line.separator");
		String veriComments = emailDetail.getVeri_Comments();
		String veriComments2 = emailDetail.getVeri_Comments2();
		String veriComments3 = emailDetail.getVeri_Comments3();
		String appr1Comments = emailDetail.getAppr1_Comments();
		String appr2Comments = emailDetail.getAppr2_Comments();
		String appr3Comments = emailDetail.getAppr3_Comments();
		String finVeriComments = emailDetail.getFinVeri_Comments();
		String finApprComments = emailDetail.getFinAppr_Comments();
		if (veriComments != null && !veriComments.equals("")) {
			message += "Comments from verifier 1: " + veriComments + System.getProperty("line.separator");
		}
		if (veriComments2 != null && !veriComments2.equals("")) {
			message += "Comments from verifier 2: " + veriComments2 + System.getProperty("line.separator");
		}
		if (veriComments3 != null && !veriComments3.equals("")) {
			message += "Comments from verifier 3: " + veriComments3 + System.getProperty("line.separator");
		}
		if (finVeriComments != null && !finVeriComments.equals("")) {
			message += "Comments from financial verifier : " + finVeriComments + System.getProperty("line.separator");
		}
		if (appr1Comments != null && !appr1Comments.equals("")) {
			message += "Comments from approver 1: " + appr1Comments + System.getProperty("line.separator");
		}
		if (appr2Comments != null && !appr2Comments.equals("")) {
			message += "Comments from approver 2: " + appr2Comments + System.getProperty("line.separator");
		}
		if (appr3Comments != null && !appr3Comments.equals("")) {
			message += "Comments from approver 3: " + appr3Comments + System.getProperty("line.separator");
		}
		if (finApprComments != null && !finApprComments.equals("")) {
			message += "Comments from financial approver : " + finApprComments + System.getProperty("line.separator");
		}
		message += "************************************************************" + System.getProperty("line.separator")
				+ "Please Note: If clicking on the URL does not work, " + System.getProperty("line.separator")
				+ "please copy and paste the entire URL in your browser window" + System.getProperty("line.separator")
				+ "************************************************************" + System.getProperty("line.separator");
		if (formType.equals("Cost")) {
			message += serverPath + "/eForm/Finance/CR/Cost_ShowApprove.php?ID=";
		} else {
			message += serverPath + "/eForm/Finance/CR/ShowApprove.php?ID=";
		}
		message += crId + "&Action=new&Frm=Outlook" + System.getProperty("line.separator");
		EmailContent procEmail = new EmailContent();
		procEmail.setContent(message);
		procEmail.setFromEmail(headers);
		procEmail.setSubject(subject);
		procEmail.setToEmailList(toList);
		try {
			sendEmail.send(fromTitle, procEmail);
		} catch (Exception e) {
			LOGGER.error("Exception thrown when sending email", e);

			sendEmailResult = false;
		}
		return sendEmailResult;

	}

	private Boolean EmailToCEOApprover(Integer crId) throws InsightApplicationException {
		Boolean sendEmailResult = true;
		ViewPaymentRequisitionDTO emailDetail = invoiceSettlementMapper.getFinVeifierInfo(crId);
		String requester = emailDetail.getRequester();
		String crRef = emailDetail.getCrRefNo();
		String formType = emailDetail.getType();
		String offset = emailDetail.getOffset();
		Integer noOfApprover = emailDetail.getNoOfApprover();
		String approver1 = emailDetail.getApprover1();
		String approver2 = emailDetail.getApprover2();
		String approver3 = emailDetail.getApprover3();
		Date reqDate = emailDetail.getReqDate();
		String finVerifiedBy = emailDetail.getFinVerifiedBy();
		String verifier = emailDetail.getVerifiedBy();
		String ceoApprover = emailDetail.getCeoApprover().trim();
		String ccy = "";

		if (emailDetail.getCcy() == null || emailDetail.getCcy().equals("")) {
			ccy = invoiceSettlementMapper.getCrCcy(requester);
		} else {
			ccy = emailDetail.getCcy();
		}

		String purchaseId = emailDetail.getPurchaseType();
		String purchaseType = emailDetail.getAcName();
		Double chqAmt = InvSettlementUtil.doubleNullToZero(emailDetail.getChqAmt());
		String description = emailDetail.getDescription();
		String vendor = emailDetail.getVendorName();
		String payee = emailDetail.getPayee();
		Date dueDate = emailDetail.getDueDate();
		String circuitInfo = emailDetail.getCircuitInfo();
		String finApprover = emailDetail.getFinApprover();
		String processor = emailDetail.getProcessedBy();
		String processor2 = emailDetail.getProcessedBy2();
		String serverPath = "";
		UserDTO dto = new UserDTO();
		dto = invoiceSettlementMapper.getUserFullName(requester);
		String headers = invoiceSettlementMapper.findRecipientEmailsByLoginName(requester).get(0);
		String nickName = dto.getStaffNickname();
		String fromTitle = "";
		if (nickName != null && !nickName.equals("")) {
			fromTitle = nickName + " " + dto.getStaffNameLast();
		} else {
			fromTitle = dto.getStaffNameLast() + " " + dto.getStaffNameFirst();
		}

		if (invoiceSettlementMapper.getEmailException("PRCA", ceoApprover) == null) {
			String recipient = invoiceSettlementMapper.findRecipientEmailsByLoginName(ceoApprover).get(0);
			String subject = "";
			String message = "";
			if (emailDetail.getUrgentReason() != null && !emailDetail.getUrgentReason().equals("")) {
				subject += "*** URGENT CASE *** ";
				message += "********************" + System.getProperty("line.separator") + "Urgent Case !!!!!!!"
						+ System.getProperty("line.separator") + "********************"
						+ System.getProperty("line.separator");
			}
			subject += "Payment Requisition : " + crRef + " is waiting for your Approval (CEO)";
			message += "This is the email application from " + headers + " who is waiting for your Approval(CEO)"
					+ System.getProperty("line.separator") + "Reference number : " + crRef
					+ System.getProperty("line.separator") + "Request Date : " + reqDate.toString()
					+ System.getProperty("line.separator") + "Requester : " + fromTitle
					+ System.getProperty("line.separator") + "Type : " + formType;
			if (formType.equals("Cost") || formType.equals("Cost_R") || formType.equals("General")) {
				message += "(" + purchaseType + ")";

			} else if (formType.equals("Capex")) {
				String name = invoiceSettlementMapper.getCrName(purchaseId);
				message += " (" + name + ")";
			}
			message += System.getProperty("line.separator") + "Amount : " + ccy + " " + chqAmt
					+ System.getProperty("line.separator") + "Payment Description : " + description
					+ System.getProperty("line.separator");
			if (circuitInfo.equals("Y")) {
				List<CrDetailDTO> crDetailList = invoiceSettlementMapper.getCrDetail(crId);
				if (crDetailList.size() > 0) {
					message += "Destails: " + System.getProperty("line.separator") + "============"
							+ System.getProperty("line.separator");
				}
				String circuitName = null;
				for (CrDetailDTO detailDto : crDetailList) {
					if (detailDto.getCustomer().equals("CA_USE")) {
						circuitName = invoiceSettlementMapper.getIntUseDescription(detailDto.getCircuitId());
					} else {
						SaleDetailDTO saleDto = invoiceSettlementMapper.getSaleInfo(detailDto.getCircuitId());
						if (saleDto.getSiteserial() != null && saleDto.getServiceid() != null
								&& !saleDto.getServiceid().equals("") && saleDto.getServiceserial() != null) {
							Integer padsite = 4;
							Integer padsrv = 2;
							String srvId = detailDto.getCustomer();
							String strNo = saleDto.getSiteserial().toString();
							String serialNo = strNo;
							for (int z = strNo.length(); z < padsite; z++) {
								serialNo = "0" + serialNo;
							}
							srvId += "." + serialNo + "." + saleDto.getServiceid();
							strNo = saleDto.getServiceserial().toString();
							serialNo = strNo;
							for (int z = strNo.length(); z < padsrv; z++) {
								serialNo = "0" + serialNo;
							}
							srvId += "." + serialNo;
							circuitName = srvId;
						} else {
							circuitName = detailDto.getCustomer() + "-" + detailDto.getCircuitId() + "-"
									+ detailDto.getCircuitPrefix();
						}

					}
					message += "Customer: " + detailDto.getCustomerName() + " : " + circuitName
							+ System.getProperty("line.separator") + "Charge: " + ccy + " " + detailDto.getAmount()
							+ System.getProperty("line.separator");
				}
			}
			message += "Vendor : " + vendor + System.getProperty("line.separator");
			if (payee != null && !payee.equals("")) {
				message += "Payee : " + payee + System.getProperty("line.separator");

			}
			message += "Payment Due Date : " + dueDate + System.getProperty("line.separator");
			String veriComments = emailDetail.getVeri_Comments();
			String veriComments2 = emailDetail.getVeri_Comments2();
			String veriComments3 = emailDetail.getVeri_Comments3();
			String appr1Comments = emailDetail.getAppr1_Comments();
			String appr2Comments = emailDetail.getAppr2_Comments();
			String appr3Comments = emailDetail.getAppr3_Comments();
			String finVeriComments = emailDetail.getFinVeri_Comments();
			String finApprComments = emailDetail.getFinAppr_Comments();
			if (veriComments != null && !veriComments.equals("")) {
				message += "Comments from verifier 1: " + veriComments + System.getProperty("line.separator");
			}
			if (veriComments2 != null && !veriComments2.equals("")) {
				message += "Comments from verifier 2: " + veriComments2 + System.getProperty("line.separator");
			}
			if (veriComments3 != null && !veriComments3.equals("")) {
				message += "Comments from verifier 3: " + veriComments3 + System.getProperty("line.separator");
			}
			if (finVeriComments != null && !finVeriComments.equals("")) {
				message += "Comments from financial verifier : " + finVeriComments
						+ System.getProperty("line.separator");
			}
			if (appr1Comments != null && !appr1Comments.equals("")) {
				message += "Comments from approver 1: " + appr1Comments + System.getProperty("line.separator");
			}
			if (appr2Comments != null && !appr2Comments.equals("")) {
				message += "Comments from approver 2: " + appr2Comments + System.getProperty("line.separator");
			}
			if (appr3Comments != null && !appr3Comments.equals("")) {
				message += "Comments from approver 3: " + appr3Comments + System.getProperty("line.separator");
			}
			if (finApprComments != null && !finApprComments.equals("")) {
				message += "Comments from financial approver : " + finApprComments
						+ System.getProperty("line.separator");
			}
			message += "************************************************************"
					+ System.getProperty("line.separator") + "Please Note: If clicking on the URL does not work, "
					+ System.getProperty("line.separator")
					+ "please copy and paste the entire URL in your browser window"
					+ System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator");
			if (formType.equals("Cost")) {
				message += serverPath + "/eForm/Finance/CR/Cost_ShowSubmit.php?ID=";
			} else {
				message += serverPath + "/eForm/Finance/CR/ShowSubmit.php?ID=";
			}
			message += crId + "&Action=new&CeoAppr=1&Frm=Outlook" + System.getProperty("line.separator");
			EmailContent ceoEmail = new EmailContent();
			ceoEmail.setContent(message);
			ceoEmail.setFromEmail(headers);
			ceoEmail.setSubject(subject);
			ceoEmail.setToEmail(recipient);
			try {
				sendEmail.send(fromTitle, ceoEmail);
			} catch (Exception e) {
				LOGGER.error("Exception thrown when sending email", e);

				sendEmailResult = false;
			}
		}
		return sendEmailResult;

	}

	private Boolean EmailToCFOApprover(Integer crId) throws InsightApplicationException {
		Boolean sendEmailResult = true;
		ViewPaymentRequisitionDTO emailDetail = invoiceSettlementMapper.getFinVeifierInfo(crId);
		String requester = emailDetail.getRequester();
		String crRef = emailDetail.getCrRefNo();
		String formType = emailDetail.getType();
		String offset = emailDetail.getOffset();
		Integer noOfApprover = emailDetail.getNoOfApprover();
		String approver1 = emailDetail.getApprover1();
		String approver2 = emailDetail.getApprover2();
		String approver3 = emailDetail.getApprover3();
		Date reqDate = emailDetail.getReqDate();
		String finVerifiedBy = emailDetail.getFinVerifiedBy();
		String verifier = emailDetail.getVerifiedBy();
		String ceoApprover = emailDetail.getCeoApprover().trim();
		String cfoApprover = emailDetail.getCfoApprover();
		String ccy = "";

		if (emailDetail.getCcy() == null || emailDetail.getCcy().equals("")) {
			ccy = invoiceSettlementMapper.getCrCcy(requester);
		} else {
			ccy = emailDetail.getCcy();
		}

		String purchaseId = emailDetail.getPurchaseType();
		String purchaseType = emailDetail.getAcName();
		Double chqAmt = InvSettlementUtil.doubleNullToZero(emailDetail.getChqAmt());
		String description = emailDetail.getDescription();
		String vendor = emailDetail.getVendorName();
		String payee = emailDetail.getPayee();
		Date dueDate = emailDetail.getDueDate();
		String circuitInfo = emailDetail.getCircuitInfo();
		String finApprover = emailDetail.getFinApprover();
		String processor = emailDetail.getProcessedBy();
		String processor2 = emailDetail.getProcessedBy2();
		String serverPath = "";
		UserDTO dto = new UserDTO();
		dto = invoiceSettlementMapper.getUserFullName(requester);
		String headers = invoiceSettlementMapper.findRecipientEmailsByLoginName(requester).get(0);
		String nickName = dto.getStaffNickname();
		String fromTitle = "";
		if (nickName != null && !nickName.equals("")) {
			fromTitle = nickName + " " + dto.getStaffNameLast();
		} else {
			fromTitle = dto.getStaffNameLast() + " " + dto.getStaffNameFirst();
		}

		if (invoiceSettlementMapper.getEmailException("PRCFO", cfoApprover) == null) {
			String recipient = invoiceSettlementMapper.findRecipientEmailsByLoginName(cfoApprover).get(0);
			String subject = "";
			String message = "";
			if (emailDetail.getUrgentReason() != null && !emailDetail.getUrgentReason().equals("")) {
				subject += "*** URGENT CASE *** ";
				message += "********************" + System.getProperty("line.separator") + "Urgent Case !!!!!!!"
						+ System.getProperty("line.separator") + "********************"
						+ System.getProperty("line.separator");
			}
			subject += "Payment Requisition : " + crRef + " is waiting for your Approval (CFO)";
			message += "This is the email application from " + headers + " who is waiting for your Approval(CFO)"
					+ System.getProperty("line.separator") + "Reference number : " + crRef
					+ System.getProperty("line.separator") + "Request Date : " + reqDate.toString()
					+ System.getProperty("line.separator") + "Requester : " + fromTitle
					+ System.getProperty("line.separator") + "Type : " + formType;
			if (formType.equals("Cost") || formType.equals("Cost_R") || formType.equals("General")) {
				message += "(" + purchaseType + ")";

			} else if (formType.equals("Capex")) {
				String name = invoiceSettlementMapper.getCrName(purchaseId);
				message += " (" + name + ")";
			}
			message += System.getProperty("line.separator") + "Amount : " + ccy + " " + chqAmt
					+ System.getProperty("line.separator") + "Payment Description : " + description
					+ System.getProperty("line.separator");
			if (circuitInfo.equals("Y")) {
				List<CrDetailDTO> crDetailList = invoiceSettlementMapper.getCrDetail(crId);
				if (crDetailList.size() > 0) {
					message += "Destails: " + System.getProperty("line.separator") + "============"
							+ System.getProperty("line.separator");
				}
				String circuitName = null;
				for (CrDetailDTO detailDto : crDetailList) {
					if (detailDto.getCustomer().equals("CA_USE")) {
						circuitName = invoiceSettlementMapper.getIntUseDescription(detailDto.getCircuitId());
					} else {
						SaleDetailDTO saleDto = invoiceSettlementMapper.getSaleInfo(detailDto.getCircuitId());
						if (saleDto.getSiteserial() != null && saleDto.getServiceid() != null
								&& !saleDto.getServiceid().equals("") && saleDto.getServiceserial() != null) {
							Integer padsite = 4;
							Integer padsrv = 2;
							String srvId = detailDto.getCustomer();
							String strNo = saleDto.getSiteserial().toString();
							String serialNo = strNo;
							for (int z = strNo.length(); z < padsite; z++) {
								serialNo = "0" + serialNo;
							}
							srvId += "." + serialNo + "." + saleDto.getServiceid();
							strNo = saleDto.getServiceserial().toString();
							serialNo = strNo;
							for (int z = strNo.length(); z < padsrv; z++) {
								serialNo = "0" + serialNo;
							}
							srvId += "." + serialNo;
							circuitName = srvId;
						} else {
							circuitName = detailDto.getCustomer() + "-" + detailDto.getCircuitId() + "-"
									+ detailDto.getCircuitPrefix();
						}

					}
					message += "Customer: " + detailDto.getCustomerName() + " : " + circuitName
							+ System.getProperty("line.separator") + "Charge: " + ccy + " " + detailDto.getAmount()
							+ System.getProperty("line.separator");
				}
			}
			message += "Vendor : " + vendor + System.getProperty("line.separator");
			if (payee != null && !payee.equals("")) {
				message += "Payee : " + payee + System.getProperty("line.separator");

			}
			message += "Payment Due Date : " + dueDate + System.getProperty("line.separator");
			String veriComments = emailDetail.getVeri_Comments();
			String veriComments2 = emailDetail.getVeri_Comments2();
			String veriComments3 = emailDetail.getVeri_Comments3();
			String appr1Comments = emailDetail.getAppr1_Comments();
			String appr2Comments = emailDetail.getAppr2_Comments();
			String appr3Comments = emailDetail.getAppr3_Comments();
			String finVeriComments = emailDetail.getFinVeri_Comments();
			String finApprComments = emailDetail.getFinAppr_Comments();
			if (veriComments != null && !veriComments.equals("")) {
				message += "Comments from verifier 1: " + veriComments + System.getProperty("line.separator");
			}
			if (veriComments2 != null && !veriComments2.equals("")) {
				message += "Comments from verifier 2: " + veriComments2 + System.getProperty("line.separator");
			}
			if (veriComments3 != null && !veriComments3.equals("")) {
				message += "Comments from verifier 3: " + veriComments3 + System.getProperty("line.separator");
			}
			if (finVeriComments != null && !finVeriComments.equals("")) {
				message += "Comments from financial verifier : " + finVeriComments
						+ System.getProperty("line.separator");
			}
			if (appr1Comments != null && !appr1Comments.equals("")) {
				message += "Comments from approver 1: " + appr1Comments + System.getProperty("line.separator");
			}
			if (appr2Comments != null && !appr2Comments.equals("")) {
				message += "Comments from approver 2: " + appr2Comments + System.getProperty("line.separator");
			}
			if (appr3Comments != null && !appr3Comments.equals("")) {
				message += "Comments from approver 3: " + appr3Comments + System.getProperty("line.separator");
			}
			if (finApprComments != null && !finApprComments.equals("")) {
				message += "Comments from financial approver : " + finApprComments
						+ System.getProperty("line.separator");
			}
			message += "************************************************************"
					+ System.getProperty("line.separator") + "Please Note: If clicking on the URL does not work, "
					+ System.getProperty("line.separator")
					+ "please copy and paste the entire URL in your browser window"
					+ System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator");
			if (formType.equals("Cost")) {
				message += serverPath + "/eForm/Finance/CR/Cost_ShowSubmit.php?ID=";
			} else {
				message += serverPath + "/eForm/Finance/CR/ShowSubmit.php?ID=";
			}
			message += crId + "&Action=new&CfoAppr=1&Frm=Outlook" + System.getProperty("line.separator");
			EmailContent cfoEmail = new EmailContent();
			cfoEmail.setContent(message);
			cfoEmail.setFromEmail(headers);
			cfoEmail.setSubject(subject);
			cfoEmail.setToEmail(recipient);
			try {
				sendEmail.send(fromTitle, cfoEmail);
			} catch (Exception e) {
				LOGGER.error("Exception thrown when sending email", e);

				sendEmailResult = false;
			}
		}
		return sendEmailResult;

	}

	private Boolean EmailToVeri(Integer crId) throws InsightApplicationException {
		Boolean result = true;
		ViewPaymentRequisitionDTO emailDetail = invoiceSettlementMapper.getFinVeifierInfo(crId);
		String requester = emailDetail.getRequester();
		String crRef = emailDetail.getCrRefNo();
		String formType = emailDetail.getType();
		String offset = emailDetail.getOffset();
		Integer noOfApprover = emailDetail.getNoOfApprover();
		String approver1 = emailDetail.getApprover1();
		String approver2 = emailDetail.getApprover2();
		String approver3 = emailDetail.getApprover3();
		Date reqDate = emailDetail.getReqDate();
		String finVerifiedBy = emailDetail.getFinVerifiedBy();
		String verifier = emailDetail.getVerifiedBy();
		String ceoApprover = emailDetail.getCeoApprover().trim();
		String ccy = "";
		if (emailDetail.getCcy() == null || emailDetail.getCcy().equals("")) {
			ccy = invoiceSettlementMapper.getCrCcy(requester);
		} else {
			ccy = emailDetail.getCcy();
		}
		String purchaseId = emailDetail.getPurchaseType();
		String purchaseType = emailDetail.getAcName();
		Double chqAmt = InvSettlementUtil.doubleNullToZero(emailDetail.getChqAmt());
		String description = emailDetail.getDescription();
		String vendor = emailDetail.getVendorName();
		String payee = emailDetail.getPayee();
		Date dueDate = emailDetail.getDueDate();
		String circuitInfo = emailDetail.getCircuitInfo();
		String finApprover = emailDetail.getFinApprover();
		String processor = emailDetail.getProcessedBy();
		String processor2 = emailDetail.getProcessedBy2();
		String serverPath = "";
		// EmailToVeri()
		UserDTO dto = new UserDTO();
		dto = invoiceSettlementMapper.getUserFullName(requester);
		String headers = invoiceSettlementMapper.findRecipientEmailsByLoginName(requester).get(0);
		String nickName = dto.getStaffNickname();
		String fromTitle = "";
		if (nickName != null && !nickName.equals("")) {
			fromTitle = nickName + " " + dto.getStaffNameLast();
		} else {
			fromTitle = dto.getStaffNameLast() + " " + dto.getStaffNameFirst();
		}

		UserDTO veriDto = new UserDTO();
		veriDto = invoiceSettlementMapper.getUserFullName(finVerifiedBy);
		String recipient = invoiceSettlementMapper.findRecipientEmailsByLoginName(finVerifiedBy).get(0);
		String subject = "";
		String message = "";
		if (emailDetail.getUrgentReason() != null && !emailDetail.getUrgentReason().equals("")) {
			subject += "*** URGENT CASE *** ";
			message += "********************" + System.getProperty("line.separator") + "Urgent Case !!!!!!!"
					+ System.getProperty("line.separator") + "********************"
					+ System.getProperty("line.separator");
		}
		subject += "Payment Requisition : " + crRef + " is waiting for your verification (Financial)";
		message += "This is the email application from " + headers + " who is waiting for your (Financial) verification"
				+ System.getProperty("line.separator") + "Reference number : " + crRef
				+ System.getProperty("line.separator") + "Request Date : " + reqDate.toString()
				+ System.getProperty("line.separator") + "Requester : " + fromTitle
				+ System.getProperty("line.separator") + "Type : " + formType;
		if (formType.equals("Cost") || formType.equals("Cost_R") || formType.equals("General")) {
			message += "(" + purchaseType + ")";

		} else if (formType.equals("Capex")) {
			String name = invoiceSettlementMapper.getCrName(purchaseId);
			message += "(" + name + ")";
		}
		message += System.getProperty("line.separator") + "Amount : " + ccy + " " + chqAmt
				+ System.getProperty("line.separator") + "Payment Description : " + description
				+ System.getProperty("line.separator");
		if (circuitInfo.equals("Y")) {
			List<CrDetailDTO> crDetailList = invoiceSettlementMapper.getCrDetail(crId);
			if (crDetailList.size() > 0) {
				message += "\nDestails: " + System.getProperty("line.separator") + "============"
						+ System.getProperty("line.separator");
			}
			String circuitName = null;
			for (CrDetailDTO detailDto : crDetailList) {
				if (detailDto.getCustomer().equals("CA_USE")) {
					circuitName = invoiceSettlementMapper.getIntUseDescription(detailDto.getCircuitId());
				} else {
					SaleDetailDTO saleDto = invoiceSettlementMapper.getSaleInfo(detailDto.getCircuitId());
					if (saleDto.getSiteserial() != null && saleDto.getServiceid() != null
							&& !saleDto.getServiceid().equals("") && saleDto.getServiceserial() != null) {
						Integer padsite = 4;
						Integer padsrv = 2;
						String srvId = detailDto.getCustomer();
						String strNo = saleDto.getSiteserial().toString();
						String serialNo = strNo;
						for (int z = strNo.length(); z < padsite; z++) {
							serialNo = "0" + serialNo;
						}
						srvId += "." + serialNo + "." + saleDto.getServiceid();
						strNo = saleDto.getServiceserial().toString();
						serialNo = strNo;
						for (int z = strNo.length(); z < padsrv; z++) {
							serialNo = "0" + serialNo;
						}
						srvId += "." + serialNo;
						circuitName = srvId;
					} else {
						circuitName = detailDto.getCustomer() + "-" + detailDto.getCircuitId() + "-"
								+ detailDto.getCircuitPrefix();
					}

				}
				message += "Customer: " + detailDto.getCustomerName() + " : " + circuitName
						+ System.getProperty("line.separator") + "Charge: " + ccy + " " + detailDto.getAmount()
						+ System.getProperty("line.separator");
			}
		}
		message += "Vendor : " + vendor + System.getProperty("line.separator");
		if (payee != null && !payee.equals("")) {
			message += "Payee : " + payee + System.getProperty("line.separator");

		}
		message += "Payment Due Date : " + dueDate + System.getProperty("line.separator");
		String veriComments = emailDetail.getVeri_Comments();
		String veriComments2 = emailDetail.getVeri_Comments2();
		String veriComments3 = emailDetail.getVeri_Comments3();
		String appr1Comments = emailDetail.getAppr1_Comments();
		String appr2Comments = emailDetail.getAppr2_Comments();
		String appr3Comments = emailDetail.getAppr3_Comments();
		String finVeriComments = emailDetail.getFinVeri_Comments();
		String finApprComments = emailDetail.getFinAppr_Comments();
		if (veriComments != null && !veriComments.equals("")) {
			message += "Comments from verifier 1: " + veriComments + System.getProperty("line.separator");
		}
		if (veriComments2 != null && !veriComments2.equals("")) {
			message += "Comments from verifier 2: " + veriComments2 + System.getProperty("line.separator");
		}
		if (veriComments3 != null && !veriComments3.equals("")) {
			message += "Comments from verifier 3: " + veriComments3 + System.getProperty("line.separator");
		}
		if (finVeriComments != null && !finVeriComments.equals("")) {
			message += "Comments from financial verifier : " + finVeriComments + System.getProperty("line.separator");
		}
		if (appr1Comments != null && !appr1Comments.equals("")) {
			message += "Comments from approver 1: " + appr1Comments + System.getProperty("line.separator");
		}
		if (appr2Comments != null && !appr2Comments.equals("")) {
			message += "Comments from approver 2: " + appr2Comments + System.getProperty("line.separator");
		}
		if (appr3Comments != null && !appr3Comments.equals("")) {
			message += "Comments from approver 3: " + appr3Comments + System.getProperty("line.separator");
		}
		if (finApprComments != null && !finApprComments.equals("")) {
			message += "Comments from financial approver : " + finApprComments + System.getProperty("line.separator");
		}
		message += "************************************************************" + System.getProperty("line.separator")
				+ "Please Note: If clicking on the URL does not work, " + System.getProperty("line.separator")
				+ "please copy and paste the entire URL in your browser window" + System.getProperty("line.separator")
				+ "************************************************************" + System.getProperty("line.separator");
		if (formType.equals("Cost")) {
			message += serverPath + "/eForm/Finance/CR/Cost_ShowSubmit.php?FinVeri=1&ID=";
		} else if (formType.equals("Cost_R")) {
			message += serverPath + "/eForm/Finance/CR/CostR_ShowSubmit.php?FinVeri=1&Act=view&New=1&ID=";
		} else {
			message += serverPath + "/eForm/Finance/CR/ShowSubmit.php?FinVeri=1&ID=";
		}
		message += crId + "&Action=new&Frm=Outlook" + System.getProperty("line.separator");
		EmailContent veriEmail = new EmailContent();
		veriEmail.setContent(message);
		veriEmail.setFromEmail(headers);
		veriEmail.setSubject(subject);
		veriEmail.setToEmail(recipient);
		try {
			sendEmail.send(fromTitle, veriEmail);
		} catch (Exception e) {
			LOGGER.error("Exception thrown when sending email", e);

			result = false;
		}

		return result;
	}

	private Boolean EmailToAppr(Integer crId, String username) throws InsightApplicationException {
		Boolean result = true;
		ViewPaymentRequisitionDTO emailDetail = invoiceSettlementMapper.getFinVeifierInfo(crId);
		String requester = emailDetail.getRequester();
		String crRef = emailDetail.getCrRefNo();
		String formType = emailDetail.getType();
		String offset = emailDetail.getOffset();
		Integer noOfApprover = emailDetail.getNoOfApprover();
		String approver1 = emailDetail.getApprover1();
		String approver2 = emailDetail.getApprover2();
		String approver3 = emailDetail.getApprover3();
		Date reqDate = emailDetail.getReqDate();
		String finVerifiedBy = emailDetail.getFinVerifiedBy();
		String verifier = emailDetail.getVerifiedBy();
		String ceoApprover = emailDetail.getCeoApprover().trim();
		String ccy = "";
		if (emailDetail.getCcy() == null || emailDetail.getCcy().equals("")) {
			ccy = invoiceSettlementMapper.getCrCcy(requester);
		} else {
			ccy = emailDetail.getCcy();
		}
		String purchaseId = emailDetail.getPurchaseType();
		String purchaseType = emailDetail.getAcName();
		Double chqAmt = InvSettlementUtil.doubleNullToZero(emailDetail.getChqAmt());
		String description = emailDetail.getDescription();
		String vendor = emailDetail.getVendorName();
		String payee = emailDetail.getPayee();
		Date dueDate = emailDetail.getDueDate();
		String circuitInfo = emailDetail.getCircuitInfo();
		String finApprover = emailDetail.getFinApprover();
		String processor = emailDetail.getProcessedBy();
		String processor2 = emailDetail.getProcessedBy2();
		String serverPath = "";
		// EmailToVeri()
		UserDTO dto = new UserDTO();
		dto = invoiceSettlementMapper.getUserFullName(requester);
		String headers = invoiceSettlementMapper.findRecipientEmailsByLoginName(requester).get(0);
		String nickName = dto.getStaffNickname();
		String fromTitle = "";
		if (nickName != null && !nickName.equals("")) {
			fromTitle = nickName + " " + dto.getStaffNameLast();
		} else {
			fromTitle = dto.getStaffNameLast() + " " + dto.getStaffNameFirst();
		}

		List<String> toList = new ArrayList();
		String toAppr2 = invoiceSettlementMapper.getGpEmail(approver2);
		String toAppr3 = invoiceSettlementMapper.getGpEmail(approver3);

		String appr2Exception = invoiceSettlementMapper.getEmailException("CR", approver2);
		String appr3Exception = invoiceSettlementMapper.getEmailException("CR", approver3);

		if (username.equals(approver1)) {
			if (approver2 != null && !approver2.equals("")) {
				if (appr2Exception == null) {
					if (toAppr2 != null && !toAppr2.equals("")) {
						toList.add(toAppr2);
					}
				}
			} else if (approver3 != null && !approver3.equals("")) {
				if (appr3Exception == null) {
					if (toAppr3 != null && !toAppr3.equals("")) {
						toList.add(toAppr3);
					}
				}
			}
		} else if (username.equals(approver2)) {
			if (approver3 != null && !approver3.equals("")) {
				if (appr3Exception == null) {
					if (toAppr3 != null && !toAppr3.equals("")) {
						toList.add(toAppr3);
					}
				}
			}
		}
		if (toList.size() > 0) {
			String subject = "";
			String message = "";
			if (emailDetail.getUrgentReason() != null && !emailDetail.getUrgentReason().equals("")) {
				subject += "*** URGENT CASE *** ";
				message += "********************" + System.getProperty("line.separator") + "Urgent Case !!!!!!!"
						+ System.getProperty("line.separator") + "********************"
						+ System.getProperty("line.separator");
			}
			subject += "Payment Requisition : " + crRef + " is waiting for your approval";
			message += "This is the email application from " + headers + " who is waiting for your approval"
					+ System.getProperty("line.separator") + "Reference number : " + crRef
					+ System.getProperty("line.separator") + "Request Date : " + reqDate.toString()
					+ System.getProperty("line.separator") + "Requester : " + fromTitle
					+ System.getProperty("line.separator") + "Type : " + formType;
			if (formType.equals("Cost") || formType.equals("Cost_R") || formType.equals("General")) {
				message += "(" + purchaseType + ")";

			} else if (formType.equals("Capex")) {
				String name = invoiceSettlementMapper.getCrName(purchaseId);
				message += " (" + name + ")";
			}
			message += System.getProperty("line.separator") + "Amount : " + ccy + " " + chqAmt
					+ System.getProperty("line.separator") + "Payment Description : " + description
					+ System.getProperty("line.separator");
			if (circuitInfo.equals("Y")) {
				List<CrDetailDTO> crDetailList = invoiceSettlementMapper.getCrDetail(crId);
				if (crDetailList.size() > 0) {
					message += "Destails: " + System.getProperty("line.separator") + "============"
							+ System.getProperty("line.separator");
				}
				String circuitName = null;
				for (CrDetailDTO detailDto : crDetailList) {
					if (detailDto.getCustomer().equals("CA_USE")) {
						circuitName = invoiceSettlementMapper.getIntUseDescription(detailDto.getCircuitId());
					} else {
						SaleDetailDTO saleDto = invoiceSettlementMapper.getSaleInfo(detailDto.getCircuitId());
						if (saleDto.getSiteserial() != null && saleDto.getServiceid() != null
								&& !saleDto.getServiceid().equals("") && saleDto.getServiceserial() != null) {
							Integer padsite = 4;
							Integer padsrv = 2;
							String srvId = detailDto.getCustomer();
							String strNo = saleDto.getSiteserial().toString();
							String serialNo = strNo;
							for (int z = strNo.length(); z < padsite; z++) {
								serialNo = "0" + serialNo;
							}
							srvId += "." + serialNo + "." + saleDto.getServiceid();
							strNo = saleDto.getServiceserial().toString();
							serialNo = strNo;
							for (int z = strNo.length(); z < padsrv; z++) {
								serialNo = "0" + serialNo;
							}
							srvId += "." + serialNo;
							circuitName = srvId;
						} else {
							circuitName = detailDto.getCustomer() + "-" + detailDto.getCircuitId() + "-"
									+ detailDto.getCircuitPrefix();
						}

					}
					message += "Customer: " + detailDto.getCustomerName() + " : " + circuitName
							+ System.getProperty("line.separator") + "Charge: " + ccy + " " + detailDto.getAmount()
							+ System.getProperty("line.separator");
				}
			}
			message += "Vendor : " + vendor + System.getProperty("line.separator");
			if (payee != null && !payee.equals("")) {
				message += "Payee : " + payee + System.getProperty("line.separator");

			}
			message += "Payment Due Date : " + dueDate + System.getProperty("line.separator");
			String veriComments = emailDetail.getVeri_Comments();
			String veriComments2 = emailDetail.getVeri_Comments2();
			String veriComments3 = emailDetail.getVeri_Comments3();
			String appr1Comments = emailDetail.getAppr1_Comments();
			String appr2Comments = emailDetail.getAppr2_Comments();
			String appr3Comments = emailDetail.getAppr3_Comments();
			String finVeriComments = emailDetail.getFinVeri_Comments();
			String finApprComments = emailDetail.getFinAppr_Comments();
			if (veriComments != null && !veriComments.equals("")) {
				message += "Comments from verifier 1: " + veriComments + System.getProperty("line.separator");
			}
			if (veriComments2 != null && !veriComments2.equals("")) {
				message += "Comments from verifier 2: " + veriComments2 + System.getProperty("line.separator");
			}
			if (veriComments3 != null && !veriComments3.equals("")) {
				message += "Comments from verifier 3: " + veriComments3 + System.getProperty("line.separator");
			}
			if (finVeriComments != null && !finVeriComments.equals("")) {
				message += "Comments from financial verifier : " + finVeriComments
						+ System.getProperty("line.separator");
			}
			if (appr1Comments != null && !appr1Comments.equals("")) {
				message += "Comments from approver 1: " + appr1Comments + System.getProperty("line.separator");
			}
			if (appr2Comments != null && !appr2Comments.equals("")) {
				message += "Comments from approver 2: " + appr2Comments + System.getProperty("line.separator");
			}
			if (appr3Comments != null && !appr3Comments.equals("")) {
				message += "Comments from approver 3: " + appr3Comments + System.getProperty("line.separator");
			}
			if (finApprComments != null && !finApprComments.equals("")) {
				message += "Comments from financial approver : " + finApprComments
						+ System.getProperty("line.separator");
			}
			message += "************************************************************"
					+ System.getProperty("line.separator") + "Please Note: If clicking on the URL does not work, "
					+ System.getProperty("line.separator")
					+ "please copy and paste the entire URL in your browser window"
					+ System.getProperty("line.separator")
					+ "************************************************************"
					+ System.getProperty("line.separator");
			if (formType.equals("Cost")) {
				message += serverPath + "/eForm/Finance/CR/Cost_ShowSubmit.php?&ID=";
			} else if (formType.equals("Cost_R")) {
				message += serverPath + "/eForm/Finance/CR/CostR_ShowSubmit.php?Act=view&ID=";
			} else {
				message += serverPath + "/eForm/Finance/CR/ShowSubmit.php?&ID=";
			}
			message += crId + "&Action=new&Frm=Outlook" + System.getProperty("line.separator");
			message += "For BlackBerry / Pocket PC user, please click below :" + System.getProperty("line.separator");
			if (formType.equals("Cost")) {
				message += serverPath + "/eForm/Finance/CR/PktPC/Cost_ShowSubmit.php?&ID=";
			} else if (formType.equals("Cost_R")) {
				message += serverPath + "/eForm/Finance/CR/PktPC/CostR_ShowSubmit.php?Act=view&ID=";
			} else {
				message += serverPath + "/eForm/Finance/CR/PktPC/ShowSubmit.php?&ID=";
			}
			message += crId + "&Action=new" + System.getProperty("line.separator");
			EmailContent apprEmail = new EmailContent();
			apprEmail.setContent(message);
			apprEmail.setFromEmail(headers);
			apprEmail.setSubject(subject);
			apprEmail.setToEmailList(toList);
			try {
				sendEmail.send(fromTitle, apprEmail);
			} catch (Exception e) {
				LOGGER.error("Exception thrown when sending email", e);

				result = false;
			}
		}
		return result;
	}

	private String getUserFullName(String userLogin) {

		String fullName = "";
		UserDTO userDTO = null;

		if (userLogin != null && !"".equals(userLogin)) {
			userDTO = invoiceSettlementMapper.getUserFullName(userLogin);
			LOGGER.debug("userDTO " + userDTO);

			if (userDTO != null) {
				LOGGER.debug("userDTO.getUserFullName() " + userDTO.getUserFullName());
				fullName = userDTO.getUserFullName();
			}
		}

		return fullName;
	}

	private String findStaffMainRegion(String regionId) {
		String type = invoiceSettlementMapper.getCrRegionType(regionId);
		String regionParent = invoiceSettlementMapper.getCrRegionParent(regionId);
		if (regionParent != null && !regionParent.equals("")) {

			type = findStaffMainRegion(regionParent);

		}

		return type;
	}

	private void Create_Receipt_during_ApproveCR(Integer crId) {
		List<CrOffsetDTO> offsetInfoList = invoiceSettlementMapper.getCrOffsetInfo(crId);
		ViewPaymentRequisitionDTO dto = invoiceSettlementMapper.getFinVeifierInfo(crId);
		String ccy = dto.getCcy();
		Date reqDate = dto.getReqDate();
		String crRefNo = dto.getCrRefNo();
		for (CrOffsetDTO offsetDto : offsetInfoList) {
			if (ccy == null || ccy.equals("")) {
				ccy = invoiceSettlementMapper.getCrCcy(dto.getRequester());
			}
			String type = invoiceSettlementMapper.getCrDebtorType(offsetDto.getDebtorID());

			Map<String, Object> insertCrInvoiceReceiptMapper = new HashMap<String, Object>();
			insertCrInvoiceReceiptMapper.put("type", type);
			Calendar cal = Calendar.getInstance();
			cal.setTime(reqDate);
			cal.set(Calendar.MILLISECOND, 0);
			LOGGER.debug("receivedate: " + cal.getTimeInMillis());
			DateFormat dateFormat = new SimpleDateFormat("EEE, dd MMM yyyy hh:mm:ss z");
			String date = dateFormat.format(reqDate);
			Date reDate = null;
			try {
				reDate = dateFormat.parse(date);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				LOGGER.error("error: ", e);
			}
			Integer unixTime = reDate==null ? null : (int) ((long) reDate.getTime() / 1000);
			LOGGER.debug("receivedate: " + unixTime);

			insertCrInvoiceReceiptMapper.put("invoicePaymentID", offsetDto.getInvoicePaymentID());
			insertCrInvoiceReceiptMapper.put("description", crRefNo);
			insertCrInvoiceReceiptMapper.put("ccy", ccy);
			insertCrInvoiceReceiptMapper.put("amount", offsetDto.getOffSetAmt());
			insertCrInvoiceReceiptMapper.put("receiveDate", unixTime);

			invoiceSettlementMapper.insertCrInvoiceReceipt(insertCrInvoiceReceiptMapper);
			Integer receiptId = Integer.valueOf(String.valueOf(insertCrInvoiceReceiptMapper.get("returnedId")));
			Map<String, Object> updateCrOffsetApproveMapper = new HashMap<String, Object>();
			updateCrOffsetApproveMapper.put("receiptId", receiptId);
			updateCrOffsetApproveMapper.put("id", offsetDto.getId());
			invoiceSettlementMapper.updateCrOffsetApprove(updateCrOffsetApproveMapper);
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void verifyPaymentRequisition(String userName, VerifyPaymentRequisitionRequest request)
			throws InsightApplicationException {

		if (request.getRequiredCfoApproval()) {
			invoiceSettlementMapper.setCFOApprover(request.getCrId(), request.getCfoApprover());
		}

		boolean isFinVeri = false;
		boolean isVeri1 = false;
		boolean isVeri2 = false;
		boolean isVeri3 = false;
		boolean hasVeri2 = false;
		boolean hasVeri3 = false;
		String appr1 = "";
		String appr2 = "";
		String appr3 = "";
		if (request.getApproverList().size() > 0) {
			for (ApproverRequest appr : request.getApproverList()) {
				if ("".equalsIgnoreCase(appr1)) {
					appr1 = appr.getApprovedBy();
				} else if ("".equalsIgnoreCase(appr2)) {
					appr2 = appr.getApprovedBy();
				} else if ("".equalsIgnoreCase(appr3)) {
					appr3 = appr.getApprovedBy();
				}
			}
		}

		List<Map<String, Object>> emailMap = invoiceSettlementMapper.getEmailInfo(userName, request.getCrId());
		for (Map<String, Object> map : emailMap) {
			if (userName.equalsIgnoreCase(String.valueOf(map.get("FinVerifiedBy")))) {
				isFinVeri = true;
			}
			if (userName.equalsIgnoreCase(String.valueOf(map.get("Verifiedby")))) {
				isVeri1 = true;
			}
			if (String.valueOf(map.get("Verifiedby2")).length() > 0) {
				hasVeri2 = true;
			}
			if (String.valueOf(map.get("Verifiedby3")).length() > 0) {
				hasVeri3 = true;
			}
			if (userName.equalsIgnoreCase(String.valueOf(map.get("Verifiedby2")))) {
				isVeri2 = true;
			}
			if (userName.equalsIgnoreCase(String.valueOf(map.get("Verifiedby3")))) {
				isVeri3 = true;
			}
		}

		// System.out.println("isFinVeri"+ isFinVeri );
		// System.out.println("isVeri1"+ isVeri1 );
		// System.out.println( "isVeri2"+isVeri2 );
		// System.out.println("isVeri3"+ isVeri3 );
		// System.out.println("hasVeri2"+ hasVeri2 );
		// System.out.println("hasVeri3"+ hasVeri3 );

		List<Map<String, Object>> veriCheckList = invoiceSettlementMapper.getVeriCheckList();
		int checkListLen = veriCheckList.size();
		List<OptionsRequest> listOption = request.getOptionList();
		int checkID = 0;
		try {
			for (int i = 0; i < checkListLen; i++) {
				checkID = i;
				for (OptionsRequest option : listOption) {
					if (option.getOptionNumber() == i) {
						int checked = 0;
						if (option.isChecked()) {
							checked = 1;
						}
						invoiceSettlementMapper.insertVeriCheckList(request.getCrId(), i, checked);
					}
				}
			}
		} catch (Exception e) {
			Object [] arguments = {
					checkID
				};
			throw new InsightApplicationException(-1, messageSource.getMessage("IS.CR.E3507", arguments, null));
		}

		String attachmentName = null;

		if (request.getSupportDoc() != null && !"".equalsIgnoreCase(request.getSupportDoc())) {
			String realAttachmentDir = insightPropertiesUtil.getEventLogImageFileDestPath();
			try {
				InvSettlementUtil.saveFile(request.getSupportDoc(), realAttachmentDir, request.getSupportDocName());
				LOGGER.debug("Save uploaded file content on server success");
				attachmentName = request.getSupportDocName();
			} catch (Exception e) {
				LOGGER.error(
						"Only attachment can not be saved. Duplicate filename or file already exist. Please rename your file and upload again.");
				throw new InsightApplicationException(-1,
						messageSource.getMessage("IS.CR.E3508", null, null));
			}
		}

		Double offsetAmount = (double) 0;
		String offsetTo = "";
		String offset = "N";

		for (OffsetDetailRequest offsetDetail : request.getOffsetDetailList()) {
			offsetAmount = offsetDetail.getOffsetAmt();
			offsetTo = offsetDetail.getOffsetTo();
			offset = "Y";
		}

		invoiceSettlementMapper.verifyChqReq(request.getCrId(), userName, isFinVeri, isVeri1, isVeri2, isVeri3,
				hasVeri2, hasVeri3, attachmentName, request.getAttachmentLink(), request.getNoDocReason(),
				request.getVerifierComment(), request.getApproverList().size(), appr1, appr2, appr3,
				request.getCeoApprover(), offset, request.getPaymentMethod(), request.getPaymentDescription(),
				request.getChequeAmount(), request.getPaymentAfterOffset());

		invoiceSettlementMapper.deleteChqReqOffset(request.getCrId());

		for (OffsetDetailRequest offsetDetail : request.getOffsetDetailList()) {
			offsetAmount = offsetDetail.getOffsetAmt();
			offsetTo = offsetDetail.getOffsetTo();

			String staffRegion = invoiceSettlementMapper.getCrStaffRegionId(userName);
			String regionParent = findStaffMainRegion(staffRegion);
			String debtorId = invoiceSettlementMapper.getCrDebtorTo(regionParent, offsetTo);

			invoiceSettlementMapper.insertChqReqOffset(request.getCrId(), offsetAmount, offsetTo, debtorId);
		}
		// For Financial Verifier
		if (isFinVeri) {
			for (Map<String, Object> map : emailMap) {

				String circuitDetails = getEmailCircuitDetails(request.getCurrency(), request.getCrId());
				String vipMessage = getEmailVipMessage(request.getCrId(), String.valueOf(map.get("DueDate")));
				EmailContent dto = new EmailContent();
				dto.setToEmail(String.valueOf(map.get("FinVeri_Email")));
				dto.setFromEmail(InvSettleConstants.IS_SENDER_EMAIL);
				String subject = "";
				String urgentContent = "";
				if (!"".equalsIgnoreCase(String.valueOf(map.get("UrgentReason")))) {
					subject = "*** URGENT CASE *** ";
					urgentContent = "********************\r\n\n" + " Urgent Case !!!!!!!\r\n\n"
							+ " ********************\r\n\n";
				}
				subject += "Payment Requisition Application : " + request.getCrId()
						+ " is waiting for your approval (Financial)";
				dto.setSubject(subject);
				String content = "";
				String tempComments = getEmailRoleComments(userName, request.getCrId());
				Map<String, Object> params = new HashMap<String, Object>();
				params.put("header", "(Financial) approval");
				params.put("urgentContent", urgentContent);
				params.put("userEmail", String.valueOf(map.get("userEmail")));
				params.put("CRRefNo", request.getCrId());
				params.put("requestDate", String.valueOf(map.get("ReqDate")));
				params.put("staffFirst", String.valueOf(map.get("userFirstName")));
				params.put("staffLast", String.valueOf(map.get("userLastName")));
				params.put("type", String.valueOf(map.get("Type")));
				params.put("ccy", request.getCurrency());
				params.put("chqAmt", request.getChequeAmount());
				params.put("payDesc", request.getPaymentDescription());
				params.put("type", String.valueOf(map.get("Type")));
				params.put("circuitDetails", circuitDetails);
				params.put("vipMessage", vipMessage);
				params.put("comments", tempComments);
				if ("Cost".equalsIgnoreCase(String.valueOf(map.get("Type")))) {
					params.put("TypeUrl",
							insightPropertiesUtil.getOldSmBasePath() + "/eForm/Finance/CR/Cost_ShowSubmit.php?&ID=");
					params.put("pktTypeUrl", insightPropertiesUtil.getOldSmBasePath()
							+ "/eForm/Finance/CR/PktPC/Cost_ShowSubmit.php?&ID=");
				} else {
					params.put("TypeUrl",
							insightPropertiesUtil.getOldSmBasePath() + "/eForm/Finance/CR/ShowSubmit.php?&ID=");
					params.put("pktTypeUrl",
							insightPropertiesUtil.getOldSmBasePath() + "/eForm/Finance/CR/PktPC/ShowSubmit.php?&ID=");
				}
				params.put("Action", "&Action=new&Frm=Outlook\r\n\n");
				params.put("pktAction", "&Action=new\r\n\n");
				content = VelocityFormatter.mapString(params, "/com/pccw/insight/is/service/emailPRRole.vm");
				dto.setContent(content);

				sendEmail.send(userName, dto);
			}

		} else {
			// For Next Verifier
			if ((isVeri2 && hasVeri3) || (isVeri1 && hasVeri2)) {
				for (Map<String, Object> map : emailMap) {

					String circuitDetails = getEmailCircuitDetails(request.getCurrency(), request.getCrId());
					String vipMessage = getEmailVipMessage(request.getCrId(), String.valueOf(map.get("DueDate")));
					EmailContent dto = new EmailContent();

					if (isVeri1) {
						dto.setToEmail(String.valueOf(map.get("Veri_Email2")));
					}
					if (isVeri2) {
						dto.setToEmail(String.valueOf(map.get("Veri_Email3")));
					}
					dto.setFromEmail(InvSettleConstants.IS_SENDER_EMAIL);
					String subject = "";
					String urgentContent = "";
					if (!"".equalsIgnoreCase(String.valueOf(map.get("UrgentReason")))) {
						subject = "*** URGENT CASE *** ";
						urgentContent = "********************\r\n\n" + " Urgent Case !!!!!!!\r\n\n"
								+ " ********************\r\n\n";
					}
					subject += "Payment Requisition Application : " + request.getCrId()
							+ " is waiting for verification";
					dto.setSubject(subject);
					String content = "";
					String tempComments = getEmailRoleComments(userName, request.getCrId());
					Map<String, Object> params = new HashMap<String, Object>();
					params.put("header", "verification");
					params.put("urgentContent", urgentContent);
					params.put("userEmail", String.valueOf(map.get("userEmail")));
					params.put("CRRefNo", request.getCrId());
					params.put("requestDate", String.valueOf(map.get("ReqDate")));
					params.put("staffFirst", String.valueOf(map.get("userFirstName")));
					params.put("staffLast", String.valueOf(map.get("userLastName")));
					params.put("type", String.valueOf(map.get("Type")));
					params.put("ccy", request.getCurrency());
					params.put("chqAmt", request.getChequeAmount());
					params.put("payDesc", request.getPaymentDescription());
					params.put("type", String.valueOf(map.get("Type")));
					params.put("circuitDetails", circuitDetails);
					params.put("vipMessage", vipMessage);
					params.put("comments", tempComments);
					if ("Cost".equalsIgnoreCase(String.valueOf(map.get("Type")))) {
						params.put("TypeUrl", insightPropertiesUtil.getOldSmBasePath()
								+ "/eForm/Finance/CR/Cost_ShowSubmit.php?Veri=1&ID=");
						params.put("pktTypeUrl", "");
					} else {
						params.put("TypeUrl", insightPropertiesUtil.getOldSmBasePath()
								+ "/eForm/Finance/CR/ShowSubmit.php?Veri=1&ID=");
						params.put("pktTypeUrl", "");
					}
					params.put("Action", "&Action=new&Frm=Outlook\r\n\n");
					params.put("pktAction", "");
					content = VelocityFormatter.mapString(params, "/com/pccw/insight/is/service/emailPRRole.vm");
					dto.setContent(content);
					sendEmail.send(userName, dto);
				}
			} else {
				// For Approver

				for (Map<String, Object> map : emailMap) {

					String circuitDetails = getEmailCircuitDetails(request.getCurrency(), request.getCrId());
					String vipMessage = getEmailVipMessage(request.getCrId(), String.valueOf(map.get("DueDate")));
					EmailContent dto = new EmailContent();

					if (isVeri1) {
						dto.setToEmail(String.valueOf(map.get("Veri_Email2")));
					}
					if (isVeri2) {
						dto.setToEmail(String.valueOf(map.get("Veri_Email3")));
					}
					dto.setFromEmail(InvSettleConstants.IS_SENDER_EMAIL);
					String subject = "";
					String urgentContent = "";
					if (!"".equalsIgnoreCase(String.valueOf(map.get("UrgentReason")))) {
						subject = "*** URGENT CASE *** ";
						urgentContent = "********************\r\n\n" + " Urgent Case !!!!!!!\r\n\n"
								+ " ********************\r\n\n";
					}
					subject += "Payment Requisition Application : " + request.getCrId()
							+ " is waiting for your approval";
					dto.setSubject(subject);
					String content = "";
					String tempComments = getEmailRoleComments(userName, request.getCrId());
					Map<String, Object> params = new HashMap<String, Object>();
					params.put("header", "approval");
					params.put("urgentContent", urgentContent);
					params.put("userEmail", String.valueOf(map.get("userEmail")));
					params.put("CRRefNo", request.getCrId());
					params.put("requestDate", String.valueOf(map.get("ReqDate")));
					params.put("staffFirst", String.valueOf(map.get("userFirstName")));
					params.put("staffLast", String.valueOf(map.get("userLastName")));
					params.put("type", String.valueOf(map.get("Type")));
					params.put("ccy", request.getCurrency());
					params.put("chqAmt", request.getChequeAmount());
					params.put("payDesc", request.getPaymentDescription());
					params.put("type", String.valueOf(map.get("Type")));
					params.put("circuitDetails", circuitDetails);
					params.put("vipMessage", vipMessage);
					params.put("comments", tempComments);
					if ("Cost".equalsIgnoreCase(String.valueOf(map.get("Type")))) {
						params.put("TypeUrl", insightPropertiesUtil.getOldSmBasePath()
								+ "/eForm/Finance/CR/Cost_ShowSubmit.php?&ID=");
						params.put("pktTypeUrl", insightPropertiesUtil.getOldSmBasePath()
								+ "/eForm/Finance/CR/PktPC/Cost_ShowSubmit.php?&ID=");
					} else {
						params.put("TypeUrl",
								insightPropertiesUtil.getOldSmBasePath() + "/eForm/Finance/CR/ShowSubmit.php?&ID=");
						params.put("pktTypeUrl", insightPropertiesUtil.getOldSmBasePath()
								+ "/eForm/Finance/CR/PktPC/ShowSubmit.php?&ID=");
					}
					params.put("Action", "&Action=new&Frm=Outlook\r\n\n");
					params.put("pktAction", "&Action=new\r\n\n");
					content = VelocityFormatter.mapString(params, "/com/pccw/insight/is/service/emailPRRole.vm");
					dto.setContent(content);
					sendEmail.send(userName, dto);
				}

			}
		}

	}

	private String getEmailVipMessage(int crId, String dueDate) {
		FullPaymentRequisitionDTO detailForEmail = invoiceSettlementMapper.getDetailForEmail(crId);
		String vipMessage = "";
		Integer vipCount = invoiceSettlementMapper.getVipCount(crId).get(0);
		if (vipCount > 0) {
			vipMessage += "Vendor : " + detailForEmail.getVendorName() + " VIP " + System.getProperty("line.separator");
		} else {
			vipMessage += "Vendor : " + detailForEmail.getVendorName() + System.getProperty("line.separator");
		}
		if (detailForEmail.getPayee() != null && !("").equalsIgnoreCase(detailForEmail.getPayee())) {
			vipMessage += "Payee : " + detailForEmail.getPayee() + System.getProperty("line.separator");
		}
		vipMessage += "Payment Due Date : " + dueDate;

		return vipMessage;
	}

	private String getEmailCircuitDetails(String currency, int crId) {
		String circuitDetails = "";
		List<CrDetailDTO> crDetailList = invoiceSettlementMapper.getCrDetail(crId);
		if (crDetailList.size() > 0) {
			circuitDetails += "\nDetails: " + System.getProperty("line.separator") + "============"
					+ System.getProperty("line.separator");
		}
		String circuitName = null;
		for (CrDetailDTO detailDto : crDetailList) {
			if (detailDto.getCustomer().equals("CA_USE")) {
				circuitName = invoiceSettlementMapper.getIntUseDescription(detailDto.getCircuitId());
			} else {
				SaleDetailDTO saleDto = invoiceSettlementMapper.getSaleInfo(detailDto.getCircuitId());
				if (invoiceSettlementMapper.getProductId().contains(saleDto.getProductId())) {
					Integer padsite = 4;
					Integer padsrv = 2;
					String srvId = detailDto.getCustomer();
					String strNo = saleDto.getSiteserial().toString();
					String serialNo = strNo;
					for (int z = strNo.length(); z < padsite; z++) {
						serialNo = "0" + serialNo;
					}
					srvId += "." + serialNo + "." + saleDto.getServiceid();
					strNo = saleDto.getServiceserial().toString();
					serialNo = strNo;
					for (int z = strNo.length(); z < padsrv; z++) {
						serialNo = "0" + serialNo;
					}
					srvId += "." + serialNo;
					circuitName = srvId;
				} else {
					circuitName = detailDto.getCustomer() + "-" + detailDto.getCircuitId() + "-"
							+ detailDto.getCircuitPrefix();
				}

			}
			circuitDetails += "Customer: " + detailDto.getCustomerName() + " : " + circuitName
					+ System.getProperty("line.separator") + "Charge: " + currency + " " + detailDto.getAmount()
					+ System.getProperty("line.separator");
		}
		return circuitDetails;
	}

	private String getEmailRoleComments(String userName, int crId) {
		List<Map<String, Object>> emailMap = invoiceSettlementMapper.getEmailInfo(userName, crId);
		String tempComments = "";
		for (Map<String, Object> map : emailMap) {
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

		}

		return tempComments;
	}

	@Override
	public ChargeMappingListResponse listChargeMapping(int crId) throws InsightApplicationException {
		ChargeMappingListResponse response = new ChargeMappingListResponse();

		List<PurchaseTypeResponse> purchaseTypeList = new ArrayList<PurchaseTypeResponse>();
		ViewPaymentRequisitionDTO viewDTO = invoiceSettlementMapper.viewCrDetail(crId);
		if (viewDTO.getCoEntity() != null || !"".equalsIgnoreCase(viewDTO.getCoEntity())) {
			String coEntity = viewDTO.getCoEntity();
			System.out.println("CoEntity Found: " + coEntity);
			List<String> purchaseTypeResult = crMapper.getDistinctPurchaseType(coEntity);
			for (String purchaseTypeName : purchaseTypeResult) {
				PurchaseTypeResponse purchaseType = new PurchaseTypeResponse();
				purchaseType.setTypeName(purchaseTypeName);
				System.out.println(purchaseTypeName);
				// Search for subType
				List<Map<String, Object>> subTypeResult = crMapper.getSubTypeByPurchaseType(purchaseTypeName, coEntity);
				List<SubTypeResponse> subTypeList = new ArrayList<SubTypeResponse>();
				for (Map<String, Object> subTypeMap : subTypeResult) {
					SubTypeResponse subType = new SubTypeResponse();
					if (subTypeMap.get("subType") != null) {
						subType.setSubtypeId(Integer.parseInt(String.valueOf(subTypeMap.get("subType"))));
					}
					subType.setSubtypeName(String.valueOf(subTypeMap.get("subTypeName")));
					// Search ChargeType

					List<ChargeTypeResponse> chargeTypeList = new ArrayList<ChargeTypeResponse>();
					List<Map<String, Object>> chargeTypeResult = crMapper.getChargeTypeBySubType(subType.getSubtypeId(),
							coEntity);
					for (Map<String, Object> chargeTypeMap : chargeTypeResult) {
						ChargeTypeResponse chargeType = new ChargeTypeResponse();
						chargeType.setChargeName(String.valueOf(chargeTypeMap.get("chargeTypeName")));
						if (chargeTypeMap.get("chargeType") != null) {
							chargeType.setChargeId((int) chargeTypeMap.get("chargeTypeId"));
						}
						chargeType.setChargeDescription(String.valueOf(chargeTypeMap.get("epicorCode")));

						chargeTypeList.add(chargeType);
					}
					subType.setChargeType(chargeTypeList);
					subTypeList.add(subType);
				}
				purchaseType.setSubType(subTypeList);
				purchaseTypeList.add(purchaseType);
			}
			response.setPurchaseType(purchaseTypeList);
		} else {
			System.out.println("CoEntity not found");
		}

		return response;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void batchProcessPaymentRequisition(String username, List<PaymentProcessRequest> paymentProcessList)
			throws InsightApplicationException {
		for (PaymentProcessRequest item : paymentProcessList) {
			int rows = crMapper.updateProcessStatus(username, item.getCrId());
			// System.out.println(rows);
			if (rows > 0) {

				List<Map<String, Object>> emailMap = invoiceSettlementMapper.getEmailInfo(username, item.getCrId());
				String subject = "";
				// String urgentContent ="";
				EmailContent dto = new EmailContent();
				for (Map<String, Object> map : emailMap) {
					dto.setToEmail(String.valueOf(map.get("requesterEmail")));
					dto.setFromEmail(InvSettleConstants.IS_SENDER_EMAIL);
					subject += "Your Payment Requisition : " + item.getCrId() + " is processed";
					dto.setSubject(subject);
					String content = "";
					// String tempComments = getEmailRoleComments(username,
					// request.getCrId());
					Map<String, Object> params = new HashMap<String, Object>();
					params.put("Type", "processed");
					params.put("userLastName", String.valueOf(map.get("userLastName")));
					params.put("userFirstName", String.valueOf(map.get("userFirstName")));
					params.put("userNickName", String.valueOf(map.get("userNickName")));
					params.put("CRRefNo", item.getCrId());
					params.put("HoldReason", "");
					params.put("comments", "");

					if ("Cost".equalsIgnoreCase(String.valueOf(map.get("Type")))) {
						params.put("TypeUrl",
								insightPropertiesUtil.getOldSmBasePath() + "/eForm/Finance/CR/Cost_ShowRec.php?ID==");
					} else {
						params.put("TypeUrl", insightPropertiesUtil.getOldSmBasePath()
								+ "/eForm/Finance/CR/CostR_Details.php?ID=$id&Act=view");
					}
					params.put("Action", "&Action=proc\r\n\n");
					content = VelocityFormatter.mapString(params, "/com/pccw/insight/is/service/emailAppr.vm");
					dto.setContent(content);
					sendEmail.send(username, dto);
				}

				// Email
				List<Map<String, Object>> payDetailsList = crMapper.getCostRPaymentDetails(item.getCrId());
				for (Map<String, Object> details : payDetailsList) {
					if (details.get("amount") != null && details.get("payment") != null && details.get("payAll") != null
							&& details.get("payLogID") != null) {
						int payLogID = Integer.parseInt(String.valueOf(details.get("payLogID")));
						int payAll = Integer.parseInt(String.valueOf(details.get("payAll")));
						BigDecimal payment = new BigDecimal(String.valueOf(details.get("amount")));
						payment = payment.add(new BigDecimal(String.valueOf(details.get("payment"))));
						crMapper.updatePaymentLog(username, payment, payAll, payLogID);
					}
				}

			}

		}

	}

}
