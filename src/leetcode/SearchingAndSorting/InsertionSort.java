package leetcode.SearchingAndSorting;

import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,9,8,7,6,5};
        if(!isSort(arr)) {
            insertionSort(arr);
        }
        System.out.println(Arrays.toString(arr));
    }

    static void insertionSort(int[] arr) {
        for(int i=1;i<arr.length;i++){
            int key = arr[i];
            int j = i-1;

            while(j >= 0 && arr[j] > key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }

    static boolean isSort(int [] arr){
        int index = 0;
        for(int i=1;i<arr.length;i++){
            if(arr[index] > arr[i]){
                return false;
            }else{
                index++;
            }
        }
        return true;
    }
}
