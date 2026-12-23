function SimpleInterest(props) {
    const principal = props.principal;
    const time = props.time;
    const rate = props.rate;

    const interest = (principal * time * rate) / 100;

    return (
        <div>
            <h1>{interest}</h1>
        </div>
    );
}

export default SimpleInterest;