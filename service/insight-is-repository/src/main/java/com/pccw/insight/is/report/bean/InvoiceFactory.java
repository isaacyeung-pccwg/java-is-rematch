package com.pccw.insight.is.report.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class InvoiceFactory {
	
	public static List<InvoicePDFVO> generatePDFCollection() {
		List<InvoicePDFVO> bean= new ArrayList<InvoicePDFVO>();
		//IS00000633
		InvoicePDFVO invoicePDFVO = new InvoicePDFVO();
		invoicePDFVO.setGroupName("IS00000633-v1");
		invoicePDFVO.setIsId("IS00000633");
		invoicePDFVO.setVersionNo("1");
		invoicePDFVO.setCreateDate(new Date());
		invoicePDFVO.setLastUpdateDate(new Date());
		invoicePDFVO.setIsStatus("Processed");
		invoicePDFVO.setPaymentProcessor("Law, WH, Ken");
		invoicePDFVO.setPaymentType("AutoPay");
		invoicePDFVO.setPaymentFlag("");
		invoicePDFVO.setChargeToCompany("PCCW Global B.V. - French Branch (034)");
		invoicePDFVO.setVendorName("[VIP] CoName 4739(VN0294)");
		invoicePDFVO.setInvoiceNo("INV20140220633");
		invoicePDFVO.setInvoiceDate(new Date());
		invoicePDFVO.setDueDate(new Date());
		invoicePDFVO.setCurrency("HKD");
		invoicePDFVO.setChargeAmount(Double.valueOf(0));
		invoicePDFVO.setCreditAmount(Double.valueOf(0));
		invoicePDFVO.setInvoiceAmount(Double.valueOf(0));
		invoicePDFVO.setPaidAmount(Double.valueOf(0));
		invoicePDFVO.setWithholdAmount(Double.valueOf(0));
		invoicePDFVO.setCnOffsetAmount(Double.valueOf(0));
		invoicePDFVO.setCnRefundAmount(Double.valueOf(0));
		invoicePDFVO.setPaymentAmount(Double.valueOf(0));

		
		List<InvoiceChargeItem> invoiceChargeItemList = new ArrayList<InvoiceChargeItem>();
		InvoiceChargeItem invoiceChargeItem = new InvoiceChargeItem();
		invoiceChargeItem.setNo("1");
		invoiceChargeItem.setDescription("test");
		invoiceChargeItem.setStatus("Processed");
		invoiceChargeItemList.add(invoiceChargeItem);
		invoicePDFVO.setInvoiceChargeItemList(invoiceChargeItemList);
		
		List<InvoiceCreditNote> invoiceCreditNoteList = new ArrayList<InvoiceCreditNote>();
		InvoiceCreditNote invoiceCreditNote = new InvoiceCreditNote();
		invoiceCreditNote.setNo("1");
		invoiceCreditNoteList.add(invoiceCreditNote);
		invoicePDFVO.setInvoiceCreditNoteList(invoiceCreditNoteList);
		
		List<InvoicePaymentHistory> invoicePaymentHistoryList = new ArrayList<InvoicePaymentHistory>();
		InvoicePaymentHistory invoicePaymentHistory = new InvoicePaymentHistory();
		invoicePaymentHistory.setNo1("1");
		invoicePaymentHistoryList.add(invoicePaymentHistory);
		invoicePDFVO.setInvoicePaymentHistoryList(invoicePaymentHistoryList);
		
		List<InvoiceEventLog> invoiceEventLogList = new ArrayList<InvoiceEventLog>();
		InvoiceEventLog invoiceEventLog1 = new InvoiceEventLog();
		invoiceEventLog1.setNo("1");
		invoiceEventLog1.setType("Scanned invoice image");
		invoiceEventLog1.setFileAttachment("2014/02/fruit.png");
		invoiceEventLog1.setCreateDate(new Date());		
		invoiceEventLog1.setCreateUser("Law, WH, Ken");
		invoiceEventLogList.add(invoiceEventLog1);
		InvoiceEventLog invoiceEventLog2 = new InvoiceEventLog();
		invoiceEventLog2.setNo("2");
		invoiceEventLog2.setType("Status Change");
		invoiceEventLog2.setDetails("status changed from Saved to Processed by Creator");
		invoiceEventLog2.setCreateDate(new Date());		
		invoiceEventLog2.setCreateUser("Law, WH, Ken");
		invoiceEventLogList.add(invoiceEventLog2);
		invoicePDFVO.setInvoiceEventLogList(invoiceEventLogList);
		
		List<InvoiceLinkedCreditNote> invoiceLinkedCreditNoteList = new ArrayList<InvoiceLinkedCreditNote>();
		InvoiceLinkedCreditNote invoiceLinkedCreditNote = new InvoiceLinkedCreditNote();
		invoiceLinkedCreditNote.setIsId("IS00000633");
		invoiceLinkedCreditNoteList.add(invoiceLinkedCreditNote);
		invoicePDFVO.setInvoiceLinkedCreditNoteList(invoiceLinkedCreditNoteList);
		
		bean.add(invoicePDFVO);
		
		InvoicePDFVO invoicePDFVO1 = new InvoicePDFVO();
		invoicePDFVO1.setGroupName("IS00000633-v2");
		bean.add(invoicePDFVO1);
		
		return bean;
	}

}
