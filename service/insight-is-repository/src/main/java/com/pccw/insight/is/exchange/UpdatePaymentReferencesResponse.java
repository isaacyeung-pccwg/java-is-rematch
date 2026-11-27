package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.dto.DisbursementNumberListDTO;


public class UpdatePaymentReferencesResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5912374786126351220L;


	
	@JsonProperty("disbursement_number_list")
	private List<DisbursementNumberListDTO> disbursementNumberList;



	public List<DisbursementNumberListDTO> getDisbursementNumberList() {
		return disbursementNumberList;
	}



	public void setDisbursementNumberList(
			List<DisbursementNumberListDTO> disbursementNumberList) {
		this.disbursementNumberList = disbursementNumberList;
	}






	
	
	



}
