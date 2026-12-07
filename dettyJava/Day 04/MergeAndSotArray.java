public class MergeAndSotArray{

	static int[] mergeArrays(int[] firstArray, int[] secondArray){
	
	  int [] mergedArray = new int[firstArray.length + secondArray.length];
	
	  int position = 0;
	
	  for(int count = 0; count < firstArray.length; count++){
	
	    mergedArray[position] = firstArray[count];
	    position++;	
	  }
	
	  for(int count = 0; count < secondArray.length; count++){
	
	   mergedArray[position] = secondArray[count];
	    position++;	
	  }
	
	  for(int count = 0; count < mergedArray.length; count++){
	
	    for(int nextCount = count + 1; nextCount < mergedArray.length; nextCount++){
	  
	    if(mergedArray[count] > mergedArray[nextCount]){
	  
	      int temp =mergedArray[count];
	      mergedArray[count] = mergedArray[nextCount];
	      mergedArray[nextCount] = temp;
	     }
	   }
	}
	
	return mergedArray;
	
	}
	
	
	public static void main(String[] args){
	
	  int[] firstArray = {9,2,10};
	  int[] secondArray = {7,3,5};
	  
	  int[] result = mergeArrays(firstArray,secondArray);
	  
	  for(int count = 0; count < result.length; count++){
	  
	    System.out.print(result[count] + " ");
	  }
	}

}
