import java.util.Scanner;
public class InputToPattern{
  
  public static void main(String[] args){
  
    int[] numbers = new int[100];
    int count = 0;
    int input = 0;
    
    
    Scanner inputCollector = new Scanner(System.in);
    
   
    while(input != 22){
     
    System.out.printf("Enter a Number%d or (22 to end): ",count + 1);
    input = inputCollector.nextInt();
    
    if(input == 22){
      break;
      }
     
    if(input < 1 || input > 15){
     System.out.println("Invalid Number!");
     } 
     else{
      numbers[count] = input;
      count++;
      }
    
    }
        
    System.out.println("Numbers entered: ");
    
     for (int index = 0; index < count; index++) {
            System.out.println(numbers[index]);
        }
        
    
     System.out.println("Numbers of Patterns ");
     for (int index = 0; index < count; index++) {
        
        for(int star = 0; star < numbers[index]; star++){
          System.out.print("*");
        }
        System.out.println();
        }
  
  
  }

}
