import React from 'react';


export default class SelectOne extends React.Component {
    constructor(props) {
        super(props);
       
		this.state = {    
		                  name : props.name
						 ,value : ''
						 ,hasDefault      : props.hasDefault
						 ,firstSelectValue: props.firstSelectValue
						 ,firstSelectDisplay: props.firstSelectDisplay
		             };
     //alert(this.state.value);   
	    this.handleChange = this.handleChange.bind(this);
		 
    }

	handleChange(event) {
      this.setState({value: event.target.value});
	  //alert(event.target.value);
    }
  
	renderDefault(){
	  
	  if(this.state.hasDefault){
          return ( 
		    <option value={this.state.firstSelectValue}>{this.state.firstSelectDisplay}</option>
		  );
      }else{
          return null;
	  }
	}
	
    render() {
        return(
		   <select id={this.props.id} name={this.state.name}  defaultValue={this.state.value} onChange={this.handleChange} style={this.props.selectstyle} onChange={this.props.onchangefunc}>
		       {this.renderDefault()}
			   {this.props.children}
		   </select>
		   
        );
    }
}
