import React from 'react'
import ReactDOM from 'react-dom'
import "isomorphic-fetch"


//import SignedCompanySelectList from './SignedCompanySelectList.jsx'
//import CurrentUser from './CurrentUser.jsx'

import FullPayPage from './FullPayPage.jsx'
import SearchPanel from './SearchPanel.jsx'
//import './app.less'

/*
ReactDOM.render(
    <SignedCompanySelectList myname="signedCompanyList" currentUser={<CurrentUser/>}/>,
    document.getElementById('app')
)
*/

ReactDOM.render(
    <FullPayPage headerTitle="Invoice Settlement / Re-match Full Pay Items"/>,
    document.getElementById('app')
)

