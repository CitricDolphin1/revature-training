import SimpleInterest from "./SimpleInterest";
import WithInterestClaculator from "./WithInterestCalculator";

function InterestApp() {

    const InterestComp = WithInterestClaculator(SimpleInterest);

    return (
        <div>
            <InterestComp principal={10000} rate={0.05} time={2}/>
        </div>
    );
}

export default InterestApp;