import React  from 'react'

import $ from 'jquery'
import dateFormat from 'dateFormat'
import moment from 'moment'
import DatePicker from 'react-datepicker';
import 'react-datepicker/dist/react-datepicker.css'
import './css/fullpay.less'
import {CSVLink, CSVDownload} from 'react-csv';

import SignedCompanySelectList from './SignedCompanySelectList.jsx'
import InvoiceList from './InvoiceList.jsx'
import PagingBar from './PagingBar.jsx'
import ReMatchedItemSelectList from './ReMatchedItemSelectList.jsx'
import CnVerifierSelectList from './CnVerifierSelectList.jsx'
import FunctionalVerifierSelectList from './FunctionalVerifierSelectList.jsx'
import CreatorSelectList from './CreatorSelectList.jsx'
import InvoiceStatusSelectList from './InvoiceStatusSelectList.jsx'
import VendorList from './VendorList.jsx'
import VendorTypeSelectList from './VendorTypeSelectList.jsx'
import VendorGroupSelectList from './VendorGroupSelectList.jsx'
import CurrencySelectList from './CurrencySelectList.jsx'


export default class SearchPanel extends React.Component {
    constructor(props) {
        super(props);

        this.state = {isToggleOn: false
		              ,arrowInitStyle : {display: 'none'}
					  ,loadingIconInitStyle : {display: 'none'}
					  ,popupPanelClassInitStyle : {display: 'none'}
					  ,popupPaneInitStyle : {display: 'none'}


					  ,pageNo : 1
					  ,pageSize : 20
					  ,offset : 0
					  ,totalCount : 0
					  ,curPageCount : 0
					  ,totalPage : 0
					  ,invoiceList : (this.props.prevInvList == null ? [] : this.props.prevInvList)
					  ,invoiceId : ''
					  ,invoiceNo : ''
					  ,signedCompanyId : 0
					  ,rematchStatus:'A'
					  ,vendorRef : ''
					  ,cnVerifier : ''
					  ,functionalVerifier : ''
                      ,creator : ''
					  ,invoiceStatus:''
					  ,vipVendor: null
					  ,isMyAction : false
					  ,invDateFrom : null
		              ,invDateTo : null
					  ,vendorCode : ''
					  ,vendorDisplayStr : ''

					  /*Vendor Search*/
					  ,vendorList : []

					  ,epicorVendorCode : ''
		              ,vendorGroupId : 0
		              ,vendorType : []
		              ,vendorName : ''
		              ,vendorAddr : ''
					  ,currency : ''

					  ,exportInvList : []

					  ,vendorSrhPageNo : 1
					  ,vendorSrhPageSize : 50
					  ,vendorSrhOffset : 0
					  ,vendorSrhTotalCount : 0
					  ,vendorSrhCurPageCount : 0
					  ,vendorSrhTotalPage : 0

					 };
		this.toggleSearch = this.toggleSearch.bind(this);
		this.handleSubmit = this.handleSubmit.bind(this);
		this.handleSubmitMyAction = this.handleSubmitMyAction.bind(this);
		this.handleChange = this.handleChange.bind(this);
        this.rematchStatusChange = this.rematchStatusChange.bind(this);
		this.invoiceNoChange = this.invoiceNoChange.bind(this);
	    this.vendorRefChange = this.vendorRefChange.bind(this);
		this.costItemIdChange = this.costItemIdChange.bind(this);
		this.costItemIdChange = this.costItemIdChange.bind(this);

		this.signedCompanyIdChange = this.signedCompanyIdChange.bind(this);
		this.cnVerifierChange = this.cnVerifierChange.bind(this);
		this.functionalVerifierChange = this.functionalVerifierChange.bind(this);
		this.creatorChange = this.creatorChange.bind(this);
		this.vipVendorChange = this.vipVendorChange.bind(this);
		this.invoiceStatusChange = this.invoiceStatusChange.bind(this);
		this.invDateFromChange = this.invDateFromChange.bind(this);
		this.invDateToChange = this.invDateToChange.bind(this);
	    this.handlePagePrev = this.handlePagePrev.bind(this);
		this.handlePageNext = this.handlePageNext.bind(this);
		this.pageSizeChanged = this.pageSizeChanged.bind(this);

		this.clickedSearchVendor = this.clickedSearchVendor.bind(this);
		this.clickedCloseSearchVendor = this.clickedCloseSearchVendor.bind(this);
		this.searchVendor = this.searchVendor.bind(this);
		this.handleVendorSrhPagePrev = this.handleVendorSrhPagePrev.bind(this);
		this.handleVendorSrhPageNext = this.handleVendorSrhPageNext.bind(this);
		this.setVendor = this.setVendor.bind(this);

		this.epicorVendorCodeChange = this.epicorVendorCodeChange.bind(this);
		this.vendorTypeChange = this.vendorTypeChange.bind(this);
		this.vendorGroupChange = this.vendorGroupChange.bind(this);
		this.vendorNameChange = this.vendorNameChange.bind(this);
		this.vendorAddrChange = this.vendorAddrChange.bind(this);
		this.currencyChange = this.currencyChange.bind(this);

		this.resetSearch = this.resetSearch.bind(this);
		this.exportCsv = this.exportCsv.bind(this);
		this.processInvoiceList = this.processInvoiceList.bind(this);
    }


