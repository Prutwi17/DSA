package leetcode.SearchingAndSorting;

import java.util.Arrays;

public class TwoDimensionalLinearSearch {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9},{10,11,12}};
        int target = 4;
        System.out.println("Target at index: "+Arrays.toString(search(arr, target)));
        System.out.println("Greatest: "+max(arr)+"\nSmallest: "+min(arr));
    }
    static int[] search(int [][] arr, int target){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(target == arr[i][j]){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
    static int max(int[][] arr){
        int max = Integer.MIN_VALUE;
        for(int[] nums:arr){
            for(int num:nums){
                if(num > max){
                    max = num;
                }
            }
        }
        return max;
    }
    static int min(int[][] arr){
        int min = Integer.MAX_VALUE;
        for(int[] nums:arr){
            for(int num:nums){
                if(num < min){
                    min = num;
                }
            }
        }
        return min;
    }
}
