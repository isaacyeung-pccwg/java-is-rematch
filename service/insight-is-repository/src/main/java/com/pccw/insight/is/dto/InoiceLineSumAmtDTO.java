package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class InoiceLineSumAmtDTO implements Serializable {



	/**
	 * 
	 */
	private static final long serialVersionUID = -194742001525984770L;
	
	
	private BigDecimal sumInvLineAmt;
	private BigDecimal sumDisputeAmt;
	
	public BigDecimal getSumInvLineAmt() {
		return sumInvLineAmt;
	}
	public void setSumInvLineAmt(BigDecimal sumInvLineAmt) {
		this.sumInvLineAmt = sumInvLineAmt;
	}
	public BigDecimal getSumDisputeAmt() {
		return sumDisputeAmt;
	}
	public void setSumDisputeAmt(BigDecimal sumDisputeAmt) {
		this.sumDisputeAmt = sumDisputeAmt;
	}
	
}
