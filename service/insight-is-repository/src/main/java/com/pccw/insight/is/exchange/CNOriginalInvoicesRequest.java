package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CNOriginalInvoicesRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5036019696494373952L;

	@JsonProperty(value = "line_item_id")
	@NotNull
	private Integer lineItemId;
	
	@JsonProperty(value = "selected_id_list")
	@NotNull
	private List<SelectedIdRequest> selectedIdList;
	
	@JsonProperty(value = "type")
	@NotNull
	private String type;
	
	@JsonProperty(value = "signed_company_id")
	@NotNull
	private Integer signedCompanyId;

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public List<SelectedIdRequest> getSelectedIdList() {
		return selectedIdList;
	}

	public void setSelectedIdList(List<SelectedIdRequest> selectedIdList) {
		this.selectedIdList = selectedIdList;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Integer getSignedCompanyId() {
		return signedCompanyId;
	}

	public void setSignedCompanyId(Integer signedCompanyId) {
		this.signedCompanyId = signedCompanyId;
	}
}
