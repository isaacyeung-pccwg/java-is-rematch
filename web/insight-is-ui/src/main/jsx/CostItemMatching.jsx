import React from 'react'
import moment from 'moment'
import util from './js/util.js'
import $ from 'jquery'

import ReceivingMatching from './ReceivingMatching.jsx'

export default class CostItemMatching extends React.Component {
    constructor(props) {
        super(props);

        this.state = {

		                  loadingIconInitStyle : {display: 'none'}
						 ,confirmButtonDisabled: true
		                 ,totalCount : 0
						 ,invoiceId : 0

						 ,costItemList : this.props.ciRows
						 ,receivingInfoList : []

						 ,highlightedCostItemRowIdx : 0

						 ,chargeAmt : 0
						 ,chargeAmtUsd : 0
						 ,paidAmt : 0
						 ,paidAmtUsd : 0
						 ,rematchableAmt : 0
						 ,rematchableAmtUsd :0
						 ,remainingRematchAmt : 0
						 ,remainingRematchAmtUsd : 0
						 ,linestatus : ''

						 ,receivingEditable :false

						 ,totalPaAmount : 0

						 ,reloadedLineItems : []

						 ,pageNo : 1
					     ,pageSize : 20
					     ,offset : 0
					     ,totalCount : 0
					     ,curPageCount : 0
					     ,totalPage : 0

						// ,deletedMatchCiIds : new Array()
		             };

		this.clickedIsId = this.clickedIsId.bind(this);
		this.saveMatchingInfo = this.saveMatchingInfo.bind(this);
		this.confirmRematch = this.confirmRematch.bind(this);
		this.paQuantityChanged = this.paQuantityChanged.bind(this);
		this.paAmountChanged = this.paAmountChanged.bind(this);

		this.clickedCostItemRow = this.clickedCostItemRow.bind(this);
		this.updateReceivingPaQuantity = this.updateReceivingPaQuantity.bind(this);
	    this.deleteCostItem = this.deleteCostItem.bind(this);
		this.clickedCiInput = this.clickedCiInput.bind(this);
    }

    getRematchStatus(linestatus,rematchableAmt){
	   var status='N/A';

        if(rematchableAmt>0 && linestatus==''){
          status= "Unmatched";
        }else if(linestatus=='Partially Re-matched'){
          status= "Partially Re-matched";
	    }else if(linestatus=='Fully Re-matched'){
	      status= "Fully Re-matched";
	    }

	   return status;

	}



	componentDidMount(){

      //alert('componentDidMount');
	  this.getLineStatus();
	  //set header amounts
      this.setHeaderAmounts();

	  //highlight the first cost item info line
	  if(this.state.costItemList!=null && this.state.costItemList.length>0){
	   $('#0').attr("class", "ci_line_selected" );

	    this.setState({receivingInfoList:[]},
			   function(){
			     //alert(this.state.costItemList[0].id+ ' ' + this.state.costItemList[0].receivingInfoList);
				 this.setState({receivingInfoList: this.state.costItemList[0].receivingInfoList
				  ,receivingEditable: (parseInt(this.state.costItemList[0].voucherId) > 0 && parseInt(this.state.costItemList[0].voucherLine)!=999999) ? false : true
				  });
			   }
		);


	   this.calTotalPaAmount();
	   //alert('ciid: '+ this.state.costItemList[0].id + ' matchCiId: ' + this.state.costItemList[0].matchCiId);
	   //this.getReceivingInfo( this.state.costItemList[0].id,  this.state.costItemList[0].matchCiId);
	  }
	}

	getLineStatus(){
	   var lineItem = null;

	   //alert(this.props.lineItems.length);

	   for(var i=0; i<this.props.lineItems.length; i++){
		  if(this.props.lineItems[i].id==this.props.selectedLineItemId){
			 lineItem=this.props.lineItems[i];
			 this.setState({linestatus:lineItem.line_status_in_db});
			 break;
		  }
	  }

	}


