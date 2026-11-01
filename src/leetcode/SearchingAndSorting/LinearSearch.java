package leetcode.SearchingAndSorting;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int target = 4;
        System.out.println("Target at index: "+search(arr, target));
        System.out.println("Greatest: "+max(arr)+"\nSmallest: "+min(arr));


    }
    public static int search(int[] arr, int target){
        for(int i=0;i<arr.length;i++){
            if(target == arr[i]){
                return i;
            }
        }
        return -1;
    }
    public static int min(int[] arr){
        int min = Integer.MAX_VALUE;
        for(int num:arr){
            if(num < min){
                min = num;
            }
        }
        return min;
    }
    public static int max(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int num:arr){
            if(num > max){
                max = num;
            }
        }
        return max;
    }
}
