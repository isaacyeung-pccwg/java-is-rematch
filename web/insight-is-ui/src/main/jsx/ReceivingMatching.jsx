import React from 'react'
import moment from 'moment'
import util from './js/util.js'
import $ from 'jquery'

export default class ReceivingMatching extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    
		
		                  loadingIconInitStyle : {display: 'none'}
						 ,confirmButtonDisabled: true
		                 ,totalCount : 0
						
						 
						// ,receivingInfoList : new Array()
					     ,pageNo : 1
					     ,pageSize : 20
					     ,offset : 0 
					     ,totalCount : 0
					     ,curPageCount : 0
					     ,totalPage : 0
					    
		             };
       	
	   this.receivingPaQuantityChanged = this.receivingPaQuantityChanged.bind(this);
    }
	
	receivingPaQuantityChanged(idx, event){
	
	    event.preventDefault();
	  
	    //alert(this.state.costItemList[idx].paAmount);
	
		var paQty=event.target.value;
		
		if(util.isNumeric(event.target.value) ){
		
		 $('#receivingPaQuantity'+idx).val(util.formatAmt(paQty,4)) ;
		 
		 this.props.updateReceivingPaQuantity(paQty, idx, this.props.highlightedCostItemRowIdx);
		 //var amt=paQty * this.state.costItemList[idx].unitCost;
		 //this.state.costItemList[idx].paAmount = amt;
		
		 //var amtUsd = amt * this.state.costItemList[idx].ciExchangeRate;
		 //this.state.costItemList[idx].paAmountUsd =  amtUsd;
		
	     //$('#ciPaAmount'+idx).val(util.formatAmt(amt,2)) ;
 		 //$('#ciPaAmountUsd'+idx).text(util.formatAmt(amtUsd,2));
		
		}else{
		  alert("Invalid format for Receiving Pay Quantity at item "+(idx+1));
          return false;		  
		}
	}


    render() {
        return(
		
		   <div id="divReceivingMatchingInfo">
		 
			<div className="matchHdrDiv">
			     Receiving Information
		    </div>
			
			{(this.props.infoList !=null && this.props.infoList.length>0) ? 
			 
		    (
		    <div className="costItemMatchDiv">	
			
			<div id="searchResultTable" className="ciMatchRsDiv">
		    <table width="1500px">
			 <tr className="result-header">
			  <td colSpan={1}></td>
			  <td colSpan={3}>Receipt Information</td>
			  <td colSpan={2}>Settled Information</td>
			  <td colSpan={1}>Pay This Time</td>
			  <td colSpan={4}>User</td>
			 </tr>
			 <tr className="result-header">
			  <td width="70px">Num</td>
			  <td width="120px">Date From</td>
			  <td width="120px">Date To</td>
			  <td width="100px">Quantity</td>
			  <td width="100px">Settled Quantity</td>
			  <td width="100px">Remaining Quantity</td>
			  <td width="150px">Quantity</td>
			  <td>Create User</td>
			  <td>Create Date</td>
			  <td>Last Update User</td>
			  <td>Last Update Date</td>
			 </tr>
             {
				 this.props.infoList.map(
			      function(item,index){
					    return <tr className={ index%2==1 ? "ci_line_a" : "ci_line_b"} >
						           <td>{index+1}</td>
						        
								   <td>{item.reDateFrom==null ? null : moment(item.reDateFrom).format("DD-MMM-YYYY")}</td>
								   <td>{item.reDateTo==null ? null : moment(item.reDateTo).format("DD-MMM-YYYY")}</td>
								   <td>{util.formatAmt(item.reQuantity,4)}</td>
								   <td>{util.formatAmt(item.seQuantity,4)}</td>
								   <td>{util.formatAmt(item.remainQty,4)}</td>
									
								{this.props.receivingEditable	 ?
								  (	
								   <td><input type="text" size="10" id={"receivingPaQuantity"+index} defaultValue={(item.paQuantity==null || item.paQuantity=='') ? null : util.formatAmt(item.paQuantity,4) }
								        onBlur={event => this.receivingPaQuantityChanged(index,event)}/></td>
								   )
								  :
								  (<td>{(item.paQuantity==null || item.paQuantity=='') ? null : util.formatAmt(item.paQuantity,4)}</td>)
								}
								  
								   <td>{item.createUserName}</td>
								   <td>{item.createDate==null ? null : moment(item.createDate).format("DD-MMM-YYYY HH:mm:ss")}</td>
								   <td>{item.updateUserName}</td>
								   <td>{item.lastUpdDate==null ? null : moment(item.lastUpdDate).format("DD-MMM-YYYY HH:mm:ss")}</td>
									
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
