public class SumofNumbersDivisibleBy5{

  public static void main(String[] args){
  
  int number = 100;
  int sum = 0;
  
  for(int count = 1; count <= number; count++){
  
    if(count % 5 == 0){
      sum += count;  
      System.out.print(count + " ");
      }      
    }
    System.out.println();
    System.out.println("Sum: " + sum);
  }

}