	setHeaderAmounts(){
	  var lineItem = null;

	  for(var i=0; i<this.props.lineItems.length; i++){
		  if(this.props.lineItems[i].id==this.props.selectedLineItemId){
			 lineItem=this.props.lineItems[i];
			 break;
		  }
	  }

      this.setState({
		  chargeAmt : lineItem.invoice_amt
		 ,chargeAmtUsd : lineItem.invoice_amt_usd
		 ,paidAmt : lineItem.paid_amt
		 ,paidAmtUsd : lineItem.paid_amt_usd
		 //,withHoldAmt : lineItem.with_hold_amt
		 //,withHoldAmtUsd : lineItem.with_hold_amt_usd
		 ,rematchableAmt : lineItem.rematchableAmt
		 ,rematchableAmtUsd :lineItem.rematchableAmtUsd
		 ,remainingRematchAmt : lineItem.remainingRematchAmt
		 ,remainingRematchAmtUsd : lineItem.remainingRematchAmtUsd
	  });

	}

	clickedIsId(event){
		event.preventDefault();
		this.props.isNoClicked(event.target.id,event.target.firstChild.nodeValue);
	}

	paQuantityChanged(idx, event){

	    event.preventDefault();

	    //alert(this.state.costItemList[idx].paAmount);

		var paQty=event.target.value;

		if(util.isNumeric(event.target.value) ){

		 this.state.costItemList[idx].paQuantity=paQty;

		 var amt=paQty * this.state.costItemList[idx].unitCost;
		 this.state.costItemList[idx].paAmount = amt;

		 var amtUsd = amt * this.state.costItemList[idx].ciExchangeRate;
		 amtUsd = parseFloat(util.formatAmt(amtUsd,2));
		 this.state.costItemList[idx].paAmountUsd =  amtUsd;

	     $('#ciPaAmount'+idx).val(util.formatAmt(amt,2)) ;
 		 $('#ciPaAmountUsd'+idx).text(util.formatAmt(amtUsd,2));

		 //recalculate and set hdr amounts
		 //this.resetHdrAmt();
		 this.calTotalPaAmount();
		 // this.toggleConfirmButton();
		 this.props.updateChangesMade(true);

		 //reset receiving quantity to 0 upon changes of ci quantity
		 this.resetReceivingPaQuantity(this.state.costItemList[idx].receivingInfoList);

		}else{
		  alert("Invalid format for Pay Quantity at "+this.state.costItemList[idx].fullCiId);
		  this.props.updateChangesMade(true);
          return false;
		}
	}

	paAmountChanged(idx, event){

		//this.state.costItemList[idx].paAmount=paAmt;
		 event.preventDefault();

		 var amt = event.target.value.replace(/,/g, '');

		 if( !util.isNumeric(amt)){
		    alert("Invalid format for Pay Amount");
			return false;
		 }else{
			   this.state.costItemList[idx].paAmount = amt * 1; //assign and cast to numeric

			   var amtUsd = this.state.costItemList[idx].paAmount * this.state.costItemList[idx].ciExchangeRate;
		       //var amtUsd = $('#ciPaAmount'+idx).val();
			   this.state.costItemList[idx].paAmountUsd =  amtUsd;
			   $('#ciPaAmountUsd'+idx).text(util.formatAmt(amtUsd,2));

			   //recalculate and set hdr amounts
			   //this.resetHdrAmt();
			   this.calTotalPaAmount();
			   //this.toggleConfirmButton();

			   //update quantity
			   //var newQ = this.state.costItemList[idx].paAmount / this.state.costItemList[idx].unitCost;
			   //this.state.costItemList[idx].paQuantity=newQ;
			   //$('#ciPaQuantity'+idx).val(util.formatAmt(newQ,4));
		 }

		  this.props.updateChangesMade(true);
	}

