def even_and_odd_replacement(numbers):
    
    array_collection = []
    
    for count in range(len(numbers)):
        if (numbers[count] % 2 == 0):
            array_collection.append(True)
            
    else:
        array_collection.append(False)
        
     
    return array_collection
 
numbers = [1,2,3,4,5,6,7,8,9] 
result = even_and_odd_replacement(numbers)
print(numbers)
print(result)
