import React from 'react'
import $ from 'jquery'

import IsDetailHeader from './IsDetailHeader.jsx'
import IsRole from './IsRole.jsx'
import IsLineItem from './IsLineItem.jsx'
import CostItemMatching from './CostItemMatching.jsx'
import LineItemEventLog from './LineItemEventLog.jsx'

export default class LineItemPanel extends React.Component {
    constructor(props) {
        super(props);
        this.state = {

					    loadingIconInitStyle : {display: 'none'}
					   ,activeTab : 1
					  // ,invLineId : this.props.invLineId
                      // ,ciids : new Array()
				       ,ciRows : new Array()

					   //,costItemList : []
					   ,pageNo : 1
					   ,pageSize : 20
					   ,offset : 0
					   ,totalCount : 0
					   ,curPageCount : 0
					   ,totalPage : 0

					   ,costItemId : ''

					   ,invLineItems : []
					   ,eventLogs : []

					   ,hdr : {}
					  /*
					   ,ponum : ''
					   ,srnum : ''
					   ,prid  : ''
					   ,pccwgServiceId : ''
					   ,vendorRef : ''
					   */
				       ,deletedMatchCiIds : new Array()
		             };

		this.clickedTab = this.clickedTab.bind(this);
		this.onSearchedCostItem=this.onSearchedCostItem.bind(this);
		this.setCiRows=this.setCiRows.bind(this);
		this.getLineItemEventLog=this.getLineItemEventLog.bind(this);
		this.addDeleteMatchCiToList=this.addDeleteMatchCiToList.bind(this);
    }

	componentDidMount(){
	  //this.getInvoiceList(this.props.invoiceId);
	   $('#headerTab').css("background-color", "#dddddd");
	   $('#lineItemTab').css("background-color", "#dddddd");
	   $('#roleTab').css("background-color", "#dddddd");
	   $('#paymentHistoryTab').css("background-color", "#dddddd");
	   $('#eventLogTab').css("background-color", "#dddddd");

	   $('#lineItemDetailTab').css("background-color", "#ffffff");

	   /*
	      search for matched cost item
	      if exist, go to Matching tab.
		  Else, go to detail tab
	   */
	   this.getInvoiceDetail(this.props.invoiceId);    //will call searchMatchedCostItem after setState
	   //this.searchMatchedCostItem();
	}


	clearAllTabs(){
	   $('#lineItemDetailTab').css("background-color", "#dddddd");
	   $('#lineItemMatchingTab').css("background-color", "#dddddd");
	   $('#lineItemEventLogTab').css("background-color", "#dddddd");
	}

	clickedTab(event){
	   event.preventDefault();
	   this.clearAllTabs();

	   if(event.target.id=='lineItemDetailTab'){

		    this.getLineItems(this.props.invoiceId);

	   }else if (event.target.id=='lineItemMatchingTab'){
	        this.setState({activeTab : 2});
	   }else if (event.target.id=='lineItemEventLogTab'){

	        this.getLineItemEventLog(this.props.invoiceId, this.props.selectedLineItemId);

	   }

	   $('#'+event.target.id).css("background-color", "#ffffff");
	}

	/*
	onSearchedCostItem(ciidArr){
	   this.clearAllTabs();
	   //alert(ciidArr + ' length: ' + ciidArr.length);
       this.setState({activeTab : 2
	                 ,ciids : ciidArr});
	   $('#lineItemMatchingTab').css("background-color", "#ffffff");

	}
	*/
	addDeleteMatchCiToList(ciid){
		this.state.deletedMatchCiIds.push(ciid);

	}

	onSearchedCostItem(ciRowsArr){

	 //  console.log(this.state.ciRows);

	  if(ciRowsArr.length>0){
	     this.clearAllTabs();

	     var arr= new Array();
	     var alreadyInList =false;

		 for(var k=0;k<ciRowsArr.length;k++){

			alreadyInList = false;

		    for(var i=0;i<this.state.ciRows.length;i++){

			     if(parseInt(ciRowsArr[k].id)==parseInt(this.state.ciRows[i].id)){
					 alreadyInList = true;
					 break;
				 }
			 }

			 if(!alreadyInList){
				arr.push(ciRowsArr[k]);
			 }

		 }

		 this.state.ciRows.push.apply(this.state.ciRows, arr);

	     //attach receivingInfoList to costItemInfoList
		 //for(var i=0;i<this.state.ciRows.length;i++){
		 // this.getReceivingInfo(this.state.ciRows[i], this.state.ciRows[i].id,  this.state.ciRows[i].matchCiId);
	    // }


         this.setState({activeTab : 2
	                 //,ciRows : ciRowsArr
					  });

	     $('#lineItemMatchingTab').css("background-color", "#ffffff");
	  }
	}


