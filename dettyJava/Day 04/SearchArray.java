public class SearchArray{

    static int searchArray(int[] numbers, int value){

        for (int index = 0; index < numbers.length; index++){

            if (numbers[index] == value){
                return index;
            }
        }

        return -1;
    }

    public static void main(String[] args){

        int[] numbers = {10, 20, 30, 40, 50};

        int result = searchArray(numbers, 90);

        System.out.println("Index: " + result);
    }
}

