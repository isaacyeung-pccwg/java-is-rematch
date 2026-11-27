import React  from 'react'
import $ from 'jquery'
import moment from 'moment'
import util from './js/util.js'

export default class Ishdr extends React.Component {
    constructor(props) {
        super(props);
        this.state = {
			           loadingIconInitStyle : {display: 'none'}
					  ,hdr : {}
					 };
    }

	componentDidMount(){
		this.getInvoiceDetail(this.props.invoiceId);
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
     console.log(data);
     this.setState({
	                   loadingIconInitStyle :  {display: 'none'}
					  ,hdr : data
	               });

  })
  .catch(err=> {console.log(err);
  });

 }

    render() {
        return(

		 <div id="Ishdr">
		    <div id="loadingIcon" className="loading_overlay" style={this.state.loadingIconInitStyle}>
		     <img src="/ccss/src/css/images/loading.gif"/>
		    </div>

			<div id="details" className="isDetailDiv">
			  <table className="isDetailTable">
			    <tr>
				    <td className="pName">IS ID:</td>
					<td className="pValue">{this.state.hdr.invoice_full_id}</td>

					<td width="150px"></td>

					<td className="pName">Create User:</td>
					<td className="pValue">{this.state.hdr.created_by_fullname}</td>
				</tr>

                <tr>
					<td className="pName">IS Status:</td>
					<td className="pValue">{this.state.hdr.status}</td>

					<td width="150px"></td>

					<td className="pName">Create Date:</td>
					<td className="pValue">{this.state.hdr.created_at==null ? null : moment(this.state.hdr.created_at).format("DD-MMM-YYYY HH:mm:ss")}</td>
				</tr>

				<tr>
					<td></td>
					<td></td>

					<td width="150px"></td>

					<td className="pName">Last Update User:</td>
					<td className="pValue">{this.state.hdr.last_updated_by_fullname}</td>
				</tr>

                <tr>
					<td></td>
					<td></td>

					<td width="150px"></td>

					<td className="pName">Last Update Date:</td>
					<td className="pValue">{this.state.hdr.last_updated_at==null ?  null : moment(this.state.hdr.last_updated_at).format("DD-MMM-YYYY HH:mm:ss")}</td>

				</tr>

				<tr>
				   <td height="50px"></td>
				</tr>

				<tr>
					<td className="pName">Charge To Company:</td>
					<td className="pValue">{this.state.hdr.charge_company_name}</td>

					<td width="150px"></td>

					<td className="pName">Currency:</td>
					<td className="pValue">{this.state.hdr.currency_code} - {this.state.hdr.currency_desc}</td>
				</tr>

				<tr>
					<td className="pName">Vendor:</td>
					<td className="pValue">{this.state.hdr.vip_vendor_tag ? (<span id="vipVendor" className="vipTag">[VIP] </span>  ) : null }
					    {this.state.hdr.vendor_name_text}
					</td>

					<td width="150px"></td>

					<td className="pName">Invoiced Amount:</td>
					<td className="pValue">{util.formatAmt(this.state.hdr.invoice_amt,2)}</td>
				</tr>

				<tr>
					<td className="pName">Pay To:</td>
					<td className="pValue">{this.state.hdr.pay_to_code}</td>

					<td width="150px"></td>

					<td className="pName">Invoiced Amount(USD):</td>
					<td className="pValue">{util.formatAmt(this.state.hdr.invoice_amt_usd,2)}</td>
				</tr>

				<tr>
					<td className="pName">Payment Type:</td>
					<td className="pValue">{this.state.hdr.payment_code}</td>

					<td width="150px"></td>

					<td className="pName">Total Paid Amount:</td>
					<td className="pValue">{util.formatAmt(this.state.hdr.total_paid_amount,2)}</td>
				</tr>

				<tr>
					<td className="pName">Invoice Number:</td>
					<td className="pValue">{this.state.hdr.invoice_no}</td>

					<td width="150px"></td>

					<td className="pName">Total Payment Amount:</td>
					<td className="pValue">{util.formatAmt(this.state.hdr.total_payment_amount,2)}</td>
				</tr>

				<tr>
					<td className="pName">Invoice Receive Date:</td>
					<td className="pValue">{this.state.hdr.invoice_received_date==null ? null : moment(this.state.hdr.invoice_received_date).format("DD-MMM-YYYY") }</td>

					<td width="150px"></td>

					<td className="pName">Total Credit Note Offset Amount:</td>
					<td className="pValue">{util.formatAmt(this.state.hdr.total_cn_offset_amount,2)}</td>
				</tr>

				<tr>
					<td className="pName">Invoice Date:</td>
					<td className="pValue">{this.state.hdr.invoice_date == null ? null :  moment(this.state.hdr.invoice_date).format("DD-MMM-YYYY") }</td>

					<td width="150px"></td>

					<td className="pName">Total Withhold Amount:</td>
					<td className="pValue">{util.formatAmt(this.state.hdr.total_withhold_amount,2)}</td>
				</tr>

				<tr>
					<td className="pName">Payment Due Date:</td>
					<td className="pValue">{this.state.hdr.payment_due_date==null ? null : moment(this.state.hdr.payment_due_date).format("DD-MMM-YYYY") }</td>

					<td width="150px"></td>

					<td className="pName">Total Charged Tax Amount:</td>
					<td className="pValue">{util.formatAmt(this.state.hdr.total_charged_tax_amount,2)}</td>
				</tr>

				<tr>
					<td></td>
					<td></td>

					<td width="150px"></td>

					<td className="pName">Total Calculated Tax Amount:</td>
					<td className="pValue">{util.formatAmt(this.state.hdr.total_calculated_tax_amount,2)}</td>
				</tr>

				<tr>
					<td></td>
					<td></td>

					<td width="150px"></td>

					<td className="pName">Payment Flag:</td>
					<td className="pValue">{this.state.hdr.payment_flag}</td>
				</tr>


			  </table>
			</div>
         </div>

        );
    }
}
