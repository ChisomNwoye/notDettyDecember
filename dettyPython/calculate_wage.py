
def calculate_wage(successful_delivery, amount_per_parcel):
		
		base_pay = 5000
	
		riders_wage = successful_delivery * amount_per_parcel + base_pay
		return riders_wage
		
	
		
successful_delivery = int(input("Enter the Number of Successful Deliveries: "))
		
amount_per_parcel = 0
	
	
if successful_delivery < 50:
		amount_per_parcel = 160
	
elif successful_delivery >= 50 and successful_delivery <= 59:
		amount_per_parcel = 200
	
elif successful_delivery >= 60 and successful_delivery <= 69:
		amount_per_parcel = 250
	
elif successful_delivery >= 70:
		amount_per_parcel = 500
	
else:
		print("Invalid Number!")
		
	
result = calculate_wage(successful_delivery, amount_per_parcel)
print("Wage of Rider is: ", result)


