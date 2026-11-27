package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ExportCSVResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8471409984363943537L;



	@JsonProperty("charge_to_company")
	private String chargeToCompany;
	
	@JsonProperty("invoice_status")
	private String invoiceStatus;
	
	@JsonProperty("invoice_line_status")
	private String invoiceLineStatus;
	
	@JsonProperty("is_id")
	private String iSID;
	
	@JsonProperty("line")
	private String line;
	
	@JsonProperty("vendor_name")
	private String vendorName;
	
	@JsonProperty("invoice_number")
	private String invoiceNumber;
	
	@JsonProperty("vendor_reference")
	private String vendorReference;
	
	@JsonProperty("invoice_line_description")
	private String invoiceLineDescription;
	
	@JsonProperty("charge_date_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private Date chargeDateFrom;
	
	@JsonProperty("charge_date_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private Date chargeDateTo;
	
	@JsonProperty("currency")
	private String currency;
	
	@JsonProperty("invoice_line_amount")
	private BigDecimal invoiceLineAmount;
	
	@JsonProperty("invoice_amount")
	private BigDecimal invoiceAmount;
	
	@JsonProperty("credit_note_offset_amount")
	private BigDecimal creditNoteOffsetAmount;
	
	@JsonProperty("link_to_which_credit_note")
	private String linkToWhichCreditNote;
	
	 @JsonProperty("vendor_circuit_id")
	private String vendorCircuitID;
	
    @JsonProperty("vendor_order_reference")
	private String vendorOrderReference;
	
	@JsonProperty("po_num")
	private String pONum;
	
	@JsonProperty("cost_item_id")
	private String costItemID;
	
	 @JsonProperty("sr_number")
	private String sRNumber;
	
     @JsonProperty("event_log_type")
	private String eventLogType;
	
	 @JsonProperty("event_log_description")
	private String eventLogDescription;

	public String getChargeToCompany() {
		return chargeToCompany;
	}

	public void setChargeToCompany(String chargeToCompany) {
		this.chargeToCompany = chargeToCompany;
	}

	public String getInvoiceStatus() {
		return invoiceStatus;
	}

	public void setInvoiceStatus(String invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}

	public String getInvoiceLineStatus() {
		return invoiceLineStatus;
	}

	public void setInvoiceLineStatus(String invoiceLineStatus) {
		this.invoiceLineStatus = invoiceLineStatus;
	}

	public String getiSID() {
		return iSID;
	}

	public void setiSID(String iSID) {
		this.iSID = iSID;
	}

	public String getLine() {
		return line;
	}

	public void setLine(String line) {
		this.line = line;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getVendorReference() {
		return vendorReference;
	}

	public void setVendorReference(String vendorReference) {
		this.vendorReference = vendorReference;
	}

	public String getInvoiceLineDescription() {
		return invoiceLineDescription;
	}

	public void setInvoiceLineDescription(String invoiceLineDescription) {
		this.invoiceLineDescription = invoiceLineDescription;
	}

	public Date getChargeDateFrom() {
		return chargeDateFrom;
	}

	public void setChargeDateFrom(Date chargeDateFrom) {
		this.chargeDateFrom = chargeDateFrom;
	}

	public Date getChargeDateTo() {
		return chargeDateTo;
	}

	public void setChargeDateTo(Date chargeDateTo) {
		this.chargeDateTo = chargeDateTo;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public BigDecimal getInvoiceLineAmount() {
		return invoiceLineAmount;
	}

	public void setInvoiceLineAmount(BigDecimal invoiceLineAmount) {
		this.invoiceLineAmount = invoiceLineAmount;
	}

	public BigDecimal getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(BigDecimal invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public BigDecimal getCreditNoteOffsetAmount() {
		return creditNoteOffsetAmount;
	}

	public void setCreditNoteOffsetAmount(BigDecimal creditNoteOffsetAmount) {
		this.creditNoteOffsetAmount = creditNoteOffsetAmount;
	}

	public String getLinkToWhichCreditNote() {
		return linkToWhichCreditNote;
	}

	public void setLinkToWhichCreditNote(String linkToWhichCreditNote) {
		this.linkToWhichCreditNote = linkToWhichCreditNote;
	}

	public String getVendorCircuitID() {
		return vendorCircuitID;
	}

	public void setVendorCircuitID(String vendorCircuitID) {
		this.vendorCircuitID = vendorCircuitID;
	}

	public String getVendorOrderReference() {
		return vendorOrderReference;
	}

	public void setVendorOrderReference(String vendorOrderReference) {
		this.vendorOrderReference = vendorOrderReference;
	}

	public String getpONum() {
		return pONum;
	}

	public void setpONum(String pONum) {
		this.pONum = pONum;
	}

	public String getCostItemID() {
		return costItemID;
	}

	public void setCostItemID(String costItemID) {
		this.costItemID = costItemID;
	}

	public String getsRNumber() {
		return sRNumber;
	}

	public void setsRNumber(String sRNumber) {
		this.sRNumber = sRNumber;
	}

	public String getEventLogType() {
		return eventLogType;
	}

	public void setEventLogType(String eventLogType) {
		this.eventLogType = eventLogType;
	}

	public String getEventLogDescription() {
		return eventLogDescription;
	}

	public void setEventLogDescription(String eventLogDescription) {
		this.eventLogDescription = eventLogDescription;
	}
			
}
