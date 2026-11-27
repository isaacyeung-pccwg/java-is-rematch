import React  from 'react'
import $ from 'jquery'
import moment from 'moment'
import util from './js/util.js'

import CostItemList from './CostItemList.jsx'


export default class IsDetailHeader extends React.Component {
    constructor(props) {
        super(props);
        this.state = {
			           loadingIconInitStyle : {display: 'none'}
					  ,popupPanelClassInitStyle : {display: 'none'}
					  ,popupPaneInitStyle : {display: 'none'}

					  ,costItemList : []
					  ,pageNo : 1
					  ,pageSize : 20
					  ,offset : 0
					  ,totalCount : 0
					  ,curPageCount : 0
					  ,totalPage : 0

					  ,ponum : ''
					  ,srnum : ''
					  ,prid  : ''
					  ,pccwgServiceId : ''
					  ,costItemId : ''
					  ,vendorRef : ''

					  ,ciids : new Array()
					  ,ciRows : new Array()
					 };
		this.clickedSearchCostItem = this.clickedSearchCostItem.bind(this);
		this.clickedClose = this.clickedClose.bind(this);
        this.handleSubmit = this.handleSubmit.bind(this);
		this.clickedCostItem = this.clickedCostItem.bind(this);
		this.onConfirmSelectedCi = this.onConfirmSelectedCi.bind(this);

		this.inputChanged = this.inputChanged.bind(this);

    }

	componentDidMount(){
		//this.searchCostItemForMatching();
	}

	clickedSearchCostItem(){

		//console.log(this.props.invHeaderInfo)

	    this.setState({popupPanelClassInitStyle : {display: 'block'}
		              ,popupPaneInitStyle : {display: 'block'}});
	}

	clickedClose(){
	    this.setState({popupPanelClassInitStyle : {display: 'none'}
		              ,popupPaneInitStyle : {display: 'none'}});
	}

	clickedCostItem(ciidArr){
		this.setState({ciids : ciidArr});
	}

	onConfirmSelectedCi(){
		this.clickedClose();

		for(var i=0;i<this.state.ciids.length;i++){
		   for(var k=0;k<this.state.costItemList.length;k++){
			   if(this.state.ciids[i]==this.state.costItemList[k].id){
			      this.state.ciRows.push(this.state.costItemList[k]);
				  break;
		       }
		   }
		}

        //this.props.onSearchedCostItem(this.state.ciids);
		this.props.onSearchedCostItem(this.state.ciRows);
	}


	inputChanged(event) {
		event.preventDefault();
        this.setState({[event.target.name] : event.target.value});
    }

	handleSubmit(event) {

       event.preventDefault();
	   this.setState({

					  //reset paging
					  pageNo : 1
					  ,pageSize : 20
					  ,offset : 0
					  ,totalCount : 0
					  ,curPageCount : 0
					  ,totalPage : 0

	                 },
	       function(){
			  this.searchCostItemForMatching();
		   }
	   );
	   //this.getInvoiceList(this.state.invoiceId);
    }

