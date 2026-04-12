function binarySearch(array, target) {
    let firstindex = 0;
    let lastindex = array.length - 1;
    let midIndex = 0;
    let count = 0

    while (lastindex >= firstindex) {
        count++
        midIndex = Math.floor((firstindex + lastindex) / 2);
        if (target > array[midIndex]) {
            firstindex = midIndex + 1
        } else if (target < array[midIndex]) {
            lastindex = midIndex - 1
        } else {
            console.log(`A Busca binária fez ${count} etapas`)
            return midIndex
        }
    }

    return -1
}

const array = [1, 2, 3, 4, 5, 6, 7, 8];
const target = 7;
const binaryIndex = binarySearch(array, target);
console.log(`Busca binária - Achou o elemento no index ${binaryIndex}`)