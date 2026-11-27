import React from 'react'
import moment from 'moment'
import util from './js/util.js'
import LineItemEventLogTypeSelectList from './LineItemEventLogTypeSelectList.jsx'

export default class LineItemEventLog extends React.Component {
  constructor(props) {
    super(props);
    this.state = {
      loadingIconInitStyle: {display: 'none'}

      , totalCount: 0
      , invoiceId: 0
      , eventType: ''
      , eventDetail: ''
      , attachmentFilename: null
      , attachmentUploadContent: null

      , popupPanelClassInitStyle: {display: 'none'}
      , popupPaneInitStyle: {display: 'none'}
      , emailAddressStr: ''

      , emailList: []
      , emailAddress: new Array()
      , totalCount: 0
      , pageCount: 0
      , totalPage: 0
    };

    this.handleFileSelect = this.handleFileSelect.bind(this);
    this.saveLineItemEventLog = this.saveLineItemEventLog.bind(this);
    this.eventDetailChanged = this.eventDetailChanged.bind(this);
    this.lineItemEventLogTypeChange = this.lineItemEventLogTypeChange.bind(this);

    this.clickedSearchEmail = this.clickedSearchEmail.bind(this);
    this.clickedCloseSearchEmail = this.clickedCloseSearchEmail.bind(this);
    this.clickedRecipient = this.clickedRecipient.bind(this);
    this.clickedResetEmail = this.clickedResetEmail.bind(this);
  }


  lineItemEventLogTypeChange(event) {
    event.preventDefault();
    this.setState({eventType: event.target.value});
  }

  eventDetailChanged(event) {
    event.preventDefault();
    this.setState({
      eventDetail: event.target.value
    });
  }

  handleFileSelect(event) {

    var upfiles = event.target.files;
    var that = this;

    this.readFile(upfiles[0], function (e) {
      //console.log(e.target.result);
      if (e.target.result != null && e.target.result != 'undefined') {
        console.log(upfiles.length + ' ' + upfiles[0].name);
        that.setState({
          attachmentFilename: upfiles[0].name
          , attachmentUploadContent: e.target.result
        });
      }
    });
  }

  readFile(file, onLoadCallback) {
    var reader = new FileReader();
    reader.onload = onLoadCallback;
    reader.readAsDataURL(file);
  }

  clickedSearchEmail(event) {
    event.preventDefault();
    this.setState({
      popupPanelClassInitStyle: {display: 'block'}
      , popupPaneInitStyle: {display: 'block'}
    });

    this.searchEmail();
  }

  clickedCloseSearchEmail() {
    this.setState({
      popupPanelClassInitStyle: {display: 'none'}
      , popupPaneInitStyle: {display: 'none'}
    });
  }


  clickedRecipient(event) {
    event.preventDefault();

    //alert('target: '+event.target+ ' id: '+ event.target.id);
    var email = '';

    if (event.target instanceof HTMLTableCellElement) {
      email = event.target.parentNode.id;
    } else if (event.target == '' && event.target.parentNode instanceof HTMLTableCellElement) {
      //alert('target parent Node: '+event.target.parentNode.parentNode.id);
      email = event.target.parentNode.parentNode.id;
    }

    var recipient = '';

    for (var i = 0; i < this.state.emailList.length; i++) {
      if (this.state.emailList[i].email == email) {
        recipient = this.state.emailList[i].name;
        break;
      }
    }

    /*
    //for testing
    if(email=='klaw@pccwglobal.com'){
      email='akwko@pccwglobal.com';
    }
    */

    if (email != '') {
      this.state.emailAddress.push(email);
    }


    this.setState({emailAddressStr: this.state.emailAddressStr == '' ? recipient : this.state.emailAddressStr + ';' + recipient});

  }

  clickedResetEmail(event) {
    event.preventDefault();
    this.setState({
      emailAddressStr: '',
      emailAddress: new Array()
    });
  }

