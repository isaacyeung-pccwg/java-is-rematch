package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class CNOriginalInvoiceReceivingInfoDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6620113308841045042L;
	
	private Integer id;
	private Integer ciMatchID;
	private Integer ciMatchReceiptID;
	private Integer originalInvoiceID;
	private Integer receiptID;
	private Integer costItemID;
	private Timestamp receiveDate;
	private Timestamp confirmDate;
	private Timestamp reDateFrom;
	private Timestamp reDateTo;
	private String confirmFlag;
	private String handShakeFlag;
	private String epicorReceiptID;
	private Double mPaidQuantity;
	private Double mCrdQuantity;
	private Double mCrdRemainingQuantity;

	public Integer getOriginalInvoiceID() {
		return originalInvoiceID;
	}

	public void setOriginalInvoiceID(Integer originalInvoiceID) {
		this.originalInvoiceID = originalInvoiceID;
	}

	public Integer getReceiptID() {
		return receiptID;
	}

	public void setReceiptID(Integer receiptID) {
		this.receiptID = receiptID;
	}

	public Integer getCostItemID() {
		return costItemID;
	}

	public void setCostItemID(Integer costItemID) {
		this.costItemID = costItemID;
	}

	public Timestamp getReceiveDate() {
		return receiveDate;
	}

	public void setReceiveDate(Timestamp receiveDate) {
		this.receiveDate = receiveDate;
	}

	public Timestamp getConfirmDate() {
		return confirmDate;
	}

	public void setConfirmDate(Timestamp confirmDate) {
		this.confirmDate = confirmDate;
	}

	public Timestamp getReDateFrom() {
		return reDateFrom;
	}

	public void setReDateFrom(Timestamp reDateFrom) {
		this.reDateFrom = reDateFrom;
	}

	public Timestamp getReDateTo() {
		return reDateTo;
	}

	public void setReDateTo(Timestamp reDateTo) {
		this.reDateTo = reDateTo;
	}

	public String getConfirmFlag() {
		return confirmFlag;
	}

	public void setConfirmFlag(String confirmFlag) {
		this.confirmFlag = confirmFlag;
	}

	public String getHandShakeFlag() {
		return handShakeFlag;
	}

	public void setHandShakeFlag(String handShakeFlag) {
		this.handShakeFlag = handShakeFlag;
	}

	public String getEpicorReceiptID() {
		return epicorReceiptID;
	}

	public void setEpicorReceiptID(String epicorReceiptID) {
		this.epicorReceiptID = epicorReceiptID;
	}

	public Double getmPaidQuantity() {
		return mPaidQuantity;
	}

	public void setmPaidQuantity(Double mPaidQuantity) {
		this.mPaidQuantity = mPaidQuantity;
	}

	public Double getmCrdQuantity() {
		return mCrdQuantity;
	}

	public void setmCrdQuantity(Double mCrdQuantity) {
		this.mCrdQuantity = mCrdQuantity;
	}

	public Double getmCrdRemainingQuantity() {
		return mCrdRemainingQuantity;
	}

	public void setmCrdRemainingQuantity(Double mCrdRemainingQuantity) {
		this.mCrdRemainingQuantity = mCrdRemainingQuantity;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getCiMatchID() {
		return ciMatchID;
	}

	public void setCiMatchID(Integer ciMatchID) {
		this.ciMatchID = ciMatchID;
	}

	public Integer getCiMatchReceiptID() {
		return ciMatchReceiptID;
	}

	public void setCiMatchReceiptID(Integer ciMatchReceiptID) {
		this.ciMatchReceiptID = ciMatchReceiptID;
	}

}