	exportCsv(){
	 this.getInvoiceListForExport(this.state.invoiceId, false);

    }

	processInvoiceList(invList){

		var processedList = new Array(invList.length);

	//alert(processedList.length);
	    for(var i=0;i<invList.length;i++){
	      processedList[i] = {};
		  processedList[i].is_id = invList[i].invoice_id;
		  processedList[i].invoice_status = invList[i].status;
		  processedList[i].payment_flag = invList[i].payment_flag;
		  processedList[i].charge_to_company = invList[i].signed_company_name;
		  processedList[i].vip = invList[i].vip_vendor ? 'VIP' : '' ;
		  processedList[i].vendor = invList[i].vendor;
		  processedList[i].invoice_date = dateFormat(invList[i].invoice_date, "dd-mmm-yyyy");
		  processedList[i].payment_due_date = dateFormat(invList[i].payment_due_date, "dd-mmm-yyyy");
		  processedList[i].currency = invList[i].currency
		  processedList[i].total_invoiced_amount = this.rndnum(invList[i].invoiced_amount,2);
		  processedList[i].total_paid_amount = this.rndnum(invList[i].total_paid_amount,2);
		  processedList[i].total_credit_note_offset_amount = this.rndnum(invList[i].total_credit_note_offset_amount,2);
		  processedList[i].total_withhold_amount = this.rndnum(invList[i].total_withhold_amount,2);
		  processedList[i].total_payment_amount = this.rndnum(invList[i].total_payment_amount,2);
		  processedList[i].last_pay_date = '';
		  processedList[i].creator = invList[i].create_user;
		  processedList[i].functional_verifier = invList[i].functional_verifier;
		  processedList[i].cn_verifier = invList[i].cn_verifier;
		}
	    return processedList;
	}

	rndnum(num, de) {
	 if(num==null || num=='' || num=='NULL'){
	   return '0';
	 }else{

	   var n=parseFloat(Math.round(num * Math.pow(10,de)) / Math.pow(10,de)).toFixed(de);

       var parts = n.toString().split(".");
       parts[0] = parts[0].replace(/\B(?=(\d{3})+(?!\d))/g, ",");
       return parts.join(".");

     }
    }

    toggleSearch(e) {


      this.setState(prevState => ({
		isToggleOn: !prevState.isToggleOn
      }));

	  if(this.state.isToggleOn){
		  $('#searchPanel').show();
		  $('#arrowUp').show();
		  $('#arrowDown').hide();
	  }else{
		  $('#searchPanel').hide();
		  $('#arrowUp').hide();
		  $('#arrowDown').show();
	  }

    }

	clickedSearchVendor(event){
		event.preventDefault();
	    this.setState({popupPanelClassInitStyle : {display: 'block'}
		              ,popupPaneInitStyle : {display: 'block'}});
	}

	clickedCloseSearchVendor(){
	    this.setState({popupPanelClassInitStyle : {display: 'none'}
		              ,popupPaneInitStyle : {display: 'none'}});
	}

	setVendor(code, displayStr){
		this.setState({ vendorCode : code
		              , vendorDisplayStr : displayStr
					  });
		this.clickedCloseSearchVendor();
	}

