import java.util.Scanner;
public class WageCalculator{

	public static int calculateWage(int successfulDelivery, int amountPerParcel){
		
		int basePay = 5000;
	
		int ridersWage = successfulDelivery * amountPerParcel + basePay;
		return ridersWage;
		
	}




	public static void main (String[] args){
	
		
	Scanner inputCollector = new Scanner(System.in);
	
	System.out.print("Enter the Number of Successful Deliveries: ");
	int successfulDelivery = inputCollector.nextInt();
	
	int amountPerParcel = 0;
	
	
	if(successfulDelivery < 50){
		amountPerParcel = 160;
	}
	else if(successfulDelivery >= 50 && successfulDelivery <= 59){
		amountPerParcel = 200;
	}
	else if(successfulDelivery >= 60 && successfulDelivery <= 69){
		amountPerParcel = 250;
	}
	else if(successfulDelivery >= 70){
		amountPerParcel = 500;
	}
	else{
		System.out.print("Invalid Number!");
		
	}
	int result = calculateWage(successfulDelivery, amountPerParcel);
	System.out.println("Wage of Rider is: " + result);
}
}

