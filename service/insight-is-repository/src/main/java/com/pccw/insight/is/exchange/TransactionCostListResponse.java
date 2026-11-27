package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TransactionCostListResponse implements Serializable{


	/**
	 * 
	 */
	private static final long serialVersionUID = 3337319374193315439L;
	
	@JsonProperty("tx_code_list")
	private List<TransactionCostResponse> transactionCostList;

	public List<TransactionCostResponse> getTransactionCostList() {
		return transactionCostList;
	}

	public void setTransactionCostList(List<TransactionCostResponse> transactionCostList) {
		this.transactionCostList = transactionCostList;
	}
	

}
