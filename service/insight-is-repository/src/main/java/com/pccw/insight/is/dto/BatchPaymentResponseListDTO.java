package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.List;

public class BatchPaymentResponseListDTO  implements Serializable{

	private static final long serialVersionUID = 3233441065537256078L;
	private List<BatchPaymentResponseDTO> paymentList;

	public List<BatchPaymentResponseDTO> getPaymentList() {
		return paymentList;
	}

	public void setPaymentList(List<BatchPaymentResponseDTO> paymentList) {
		this.paymentList = paymentList;
	}
}
