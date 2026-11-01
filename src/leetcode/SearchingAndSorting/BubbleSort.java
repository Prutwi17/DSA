package leetcode.SearchingAndSorting;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,9,8,7,6,5};
        if(!isSort(arr)) {
            bubbleSort(arr);
        }
        System.out.println(Arrays.toString(arr));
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
    static void bubbleSort(int[] arr) {
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
}
