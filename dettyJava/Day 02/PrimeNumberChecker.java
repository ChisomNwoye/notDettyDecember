import java.util.Scanner;

public class PrimeNumberChecker{

  public static void main(String[] args){
  
    
    Scanner inputCollector = new Scanner(System.in);
    
    System.out.print("Enter Number: ");
    int number = inputCollector.nextInt();
    
    int factorCount = 0;
    
    for(int count = 1; count <= number; count++){
     
      if(number%count == 0){
        factorCount++;
      }
           
    }
    
   if(factorCount == 2){
        System.out.println(number + " is a prime Number.");
     }
  else{
    System.out.println(number + " is not a prime Number.");
  }

System.out.println("Prime numbers between 1 and " + number + ":");

for (int count = 1; count <= number; count++) {
  int primeFactorCount = 0;
  
   for (int divisor = 1; divisor <= count; divisor++) {

     if (count % divisor == 0) {
        primeFactorCount++;
      }
  }
  
  if (primeFactorCount == 2) {
      System.out.println(count + " ");
  }
}

}
}
