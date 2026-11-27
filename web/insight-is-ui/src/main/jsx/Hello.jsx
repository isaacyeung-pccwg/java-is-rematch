import React from 'react'

import './Hello.less'

const Hello = React.createClass({
    render: function() {
        return (
            <div className="HelloWorld">Yes {this.props.who}, {this.props.value}</div>
        )
    }
})

export default Hello
