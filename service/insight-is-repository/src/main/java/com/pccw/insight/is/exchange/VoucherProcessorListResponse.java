package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VoucherProcessorListResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6190666739147916498L;
	
	@JsonProperty("voucher_processors")
	private List<UserCommonResponse> voucherProcessors;

	public List<UserCommonResponse> getVoucherProcessors() {
		return voucherProcessors;
	}

	public void setVoucherProcessors(List<UserCommonResponse> voucherProcessors) {
		this.voucherProcessors = voucherProcessors;
	}

}
