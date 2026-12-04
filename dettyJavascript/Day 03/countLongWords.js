// A method that counts words longer than five letters in a sentence



function countLongWords(sentence){

  let words = sentence.split(" ");
  
  let wordCount = 0;
  
  for(let count = 0; count < words.length; count++){
  
    if(words[count].length > 5){
      wordCount++;
    }
  }
  return wordCount;
}



const prompt = require("prompt-sync")({sigint: true});

  let sentence = prompt("Enter a sentence: ");
    
let result = countLongWords(sentence);
  
  console.log("Number of words longer than 5 letters: " + result);

