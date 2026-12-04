// A method that counts words longer than five letters in a sentence

import java.util.Scanner;

public class CountLongWords{

public static int countLongWords(String sentences){

  String[] words = sentences.split(" ");
  int wordCount = 0;
  
  for(int count = 0; count < words.length; count++){
  
    if(words[count].length() > 5){
      wordCount++;
    }
  }
  return wordCount;
}



public static void main(String[] args){

  Scanner inputCollector = new Scanner(System.in);
  
  System.out.print("Enter a sentence: ");
  String sentence = inputCollector.nextLine();
  
  int result = countLongWords(sentence);
  
  System.out.println("Number of words longer than 5 letters: " + result);
}
}
