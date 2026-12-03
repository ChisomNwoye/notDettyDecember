
const prompt = require("prompt-sync")({sigint: true});
console.log("Enter Number: ");
let number = Number(prompt());
    
let factorCount = 0;
    
for(let count = 1; count <= number; count++){
     
    if(number % count == 0){
        factorCount++;
      }
           
    }
    
    if(factorCount == 2){
        console.log(number + " is a prime Number.");
     }
    else{
    console.log(number + " is not a prime Number.");
  }

console.log("Prime numbers between 1 and " + number + ":");

for (let count = 1; count <= number; count++) {
  let primeFactorCount = 0;
  
   for (let divisor = 1; divisor <= count; divisor++) {

     if (count % divisor == 0) {
        primeFactorCount++;
      }
  }
  
  if (primeFactorCount == 2) {
      console.log(count + " ");
  }
}

