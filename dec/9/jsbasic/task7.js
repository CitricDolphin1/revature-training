function task7(array) {
    let sum = 0;
    let max = 0;
    let evens = [];
    array.forEach((item) => {
        sum += item;
        if (item > max) {
            max = item;
        }
    })

    evens = array.filter((item) => item % 2 == 0);

    console.log(`Sum: ${sum}`);
    console.log(`Max: ${max}`)
    console.log(`Evens only: ${evens}`);
}

task7([12,5,8,21,3]);