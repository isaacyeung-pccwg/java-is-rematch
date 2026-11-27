import React from 'react'
import $ from 'jquery'

import IsHeader from './IsHeader.jsx'
import IsRole from './IsRole.jsx'
import IsLineItem from './IsLineItem.jsx'
import IsEventLog from './IsEventLog.jsx'
import PaymentHistory from './PaymentHistory.jsx'

export default class IsPanel extends React.Component {
    constructor(props) {
        super(props);
        this.state = {

					    loadingIconInitStyle : {display: 'none'}
					   ,activeTab : 1
					   ,displayLineDtlPanel : false
                       ,lineItems : []
					   ,selectedLineItemId : 0

					   ,pageNo : 1
					   ,pageSize : 1000
					   ,offset : 0
					   ,totalCount : 0
					   ,curPageCount : 0
					   ,totalPage : 0
					   ,eventLogs : []

					   ,changesMade : false

		             };

        this.clickedSearchLink = this.clickedSearchLink.bind(this);
		this.clickedTab = this.clickedTab.bind(this);
		this.setDisplayLineDetail = this.setDisplayLineDetail.bind(this);
		this.getInvoiceDetail = this.getInvoiceDetail.bind(this);
		this.handlePagePrev = this.handlePagePrev.bind(this);
	    this.handlePageNext = this.handlePageNext.bind(this);
		this.updateChangesMade = this.updateChangesMade.bind(this);
		this.getIsEventLog = this.getIsEventLog.bind(this);
		this.pageSizeChanged = this.pageSizeChanged.bind(this);
    }

	setDisplayLineDetail(shouldDisplay, lnItems, lnId){
	  this.setState({displayLineDtlPanel : shouldDisplay
	                ,lineItems:lnItems
					,selectedLineItemId:lnId});
	}
	pageSizeChanged(event){
		event.preventDefault();
		if(isNaN(event.target.value) || event.target.value < 0){
		   alert("Invalid format for \"Items Per Page\"");
		}else{
	   	   this.setState({ pageSize: event.target.value
		               ,pageNo : 1
					   ,offset : 0
					   });
	    }
	}

	componentDidMount(){
	  //this.getInvoiceList(this.props.invoiceId);
	  $('#headerTab').css("background-color", "#ffffff");
	}

	clickedSearchLink(event){
		event.preventDefault();
		this.props.isBackToSearch(true);
	}

	updateChangesMade(changed){
	  this.setState({changesMade : changed});
	}

	clickedTab(event){
	   event.preventDefault();

	   $('#headerTab').css("background-color", "#dddddd");
	   $('#lineItemTab').css("background-color", "#dddddd");
	   $('#roleTab').css("background-color", "#dddddd");
	   $('#paymentHistoryTab').css("background-color", "#dddddd");
	   $('#eventLogTab').css("background-color", "#dddddd");

	   var shouldSwitchTab = true;

	   if(this.state.changesMade){
              if(confirm('There are unsaved changes. Are you sure you want to leave this page?')){
				     this.setState({changesMade:false});
			  }else{
			      shouldSwitchTab = false;
			  }
       }

	  if(shouldSwitchTab){
	   if(event.target.id=='headerTab'){
		    this.setState({activeTab : 1});

	   }else if (event.target.id=='lineItemTab'){
		    this.getInvoiceDetail(this.props.invoiceId, false);
	   }else if (event.target.id=='roleTab'){
	        this.setState({activeTab : 3});
	   }else if (event.target.id=='paymentHistoryTab'){
	        this.setState({activeTab : 4});
	   }else if (event.target.id=='eventLogTab'){

           this.getIsEventLog(this.props.invoiceId);
	   }

	   $('#'+event.target.id).css("background-color", "#ffffff");
	  }
	}

	handlePagePrev(itemList) {

		if(this.state.pageNo>1){
		  this.setState({ pageNo: this.state.pageNo - 1
			           ,offset: this.state.offset - this.state.pageSize

					   }
					   ,function(){this.getInvoiceDetail(this.props.invoiceId, true, itemList);});
        }
	}

    handlePageNext(itemList) {

		if(this.state.pageNo<this.state.totalPage){
		  this.setState({offset: this.state.pageSize * this.state.pageNo
		               ,pageNo: this.state.pageNo + 1
					   }
					   ,function(){this.getInvoiceDetail(this.props.invoiceId, true, itemList);});
        }
	}

