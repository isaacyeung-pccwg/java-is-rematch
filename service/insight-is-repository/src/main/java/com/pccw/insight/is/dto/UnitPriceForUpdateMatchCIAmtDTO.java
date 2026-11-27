package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class UnitPriceForUpdateMatchCIAmtDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -9207349099341043132L;
	
	private BigDecimal orUnitPrice; 
	private BigDecimal reQuantity;
	
	public BigDecimal getOrUnitPrice() {
		return orUnitPrice;
	}
	public void setOrUnitPrice(BigDecimal orUnitPrice) {
		this.orUnitPrice = orUnitPrice;
	}
	public BigDecimal getReQuantity() {
		return reQuantity;
	}
	public void setReQuantity(BigDecimal reQuantity) {
		this.reQuantity = reQuantity;
	}
	

}
