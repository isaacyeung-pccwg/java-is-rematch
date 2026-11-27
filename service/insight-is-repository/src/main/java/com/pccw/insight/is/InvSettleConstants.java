package com.pccw.insight.is;

public class InvSettleConstants {
	public static final String EPICOR_DB_PREFIX = "BTN";
	public static final String LIMIT_DEFAULT = "20";
	public static final String LIMIT_MAX = "100";
	public static final String SORT_SEQ_DEFAULT = "ASC";
	public static final String OFFSET_DEFAULT = "0";
	public static final String MONTH_DEFAULT = "13";
	public static final String INV_STATUS_PRE_PROCESSED = "Pre-processed";
	public static final String INV_STATUS_PROCESSED = "Processed";
	public static final String INV_STATUS_CANCELLED = "Cancelled";
	public static final String INV_STATUS_DISPUTED = "Disputed";
	public static final String INV_STATUS_REJECTED = "Rejected";
	public static final String INV_STATUS_SUFFIX_ON_HOLD = "On-hold";

	public static final String USER_ROLE_CNVERIFIER = "CN Verifier";
	public static final String USER_ROLE_CREATOR = "Creator";
	public static final String USER_ROLE_FUNCTIONALVERIFIER = "Functional Verifier";
	public static final String USER_ROLE_PAYMENTPROCESSOR = "Payment Processor";
	public static final String USER_ROLE_VOUCHERPROCESSOR = "Voucher Processor";

	public static final String SASEARCH_SORTBY_DEFAULT = "ID";
	public static final String SASEARCH_PAYTOCODE_SORTBY_DEFAULT = "pay_to_code";
	public static final String SASEARCH_EVENTLOG_SORTBY_DEFAULT = "LogDate ";
	public static final String SASEARCH_MATCHED_COSTITEM_SORTBY_DEFAULT = "CostItemID ";
	public static final String SASERCH_LINE_ORG_INVOICE_INFO_SORTBY_DEFAULT = "OriginalInvoiceID";
	public static final String SASEARCH_CREATEDATE_SORTBY_DEFAULT = "CreateDate ";

	public static final String SASEARCH_LINEITEM_EVENTLOG_SORTBY_DEFAULT = "ReferenceID ";
	public static final String SASEARCH_SORTBY_DEFAULT_CODEVALUE = "CodeValue";
	public static final String SASEARCH_SORTBY_SEQUENCE = "Sequence";

	public static final String INV_CODE_TYPE_DOC_TYPE = "DocType";
	public static final String INV_CODE_CAT_EVENT_IS_HDR = "EventISHdr";
	public static final String INV_CODE_CAT_EVENT_IS_LIN = "EventISLin";
	public static final String INV_RECORD_TYPE_CHARGE = "Charge";
	public static final String INV_RECORD_TYPE_CN = "CN";
	
	public static final String CN_ORG_INFO_CN_TYPE_REFUND = "Refund";
	public static final String CN_ORG_INFO_CN_TYPE_OFFSET="Offset";
	public static final String IS_SENDER_EMAIL="InvSettle@pccwglobal.com";
}
