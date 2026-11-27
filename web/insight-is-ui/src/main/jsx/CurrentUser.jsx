import React from 'react';

export default class CurrentUser extends React.Component {
    constructor(props) {
        super(props);
        this.state = { 
		               loginName : ''
					   ,job: {}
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

	    var url = '/Insight-2.0-is-rematch/restful/esb/common-esb/user/currentUser';
         
  fetch(url,myInit)
    .then(function(response) {
    if (response.status >= 400) {
       throw new Error("Bad response from server");
    }
    return response.json();
  })
  .then(data=> {
     console.log("CurrentUser.jsx: " + data.login);
	 
	 this.setState({ job : data});
	 this.setState({ loginName: data.login});
	 
	 console.log(this.state.job.vendor_id);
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
*/
 
 
    }

    render() {
        return(
		  <div id="userName">
              {this.state.job.login}
		  </div>
        );
    }
}
