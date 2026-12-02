const prompt = require("prompt-sync")({sigint: true});
const convertToUpperCase = function(word){

	let toUpperCaseWord = "";
	
	for(let count = 0; count < word.length; count++){
	
		let letter = word.charAt(count);
		
		if(letter >= 'a' && letter <= 'z'){
			letter = String.fromCharCode(letter.charCodeAt(0) - 32);
		}
		
		toUpperCaseWord = toUpperCaseWord + letter;
	}
	return toUpperCaseWord;
	
}

let word = prompt("Enter a word or sentence: ");

console.log(convertToUpperCase(word));
