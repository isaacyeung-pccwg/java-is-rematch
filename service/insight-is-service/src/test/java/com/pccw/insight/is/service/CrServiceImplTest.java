package com.pccw.insight.is.service;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.pccw.insight.is.exchange.AttachLinkListResponse;
import com.pccw.insight.is.exchange.CancelPaymentRequisitionResponse;
import com.pccw.insight.is.exchange.ChargeIdReferrenceListResponse;
import com.pccw.insight.is.exchange.CrApproverInfoListResponse;
import com.pccw.insight.is.exchange.CrCheckInvoiceResponse;
import com.pccw.insight.is.exchange.CrDebtorListResponse;
import com.pccw.insight.is.exchange.CrDefaultApproverListResponse;
import com.pccw.insight.is.exchange.CrProcessorInfoListResponse;
import com.pccw.insight.is.exchange.CrRegionCodeListResponse;
import com.pccw.insight.is.exchange.CrRequesterListResponse;
import com.pccw.insight.is.exchange.CrStatusListResponse;
import com.pccw.insight.is.exchange.CrVerifierInfoListResponse;
import com.pccw.insight.is.exchange.PurchaseDetailListResponse;
import com.pccw.insight.is.exchange.UserCrPrivilegesListResponse;
import com.pccw.insight.is.exchange.VerifierChecklistListResponse;
import com.pccw.insight.is.mapper.InvoiceSettlementMapper;
import com.pccw.insight.is.util.exception.InsightApplicationException;

@ExtendWith(MockitoExtension.class)
class CrServiceImplTest {

	@Mock
	InvoiceSettlementMapper invoiceSettlementMapper;

	@InjectMocks
	CrServiceImpl crImpl;

	@Test
	void getUserCrPrivileges() {
		try {
			List<Integer> inList = new ArrayList<Integer> ();
			inList.add(new Integer(123456));
			UserCrPrivilegesListResponse response = crImpl.getUserCrPrivileges(inList, "klaw");
			System.out.println("-------------------------------------------------------- getUserCrPrivileges --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void cancelPaymentRequisition() {
		try {
			CancelPaymentRequisitionResponse response = crImpl.cancelPaymentRequisition("klaw", new Integer(123456));
			System.out.println("-------------------------------------------------------- cancelPaymentRequisition --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void submitPaymentRequisition() {
		try {
			SubmitPaymentRequisitionResponse response = crImpl.submitPaymentRequisition(new Integer(123456));
			System.out.println("-------------------------------------------------------- submitPaymentRequisition --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void getAttachLink() {
		try {
			AttachLinkListResponse response = crImpl.getAttachLink("klaw", "klaw");
			System.out.println("-------------------------------------------------------- getAttachLink --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCrStatus() {
		try {
			CrStatusListResponse response = crImpl.getCrStatus("", "", "klaw", new Integer(1), "", new Integer(1234), "klaw");
			System.out.println("-------------------------------------------------------- getCrStatus --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCrDebtor() {
		try {
			CrDebtorListResponse response = crImpl.getCrDebtor("klaw");
			System.out.println("-------------------------------------------------------- getCrDebtor --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getChargeId() {
		try {
			ChargeIdReferrenceListResponse response = crImpl.getChargeId("PCCWG");
			System.out.println("-------------------------------------------------------- getChargeId --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getVerifierChecklist() {
		try {
			VerifierChecklistListResponse response = crImpl.getVerifierChecklist();
			System.out.println("-------------------------------------------------------- getVerifierChecklist --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getPurchaseDetail() {
		try {
			PurchaseDetailListResponse response = crImpl.getPurchaseDetail(new Integer(123456), "klaw");
			System.out.println("-------------------------------------------------------- getPurchaseDetail --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void ViewCrDetail() {
		try {
			ViewPaymentRequisitionDetailResponse response = crImpl.ViewCrDetail(new Integer(123456), "klaw");
			System.out.println("-------------------------------------------------------- ViewCrDetail --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void getCrRequester() {
		try {
			CrRequesterListResponse response = crImpl.getCrRequester();
			System.out.println("-------------------------------------------------------- getCrRequester --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void crCheckInvoice() {
		try {
			CrCheckInvoiceResponse response = crImpl.crCheckInvoice(new Integer(1234), "123456");
			System.out.println("-------------------------------------------------------- crCheckInvoice --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCrVerifierInfo() {
		try {
			CrVerifierInfoListResponse response = crImpl.getCrVerifierInfo("");
			System.out.println("-------------------------------------------------------- getCrVerifierInfo --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCrApproverInfo() {
		try {
			CrApproverInfoListResponse response = crImpl.getCrApproverInfo("group", new Double(1.0), "HKD");
			System.out.println("-------------------------------------------------------- getCrApproverInfo --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCrProcessorInfo() {
		try {
			CrProcessorInfoListResponse response = crImpl.getCrProcessorInfo("group");
			System.out.println("-------------------------------------------------------- getCrProcessorInfo --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void getCrDefaultApprover() {
		try {
			CrDefaultApproverListResponse response = crImpl.getCrDefaultApprover();
			System.out.println("-------------------------------------------------------- getCrDefaultApprover --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void getCrPaymentReference() {
		try {
			CrPaymentReferenceListResponse response = crImpl.getCrPaymentReference(new Integer(123456));
			System.out.println("-------------------------------------------------------- getCrPaymentReference --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
	@Test
	void getCrRegionCodes() {
		try {
			CrRegionCodeListResponse response = crImpl.getCrRegionCodes();
			System.out.println("-------------------------------------------------------- getCrRegionCodes --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
/*
	@Test
	void changeFinancialVerifier() {
		try {
			crImpl.changeFinancialVerifier(new Integer(123456), "klaw");
			System.out.println("-------------------------------------------------------- changeFinancialVerifier --------------------------------------------------------");
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void denyPaymentRequisition() {
		try {
			CrDenyResponse response = crImpl.denyPaymentRequisition(new Integer(123456), "", "klaw");
			System.out.println("-------------------------------------------------------- denyPaymentRequisition --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void approvePaymentRequisition() {
		try {
			CrApproveResponse response = crImpl.approvePaymentRequisition(new Integer(123456), "", "klaw");
			System.out.println("-------------------------------------------------------- approvePaymentRequisition --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}

	@Test
	void listChargeMapping() {
		try {
			ChargeMappingListResponse response = crImpl.listChargeMapping(123456);
			System.out.println("-------------------------------------------------------- listChargeMapping --------------------------------------------------------");
			System.out.println(response);
		}
		catch (InsightApplicationException e) {
			e.printStackTrace();
		}
	}
*/
}
