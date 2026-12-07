function mergeArrays(firstArray, secondArray) {

    let mergedArray = new Array(firstArray.length + secondArray.length);

    let position = 0;

    for (let count = 0; count < firstArray.length; count++) {

        mergedArray[position] = firstArray[count];
        position++;
    }

    for (let count = 0; count < secondArray.length; count++) {

        mergedArray[position] = secondArray[count];
        position++;
    }

    for (let count = 0; count < mergedArray.length; count++) {

        for (let nextCount = count + 1; nextCount < mergedArray.length; nextCount++) {

            if (mergedArray[count] > mergedArray[nextCount]) {

                let temp = mergedArray[count];
                mergedArray[count] = mergedArray[nextCount];
                mergedArray[nextCount] = temp;
            }
        }
    }

    return mergedArray;
}


let firstArray = [9, 2, 10];
let secondArray = [7, 3, 5];

let result = mergeArrays(firstArray, secondArray);

for (let count = 0; count < result.length; count++) {

    process.stdout.write(result[count] + " ");
}
