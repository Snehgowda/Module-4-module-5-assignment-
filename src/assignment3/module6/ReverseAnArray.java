package assignment3.module6;

public class ReverseAnArray {
        public static void main(String[] args) {

            int[] arr = {1,2,3,4,5};

            System.out.println("Reversed array:");

            for(int i = arr.length-1; i >= 0; i--){
                System.out.print(arr[i] + " ");
            }
        }
    }