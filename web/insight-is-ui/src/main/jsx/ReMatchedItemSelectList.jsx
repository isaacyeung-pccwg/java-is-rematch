import React from 'react';
import SelectOne from './util/input/SelectOne.jsx';

export default class ReMatchedItemSelectList extends React.Component {
    constructor(props) {
        super(props);
        this.state = {    companies : []
		                 ,currentUser  : props.currentUser 
		             };
        
    }

	/*
    componentDidMount() {


        var myInit = { method: 'GET',
               credentials: 'include',
               headers: {
                       'Accept': 'application/json',
                       'Content-Type': 'application/json'
                      // 'userName': 'klaw'
                      // 'Authorization':'Bearer 28f5619042662c0712a8f2f0e19aa5f9',
                      // 'userKey': 'a58487c0-7b74-40aa-8ad4-f64a1973a4aa'
               } 
             };


       //var url = 'https://uat-inapi-gateway.it.pccwglobal.com:8243/is-service/common/signedCompany/list';
       //var url = '/war.is.ws/service/common/signedCompany/list';
      
	   var url = '/Insight-2.0-is/restful/is-service/common/signedCompany/list';

         
  fetch(url,myInit)
    .then(function(response) {
    if (response.status >= 400) {
       throw new Error("Bad response from server");
    }
    return response.json();
  })
  .then(data=> {
     console.log(data);
     this.setState({ companies: data.signed_company});
  })
  .catch(err=> {console.log(err); 
  });
 
 
    /*var payload = {
    a: 1,
    b: 2
};

var data = new FormData();
data.append( "json", JSON.stringify( payload ) );

fetch("/echo/json/",
{
    method: "POST",
    body: data
})

 
 
    }
*/
    render() {
        return(
		
		   <div>
		    <SelectOne id={this.props.id} name={this.props.name} selectstyle={this.props.selectstyle} hasDefault="true" 
			  firstSelectValue="A" 
			  firstSelectDisplay=""
			  onchangefunc={this.props.rematchStatusChange}>
		     
					    return <option value="Partially Re-matched">Partially Re-matched</option>
						       <option value="Fully Re-matched">Fully Re-matched</option>
						       
				 
		    </SelectOne>
		   </div>  
		   
        );
    }
}
