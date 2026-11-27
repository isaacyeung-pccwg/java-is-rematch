import React  from 'react'
import $ from 'jquery'

export default class IsRole extends React.Component {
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

		 <div id="IsRole">
		    <div id="loadingIcon" className="loading_overlay" style={this.state.loadingIconInitStyle}>
		     <img src="/ccss/src/css/images/loading.gif"/>
		    </div>

			<div id="details" className="isDetailDiv">
			  <table className="isDetailTable">
			    <tr>
				    <td className="fieldName">Creator:</td>
					<td>{this.state.hdr.created_by_fullname}</td>
				</tr>

                <tr>
					<td className="fieldName">CN Verifier:</td>
					<td>{this.state.hdr.cn_verifier_fullname}</td>
				</tr>

				<tr>
					<td className="fieldName">Functional Verifier:</td>
					<td>{this.state.hdr.func_verifier_fullname}</td>
				</tr>

                <tr>
					<td className="fieldName">Payment Processor:</td>
					<td>{this.state.hdr.payment_processor_fullname}</td>
				</tr>

				<tr>
					<td className="fieldName">Voucher Processor:</td>
					<td>{this.state.hdr.voucher_processor_fullname}</td>
				</tr>

			  </table>
			</div>
         </div>

        );
    }
}
