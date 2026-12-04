//A function to split a string and convert it into an array of words

public class SplitStringToArray{

  public static String[] splitWords(String sentence){
  
    String[] words = sentence.split(" ");
    return words;
  }
  
  
  public static void main(String[] args){
  
  String sentence = "I love programming";
  
  String[] result = splitWords(sentence);
  
  for(int count = 0; count < result.length; count++){
    System.out.println(result[count]);
  }
  }
}
