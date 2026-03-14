package assignment3.module7;

import java.util.Arrays;

public class BubbleSort {
    public static void Bubblesort(int [] arr){
        int n=arr.length;
        for(int i=1;i<n;i++){// 1 to n-1 -> < n iterations
            for(int j=0;j<n-i;j++){
                if(arr[j]> arr[j+1]){
                    // swap arr[j] and arr[j+1]
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }

        }
    }

    public static void main(String[] args) {
        int[] arr= { 9,2,1,4,6,8,7};
        System.out.println(Arrays.toString(arr));
        Bubblesort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
