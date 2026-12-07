public class StringsAtEvenIndexes{

  public static void main(String[] args){
  
    String word = "PROGRAMMING";
    char letters;
    
    for(int index = 0; index < word.length(); index++){
    
      if(index % 2 == 0){
      
        letters = word.charAt(index); 
        System.out.print(letters + " ");
      } 
      
    }
  }

}

