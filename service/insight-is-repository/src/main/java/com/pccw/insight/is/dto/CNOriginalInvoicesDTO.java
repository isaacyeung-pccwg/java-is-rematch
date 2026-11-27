package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.exchange.SelectedIdRequest;

public class CNOriginalInvoicesDTO  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<SelectedIdDTO> selectedIdList;
	
	private Integer lineItemId;
	
	private Integer signedCompanyId;

	public List<SelectedIdDTO> getSelectedIdList() {
		return selectedIdList;
	}

	public void setSelectedIdList(List<SelectedIdDTO> selectedIdList) {
		this.selectedIdList = selectedIdList;
	}
	
	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public Integer getSignedCompanyId() {
		return signedCompanyId;
	}

	public void setSignedCompanyId(Integer signedCompanyId) {
		this.signedCompanyId = signedCompanyId;
	}
}