	resetSearch(){
		event.preventDefault();

		this.state.rematchStatus = 'A';
		$('#in_rematchStatus').val('A');

		this.state.vendorRef = '';
		$('#in_vendorRef').val('');

		this.state.signedCompanyId = 0;
        $('#in_signedCompanyId').val(0);

		this.state.invoiceId = '';
		$('#in_invoiceId').val('');

		this.state.invoiceNo = '';
		$('#in_invoiceNo').val('');

		this.state.invoiceStatus = '';
		$('#in_invoiceStatus').val('');

		this.state.costItemId = '';
		$('#in_costItemId').val('');

		this.state.cnVerifier = '';
		$('#in_cnVerifier').val('');

		this.state.functionalVerifier= '';
		$('#in_functionalVerifier').val('');

        this.state.creator= '';
		$('#in_creator').val('');

		this.state.vipVendor=null;
		$("input:radio[name='vipVendor']").each(function(i) {
         this.checked = false;
        });


		this.state.vendorDisplayStr= '';
		$('#in_vendorDisplayStr').val('');
        this.state.vendorCode=''

		this.setState({invDateFrom : null, invDateTo : null});

		this.state.currency = '';
		$('#in_currency').val('');
	}

    handleSubmit(event) {
       //alert('A name was submitted: ' + this.state.invoiceId);
       event.preventDefault();
	   this.setState({ invoiceId: this.state.invoiceId

					  //reset paging
					  ,pageNo : 1
					  //,pageSize : 20
					  ,offset : 0
					  ,totalCount : 0
					  ,curPageCount : 0
					  ,totalPage : 0

	                 },
	       function(){
			  this.getInvoiceList(this.state.invoiceId, false);

			 // this.props.isNoUpdate('IS00000123');
		   }
	   );
	   //this.getInvoiceList(this.state.invoiceId);
    }

	 handleSubmitMyAction(event) {
       //alert('A name was submitted: ' + this.state.invoiceId);
       event.preventDefault();
	   this.setState({ invoiceId: this.state.invoiceId

					  //reset paging
					  ,pageNo : 1
					 // ,pageSize : 20
					  ,offset : 0
					  ,totalCount : 0
					  ,curPageCount : 0
					  ,totalPage : 0

	                 },
	       function(){
			  this.getInvoiceList(this.state.invoiceId, true);

			 // this.props.isNoUpdate('IS00000123');
		   }
	   );
	   //this.getInvoiceList(this.state.invoiceId);
    }

	handleChange(event) {
		event.preventDefault();
        this.setState({invoiceId: event.target.value});
    }

	invoiceNoChange(event) {
		event.preventDefault();
        this.setState({invoiceNo: event.target.value});
    }

	signedCompanyIdChange(event) {
		event.preventDefault();
        this.setState({signedCompanyId: event.target.value});
    }

	rematchStatusChange(event){
	    event.preventDefault();
		this.setState({rematchStatus: event.target.value});
	}

	vendorRefChange(event){
	    event.preventDefault();
		this.setState({vendorRef: event.target.value});
	}

	costItemIdChange(event){
	    event.preventDefault();
		this.setState({costItemId: event.target.value});
	}

	cnVerifierChange(event){
	    event.preventDefault();
		this.setState({cnVerifier: event.target.value});
	}

	functionalVerifierChange(event){
	    event.preventDefault();
		this.setState({functionalVerifier: event.target.value});
	}

	creatorChange(event){
	    event.preventDefault();
		this.setState({creator: event.target.value});
	}

	invoiceStatusChange(event){
	    event.preventDefault();
		this.setState({invoiceStatus: event.target.value});
	}

	vipVendorChange(event){
	   // event.preventDefault();
		//alert(event.target.value);
		this.setState({vipVendor: event.target.value});
	}

	invDateFromChange(dateval){
	   //alert(dateFormat(dateval,"yyyy-mm-dd"));
	   this.setState({invDateFrom: dateval });
	}

	invDateToChange(dateval){
	   //alert(dateFormat(dateval,"yyyy-mm-dd"));
	   this.setState({invDateTo: dateval });
	}

    epicorVendorCodeChange(event){
		event.preventDefault();
		this.setState({epicorVendorCode: event.target.value});
	}

	vendorTypeChange(event){
		event.preventDefault();
		this.setState({vendorType: (event.target.value=='' || event.target.value==null) ? null : [event.target.value]});
	}

	vendorGroupChange(event){
		event.preventDefault();
		this.setState({vendorGroupId: event.target.value});
	}

