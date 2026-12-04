//A function to split a string and convert it into an array of words

  function splitWords(sentence){
  
    let words = sentence.split(" ");
    return words;
  }
  
  
  
  let sentence = "I love programming";
  
  let result = splitWords(sentence);
  
  for(let count = 0; count < result.length; count++){
    console.log(result[count]);
  }
  
