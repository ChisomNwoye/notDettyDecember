import java.util.Scanner;
public class ConvertToUpperCase{

  public static String toUpper(String word){
    String toUpperCaseWord = "";
    for(int count = 0; count < word.length(); count++){
      char letter = word.charAt(count);
      
      if(letter >= 'a' && letter <= 'z'){
        letter = (char)(letter - 32);
      }
      toUpperCaseWord = toUpperCaseWord + letter;
      //return toUpperCaseWord;
    }
    return toUpperCaseWord;
  }

public static void main(String[] args){
  Scanner inputCollector = new Scanner(System.in);
  System.out.print("Enter a sentence: ");
  String word = inputCollector.nextLine();
  
  String result = toUpper(word);
  
  System.out.println(result);
  
}

}