	vendorNameChange(event){
		event.preventDefault();
		this.setState({vendorName: event.target.value});
	}

	vendorAddrChange(event){
		event.preventDefault();
		this.setState({vendorAddr: event.target.value});
	}

	currencyChange(event){
		event.preventDefault();
		this.setState({currency: event.target.value});
	}

	pageSizeChanged(event){
		event.preventDefault();
		if(isNaN(event.target.value) || event.target.value < 0){
		   alert("Invalid format for \"Items Per Page\"");
		}else{
		   this.setState({ pageSize: event.target.value
		                  ,pageNo : 1
					      ,offset : 0 });
	    }
	}

    handlePagePrev() {

		if(this.state.pageNo>1){
		  this.setState({ pageNo: this.state.pageNo - 1
			           ,offset: this.state.offset - this.state.pageSize

					   }
					   ,function(){this.getInvoiceList(this.state.invoiceId);});
        }
	}

    handlePageNext() {

		if(this.state.pageNo<this.state.totalPage){
		  this.setState({offset: this.state.pageSize * this.state.pageNo
		               ,pageNo: this.state.pageNo + 1
					   }
					   ,function(){this.getInvoiceList(this.state.invoiceId);});
        }
	}



	 handleVendorSrhPagePrev() {

		if(this.state.vendorSrhPageNo>1){
		  this.setState({ vendorSrhPageNo: this.state.vendorSrhPageNo - 1
			           ,vendorSrhOffset: this.state.vendorSrhOffset - this.state.vendorSrhPageSize

					   }
					   ,function(){this.searchVendor();});
        }
	}

    handleVendorSrhPageNext() {

		if(this.state.vendorSrhPageNo<this.state.vendorSrhTotalPage){
		  this.setState({vendorSrhOffset: this.state.vendorSrhPageSize * this.state.vendorSrhPageNo
		               ,vendorSrhPageNo: this.state.vendorSrhPageNo + 1
					   }
					   ,function(){this.searchVendor();});
        }
	}

