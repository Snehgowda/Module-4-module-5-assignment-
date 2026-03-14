package assignment3.module6;

public class SumOfAllElements {
        public static void main(String[] args) {

            int[] arr = {10,20,30,40};
            int sum = 0;

            for(int i = 0; i < arr.length; i++){
                sum = sum + arr[i];
            }

            System.out.println("Sum = " + sum);
        }
    }


