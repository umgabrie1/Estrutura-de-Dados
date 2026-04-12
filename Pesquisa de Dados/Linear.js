function linearSearch(array, target) {
    let index = -1
    let count = 0
    for (let i = 0; i < array.length; i++) {
        count++
        if (array[i] == target) {
            console.log(`Busca linear - A busca levou ${count} passos`);
            index = i
        }
    }
    return index
}

const array = [1, 2, 3, 4, 5, 6, 7, 8];
const target = 7;
const linearIndex = linearSearch(array, target);
console.log(`Busca linear - Achou o elemento no index ${linearIndex}`)
