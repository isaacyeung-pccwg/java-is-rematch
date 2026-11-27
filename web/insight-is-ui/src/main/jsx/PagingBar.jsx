import React from 'react';

export default class PagingBar extends React.Component {
    constructor(props) {
        super(props);
		
        this.state = {    
					  btnStyle : { cursor:'hand' }
		             };       
    }

    render() {
        return(
		
		   <div id="pagingBarDiv">
		    <table width="100%" border="0" cellspacing="0" cellpadding="0">
			 <tr>
			  <td className="pagingbar" width="30%"></td>
			  <td className="pagingbar">Total Items: {this.props.totalCount}</td>
			  <td className="pagingbar">Items Per Page: <input name="itemPerPage" type="text" size="3" defaultValue={this.props.pageSize} onChange={this.props.pageSizeChanged}/></td>
				  { ((this.props.totalPage!='0') ?
			          ( <td className="pagingbar">Page {this.props.pageNo} of {this.props.totalPage}</td> )
					 : null)
				  }
			  <td className="pagingbar"><span style={this.state.btnStyle} onClick={this.props.pagePrev}>Prev</span><pagingArrow id="arrowUp" className="up" onClick={this.props.pagePrev}></pagingArrow></td>
			  <td className="pagingbar"><span style={this.state.btnStyle} onClick={this.props.pageNext}>Next</span><pagingArrow id="arrowDown" className="down" onClick={this.props.pageNext}></pagingArrow></td>
			 </tr>  
			</table>
		   </div>
		
        );
    }
}