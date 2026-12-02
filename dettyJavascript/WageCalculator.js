const prompt = require("prompt-sync")({sigint: true});
	function calculateWage(successfulDelivery, amountPerParcel){
		
		let basePay = 5000;
	
		let ridersWage = successfulDelivery * amountPerParcel + basePay;
		return ridersWage;
		
	}


		
	console.log("Enter the Number of Successful Deliveries: ");
	let successfulDelivery = Number(prompt());
	
	let amountPerParcel = 0;
	
	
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
		console.log("Invalid Number!");
		
	}
	let result = calculateWage(successfulDelivery, amountPerParcel);
	console.log("Wage of Rider is: " + result);