	getInvoiceDetail(invoiceId, isReload, itemList) {

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/invoice/lineItem/list?invoice_id='+ invoiceId  +'&sort_by=InvoiceLine&sort_sequence=asc'+
		      '&offset='+this.state.offset+ '&limit='+this.state.pageSize+ '&pageNo=' + this.state.pageNo;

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
	 this.setState({itemList: []});  //clear old array first
     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}

					  //,lineItems : data
					  //,itemList : data.invoice_line_item_list

					   ,lineItems : data.invoice_line_item_list

					  ,totalCount : data.total_count
					  ,curPageCount : data.count
					  ,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	               }, function(){
					    if(!isReload){
						   this.setState({activeTab : 2
			                 ,displayLineDtlPanel : false
			               });
                        }

                        if(itemList!=null){
                           itemList = this.state.lineItems ;
                        }
				     });

  })
  .catch(err=> {console.log(err);
  });

 }

  getIsEventLog(invoiceId) {

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/invoice/eventLog/list?invoice_id='+ invoiceId +'&sort_by=&sort_sequence=asc'+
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

					   ,eventLogs : data.event_list

					  //,totalCount : data.total_count
					 // ,curPageCount : data.count
					 // ,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	               }, function(){

						 this.setState({activeTab : 5});
				     });

  })
  .catch(err=> {console.log(err);
  });

 }



    render() {
        return(

		   <div id="isDetail">
		      <div id="loadingIcon" className="loading_overlay" style={this.state.loadingIconInitStyle}>
		        <img src="/ccss/src/css/images/loading.gif"/>
		      </div>

			  <div id="navBar">
			     <table width="100%" border="0" cellpadding="0" cellspacing="0">
				   <tr>
				     <td className="navBarRow"><a href="#" onClick={this.clickedSearchLink}>Search Full Pay Items</a></td>
				   </tr>
				 </table>
			  </div>

			  <div id="tabPane" className="tabPaneDiv">
			     <table className="tabPaneTable">
			      <tr>
				    <td width="50px"></td>
			        <td><span id="headerTab" className="tabCls" onClick={this.clickedTab}>Header</span></td>
					<td><span id="lineItemTab" className="tabCls" onClick={this.clickedTab}>Line Item</span></td>
					<td><span id="roleTab" className="tabCls" onClick={this.clickedTab}>IS Role</span></td>
					<td><span id="paymentHistoryTab" className="tabCls" onClick={this.clickedTab}>Payment History</span></td>
					<td><span id="eventLogTab" className="tabCls" onClick={this.clickedTab}>Event Log</span></td>
			      </tr>
				 </table>

                 <table className="tabContent">
				  <tr>
				    <td>
					 {
						 (
						    (this.state.activeTab==1) ? ( <IsHeader invoiceId={this.props.invoiceId} /> ) : (

							   (this.state.activeTab==2) ? ( <IsLineItem invoiceId={this.props.invoiceId} lineItems={this.state.lineItems}
							                                                                              selectedLineItemId = {this.state.selectedLineItemId}
							                                                                              displayLineDtlPanel={this.state.displayLineDtlPanel}
																										  funcDisplayLineDetailPanel={this.setDisplayLineDetail}

																										  invoiceId={this.props.invoiceId}

																										  totalCount={this.state.totalCount}
																										  curPageCount={this.state.curPageCount}
																										  pageSize={this.state.pageSize}
																										  pageNo={this.state.pageNo}
   			                                                                                              totalPage={this.state.totalPage}

																										  handlePagePrev={this.handlePagePrev}
																										  handlePageNext={this.handlePageNext}
																										  updateChangesMade={this.updateChangesMade}

																										  pageSizeChanged={this.pageSizeChanged}
																										  reloadLineItems={this.getInvoiceDetail}
																										  /> ) : (

							      (this.state.activeTab==3) ? ( <IsRole invoiceId={this.props.invoiceId} /> ) : (

							         (this.state.activeTab==4) ? (<PaymentHistory invoiceId={this.props.invoiceId} />) : (

							             (this.state.activeTab==5) ? ( <IsEventLog eventLogs={this.state.eventLogs}
										                                 invoiceId={this.props.invoiceId}
										                                 getIsEventLog={this.getIsEventLog}/>) :

								                 null


								     )
								  )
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
