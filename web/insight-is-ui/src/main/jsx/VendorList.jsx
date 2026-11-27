import React from 'react'
import moment from 'moment'
import util from './js/util.js'

export default class VendorList extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    
		                 totalCount : 0
						 ,invoiceId : 0
						 
						 ,prevRowClassName : ''
						 ,selectedCiId : new Array()
		
		             };
       
		this.clickedVendorRow = this.clickedVendorRow.bind(this);
    }

	clickedVendorRow(event){
		event.preventDefault();
	   
		//alert('target: '+event.target+ ' id: '+ event.target.id);
		var vendorCode='';
		
		if( event.target instanceof HTMLTableCellElement){
		  vendorCode= event.target.parentNode.id;
		}
		
		var vendorName='';
		
	    for(var i=0;i<this.props.vendorList.length;i++){
		   if (this.props.vendorList[i].epicor_vendor_code==vendorCode){
			   vendorName=this.props.vendorList[i].vendor_name;
		       break;
		   }
	    }
		
		var vendorDisplayStr= vendorCode + '('+ vendorName +' )';
		this.props.setVendor(vendorCode, vendorDisplayStr)
		
		
	}
	
    render() {
        return(
		
		   <div id="divVendorList" className="costItemDiv">
		    
			{(this.props.vendorList !=null && this.props.vendorList.length>0) ? 
			 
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
		    <table className="vendorRsTable">
			 <tr className="search-result-column">
			  <td width="120px">Epicor Vendor Code</td>
			  <td width="120px">Vendor Name</td>
			  <td width="300px">Address</td>
			  <td width="120px">Vendor Group Name</td>
			  <td width="70px">Vendor Group ID</td>
			  <td width="150px">Payment Group Name</td>
			  <td>Payment Group ID</td>
			 </tr>
             {
				 this.props.vendorList.map(
			      function(item,index){
					    return <tr id={item.epicor_vendor_code} className={ index%2==1 ? "table_line_a" : "table_line_b"} onClick={this.clickedVendorRow}>
								   <td>{item.epicor_vendor_code}</td>
								   <td>{item.vendor_name}</td>
								   <td>{item.vendor_addr}</td>
								   <td>{item.vendor_group_name}</td>
								   <td>{item.vendor_group_id}</td>
								   <td>{item.payment_group_name}</td>
								   <td>{item.payment_group_id}</td>						   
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
