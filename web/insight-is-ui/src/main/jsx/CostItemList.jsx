import React from 'react'
import moment from 'moment'
import util from './js/util.js'

export default class CostItemList extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    
		                 totalCount : 0
						 ,invoiceId : 0
						 
						 ,prevRowClassName : ''
						 ,selectedCiId : new Array()
		
		             };
       
		this.clickedCiId = this.clickedCiId.bind(this);
    }


	clickedCiId(event){
		
		var index = this.state.selectedCiId.indexOf(parseInt(event.target.id));
		
		var shouldAdd = true;
		for(var i=0;i<this.props.ciRowsOnMatchingScreen.length;i++){
			if(parseInt(this.props.ciRowsOnMatchingScreen[i].id)== parseInt(event.target.id)){
			 alert('CI '+event.target.id + ' is already in the matching list!' );	
			 event.target.checked=false;
			 break;
			}
		}
		
		if(shouldAdd){
		  if(event.target.checked){	
		    if(index == -1){
		      this.state.selectedCiId.push(parseInt(event.target.id));
		    }
		  }else{
		    if(index > -1){ 
		     this.state.selectedCiId.splice(index, 1)     
		    }
		  }
		  //alert(this.state.selectedCiId.length +' After: ' + this.state.selectedCiId);
		  //event.preventDefault();
	      this.props.clickedCostItem(this.state.selectedCiId);
	    }
	}
	
    render() {
        return(
		
		   <div id="divCostItemList" className="costItemDiv">
		    
			{(this.props.costItemList !=null && this.props.costItemList.length>0) ? 
			 
		    (
		    <div>	
			<div>
			 <table className="search-result-header" width="100%" border="0" cellspacing="0" cellpadding="0">
			  <tr>
			   <td width="100%">Search Results</td>
			  </tr>
             </table>
		    </div>
			<div id="searchResultTable" className="ciRsDiv">
		    <table className="invRsTable">
			 <tr className="search-result-column">
			  <td></td>
			  <td>Cost Item ID</td>
			  <td>Description</td>
			  <td>Vendor Circuit ID</td>
			  <td>Vendor Order Ref. Number</td>
			  <td>Start Date</td>
			  <td>End Date</td>
			  <td>Currency</td>
			  <td>Unit Price</td>
			  <td>Quantity</td>
			  <td>Amount</td>
			  <td>Charge To Company</td>
			  <td>Vendor</td>
			  <td>SR Number</td>
			  <td>PO Number</td>
			  <td>PR ID</td>
			  <td>PCCWG Service ID</td>
			  <td>Status</td>
			  <td>Requestor</td>
			 </tr>
             {
				 this.props.costItemList.map(
			      function(item,index){
					    return <tr className={ index%2==1 ? "table_line_a" : "table_line_b"}>
						           <td><input id={item.id} type="checkbox" onClick={this.clickedCiId}/></td>
								   <td>{item.id}</td>
								   <td>{item.description}</td>
								   <td>{item.vendorCircuitId}</td>
								   <td>{item.vendorDocNum}</td>
								   <td>{item.startdate==null ? '' : moment(item.startdate).format("DD-MMM-YYYY")}</td>
								   <td>{item.enddate==null ? '' : moment(item.enddate).format("DD-MMM-YYYY")}</td>
                                   <td>{item.currency}</td>
								   <td>{util.formatAmt(item.unitCost,2)}</td>
								   <td>{item.quantity}</td>
								   <td>{util.formatAmt(item.amount,2)}</td>
								   <td>{item.coName}</td>
								   <td>{item.vendorCode}</td>
								   <td>{item.srNum}</td>
                                   <td>{item.ponum}</td>								   
								   <td>{item.reqID}</td>	
								   <td>{item.pccwgServiceId}</td>	
                                   <td>{item.itemstatus}</td>	
                                   <td>{item.staffName}</td>								   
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
