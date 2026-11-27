import React from 'react'
import dateFormat from 'dateFormat'
import util from './js/util.js'

export default class InvoiceList extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    
		                 totalCount : 0
						 ,invoiceId : 0
						 
						 ,prevRowClassName : ''
						 
		             };
       // this.mouseOverRow = this.mouseOverRow.bind(this);
	//	this.mouseOutRow = this.mouseOutRow.bind(this);
		this.clickedIsId = this.clickedIsId.bind(this);
    }

	
	/*
	mouseOverRow(event){
		event.preventDefault();
		this.setState({prevRowClassName:event.target.parentNode.className});
		event.target.parentNode.className='line_mouserover';
		
	}
	
	mouseOutRow(event){
		event.preventDefault();
		event.target.parentNode.className=this.state.prevRowClassName;
	}
	*/
	clickedIsId(event){
		event.preventDefault();
		this.props.isNoClicked(event.target.id,event.target.firstChild.nodeValue);
	}
	
    render() {
        return(
		
		   <div id="divInvoiceList">
		    
			{(this.props.invoiceList !=null && this.props.invoiceList.length>0) ? 
			 
		    (
		    <div>	
			<div>
			 <table className="search-result-header" width="100%" border="0" cellspacing="0" cellpadding="0">
			  <tr>
			   <td width="100%">Search Results</td>
			  </tr>
             </table>
		    </div>
			<div id="searchResultTable" className="invRsDiv">
		    <table className="invRsTable">
			 <tr className="search-result-column">
			  <td>IS ID</td>
			  <td>Invoice Status</td>
			  <td>Payment Flag</td>
			  <td>Charge To Company</td>
			  <td>VIP</td>
			  <td>Vendor</td>
			  <td>Invoice number</td>
			  <td>Invoice date</td>
			  <td>Payment due date</td>
			  <td>Currency</td>
			  <td>Total Invoiced amount</td>
			  <td>Total Paid amount</td>
			  <td>Total CN offset amount</td>
			  <td>Total Withhold amount</td>
			  <td>Total Payment amount</td>
			  <td>Last Pay Date</td>
			  <td>Creator</td>
			  <td>Functional Verifier</td>
			  <td>CN Verifier</td>
			 </tr>
             {
				 this.props.invoiceList.map(
			      function(item,index){
					    return <tr className={ index%2==1 ? "table_line_a" : "table_line_b"}>
				  <td width="90px"><a className="invline" href="#" id={item.invoice_id} onClick={this.clickedIsId} >{item.invoice_display_id}</a></td>
								   <td width="130px">{item.status}</td>
								   <td width="70px">{item.payment_flag}</td>
							       <td width="330px">{item.signed_company_name}</td>
								   <td width="20px">{item.vip_vendor ? "VIP" : "" }</td>
								   <td width="280px">{item.vendor}</td>
								   <td width="100px">{item.invoice_number}</td>
								   <td width="120px">{dateFormat(item.invoice_date, "dd-mmm-yyyy")}</td>
								   <td width="120px">{dateFormat(item.payment_due_date, "dd-mmm-yyyy")}</td>
								   <td width="150px">{item.currency}</td>
								   <td width="120px">{util.formatAmt(item.invoiced_amount,2) }</td>
								   <td width="150px">{util.formatAmt(item.total_paid_amount,2) }</td>
								   <td width="150px">{util.formatAmt(item.total_credit_note_offset_amount,2) }</td>
								   <td width="100px">{util.formatAmt(item.total_withhold_amount,2) }</td>
								   <td width="100px">{util.formatAmt(item.total_payment_amount,2) }</td>
								   <td width="120px"></td>
								   <td width="200px">{item.create_user}</td>
								   <td width="200px">{item.functional_verifier}</td>
								   <td width="200px">{item.cn_verifier}</td>
							   </tr>;
				  }, this  
			    )
			}
			</table>
		   </div>
		   </div>
			) 
			: null }
		   </div>  
		   
        );
    }
}
