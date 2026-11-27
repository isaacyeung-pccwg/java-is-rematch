import React from 'react';
import SelectOne from './util/input/SelectOne.jsx';

export default class FunctionalVerifierSelectList extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    functionalVerifiers : []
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



	   var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/historicalFunctionalVerifier/list';  //?invoice_id='+this.props.invoiceId;


  fetch(url,myInit)
    .then(function(response) {
    if (response.status >= 400) {
       throw new Error("Bad response from server");
    }
    return response.json();
  })
  .then(data=> {
     console.log(data);
     this.setState({ functionalVerifiers: data.functional_verifiers});
  })
  .catch(err=> {console.log(err);
  });

    }

    render() {
        return(

		   <div>
		    <SelectOne id={this.props.id} name="" hasDefault="true" firstSelectValue="" firstSelectDisplay="" selectstyle={this.props.selectstyle} onchangefunc={this.props.functionalVerifierChange}>
		      {this.state.functionalVerifiers.map(
			      function(item){
					    return <option value={item.login_name}>{item.last_name+', '+item.first_name + ((item.nickname==null || item.nickname=='')?'' : (', '+item.nickname))}</option>;
				  }
			   )}
		    </SelectOne>
		   </div>

        );
    }
}
