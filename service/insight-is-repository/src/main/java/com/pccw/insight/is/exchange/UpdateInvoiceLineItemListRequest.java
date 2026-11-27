package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateInvoiceLineItemListRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -38837937445472640L;

	@JsonProperty("invoice_id")
	private Integer invoiceId;
	
	@JsonProperty("signed_company_Id")
	private Integer signedCompId;
	
	@JsonProperty("line_item_list")
	private List<UpdateInvoiceLineItemRequest> lineItemList;
	
	@JsonProperty("delete_item_list")
	private List<DeleteInvoiceItemRequest> delItemList;
	
	@JsonProperty("next_action")
	private String nextAction;
	
	@JsonProperty("next_action_parm")
	private String nextActionParm;
	
	@JsonProperty("next_action_objstep")
	private String nextActionObjStep;
	
	@JsonProperty("invoice_status_value")
	private String invoiceStatusValue;
	
	@JsonProperty("inv_current_step")
	private Integer invCurrentStep;

	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

	public List<UpdateInvoiceLineItemRequest> getLineItemList() {
		return lineItemList;
	}

	public void setLineItemList(List<UpdateInvoiceLineItemRequest> lineItemList) {
		this.lineItemList = lineItemList;
	}

	public Integer getSignedCompId() {
		return signedCompId;
	}

	public void setSignedCompId(Integer signedCompId) {
		this.signedCompId = signedCompId;
	}

	public List<DeleteInvoiceItemRequest> getDelItemList() {
		return delItemList;
	}

	public void setDelItemList(List<DeleteInvoiceItemRequest> delItemList) {
		this.delItemList = delItemList;
	}

	public String getNextAction() {
		return nextAction;
	}

	public void setNextAction(String nextAction) {
		this.nextAction = nextAction;
	}

	public String getNextActionObjStep() {
		return nextActionObjStep;
	}

	public void setNextActionObjStep(String nextActionObjStep) {
		this.nextActionObjStep = nextActionObjStep;
	}

	public String getNextActionParm() {
		return nextActionParm;
	}

	public void setNextActionParm(String nextActionParm) {
		this.nextActionParm = nextActionParm;
	}

	public String getInvoiceStatusValue() {
		return invoiceStatusValue;
	}

	public void setInvoiceStatusValue(String invoiceStatusValue) {
		this.invoiceStatusValue = invoiceStatusValue;
	}

	public Integer getInvCurrentStep() {
		return invCurrentStep;
	}

	public void setInvCurrentStep(Integer invCurrentStep) {
		this.invCurrentStep = invCurrentStep;
	}
}