	 getInvoiceDetail(invoiceId) {

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/invoice?id='+invoiceId;

		var input = {
		    invoice_no : invoiceId
		}

		var payload = JSON.stringify( input );

        var myInit = { method: 'GET',
               credentials: 'include',
               headers: {
                       'Accept': 'application/json',
                       'Content-Type': 'application/json'
               }
			  // ,body: payload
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
	 console.log('Line Item Panel :')
     console.log(data);
     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}
					  ,hdr : data
	               }, function(){this.searchMatchedCostItem();});

  })
  .catch(err=> {console.log(err);
  });

 }


	searchMatchedCostItem() {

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
	 //this.setState({costItemList: []});  //clear old array first
     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}
					  //,ciRows : data.cost_item_info_list
					  ,totalCount : data.total_count
					  ,curPageCount : data.count
					  ,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	               },
	       function(){
			   //if(this.state.ciRows.length>0){
			     //this.onSearchedCostItem(this.state.ciRows);
			     this.onSearchedCostItem(data.cost_item_info_list);
			   //}
		   });

  })
  .catch(err=> {console.log(err);
  });

 }






 getLineItems(invoiceId) {

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/invoice/lineItem/list?invoice_id='+ invoiceId  +'&sort_by=InvoiceLine&sort_sequence=asc'+
		      '&offset=0&limit=1000&pageNo=1' ;

		console.log(url);

		var input = {
		    invoice_no : invoiceId
			,offset : this.state.offset
		   ,limit : this.state.pageSize
		   ,pageNo : this.state.pageNo
		  // ,sort_by : 'a.AttributeType'
		   //,sort_sequence : 'desc'
		}

		//var payload = JSON.stringify( input );

        var myInit = { method: 'GET',
               credentials: 'include',
               headers: {
                       'Accept': 'application/json',
                       'Content-Type': 'application/json'
               }
			   //,body: payload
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
	 this.setState({invLineItems: []});  //clear old array first
     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}

					  //,lineItems : data
					  //,itemList : data.invoice_line_item_list

					   ,invLineItems : data.invoice_line_item_list

					  //,totalCount : data.total_count
					 // ,curPageCount : data.count
					 // ,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	               }, function(){

						 var lineItem;
						  for(var i=0; i<this.state.invLineItems.length; i++){
		                    if(this.state.invLineItems[i].id==this.props.selectedLineItemId){
			                     lineItem=this.state.invLineItems[i];
			                     break;
		                    }
	                      }

						 this.setState({activeTab : 1});

						/*
						this.setState({ rematchableAmt : lineItem.rematchableAmt
						               ,linestatus  : lineItem.line_status_in_db
						              },
						             function(){
						               this.reloadMatchedCostItem();
									 }
						  )
						  */

				     });

  })
  .catch(err=> {console.log(err);
  });

 }







   getLineItemEventLog(invoiceId, invLineId) {

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/invoice/lineItem/eventLog/list?invoice_id='+ invoiceId + '&lineItem_id='+ invLineId+'&sort_by=&sort_sequence=asc'+
		      '&offset=0&limit=5000&pageNo=1' ;

		console.log(url);

		var input = {
		    invoice_no : invoiceId
			,offset : this.state.offset
		   ,limit : this.state.pageSize
		   ,pageNo : this.state.pageNo
		  // ,sort_by : 'a.AttributeType'
		   //,sort_sequence : 'desc'
		}

		//var payload = JSON.stringify( input );

        var myInit = { method: 'GET',
               credentials: 'include',
               headers: {
                       'Accept': 'application/json',
                       'Content-Type': 'application/json'
               }
			   //,body: payload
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
	 this.setState({eventLogs: []});  //clear old array first
     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}

					  //,lineItems : data
					  //,itemList : data.invoice_line_item_list

					   ,eventLogs : data.event_log_list

					  //,totalCount : data.total_count
					 // ,curPageCount : data.count
					 // ,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	               }, function(){

						 this.setState({activeTab : 3});
				     });

  })
  .catch(err=> {console.log(err);
  });

 }


	setCiRows(list){
	   	this.setState({ciRows:list});
	}

    render() {
        return(

		   <div id="isDetail">
		      <div id="loadingIcon" className="loading_overlay" style={this.state.loadingIconInitStyle}>
		        <img src="/ccss/src/css/images/loading.gif"/>
		      </div>

			  <div id="lineItemTabPane" className="lineItemTabPaneDiv">
			     <table className="lineItemTabPaneTable">
			      <tr>
				    <td width="50px"></td>
			        <td><span id="lineItemDetailTab" className="lineItemTabCls" onClick={this.clickedTab}>Line Item Detail</span></td>
					<td><span id="lineItemMatchingTab" className="lineItemTabCls" onClick={this.clickedTab}>Matching</span></td>
					<td><span id="lineItemEventLogTab" className="lineItemTabCls" onClick={this.clickedTab}>Line Item Event Log</span></td>
			      </tr>
				 </table>

                 <table className="lineItemTabContent">
				  <tr>
				    <td>
					 {
						 (
						    (this.state.activeTab==1) ? ( <IsDetailHeader lineItems={(this.state.invLineItems.length==0) ? this.props.lineItems : this.state.invLineItems}
							                                              selectedLineItemId={this.props.selectedLineItemId}
																		  invHeaderInfo={this.state.hdr}
																		  onSearchedCostItem={this.onSearchedCostItem}
																		  ciRowsOnMatchingScreen={this.state.ciRows} />  ) : (

							   (this.state.activeTab==2) ? ( <CostItemMatching ciRows={this.state.ciRows}
							                                                   lineItems={(this.state.invLineItems.length==0) ? this.props.lineItems : this.state.invLineItems}
							                                                   selectedLineItemId={this.props.selectedLineItemId}
																			   setCiRows={this.setCiRows}
																			   updateChangesMade={this.props.updateChangesMade}
					                                                           invoiceId={this.props.invoiceId}
																			   deletedMatchCiIds={this.state.deletedMatchCiIds}
																			   addDeleteMatchCiToList={this.addDeleteMatchCiToList}
																			   /> ) : (

							      (this.state.activeTab==3) ? ( <LineItemEventLog eventLogs={this.state.eventLogs}
								                                   invoiceId={this.props.invoiceId}
																   invLineId={this.props.selectedLineItemId}
															       getLineItemEventLog={this.getLineItemEventLog}/>) :

							         null

                               )
							)
						 )

					 }
					</td>
				  </tr>
				 </table>


			  </div>

		   </div>

        );
    }
}
