import React from 'react';
import SelectOne from './util/input/SelectOne.jsx';

export default class LineItemEventLogTypeSelectList extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    eventLogTypes : []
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

	    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/lineItemEventLogType/list';


  fetch(url,myInit)
    .then(function(response) {
    if (response.status >= 400) {
       throw new Error("Bad response from server");
    }
    return response.json();
  })
  .then(data=> {
     console.log(data);
     this.setState({ eventLogTypes: data.event_log_type_list});
  })
  .catch(err=> {console.log(err);
  });

    }

    render() {
        return(

		   <div>
		    <SelectOne id={this.props.id} name="" hasDefault="true" firstSelectValue="" firstSelectDisplay="" selectstyle={this.props.selectstyle} onchangefunc={this.props.lineItemEventLogTypeChange}>
		      {this.state.eventLogTypes.map(
			      function(item){
					    return <option value={item.code}>{item.desc}</option>;
				  }
			   )}
		    </SelectOne>
		   </div>

        );
    }
}
