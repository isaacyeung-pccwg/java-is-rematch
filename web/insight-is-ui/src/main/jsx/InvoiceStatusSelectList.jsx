import React from 'react';
import SelectOne from './util/input/SelectOne.jsx';

export default class InvoiceStatusSelectList extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    invoicestatuses : []
		                 ,currentUser  : props.currentUser
		             };

    }

    componentDidMount() {


        var myInit = { method: 'GET',
               credentials: 'include',
               headers: {
                       'Accept': 'application/json',
                       'Content-Type': 'application/json'
               }
             };



	   var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/invoiceStatus/list';


  fetch(url,myInit)
    .then(function(response) {
    if (response.status >= 400) {
       throw new Error("Bad response from server");
    }
    return response.json();
  })
  .then(data=> {
     console.log(data);
     this.setState({ invoicestatuses: data.invoice_status_list});
  })
  .catch(err=> {console.log(err);
  });

    }

    render() {
        return(

		   <div>
		    <SelectOne id={this.props.id} name="" hasDefault="true" firstSelectValue="" firstSelectDisplay="" selectstyle={this.props.selectstyle} onchangefunc={this.props.invoiceStatusChange}>
		      {this.state.invoicestatuses.map(
			      function(item){
					    return <option value={item.invoice_status_desc}>{item.invoice_status_desc}</option>;
				  }
			   )}
		    </SelectOne>
		   </div>

        );
    }
}
