package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class TempImportPaymentReferenceDTO implements Serializable{

	private static final long serialVersionUID = 2848247283968501826L;

	private int index;
	private String companyName;
	private String distNum;
	private String voName;
	private BigDecimal amount;
	private String message;
	public int getIndex() {
		return index;
	}
	public void setIndex(int index) {
		this.index = index;
	}
	public String getDistNum() {
		return distNum;
	}
	public void setDistNum(String distNum) {
		this.distNum = distNum;
	}
	public String getVoName() {
		return voName;
	}
	public void setVoName(String voName) {
		this.voName = voName;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
}
