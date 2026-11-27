package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrBatchPaymentDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1227193314419814286L;
	private Integer crID;
	private Date processDate;
	private String prodessDetail;

	public Integer getCrID() {
		return crID;
	}

	public void setCrID(Integer crID) {
		this.crID = crID;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getProdessDetail() {
		return prodessDetail;
	}

	public void setProdessDetail(String prodessDetail) {
		this.prodessDetail = prodessDetail;
	}

}
