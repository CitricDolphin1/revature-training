function showSimpleInterest(principal, rate, time) {
    let interest = (principal * rate * time) / 100;
    let total = principal + interest;
    console.log(`Simple interest: ${interest}`);
    console.log(`Total amount: ${total}`);
}

showSimpleInterest(500, 0.05, 20)