	toggleConfirmButton(){

		//alert(this.state.rematchableAmt + ' ' + this.state.totalPaAmount);

	  // var remainingMatchAmt = this.state.rematchableAmt - this.state.totalPaAmount;

	   //UAT requirement - 2.	There is 3% (amount) buffer for matching a Cost Item
	   if( Math.abs( (this.state.totalPaAmount - this.state.rematchableAmt)/ this.state.rematchableAmt ) <= 0.03 ){
            this.setState({confirmButtonDisabled : false});
       }else{
            this.setState({confirmButtonDisabled : true});
	   }
	}

	calTotalPaAmount(){

    	 var total=0;

		 for(var i=0; i<this.state.costItemList.length; i++){
          if(this.state.costItemList[i].voucherId == 'undefined'
   		    ||this.state.costItemList[i].voucherId==null
			||parseInt(this.state.costItemList[i].voucherId)==0
		   || parseInt(this.state.costItemList[i].voucherLine)==999999 ){
		   total +=  parseFloat(util.formatAmt(this.state.costItemList[i].paAmount,2).replace(/,/g, ''));
	      }
	     }

		 this.setState({totalPaAmount :  total}
		 ,function(){ this.toggleConfirmButton();});

		 //this.state.totalPaAmount = total;
	     //alert(total + ' ' + this.state.totalPaAmount);


	}


	resetHdrAmt(){

	 var totalPayAmt = 0;
	 var totalPayAmtUsd = 0;

	 for(var i=0; i<this.state.costItemList.length; i++){
		  totalPayAmt +=  parseFloat(util.formatAmt(this.state.costItemList[i].paAmount,2).replace(/,/g, ''));
		  totalPayAmtUsd +=   parseFloat(util.formatAmt(this.state.costItemList[i].paAmountUsd,2).replace(/,/g, ''));
	 }

	/*
	  this.setState(
	    {
		   paymentAmt : totalPayAmt
		  ,paymentAmtUsd : totalPayAmtUsd
		  ,withHoldAmt :  this.state.chargeAmt - totalPayAmt
		  ,withHoldAmtUsd : this.state.chargeAmtUsd - totalPayAmtUsd
	    }
	  );
	 */

	  /*
	 $('#hdrPayAmt').text(util.formatAmt( totalPayAmt,2));
	 $('#hdrPayAmtUsd').text(util.formatAmt( totalPayAmtUsd,2));
	 $('#hdrWithholdAmt').text(util.formatAmt( this.state.chargeAmt - totalPayAmt ,2));
	 $('#hdrWithholdAmtUsd').text(util.formatAmt( this.state.chargeAmtUsd - totalPayAmtUsd,2));
	 */
	}

	updateReceivingPaQuantity(qty, idx, ciRowIdx){

		 this.state.receivingInfoList[idx].paQuantity= qty;

		 var totalReceivingQty= this.getTotalReceivingQty(this.state.receivingInfoList);

		 this.state.costItemList[ciRowIdx].paQuantity= totalReceivingQty;
		 $('#ciPaQuantity'+ciRowIdx).val(util.formatAmt(totalReceivingQty,4)) ;

		 var amt=totalReceivingQty * this.state.costItemList[ciRowIdx].unitCost;
		 this.state.costItemList[ciRowIdx].paAmount = amt;

		 var amtUsd = amt * this.state.costItemList[ciRowIdx].ciExchangeRate;
		 amtUsd = parseFloat(util.formatAmt(amtUsd,2));
		 this.state.costItemList[ciRowIdx].paAmountUsd =  amtUsd;

		 $('#ciPaAmount'+ciRowIdx).val(util.formatAmt(amt,2)) ;
 		 $('#ciPaAmountUsd'+ciRowIdx).text(util.formatAmt(amtUsd,2));

		 //recalculate and set hdr amounts
		 //this.resetHdrAmt();
		 this.calTotalPaAmount();

		 this.props.updateChangesMade(true);

	}