    getInvoiceList(isId, myAction) {

       //console.log("aasdfsfsdcc pageno: "+this.state.pageNo+ " offset: " +this.state.offset);

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/fullpay/list';

	    //var payload =  '{"invoice_id":"750","offset":0,"limit":20,"sort_by":"a.AttributeType","sort_sequence":"desc"}';

		var input = {
		    invoice_id : isId
		   ,is_my_action : myAction
		   ,signed_company_id : this.state.signedCompanyId
		   ,invoice_no : this.state.invoiceNo
		   ,rematchStatus : this.state.rematchStatus
		   ,vendor_ref : this.state.vendorRef
		   ,cost_item_id : this.state.costItemId
		   ,cn_verifier : this.state.cnVerifier
		   ,functional_verifier : this.state.functionalVerifier
		   ,creator : this.state.creator
		   ,status_list : [{status : this.state.invoiceStatus}]
		   ,vip_vendor : this.state.vipVendor
		   ,invoice_date_from : (this.state.invDateFrom == null ? null : dateFormat(this.state.invDateFrom,"yyyy-mm-dd"))
		   ,invoice_date_to : (this.state.invDateTo == null ? null : dateFormat(this.state.invDateTo,"yyyy-mm-dd"))
		   ,vendor_code : this.state.vendorCode
		   ,currency : this.state.currency
		   ,offset : this.state.offset
		   ,limit : this.state.pageSize
		   ,pageNo : this.state.pageNo
		   ,sort_by : 'invoiceIDInt'
		   ,sort_sequence : 'asc'

		}

		var payload = JSON.stringify( input );

		console.log('/Insight-2.0-is-rematch/restful/app/is-service/is/fullpay/list');
		console.log(payload);

        var myInit = { method: 'POST',
               credentials: 'include',
               headers: {
                       'Accept': 'application/json',
                       'Content-Type': 'application/json'
               },
               body: payload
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

	 this.setState({invoiceList: []});  //clear old array first
     this.setState({ invoiceList: data.invoice_list
	                ,totalCount : data.total_count
					,curPageCount : data.count
					,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	                ,loadingIconInitStyle :  {display: 'none'}
	               }, function(){
					     this.props.savePrevInvList(this.state.invoiceList);
				   });


  })
  .catch(err=> {console.log(err);
  });

 }


 searchVendor() {

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/vendor/list';

		var input = {

		    epicor_vendor_code : this.state.epicorVendorCode
		   ,vendor_group_id : this.state.vendorGroupId
		   ,vendor_type : this.state.vendorType
		   ,vendor_name : this.state.vendorName
		   ,vendor_addr :  this.state.vendorAddr
		   ,inclusive : true

		   ,offset : this.state.vendorSrhOffset
           ,limit : this.state.vendorSrhPageSize
		   ,pageNo : this.state.vendorSrhPageNo
           ,sort_by : 'CoName'
           ,sort_sequence : 'asc'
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
    if (response.status >= 400) {
       throw new Error("Bad response from server");
    }
    return response.json();
  })
  .then(data=> {
     console.log(data);
	 this.setState({vendorList: []});  //clear old array first
     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}
					  ,vendorList : data.vendor_list
					  ,vendorSrhTotalCount : data.total_count
					  ,vendorSrhCurPageCount : data.count
					  ,vendorSrhTotalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	               });

  })
  .catch(err=> {console.log(err);
  });

 }


 getInvoiceListForExport(isId, myAction) {

       //console.log("aasdfsfsdcc pageno: "+this.state.pageNo+ " offset: " +this.state.offset);

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/fullpay/list';

	    //var payload =  '{"invoice_id":"750","offset":0,"limit":20,"sort_by":"a.AttributeType","sort_sequence":"desc"}';

		var input = {
		    invoice_id : isId
		   ,is_my_action : myAction
		   ,signed_company_id : this.state.signedCompanyId
		   ,invoice_no : this.state.invoiceNo
		   ,rematchStatus : this.state.rematchStatus
		   ,vendor_ref : this.state.vendorRef
		   ,cost_item_id : this.state.costItemId
		   ,cn_verifier : this.state.cnVerifier
		   ,functional_verifier : this.state.functionalVerifier
		   ,creator : this.state.creator
		   ,status_list : [{status : this.state.invoiceStatus}]
		   ,vip_vendor : this.state.vipVendor
		   ,invoice_date_from : (this.state.invDateFrom == null ? null : dateFormat(this.state.invDateFrom,"yyyy-mm-dd"))
		   ,invoice_date_to : (this.state.invDateTo == null ? null : dateFormat(this.state.invDateTo,"yyyy-mm-dd"))
		   ,vendor_code : this.state.vendorCode
		   ,currency : this.state.currency
		   ,offset : this.state.offset
		   ,limit : 5000
		   ,pageNo : this.state.pageNo
		   ,sort_by : 'invoiceIDInt'
		   ,sort_sequence : 'asc'

		}

		var payload = JSON.stringify( input );

		console.log('/Insight-2.0-is-rematch/restful/app/is-service/is/fullpay/list');
		console.log(payload);

        var myInit = { method: 'POST',
               credentials: 'include',
               headers: {
                       'Accept': 'application/json',
                       'Content-Type': 'application/json'
               },
               body: payload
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

	 this.setState({exportInvList: []});  //clear old array first
     this.setState({ exportInvList: data.invoice_list
	               // ,totalCount : data.total_count
					//,curPageCount : data.count
					//,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	                ,loadingIconInitStyle :  {display: 'none'}
	               }, function(){
					    // this.props.savePrevInvList(this.state.invoiceList);
				   });


  })
  .catch(err=> {console.log(err);
  });

 }

    render() {
        return(

		 <div>
		  <div>
		   <table className="search-panel-title" width="100%" border="0" cellspacing="0" cellpadding="0">

			<tr>
			  <td width="90%">Search Filter</td>
			  <td width="10%">
			    <arrow id="arrowUp" className="up" onClick={this.toggleSearch}></arrow>
			    <arrow id="arrowDown" className="down"  style={this.state.arrowInitStyle} onClick={this.toggleSearch}></arrow>
			  </td>
			</tr>

            </table>
          </div>
          <div id="searchPanel">
		    <form>

			<div className="row">
			 <div className="form-group col-md-3">
              	<label for>Re-matched Status</label>
				<ReMatchedItemSelectList id="in_rematchStatus" name={"rematchStatus"} selectstyle={{width:'239px',height:'25px'}} rematchStatusChange={this.rematchStatusChange}/>
			 </div>
			 <div className="form-group col-md-3">
         		<label for>Vendor Reference</label>
				<input id="in_vendorRef" className="form-control" type="text" defaultValue={this.state.vendorRef} onChange={this.vendorRefChange} />
 		     </div>
			 <div className="form-group col-md-6">
              	<label for>Charged to company</label>
				<SignedCompanySelectList id="in_signedCompanyId" myname="signedCompanyList" selectstyle={{width:'480px',height:'25px'}} signedCompanyIdChange={this.signedCompanyIdChange}/>
			 </div>
			</div>

            <div className="row">
			 <div className="form-group col-md-3">
         		<label for>Invoice ID</label>
				<input id="in_invoiceId" className="form-control" type="text" defaultValue={this.state.invoiceId} onChange={this.handleChange} />
 		     </div>
			 <div className="form-group col-md-3">
         		<label for>Invoice Number</label>
				<input id="in_invoiceNo"  className="form-control" type="text" defaultValue={this.state.invoiceNo} onChange={this.invoiceNoChange} />
 		     </div>
			 <div className="form-group col-md-3">
              	<label for>Invoice Status</label>
				<InvoiceStatusSelectList id="in_invoiceStatus" myname="invoiceStatusSelectList" selectstyle={{width:'239px',height:'25px'}}  invoiceStatusChange={this.invoiceStatusChange}/>
			 </div>
			 <div className="form-group col-md-3">
         		<label for>Cost Item ID</label>
				<input id="in_costItemId" className="form-control" type="text" defaultValue={this.state.costItemId} onChange={this.costItemIdChange} />
 		     </div>
			</div>

			<div className="row">
			 <div className="form-group col-md-3">
              	<label for>CN Verifier</label>
				<CnVerifierSelectList id="in_cnVerifier" myname="cnVerifierSelectList" selectstyle={{width:'239px',height:'25px'}}  cnVerifierChange={this.cnVerifierChange}/>
			 </div>
			 <div className="form-group col-md-3">
              	<label for>Functional Verifier</label>
				<FunctionalVerifierSelectList  id="in_functionalVerifier" myname="functionalVerifierSelectList" selectstyle={{width:'239px',height:'25px'}}  functionalVerifierChange={this.functionalVerifierChange}/>
			 </div>
			 <div className="form-group col-md-3">
              	<label for>Creator</label><br/>
				<CreatorSelectList id="in_creator" myname="creatorSelectList" selectstyle={{width:'239px',height:'25px'}}  creatorChange={this.creatorChange}/>
			 </div>
			 <div className="form-group col-md-3">
              	<label for>VIP Vendor</label> <br/>
				  <input id="in_vipVendor1" name="vipVendor" type="radio" value="true" onChange={this.vipVendorChange}/>Yes
			      <input id="in_vipVendor2" name="vipVendor" type="radio" value="false" onChange={this.vipVendorChange}/>No
			 </div>
			</div>

			<div className="row">
			   <div className="form-group col-md-3">
			    <label for>Invoice Date From</label>
				<DatePicker dateFormat="DD-MMM-YYYY" selected={this.state.invDateFrom} onChange={this.invDateFromChange} />
			   </div>
			   <div className="form-group col-md-3">
			    <label for>Invoice Date To</label>
			    <DatePicker dateFormat="DD-MMM-YYYY" selected={this.state.invDateTo} onChange={this.invDateToChange} />
			   </div>
			   <div className="form-group col-md-3">
			    <label for>Vendor</label>
 				  <table cellpadding="0" cellspacing="0" border="0">
				   <tr>
				    <td><input id="in_vendorDisplayStr" type="text" value={this.state.vendorDisplayStr} disabled="true"/></td>
			        <td><button className="btn btn-vendor-srh" onClick={this.clickedSearchVendor}>Search</button></td>
				   </tr>
				  </table>
			   </div>
			</div>


			<div className="row">
			   <div className="form-group col-md-3">
			    <label for>Currency</label>
				<CurrencySelectList id="in_currency" myname="currencySelectList" selectstyle={{width:'239px',height:'25px'}}  currencyChange={this.currencyChange}/>
			   </div>
			</div>


			<div className="row">
			   <table width="100%">
			    <tr>
                  <td width="70%"></td>
                  <td width="30%">
				     <button className="btn btn-secondary" onClick={this.resetSearch}>Reset</button>
				     <button className="btn btn-primary" onClick={this.handleSubmit}>Search</button>
			         <button className="btn btn-primary" onClick={this.handleSubmitMyAction}>My Action</button>
				 </td>
				</tr>
			   </table>
			</div>
			</form>
		  </div>


		  <div id="loadingIcon" className="loading_overlay" style={this.state.loadingIconInitStyle}>
		     <img src="/ccss/src/css/images/loading.gif"/>
		  </div>


		  {  /*Export CSV*/
			(this.state.invoiceList!=null && this.state.invoiceList.length>0) ?
			(<button className="btn btn-primary" onClick={this.exportCsv}>Export CSV</button>) : null
		  }

          {
			(this.state.exportInvList!=null && this.state.exportInvList.length>0) ?
		    (<CSVLink data={this.processInvoiceList(this.state.exportInvList)} filename={"invoice_list_"+moment().format("DDMMYYYYHHmmss")+".csv"}>Download</CSVLink>)
			 : null
		  }

		  {/*Search Result*/}
		     <InvoiceList invoiceList={this.state.invoiceList} isNoClicked={this.props.isNoClicked}/>

		  {/*Paging bar*/}
		  {(this.state.invoiceList !=null && this.state.invoiceList.length>0) ?
             (<PagingBar totalCount={this.state.totalCount} curPageCount={this.state.curPageCount} pageSize={this.state.pageSize} pageNo={this.state.pageNo}
   			   totalPage={this.state.totalPage} pagePrev={this.handlePagePrev} pageNext={this.handlePageNext} pageSizeChanged={this.pageSizeChanged}/>)
		  : null  }




		  {/* Vendor search Pop-up pane */}
		  <div id="popupPanelGlass" className="gwt-PopupPanelGlass" style={this.state.popupPanelClassInitStyle}></div>

		   <div className="popupPane" style={this.state.popupPaneInitStyle}>
		       <div className="srchCostItemTitle">
			     Vendor Search
			   </div>
			   <br/>
			   <div id="ciSearch">
			      <div className="row">
			          <div className="form-group col-md-3">
         		       <label for>Epicor Vendor Code</label>
				       <input className="form-control" type="text" name="epicorVendorCode"  onChange={this.epicorVendorCodeChange} />
					  </div>
					  <div className="form-group col-md-3">
         		       <label for>Vendor Type</label>
					   <VendorTypeSelectList myname="vendorTypeSelectList" selectstyle={{width:'239px',height:'25px'}}  vendorTypeChange={this.vendorTypeChange}/>
 		              </div>
					  <div className="form-group col-md-3">
         		       <label for>Vendor Name</label>
				       <input className="form-control" type="text" name="vendorName"  onChange={this.vendorNameChange} />
					  </div>
					  <div className="form-group col-md-3">
         		       <label for>Vendor Address</label>
				       <input className="form-control" type="text" name="vendorAddr"  onChange={this.vendorAddrChange} />
					  </div>
				  </div>

				  <div className="row">
				    <div className="form-group col-md-3">
         		       <label for>Vendor Group Name</label>
					   <VendorGroupSelectList myname="vendorGroupSelectList" selectstyle={{width:'239px',height:'25px'}}  vendorGroupChange={this.vendorGroupChange}/>
 		            </div>
				  </div>

				  <div className="row">
					  <div className="form-group col-md-4">
					    <button className="btn btn-primary" onClick={this.searchVendor}>Search</button>
					  </div>
				  </div>

				 {/*Vendor Search Result*/}
		         <VendorList vendorList={this.state.vendorList} clickedVendor={this.clickedVendor} setVendor={this.setVendor}/>

				 {/*Vendor Paging bar*/}
		         {(this.state.vendorList !=null && this.state.vendorList.length>0) ?
                   (<PagingBar totalCount={this.state.vendorSrhTotalCount} curPageCount={this.state.vendorSrhCurPageCount} pageSize={this.state.vendorSrhPageSize} pageNo={this.state.vendorSrhPageNo}
   			          totalPage={this.state.vendorSrhTotalPage} pagePrev={this.handleVendorSrhPagePrev} pageNext={this.handleVendorSrhPageNext} pageSizeChanged={this.pageSizeChanged} />)
		         : null  }
				 <div className="closeDiv">
					 <button className="btn btn-primary" onClick={this.clickedCloseSearchVendor}>Close</button>
				 </div>

               </div>
           </div>


        </div>

        );
    }
}
