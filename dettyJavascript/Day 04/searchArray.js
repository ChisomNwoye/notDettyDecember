
function searchArray(numbers, value){

        for (let index = 0; index < numbers.length; index++){

            if (numbers[index] === value){
                return index;
            }
        }

        return -1;
    }

 
        let numbers = [10, 20, 30, 40, 50];

        let result = searchArray(numbers, 90);

        console.log("Index: " + result);

