function WithInterestClaculator(Wrapped) {

    return function Enhanced(props) {
        return (
            <div>
                <h2>Your total principal is: {props.principal}</h2>
                <h3>Your total interest is:</h3>
                <Wrapped principal={props.principal} rate={props.rate} time={props.time}/>
            </div>
        );
    }
}

export default WithInterestClaculator;