	resetReceivingPaQuantity(receInfoList){
	   for(var i=0; i <	receInfoList.length; i++){
		    receInfoList[i].paQuantity=0;
            $("#receivingPaQuantity"+i).val(0);
	   }
	}

	getTotalReceivingQty(receivingList){
	   var total=0;
	   for(var i=0; i <	receivingList.length; i++){
		   total+= parseFloat((receivingList[i].paQuantity=='' || receivingList[i].paQuantity==null) ? 0: receivingList[i].paQuantity);  //cast to numeric
		   //alert(receivingList[i].paQuantity);
	   }
	   //alert(total);
	   return total;
	}



	confirmRematch(){
		if(confirm('Are you sure to confirm?')){
			 this.saveMatchingInfo(true);
		}
	}

	deleteCostItem(){

		/* find highlighted ci id */
		var highlightedCiId= this.state.costItemList[this.state.highlightedCostItemRowIdx].id;
		var highlightedMatchCiId= this.state.costItemList[this.state.highlightedCostItemRowIdx].matchCiId;
	   // alert('Cost Item id: ' + highlightedCiId);


	    var voucher_id = this.state.costItemList[this.state.highlightedCostItemRowIdx].voucherId;
		var voucher_line = this.state.costItemList[this.state.highlightedCostItemRowIdx].voucherLine;
		var pay_quantity = this.state.costItemList[this.state.highlightedCostItemRowIdx].paQuantity;

	    if(parseInt(voucher_id) > 0 && parseInt(voucher_line) != 999999 && pay_quantity>0){
		   alert('Cannot delete CI'+highlightedCiId + ' because payment has been made!');
		}else{
		  if(confirm('Are you sure to delete CI ' + highlightedCiId+'?')){

			this.state.costItemList.splice(this.state.highlightedCostItemRowIdx, 1) ;

			//alert(this.state.costItemList.length);

			var tempArr = new Array();

			for(var i=0;i<this.state.costItemList.length;i++){
			       	tempArr.push(this.state.costItemList[i]);
			}

			this.setState({costItemList : []}, function(){
			   this.setState({costItemList : tempArr})	;
			});

			if(highlightedMatchCiId!=null && highlightedMatchCiId!='' ){
			   //this.state.deletedMatchCiIds.push(highlightedMatchCiId);
		       this.props.addDeleteMatchCiToList(highlightedMatchCiId);
			}
			//alert(this.state.deletedCiIds);


			this.calTotalPaAmount();
			this.props.updateChangesMade(true);
		  }
	    }
	}


    clickedCiInput(idx,event){

     event.preventDefault();
     //alert('Hello '+idx);
     this.clickedCostItemRow(idx,event);
    }

