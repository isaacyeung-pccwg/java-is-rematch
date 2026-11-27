import React  from 'react'
import $ from 'jquery'
import moment from 'moment'
import util from './js/util.js'

export default class PaymentHistory extends React.Component {
    constructor(props) {
        super(props);
        this.state = {
			           loadingIconInitStyle : {display: 'none'}
					  ,paymentHistories : []
					 };
    }

	componentDidMount(){
		this.getPaymentHistory(this.props.invoiceId);
	}

  getPaymentHistory(invoiceId) {

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/paymentHistory/list?invoice_id='+ invoiceId +'&sort_by=&sort_sequence=asc'+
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
	 this.setState({paymentHistories: []});  //clear old array first
     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}

					  //,lineItems : data
					  //,itemList : data.invoice_line_item_list

					   ,paymentHistories : data.payment_history_list

					  //,totalCount : data.total_count
					 // ,curPageCount : data.count
					 // ,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
	               }, function(){

						 this.setState({activeTab : 4});
				     });

  })
  .catch(err=> {console.log(err);
  });

 }

    render() {
        return(

		   <div id="divIsItemList">

			<div id="loadingIcon" className="loading_overlay" style={this.state.loadingIconInitStyle}>
		     <img src="/ccss/src/css/images/loading.gif"/>
		    </div>

			<div className="lineItemRsDiv">

		    <table className="lineItemRsTable">
			 <tr className="result-header">
			  <td colSpan={1}></td>
			  <td colSpan={6}>Disbursement Information</td>
			  <td colSpan={3}>Voucher Information</td>
			  <td colSpan={4}>User</td>
			 </tr>
			 <tr className="search-result-column">
			  <td>ID</td>
			  <td>Payment Date</td>
			  <td>Number</td>
			  <td>Currency</td>
			  <td>Amount</td>
			  <td>Payment Ref.</td>
			  <td>Bank Ref.</td>

			  <td>Voucher Number</td>
			  <td>Debit Memo Number</td>
			  <td>Settled Amount</td>

			  <td width="200px">Create User</td>
			  <td width="200px">Create Date</td>
			  <td width="200px">Last Update User</td>
			  <td width="200px">Last Update Date</td>
			 </tr>
			 { this.state.paymentHistories.map(
			      function(item,index){
					    return  <tr height="25px" className={ index%2==1 ? "table_line_a" : "table_line_b"} >
				                   <td width="20px">{index+1}</td>
								   <td width="80px">{item.payment_date == null ? null : moment(item.payment_date).format("DD-MMM-YYYY")}</td>
								   <td width="80px">{item.disb_num}</td>
								   <td width="80px">{item.currency}</td>
								   <td width="80px">{util.formatAmt(item.amount,2)}</td>
								   <td width="80px">{item.payment_ref}</td>
								   <td width="80px">{item.bank_ref}</td>

								   <td width="80px">{item.voucher_num}</td>
								   <td width="80px">{item.dm_num}</td>
								   <td width="80px">{util.formatAmt(item.settled_amount,2)}</td>

								   <td>{item.create_user}</td>
								   <td>{item.create_date==null ? null : moment(item.create_date).format("DD-MMM-YYYY HH:mm:ss")}</td>
								   <td>{item.last_update_user}</td>
								   <td>{item.last_update_date==null ? null : moment(item.last_update_date).format("DD-MMM-YYYY HH:mm:ss")}</td>
							   </tr>
				  }, this
			    )
			  }
			</table>
		   </div>

		   </div>

        );
    }
}
