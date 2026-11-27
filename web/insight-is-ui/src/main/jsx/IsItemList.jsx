import React from 'react'
import moment from 'moment'
import util from './js/util.js'

export default class IsItemList extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    
		                 totalCount : 0
						 ,invoiceId : 0
						 
						 ,prevRowClassName : ''
						 ,filterBy : ''
						 ,lineItems : []
						 
		             };
     
		this.clickedIsId = this.clickedIsId.bind(this);
		this.getRematchStatus = this.getRematchStatus.bind(this);
		this.handleSort = this.handleSort.bind(this);
    }

	
	
	clickedIsId(event){
		event.preventDefault();
	   
		//alert('target: '+event.target+ ' id: '+ event.target.id);
		var oid='';
		
		if( event.target instanceof HTMLTableCellElement){
		  oid= event.target.parentNode.id;
		}
		
		//alert(oid);
		
		this.props.funcDisplayLineDetailPanel(true, this.props.itemList, oid);
	}
	
	getRematchStatus(item){
	   var status='N/A';
	   
	   if(parseInt(item.tax_flag) == 21 || parseInt(item.tax_flag) >= 41){
        if(item.rematchableAmt>0 && item.line_status_in_db==''){
          status= "Unmatched";
        }else if(item.line_status_in_db=='Partially Re-matched'){
          status= "Partially Re-matched";
	    }else if(item.line_status_in_db=='Fully Re-matched'){	   
	      status= "Fully Re-matched";
	    }
	   }
	   return status;
		
	}
	
	componentDidMount(){
//		alert(this.state.filterBy);
		
		
		  this.setState({filterBy :'Partially Re-matched'
		                ,lineItems : [] }, function(){ this.setState({lineItems : this.props.itemList});} );
	    
	}
	
    componentWillReceiveProps(){
	   	 this.setState({lineItems : [] }, function(){ this.setState({lineItems : this.props.itemList});} );
	}
	
	handleSort(event){
		event.preventDefault();
		this.setState({filterBy :event.target.value 
		                ,lineItems : [] }, function(){ this.setState({lineItems : this.props.itemList});} );
	
	}
	
    render() {
        return(
		
		   <div id="divIsItemList"> 
		    
			{(this.props.itemList !=null && this.props.itemList.length>0) ? 
			 
		    (
			<div className="lineItemRsDiv">
			
			<table cellpadding="2" border="0">
			  <tr>
			   <td><button className="btn btn-primary" value="Partially Re-matched" onClick={this.handleSort}>Partially Matched</button></td>
			   <td><button className="btn btn-primary" value="Fully Re-matched" onClick={this.handleSort}>Fully Matched</button></td>
			   <td><button className="btn btn-primary" value="A" onClick={this.handleSort}>All</button></td>
			   <td align="right"><button className="btn btn-secondary" value="Reload" onClick={(event)=>{event.preventDefault();this.props.reloadLineItems(this.props.invoiceId, true, null);}}>Reload</button></td>
			  </tr>
			</table>
			 
		    <table className="lineItemRsTable">
			 <tr className="search-result-column">
			  <td>Item</td>
			  <td>Rematch Status</td>
			  <td>Line Status</td>
			  <td>Vendor Reference</td>
			  <td>PO Number</td>
			  <td>Period From</td>
			  <td>Period To</td>
			  <td>Item Description</td>
			  <td>Charged Amount</td>
			  <td>Charged Amount (USD)</td>
			  <td>Paid Amount</td>
			  <td>Paid Amount (USD)</td>
			  <td>Payment Amount</td>
			  <td>Payment Amount (USD)</td>
			  <td>Disputed Amount</td>
			  <td>Disputed Amount (USD)</td>
			  <td>Credit note offset amount</td>
			  <td>Credit note offset amount (USD)</td>
			  <td>Withhold amount</td>
			  <td>Withhold amount (USD)</td>
			  <td>G/L Code</td>
			 </tr>
             {
				 this.state.lineItems.map(
			      function(item,index){
					    return  ( ((this.state.filterBy==item.line_status_in_db) 
						            ||(this.state.filterBy=='Partially Re-matched' &&  item.rematchableAmt>0 && (item.line_status_in_db=='Partially Re-matched' || item.line_status_in_db=='') && (item.tax_flag == 21 || item.tax_flag >= 41)) /*partial and unmatched*/
									||this.state.filterBy=='A')  ? 
						 (
						 <tr id={item.id} height="25px" className={ index%2==1 ? "table_line_a" : "table_line_b"} onClick={this.clickedIsId}>
				                   <td width="20px">{item.line_no}</td>
								   <td width="100px">{this.getRematchStatus(item)}</td>
								   <td width="200px">{item.line_status}</td>
								   <td width="150px">{item.vendor_ref}</td>
							       <td width="80px">{item.po_no}</td>
								   <td width="80px">{item.period_from==null? null : moment(item.period_from).format("DD-MMM-YYYY") }</td>
								   <td width="80px">{item.period_to==null? null : moment(item.period_to).format("DD-MMM-YYYY") }</td>
								   <td width="80px">{item.desc}</td>
								   <td width="80px">{util.formatAmt(item.invoice_amt,2)}</td>
								   <td width="80px">{util.formatAmt(item.invoice_amt_usd,2)}</td>
								   <td width="80px">{util.formatAmt(item.paid_amt,2)}</td>
								   <td width="80px">{util.formatAmt(item.paid_amt_usd,2)}</td>
								   <td width="80px">{util.formatAmt(item.payment_amt,2)}</td>
								   <td width="80px">{util.formatAmt(item.payment_amt_usd,2)}</td>
								   <td width="80px">{util.formatAmt(item.disputed_amt,2)}</td>
								   <td width="80px">{util.formatAmt(item.disputed_amt_usd,2)}</td>
                                   <td width="80px">{util.formatAmt(item.cn_offset_amt,2)}</td>
								   <td width="80px">{util.formatAmt(item.cn_offset_amt_usd,2)}</td>
								   <td width="80px">{util.formatAmt(item.with_hold_amt,2)}</td>
								   <td width="80px">{util.formatAmt(item.with_hold_amt_usd,2)}</td>
								   <td width="80px">{item.gl_code}</td>
							   </tr>
							   
							  ) : null
							   )
				  }, this  
			    )
			}
			</table>
		   </div>
			) 
			: null }
		   </div>  
		   
        );
    }
}