	saveMatchingInfo(isConfirm){

		//event.preventDefault();

		//alert(isConfirm);

		var status='';

		if(isConfirm==true){
			status='Fully Re-matched';
		}else{
		    status='Partially Re-matched';
		}

	  //recal
  	  this.calTotalPaAmount();

	  this.props.updateChangesMade(false);

	  if(this.checkInput(this.state.costItemList)){


		for(var i=0; i < this.state.costItemList.length; i++){
			console.log('ci id: ' + this.state.costItemList[i].id + ' matchCiId ' +this.state.costItemList[i].matchCiId + ' invLineId: ' +
			     this.state.costItemList[i].invLineId);

			if(this.state.costItemList[i].matchCiId=='' || this.state.costItemList[i].matchCiId== null){
			  //this.insertMatchCI(this.state.costItemList[i]);
			  this.state.costItemList[i].invLineId = this.props.selectedLineItemId;   //need to inject invLineId for insert
			}
			/*
			else{
			  this.updateMatchCI(this.state.costItemList[i]);
			}
			*/
		}

		var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/saveIsMatchCi';

		var input = {
             deletedMatchCiIds : this.props.deletedMatchCiIds
			,costItemList : this.state.costItemList
			,totalPaAmount : this.state.totalPaAmount
			,matchingStatus : status
			,invoiceId : this.props.invoiceId

		}

		var payload = JSON.stringify( input );

		//alert(payload);

        var myInit = { method: 'POST',
               credentials: 'include',
               headers: {
                       'Accept': 'application/json',
                       'Content-Type': 'application/json'
               }
			   ,body: payload
             };

	this.setState({loadingIconInitStyle :  {display: 'block'}});

  fetch(url,myInit)
    .then(function(response) {

		//console.log(response);

    if (response.status >= 400) {
       throw new Error(response.statusText+ " (" +response.status +") url: "+response.url );
    }
    return response.json();
  })
  .then(data=> {
	 console.log('return from is-service/is/saveIsMatchCi');
     console.log(data);
	// this.setState({costItemList: []});  //clear old array first
     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}

					  ,rematchableAmt : data.rematchableAmt
				      ,rematchableAmtUsd : data.rematchableAmtUsd

			          ,remainingRematchAmt : data.remainingRematchAmt
					  ,remainingRematchAmtUsd : data.remainingRematchAmtUsd

					  ,linestatus  : data.line_status_in_db

					  ,totalCount : data.total_count
					  ,curPageCount : data.count
					  ,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	               }, function(){//this.getLineItems(this.props.invoiceId);});
				                    this.reloadMatchedCostItem();
								});

  })
  .catch(err=> {
	  console.log(err);
      this.setState({loadingIconInitStyle :  {display: 'none'}});
	  alert(err);
  });


	  }


    };




	checkInput(ciList){

	  for(var i=0;i<ciList.length;i++){

	    if(ciList[i].paQuantity!=''){
		  if(ciList[i].paQuantity > (( ciList[i].reQuantity - ciList[i].seQuantity) * 1.00 /*1.03*/)){
		   alert("Input Error! Quantity must be less than or equal to \""+( ciList[i].reQuantity - ciList[i].seQuantity)  +"\" for " + ciList[i].fullCiId);
		   return false;
		  }
		}

		if(ciList[i].receivingInfoList!=null){
		 for(var j=0;j<ciList[i].receivingInfoList.length;j++){

			if(ciList[i].receivingInfoList[j].paQuantity!=''){
                  if(ciList[i].receivingInfoList[j].paQuantity >  (ciList[i].receivingInfoList[j].remainQty* 1.00 /*1.03*/)){
		             alert("Input Error! Input quantity is larger than remaining quantity for " + ciList[i].fullCiId + ", Receiving Info line " + (j+1));
		             return false;
		          }
            }
		 }
		}

		/* check paQuantity */
		var totalReceivingQty= this.getTotalReceivingQty(ciList[i].receivingInfoList);
		if( Math.abs(ciList[i].paQuantity - totalReceivingQty) > 0.00001 ){
			 alert("Cost Item (" + ciList[i].fullCiId+") Pay Quantity must be equal to the sum of its receiving quantity");
		     return false;
		}

	  }

	  return true;

	}



 reloadMatchedCostItem() {


	    /* find highlighted ci id */
		var highlightedCiId= 0;



	    if( parseInt(this.state.highlightedCostItemRowIdx)+1 > parseInt(this.state.costItemList.length) ){
		     highlightedCiId = this.state.costItemList[0].id;
		}else{
			 highlightedCiId = this.state.costItemList[this.state.highlightedCostItemRowIdx].id;
		}

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/costItemInfoForMatching/list';

		var input = {
		   // ponum : this.state.ponum
		   //,srnum : this.state.srnum
		   //,prid  : this.state.prid
		   //,pccwgServiceId : this.state.pccwgServiceId
		   //,vendorRef : this.state.vendorRef


		    invLineId : this.props.selectedLineItemId

		   ,offset : 0
           ,limit : 20
           ,sort_by : 'pcc.id'
           ,sort_sequence : 'asc'
		}



		var payload = JSON.stringify( input );

        var myInit = { method: 'POST',
               credentials: 'include',
               headers: {
                       'Accept': 'application/json',
                       'Content-Type': 'application/json'
               }
			   ,body: payload
             };

	this.setState({loadingIconInitStyle :  {display: 'block'}});

  fetch(url,myInit)
    .then(function(response) {
    if (response.status >= 400) {
       throw new Error("Bad response from server");
    }
    return response.json();
  })
  .then(data=> {
     console.log(data);
	 this.setState({costItemList: new Array(),
	                receivingInfoList: new Array()});  //clear old array first

     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}
					  ,costItemList: data.cost_item_info_list
					  ,totalCount : data.total_count
					  ,curPageCount : data.count
					  ,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	               }, function(){

					              this.props.setCiRows(this.state.costItemList);

								  //alert(highlightedCiId);
								  for(var i=0;i<this.state.costItemList.length;i++){
									  if(parseInt(highlightedCiId)==parseInt(this.state.costItemList[i].id)){
								          $('#'+i).attr("class", "ci_line_selected" );
                                          this.setState({highlightedCostItemRowIdx : i });
                                          this.setState({receivingInfoList: this.state.costItemList[i].receivingInfoList
										                ,receivingEditable: (parseInt(this.state.costItemList[i].voucherId) > 0 && parseInt(this.state.costItemList[i].voucherLine)!=999999) ? false : true
													    });

									      break;
									  }
								  }



				                }
				  );

  })
  .catch(err=> {console.log(err);
  });

 }


    clickedCostItemRow(idx,event){
		event.preventDefault();

		//alert('target: '+event.target+ ' id: '+ event.target.id);
		//var idx='';

		//if( event.target instanceof HTMLTableCellElement){
		//  idx = event.target.parentNode.id;

           //alert(idx + ' '+ this.state.costItemList[idx].id );
		   //alert(this.state.costItemList[idx].receivingInfoList.length + ' ' +this.state.costItemList[idx].receivingInfoList);

		  $('#'+this.state.highlightedCostItemRowIdx).attr("class", (this.state.highlightedCostItemRowIdx %2==1 ? "ci_line_a" : "ci_line_b") ); //reset to orginal color


		  if( event.target instanceof HTMLTableCellElement){
		     event.target.parentNode.className='ci_line_selected';
		  }else if ( event.target instanceof HTMLInputElement){
			  var parent1 = event.target.parentNode;
			  var parent2 = parent1.parentNode;
			  //alert(parent1 + ' ' + parent2);
			  parent2.className='ci_line_selected';

		  }


		   this.setState({highlightedCostItemRowIdx : idx });

		    this.setState({receivingInfoList:[]},
			   function(){
				 this.setState({receivingInfoList: this.state.costItemList[this.state.highlightedCostItemRowIdx].receivingInfoList
				                ,receivingEditable: (parseInt(this.state.costItemList[this.state.highlightedCostItemRowIdx].voucherId) > 0 && parseInt(this.state.costItemList[this.state.highlightedCostItemRowIdx].voucherLine)!=999999 )? false : true
				   });
			   }
			);


		 // this.getReceivingInfo( this.state.costItemList[idx].id,  this.state.costItemList[idx].matchCiId);

		//}

	}


    render() {
        return(

		   <div id="divMatchingInfo">

			<div id="loadingIcon" className="loading_overlay" style={this.state.loadingIconInitStyle}>
		     <img src="/ccss/src/css/images/loading.gif"/>
		    </div>

			<div id="errorMsgDiv" className="" style={this.state.errorMsgStyle}></div>

			<div className="matchHdrDiv">
			     Line Item Detail
		    </div>

			<div className="costItemMatchDiv">
		      <div id="searchResultTable" className="ciMatchRsDiv">
		        <table width="1210px">
			        <tr className="result-header">
			            <td width="100px">Charged Amount</td>
			            <td width="100px">Charged Amount (USD)</td>
						<td width="100px">Paid Amount</td>
			            <td width="100px">Paid Amount (USD)</td>
						<td width="165px">Remaining Re-matchable Amount</td>
			            <td width="155px">Remaining Re-matchable Amount (USD)</td>
						<td width="155px">Total Rematchable Amount</td>
			            <td width="155px">Total Rematchable Amount (USD)</td>
						<td width="200px">Rematch Status</td>
					</tr>
					<tr className="ci_line_a">
					    <td>{util.formatAmt(this.state.chargeAmt,2)}</td>
					    <td>{util.formatAmt(this.state.chargeAmtUsd,2)}</td>
						<td id="hdrPayAmt">{util.formatAmt(this.state.paidAmt,2)}</td>
					    <td id="hdrPayAmtUsd">{util.formatAmt(this.state.paidAmtUsd,2)}</td>
						<td id="hdrRemainingRematchAmt">{util.formatAmt(this.state.remainingRematchAmt,2)}</td>
						<td id="hdrRemainingRematchAmtUsd">{util.formatAmt(this.state.remainingRematchAmtUsd,2)}</td>
						<td id="hdrRematchableAmt">{util.formatAmt(this.state.rematchableAmt,2)}</td>
						<td id="hdrRematchableAmtUsd">{util.formatAmt(this.state.rematchableAmtUsd,2)}</td>
						<td><b>{this.getRematchStatus(this.state.linestatus,this.state.rematchableAmt )}</b></td>
					</tr>
				 </table>
              </div>
            </div>

			<div className="matchHdr2Div">
			   <table width="100%">
			     <tr>
				  <td width="90%"><div className="matchHdrTitle">Cost Item Information</div></td>
				  <td width="10%">
				  {(this.state.linestatus=='Fully Re-matched' || this.getRematchStatus(this.state.linestatus,this.state.rematchableAmt )=='N/A') ?
                           null :
                           (<button className="btn-secondary"  onClick={this.deleteCostItem}>Delete</button>)

				  }
				  </td>
				 </tr>
				</table>
			</div>

			{(this.state.costItemList !=null && this.state.costItemList.length>0) ?

		    (
		    <div className="costItemMatchDiv">

			<div id="searchResultTable" className="ciMatchRsDiv">
		    <table width="3000px">
			 <tr className="result-header">
			  <td colSpan={7}></td>
			  <td colSpan={5}>Order Information</td>
			  <td colSpan={3}>Receipt Information</td>
			  <td colSpan={3}>Settled Information</td>
			  <td colSpan={3}>Pay This Time</td>
			  <td colSpan={4}>User</td>
			 </tr>
			 <tr className="result-header">
			  <td>Num</td>
			  <td>Cost Type</td>
			  <td>Cost Item ID</td>
			  <td>Vendor Circuit ID</td>
			  <td>Vendor Order Ref. Number</td>
			  <td>PO Number</td>
			  <td>PO Line Item</td>
			  <td>Currency</td>
			  <td>Unit Price</td>
			  <td>Quantity</td>
			  <td>Amount</td>
			  <td>Amount USD</td>
			  <td>Quantity</td>
			  <td>Amount</td>
			  <td>Amount USD</td>
			  <td>Quantity</td>
			  <td>Amount</td>
			  <td>Amount USD</td>

			  <td>Quantity*</td>
			  <td>Amount*</td>
			  <td>Amount USD</td>

			  <td width="200px">Create User</td>
			  <td width="200px">Create Date</td>
			  <td width="200px">Last Update User</td>
			  <td width="200px">Last Update Date</td>
			 </tr>
             {
				 this.state.costItemList.map(
			      function(item,index){
					    return <tr id={index} className={ index%2==1 ? "ci_line_a" : "ci_line_b"} onClick={event => this.clickedCostItemRow(index, event) }>
						           <td>{index+1}</td>
						           <td>{item.costTypeDesc}</td>
				                   <td>{item.fullCiId}</td>
								   <td>{item.vendorCircuitId}</td>
								   <td>{item.vendorDocNum}</td>
								   <td>{item.ponum}</td>
								   <td>{item.poLineNum}</td>
                                   <td>{item.currency}</td>
								   <td>{util.formatAmt(item.unitCost,4)}</td>
								   <td>{util.formatAmt(item.quantity,4)}</td>
								   <td>{util.formatAmt(item.amount,2)}</td>
								   <td>{util.formatAmt(item.usdAmount,2)}</td>

								   <td>{util.formatAmt(item.reQuantity,4)}</td>
								   <td>{util.formatAmt(item.reAmount,2)}</td>
								   <td>{util.formatAmt(item.reAmountUsd,2)}</td>

								   <td>{util.formatAmt(item.seQuantity,4)}</td>
								   <td>{util.formatAmt(item.seAmount,2)}</td>
								   <td>{util.formatAmt(item.seAmountUsd,2)}</td>

								   { (parseInt(item.voucherId) > 0 && parseInt(item.voucherLine) != 999999 && item.quantity>0) ? (
									 <div>
									  <td>{util.formatAmt(item.paQuantity,4)}</td>
								      <td>{util.formatAmt(item.paAmount,2)}</td>
									 </div>
									) :
								    (
									 <div>
									  <td><input type="text" size="10" id={"ciPaQuantity"+index} defaultValue={(item.invLineId==null || item.invLineId=='') ? null : util.formatAmt(item.paQuantity,4) }
								        onChange={event => this.paQuantityChanged(index,event)} onFocus={event => this.clickedCiInput(index, event)}/></td>
								      <td><input type="text" size="10" id={"ciPaAmount"+index} defaultValue={(item.invLineId==null || item.invLineId=='') ? null : util.formatAmt(item.paAmount,2) }
								        onChange={event => this.paAmountChanged(index,event)} onFocus={event => this.clickedCiInput(index, event)}/></td>
								     </div>
								   )}

								   <td id={"ciPaAmountUsd"+index}>{util.formatAmt(item.paAmountUsd,2)}</td>
								   <td>{item.createUserName}</td>
								   <td>{item.createDate==null ? null :  moment(item.createDate).format("DD-MMM-YYYY HH:mm:ss")}</td>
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


			<ReceivingMatching infoList={this.state.receivingInfoList}
			                   /*infoList={this.state.costItemList[this.state.highlightedCostItemRowIdx].receivingInfoList} */
			                   highlightedCostItemRowIdx = {this.state.highlightedCostItemRowIdx}
		    					 updateReceivingPaQuantity={this.updateReceivingPaQuantity}
								 receivingEditable = {this.state.receivingEditable}


			/>

			{this.state.linestatus=='Fully Re-matched' ? null :
			   (<div className="matchInfoBtns">
			      <button className={(this.state.linestatus=='Fully Re-matched' || this.getRematchStatus(this.state.linestatus,this.state.rematchableAmt )=='N/A') ?  "btn btn-disabled" : "btn btn-primary"}
			        disabled={ (this.state.linestatus=='Fully Re-matched'|| this.getRematchStatus(this.state.linestatus,this.state.rematchableAmt )=='N/A') }  onClick={this.saveMatchingInfo}>Save</button>
			      <button className={(this.state.confirmButtonDisabled || this.state.linestatus=='Fully Re-matched'  || this.getRematchStatus(this.state.linestatus,this.state.rematchableAmt )=='N/A') ?  "btn btn-disabled" : "btn btn-primary"}
			        disabled={(this.state.confirmButtonDisabled || this.state.linestatus=='Fully Re-matched' || this.getRematchStatus(this.state.linestatus,this.state.rematchableAmt )=='N/A')} onClick={this.confirmRematch}>Confirm</button>
			    </div>)
			}

		   </div>

        );
    }
}
