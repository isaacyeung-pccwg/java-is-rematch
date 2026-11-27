import React from 'react';
import SelectOne from './util/input/SelectOne.jsx';

export default class VendorGroupSelectList extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    vendorGroups : []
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

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/vendorGroup/list';


  fetch(url,myInit)
    .then(function(response) {
    if (response.status >= 400) {
       throw new Error("Bad response from server");
    }
    return response.json();
  })
  .then(data=> {
     console.log(data);
     this.setState({ vendorGroups: data.vendor_group_list});
  })
  .catch(err=> {console.log(err);
  });

    }

    render() {
        return(

		   <div>
		    <SelectOne id={this.props.id} name="" hasDefault="true" firstSelectValue="" firstSelectDisplay="" selectstyle={this.props.selectstyle} onchangefunc={this.props.vendorGroupChange}>
		      {this.state.vendorGroups.map(
			      function(item){
					    return <option value={item.vendor_group_id}>{item.vendor_group_name}</option>;
				  }
			   )}
		    </SelectOne>
		   </div>

        );
    }
}