  saveLineItemEventLog() {

    this.setState({loadingIconInitStyle: {display: 'block'}});

    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/invoice/lineItem/eventLog';
    console.log(url);


    var input = {
      invoice_lineItem_id: this.props.invLineId
      , event_type: this.state.eventType
      , event_detail: this.state.eventDetail
      , attachment_filename: this.state.attachmentFilename
      , attachment_upload_content: this.state.attachmentUploadContent
      , email_address: this.state.emailAddress
    }

    var payload = JSON.stringify(input);

    console.log(payload);

    var myInit = {
      method: 'POST',
      credentials: 'include',
      headers: {
        'Accept': 'application/json',
        'Content-Type': 'application/json'
      }
      , body: payload
    };


    fetch(url, myInit)
      .then(function (response) {
        if (response.status >= 400) {

          console.log(response);
          console.log(response.json());

          throw new Error("Bad response from server");
        }
        return response.json();
      })
      .then(data => {
        console.log(data);


        this.props.getLineItemEventLog(this.props.invoiceId, this.props.invLineId);

        this.setState({loadingIconInitStyle: {display: 'none'}});

        /*
        this.setState({paymentHistories: []});  //clear old array first
          this.setState({
                          loadingIconInitStyle :  {display: 'none'}

                 //,lineItems : data
                 //,itemList : data.invoice_line_item_list

                  ,paymentHistories : data.payment_history_list

                 //,totalCount : data.total_count
                // ,curPageCount : data.count
                // ,totalPage : ((data.total_count % data.limit > 0) ? (parseInt(data.total_count/data.limit) + 1) :  parseInt(data.total_count/data.limit) )
                      }, function(){

                  this.setState({activeTab : 4});
                  });

         */
      })
      .catch(err => {
        console.log(err);
      });

  }

  searchEmail() {

    var url = '/Insight-2.0-is-rematch/restful/app/is-service/is/eventlog/email/list';

    var input = {

      offset: 0
      , limit: 5000
      , pageNo: 1
      //,sort_by : 'CoName'
      // ,sort_sequence : 'asc'
    }


    var payload = JSON.stringify(input);

    //alert(payload);

    var myInit = {
      method: 'POST',
      credentials: 'include',
      headers: {
        'Accept': 'application/json',
        'Content-Type': 'application/json'
      }
      , body: payload
    };

    this.setState({loadingIconInitStyle: {display: 'block'}});

    fetch(url, myInit)
      .then(function (response) {
        if (response.status >= 400) {
          throw new Error("Bad response from server");
        }
        return response.json();
      })
      .then(data => {
        console.log(data);
        this.setState({emailList: []});  //clear old array first
        this.setState({
          loadingIconInitStyle: {display: 'none'}
          ,
          emailList: data.email_list
          ,
          totalCount: data.total_count
          ,
          pageCount: data.count
          ,
          totalPage: ((data.total_count % data.limit > 0) ? (parseInt(data.total_count / data.limit) + 1) : parseInt(data.total_count / data.limit))
        });

      })
      .catch(err => {
        console.log(err);
      });

  }