    searchCostItemForMatching() {

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/matchCostItem/list';

		var input = {
		    ponum : this.state.ponum
		   ,srnum : this.state.srnum
		   ,prid  : this.state.prid
		   ,pccwgServiceId : this.state.pccwgServiceId
		   ,costItemId : this.state.costItemId
		   ,vendorRef : this.state.vendorRef

		   ,invCurrency : this.props.invHeaderInfo.currency_code
		   ,invVendorCode : this.props.invHeaderInfo.vendor_code
		   ,invSignedCoId : this.props.invHeaderInfo.signed_co_id

		   ,offset : 0
           ,limit : 1000
           ,sort_by : 'pcc.id'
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
	 this.setState({costItemList: []});  //clear old array first
     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}
					  ,costItemList : data.cost_item_list
					  ,totalCount : data.total_count
					  ,curPageCount : data.count
					  ,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	               });

  })
  .catch(err=> {console.log(err);
  });

 }


    render() {
        return(

		 <div id="IsDetailHdr">
		    <div id="loadingIcon" className="loading_overlay" style={this.state.loadingIconInitStyle}>
		     <img src="/ccss/src/css/images/loading.gif"/>
		    </div>


		   <div id="lineItemDtl" className="isDetailDiv">

             {
				 this.props.lineItems.map(
			      function(item,index){
					  if(this.props.selectedLineItemId==item.id){
					    return <table className="isDetailTable">
						       <tr>
				                   <td className="pName">Vendor Reference:</td>
					               <td className="pValue">{item.vendor_ref}</td>

					               <td width="150px"></td>

					               <td className="pName">Charged Amount:</td>
					               <td className="pValue">
								      {util.formatAmt(item.invoice_amt,2)}
								   </td>
				               </tr>
                               <tr>
				                   <td className="pName">PO Number:</td>
					               <td className="pValue">{item.po_no}</td>

					               <td width="150px"></td>

					               <td className="pName">Charged Amount (USD):</td>
					               <td className="pValue">
								      {util.formatAmt(item.invoice_amt_usd,2)}
								   </td>
				               </tr>
                               <tr>
				                   <td className="pName">Period From:</td>
					               <td className="pValue">{moment(item.period_from).format("DD-MMM-YYYY")}</td>

					               <td width="150px"></td>

					               <td className="pName">Paid Amount:</td>
					               <td className="pValue">
								     {util.formatAmt(item.paid_amt,2)}
								   </td>
				               </tr>
                               <tr>
				                   <td className="pName">Period To:</td>
					               <td className="pValue">{moment(item.period_to).format("DD-MMM-YYYY")}</td>

					               <td width="150px"></td>

					               <td className="pName">Paid Amount (USD):</td>
					               <td className="pValue">
								     {util.formatAmt(item.paid_amt_usd,2)}
								   </td>
				               </tr>

                               <tr>
				                   <td className="pName">Quantity:</td>
					               <td className="pValue">{item.charge_qty}</td>

					               <td width="150px"></td>

					               <td className="pName">Payment amount:</td>
					               <td className="pValue">
								     {util.formatAmt(item.payment_amt,2)}
								   </td>
				               </tr>

                               <tr>
				                   <td className="pName">Item Description:</td>
					               <td className="pValue">{item.desc}</td>

					               <td width="150px"></td>

					               <td className="pName">Payment amount (USD):</td>
					               <td className="pValue">
								     {util.formatAmt(item.payment_amt_usd,2)}
								   </td>
				               </tr>


                               <tr>
				                   <td className="pName">Item Status:</td>
					               <td className="pValue">{item.status}</td>

					               <td width="150px"></td>

					               <td className="pName">Dispute amount:</td>
					               <td className="pValue">
								     {util.formatAmt(item.disputed_amt,2)}
								   </td>
				               </tr>

                               <tr>
				                   <td className="pName">Create User:</td>
					               <td className="pValue">{item.create_user}</td>

					               <td width="150px"></td>

					               <td className="pName">Dispute amount (USD):</td>
					               <td className="pValue">
								     {util.formatAmt(item.disputed_amt_usd,2)}
								   </td>
				               </tr>

                               <tr>
				                   <td className="pName">Create Date:</td>
					               <td className="pValue">{moment(item.create_date).format("DD-MMM-YYYY HH:mm:ss")}</td>

					               <td width="150px"></td>

					               <td className="pName">Credit note offset amount:</td>
					               <td className="pValue">
								     {util.formatAmt(item.cn_offset_amt,2)}
								   </td>
				               </tr>

                               <tr>
				                   <td className="pName">Last Update User:</td>
					               <td className="pValue">{item.last_update_user}</td>

					               <td width="150px"></td>

					               <td className="pName">Credit note offset amount (USD):</td>
					               <td className="pValue">
								     {util.formatAmt(item.cn_offset_amt_usd,2)}
								   </td>
				               </tr>

                               <tr>
				                   <td className="pName">Last Update Date:</td>
					               <td className="pValue">{moment(item.last_update_date).format("DD-MMM-YYYY HH:mm:ss")}</td>

					               <td width="150px"></td>

					               <td className="pName">Withhold amount:</td>
					               <td className="pValue">
								     {util.formatAmt(item.with_hold_amt,2)}
								   </td>
				               </tr>

                               <tr>
				                   <td className="pName">Transaction Cost:</td>
					               <td className="pValue">{item.transaction_cost}</td>

					               <td width="150px"></td>

					               <td className="pName">Withhold amount:</td>
					               <td className="pValue">
								     {util.formatAmt(item.with_hold_amt_usd,2)}
								   </td>
				               </tr>

							   <tr>
				                   <td></td>
					               <td></td>

					               <td width="150px"></td>

					               <td className="pName">PR ID:</td>
					               <td className="pValue">
								     {item.pr_id}
								   </td>
				               </tr>

							   <tr>
				                   <td className="pName">Tax Code:</td>
					               <td className="pValue">{item.tax_code}</td>

					               <td width="150px"></td>

					               <td className="pName">Requester:</td>
					               <td className="pValue">
								     {item.pr_requester}
								   </td>
				               </tr>

							   <tr>
				                   <td className="pName">Calculated Tax Amount:</td>
					               <td className="pValue">{util.formatAmt(item.tax_amt,2)}</td>

					               <td width="150px"></td>

					               <td className="pName">Voucher No:</td>
					               <td className="pValue">
								     {item.voucher_no}
								   </td>
				               </tr>

							   <tr>
				                   <td className="pName">Reverse Tax Amount:</td>
					               <td className="pValue">{util.formatAmt(item.reverse_tax_amt,2)}</td>

					               <td width="150px"></td>

					               <td></td>
					               <td>
								   </td>
				               </tr>

							   <tr>
				                   <td></td>
					               <td></td>

					               <td width="150px"></td>

					               <td></td>
					               <td>
								      {((item.tax_flag == 21 || item.tax_flag >= 41) && item.rematchableAmt > 0 ) ? (<button className="btn btn-primary" onClick={this.clickedSearchCostItem}>Search Cost Item</button>) : null}
								   </td>
				               </tr>

                              </table>

					   }


				  }, this
			    )
			}

		   </div>


		   <div id="popupPanelGlass" className="gwt-PopupPanelGlass" style={this.state.popupPanelClassInitStyle}></div>

		   <div className="popupPane" style={this.state.popupPaneInitStyle}>
		       <div className="srchCostItemTitle">
			     Search Cost Item
			   </div>
			   <br/>
			   <div id="ciSearch">
			      <div className="row">
			          <div className="form-group col-md-3">
         		       <label for>PO Number</label>
				       <input className="form-control" type="text" name="ponum" value={this.state.ponum} onChange={this.inputChanged} />
					  </div>

					  <div className="form-group col-md-3">
         		       <label for>SR Number</label>
				       <input className="form-control" type="text" name="srnum" value={this.state.srnum} onChange={this.inputChanged} />
					  </div>

					  <div className="form-group col-md-3">
         		       <label for>PR ID</label>
				       <input className="form-control" type="text" name="prid" value={this.state.prid} onChange={this.inputChanged} />
					  </div>

					  <div className="form-group col-md-3">
         		       <label for>PCCWG Service ID</label>
				       <input className="form-control" type="text" name="pccwgServiceId" value={this.state.pccwgServiceId} onChange={this.inputChanged} />
					  </div>
 		          </div>

				  <div className="row">
			          <div className="form-group col-md-3">
         		       <label for>Cost Item ID</label>
				       <input className="form-control" type="text" name="costItemId" value={this.state.costItemId} onChange={this.inputChanged} />
					  </div>

					  <div className="form-group col-md-3">
         		       <label for>Vendor Reference</label>
				       <input className="form-control" type="text" name="vendorRef" value={this.state.vendorRef} onChange={this.inputChanged} />
					  </div>

					  <div className="form-group col-md-4">
					    <button className="btn btn-primary" onClick={this.handleSubmit}>Go</button>
					    <button className="btn btn-primary" onClick={this.onConfirmSelectedCi}>Confirm</button>
					  </div>
				  </div>

				 {/*Search Result*/}
		         <CostItemList costItemList={this.state.costItemList} clickedCostItem={this.clickedCostItem}
				    ciRowsOnMatchingScreen={this.props.ciRowsOnMatchingScreen}/>

				 <div className="closeDiv">
					 <button className="btn btn-primary" onClick={this.clickedClose}>Close</button>
				 </div>

               </div>
           </div>

		  </div>

        );
    }
}
