package leetcode.SearchingAndSorting;

import java.util.Arrays;

public class CycleSort {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,9,8,7,6,5};
        if(!isSort(arr)) {
            cycleSort(arr);
        }
        System.out.println(Arrays.toString(arr));
    }

    static void cycleSort(int[] arr) {
        int i=0;
        while(i < arr.length){
            int correctIndex = arr[i]-1;
            if(arr[i] != arr[correctIndex]){
                int temp = arr[i];
                arr[i] = arr[correctIndex];
                arr[correctIndex] = temp;
            }else{
                i++;
            }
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
