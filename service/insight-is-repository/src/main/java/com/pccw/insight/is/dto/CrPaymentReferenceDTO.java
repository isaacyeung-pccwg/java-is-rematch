package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrPaymentReferenceDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4279941311874259061L;
	private String requester;
	private String crRefNo;
	private String vendor;
	private String coName;
	private String payee;
	private Date chqDelivery;

	private String chqDeliverBy;
	private String chqDeliveryLog;
	private String pmtReference;
	private Date voucherProc;
	private String voucherProcBy;
	private String voucherProcLog;
	private String voucherReference;

	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public String getCrRefNo() {
		return crRefNo;
	}

	public void setCrRefNo(String crRefNo) {
		this.crRefNo = crRefNo;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	public String getCoName() {
		return coName;
	}

	public void setCoName(String coName) {
		this.coName = coName;
	}

	public String getPayee() {
		return payee;
	}

	public void setPayee(String payee) {
		this.payee = payee;
	}

	public Date getChqDelivery() {
		return chqDelivery;
	}

	public void setChqDelivery(Date chqDelivery) {
		this.chqDelivery = chqDelivery;
	}

	public String getChqDeliverBy() {
		return chqDeliverBy;
	}

	public void setChqDeliverBy(String chqDeliverBy) {
		this.chqDeliverBy = chqDeliverBy;
	}

	public String getChqDeliveryLog() {
		return chqDeliveryLog;
	}

	public void setChqDeliveryLog(String chqDeliveryLog) {
		this.chqDeliveryLog = chqDeliveryLog;
	}

	public String getPmtReference() {
		return pmtReference;
	}

	public void setPmtReference(String pmtReference) {
		this.pmtReference = pmtReference;
	}

	public Date getVoucherProc() {
		return voucherProc;
	}

	public void setVoucherProc(Date voucherProc) {
		this.voucherProc = voucherProc;
	}

	public String getVoucherProcBy() {
		return voucherProcBy;
	}

	public void setVoucherProcBy(String voucherProcBy) {
		this.voucherProcBy = voucherProcBy;
	}

	public String getVoucherProcLog() {
		return voucherProcLog;
	}

	public void setVoucherProcLog(String voucherProcLog) {
		this.voucherProcLog = voucherProcLog;
	}

	public String getVoucherReference() {
		return voucherReference;
	}

	public void setVoucherReference(String voucherReference) {
		this.voucherReference = voucherReference;
	}

}
