import React from 'react';
import SelectOne from './util/input/SelectOne.jsx';

export default class VendorTypeSelectList extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    vendorTypes : []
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

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/vendorType/list';


  fetch(url,myInit)
    .then(function(response) {
    if (response.status >= 400) {
       throw new Error("Bad response from server");
    }
    return response.json();
  })
  .then(data=> {
     console.log(data);
     this.setState({ vendorTypes: data.vendor_type_list});
  })
  .catch(err=> {console.log(err);
  });

    }

    render() {
        return(

		   <div>
		    <SelectOne id={this.props.id} name="" hasDefault="true" firstSelectValue="" firstSelectDisplay="" selectstyle={this.props.selectstyle} onchangefunc={this.props.vendorTypeChange}>
		      {this.state.vendorTypes.map(
			      function(item){
					    return <option value={item.vendor_type_code}>{item.vendor_type_name}</option>;
				  }
			   )}
		    </SelectOne>
		   </div>

        );
    }
}