  render() {
    return (

      <div id="divIsItemList">

        {(this.props.eventLogs != null && this.props.eventLogs.length > 0) ?

          (
            <div className="lineItemRsDiv">


              <table className="lineItemEventLogRsTable" width={"700px"}>
                <tr className="search-result-column">
                  <td colSpan={2}>Line Item Event Log</td>
                </tr>
                <tr className="eventLogRow">
                  <td width="200px">EventDoc Type</td>
                  <td><LineItemEventLogTypeSelectList id="in_lineItemEventLogTu[e"
                                                      myname="lineItemEventLogTypeSelectList"
                                                      selectstyle={{width: '300px', height: '25px'}}
                                                      lineItemEventLogTypeChange={this.lineItemEventLogTypeChange}

                  /></td>
                </tr>
                <tr className="eventLogRow">
                  <td width="200px">EventDoc Details</td>
                  <td>
                    <textArea rows={3} cols={40} onChange={this.eventDetailChanged}/>
                  </td>
                </tr>
                <tr className="eventLogRow">
                  <td width="200px">Attachment</td>
                  <td><input type="file" name="upload" onChange={this.handleFileSelect}/></td>
                </tr>

                <tr className="eventLogRow">
                  <td width="200px">Email Address</td>
                  <td><input size="40" id="in_emailAddressStr" type="text" value={this.state.emailAddressStr}
                             disabled="true"/>
                    <button className="btn btn-vendor-srh" onClick={this.clickedSearchEmail}>Search</button>
                    <button className="btn btn-vendor-srh" onClick={this.clickedResetEmail}>Reset</button>
                  </td>
                </tr>


                <tr>
                  <td></td>
                  <td className="eventLogBtn">
                    <button className={"btn btn-primary"} onClick={this.saveLineItemEventLog}>Save</button>
                  </td>
                </tr>
              </table>


              <table className="lineItemEventLogRsTable">
                <tr className="search-result-column">
                  <td>ID</td>
                  <td>Event/Doc Type</td>
                  <td>Event/Doc Details</td>
                  <td>File Attachment</td>
                  <td>Create Date</td>
                  <td>Create User</td>
                  <td>Email</td>


                </tr>
                {
                  this.props.eventLogs.map(
                    function (item, index) {
                      return <tr height="25px" className={index % 2 == 1 ? "table_line_a" : "table_line_b"}>
                        <td width="20px">{index + 1}</td>
                        <td width="80px">{item.event_name}</td>
                        <td width="80px">{item.event_detail}</td>
                        <td width="80px"><a href={"/Insight-2.0-is-rematch/restful/app/is-service/is/eventLog/attachment/" + item.event_id}
                                            target="_blank">{item.original_file}</a></td>
                        <td width="80px">{moment(item.create_date).format("DD-MMM-YYYY HH:mm:ss")}</td>
                        <td width="80px">{item.create_user}</td>
                        <td width="200px">{item.email_address}</td>
                      </tr>


                    }, this
                  )
                }
              </table>


            </div>
          )
          : null}


        {/* Email search Pop-up pane */}
        <div id="popupPanelGlass" className="gwt-PopupPanelGlass" style={this.state.popupPanelClassInitStyle}></div>

        <div className="emailListPopupPane" style={this.state.popupPaneInitStyle}>

          <div className="closeDiv">
            <button className="btn btn-primary" onClick={this.clickedCloseSearchEmail}>Close</button>
          </div>


          <div id="emailList" className="costItemDiv">

            {(this.state.emailList != null && this.state.emailList.length > 0) ?

              (
                <div>

                  <div>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                      <tr className="search-result-column">
                        <td colSpan={26} width="120px">Index</td>
                      </tr>
                      <tr>
                        <td width="10px"><a href="#A">A</a></td>
                        <td width="10px"><a href="#B">B</a></td>
                        <td width="10px"><a href="#C">C</a></td>
                        <td width="10px"><a href="#D">D</a></td>
                        <td width="10px"><a href="#E">E</a></td>
                        <td width="10px"><a href="#F">F</a></td>
                        <td width="10px"><a href="#G">G</a></td>
                        <td width="10px"><a href="#H">H</a></td>
                        <td width="10px"><a href="#I">I</a></td>
                        <td width="10px"><a href="#J">J</a></td>
                        <td width="10px"><a href="#K">K</a></td>
                        <td width="10px"><a href="#L">L</a></td>
                        <td width="10px"><a href="#M">M</a></td>
                      </tr>
                      <tr>
                        <td width="10px"><a href="#N">N</a></td>
                        <td width="10px"><a href="#O">O</a></td>
                        <td width="10px"><a href="#P">P</a></td>
                        <td width="10px"><a href="#Q">Q</a></td>
                        <td width="10px"><a href="#R">R</a></td>
                        <td width="10px"><a href="#S">S</a></td>
                        <td width="10px"><a href="#T">T</a></td>
                        <td width="10px"><a href="#U">U</a></td>
                        <td width="10px"><a href="#V">V</a></td>
                        <td width="10px"><a href="#W">W</a></td>
                        <td width="10px"><a href="#X">X</a></td>
                        <td width="10px"><a href="#Y">Y</a></td>
                        <td width="10px"><a href="#Z">Z</a></td>
                      </tr>
                    </table>
                  </div>


                  <div>
                    <table width="100%" border="0" cellspacing="0" cellpadding="0">
                      <tr className="search-result-column">
                        <td width="120px">Select Name List</td>
                      </tr>
                    </table>
                  </div>
                  <div id="searchResultTable" className="ciRsDiv">
                    <table className="vendorRsTable">
                      {
                        this.state.emailList.map(
                          function (item, index) {
                            return <tr id={item.email} className={index % 2 == 1 ? "table_line_a" : "table_line_b"}
                                       onClick={this.clickedRecipient}>
                              <td><a
                                name={item.type == "staff" && item.name ? item.name.substring(0, 1).toUpperCase() : ""}>{item.name}</a>
                              </td>
                            </tr>;
                          }, this
                        )
                      }
                    </table>
                  </div>
                </div>
              )
              : null}

          </div>


        </div>

      </div>

    );
  }
}
