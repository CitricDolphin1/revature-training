import React, { Component } from "react";
// const { Component } = require("react");

class CounterClass extends Component {
    constructor(props) {
        super(props);
        this.state = {
            count : 0,
        };
    };

    increment = () => {
        this.setState({
            //can not update state directly, but can re-set it
            count : this.state.count + 1,
        });
        console.log(this.state.count);
    };

    decrement = () => {
        this.setState({
            count: this.state.count - 1,
        });
        console.log(this.state.count);
    };

    reset = () => {
        this.setState({
            count: 0
        });
        console.log(this.state.count);
    };

    render() {
        return (
            <div>
                <h2>Class Component Counter</h2>
                <h3>Count: {this.state.count}</h3>
                <button onClick={this.increment}>Increment</button>
                <button onClick={this.decrement}>Decrement</button>
                <button onClick={this.reset}>Reset</button>
            </div>
        );
    }
}

export default CounterClass;