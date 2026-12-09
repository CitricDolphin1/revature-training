function sortAsc(arr) {
    return arr.toSorted();
}

function sortDesc(arr) {
    return arr.toSorted().reverse();
}

function sort(sorter, arr) {
    return sorter(arr);
}

const ascending = sortAsc;
const descending = sortDesc;
const array = [5,2,6,8,1];

console.log(sort(ascending, array));
console.log(sort(descending, array));