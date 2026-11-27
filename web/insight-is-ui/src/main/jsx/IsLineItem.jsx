import React  from 'react'
import $ from 'jquery'

import IsItemList from './IsItemList.jsx'
import PagingBar from './PagingBar.jsx'
import LineItemPanel from './LineItemPanel.jsx'


export default class IsLineItem extends React.Component {
    constructor(props) {
        super(props);
        this.state = {
			           loadingIconInitStyle : {display: 'none'}
					  ,lineItems : {} 
					  
					  ,pageNo : 1
					  ,pageSize : 20
					  ,offset : 0 
					  ,totalCount : 0
					  ,curPageCount : 0
					  ,totalPage : 0
					 // ,itemList : []
					  ,invoiceId : this.props.invoiceId
					  
					  
					  ,selectedInvLineId : null
					 };
    
	    //this.handlePagePrev = this.handlePagePrev.bind(this);
	    //this.handlePageNext = this.handlePageNext.bind(this);
		//this.lineItemClicked= this.lineItemClicked.bind(this);
		//this.pageSizeChanged = this.pageSizeChanged.bind(this);
	}
	
    render() {
        return(
		
		 <div id="IsLineItem">
		    <div id="loadingIcon" className="loading_overlay" style={this.state.loadingIconInitStyle}>
		     <img src="/ccss/src/css/images/loading.gif"/>
		    </div>
			
			<div> 	  
		     {(this.props.displayLineDtlPanel) ?
			     (  
				   
				     <LineItemPanel lineItems={this.props.lineItems} selectedLineItemId={this.props.selectedLineItemId}
				         updateChangesMade={this.props.updateChangesMade}
					       invoiceId={this.props.invoiceId} /> 
				   
				  )
		        :( 
				  <div>
				    <IsItemList itemList={this.props.lineItems} funcDisplayLineDetailPanel={this.props.funcDisplayLineDetailPanel}
			         reloadLineItems={this.props.reloadLineItems} invoiceId={this.props.invoiceId}/> 

                    <PagingBar totalCount={this.props.totalCount} curPageCount={this.props.curPageCount} pageSize={this.props.pageSize} pageNo={this.props.pageNo} 
   			        totalPage={this.props.totalPage} pagePrev={this.props.handlePagePrev} pageNext={this.props.handlePageNext} 
					pageSizeChanged={this.props.pageSizeChanged}/>
		  	      </div>
				  )
			 }
			</div>
         </div>		  
		   
        );
    }
}