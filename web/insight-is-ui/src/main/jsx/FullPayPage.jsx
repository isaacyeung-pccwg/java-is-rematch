import React from 'react';

import CurrentUser from './CurrentUser.jsx'
import SearchPanel from './SearchPanel.jsx'
import IsPanel from './IsPanel.jsx'

import './css/fullpay.less'

export default class FullPayPage extends React.Component {
    constructor(props) {
        super(props);
		this.state = {    
		                  headerTitle : props.headerTitle
						 ,isNo : ''
						 ,invoiceId : 0
						 ,prevInvList : []
		             };        
	  this.handleIsNo = this.handleIsNo.bind(this);		 
	  this.isBackToSearch = this.isBackToSearch.bind(this);
	  this.savePrevInvList =  this.savePrevInvList.bind(this);
    }
	
	handleIsNo(invId, isDisplayId) {
		  this.setState({ invoiceId: invId
		                  ,isNo:isDisplayId});
	}
	
	isBackToSearch(goBack){
		if(goBack){
		  this.setState({isNo:''
		                ,invoiceId:0});
		}
	}
	
	savePrevInvList(list){
	   	this.setState({prevInvList:list});
	}

    render() {
        return(
	 	    <div id="FullPayPage">
			       {/*header*/} 
			       <div className="header-container">
					    <div className="headerTitle">{this.state.headerTitle}
							{ (this.state.isNo=='' || this.state.isNo==null ) ? null : (' / ' + this.state.isNo) }
						</div>
			       </div>  
				 
				  { (this.state.isNo=='' || this.state.isNo==null )  ? 
				    ( 
					  <SearchPanel isNoClicked={this.handleIsNo}  prevInvList={this.state.prevInvList} savePrevInvList={this.savePrevInvList}/>
					)
					:
					(
					  <IsPanel invoiceId={this.state.invoiceId} isBackToSearch={this.isBackToSearch}  />
					)
				  }
					
					
		    </div>
		   
        );
    }
}
