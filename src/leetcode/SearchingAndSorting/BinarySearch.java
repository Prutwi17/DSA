package leetcode.SearchingAndSorting;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int target = 3;
        System.out.println("Target at index: "+bSearch(arr, target));
        System.out.println("Greatest: "+max(arr)+"\nSmallest: "+min(arr));


    }
    public static int bSearch(int[] arr, int target){
        int left = 0;
        int right = arr.length-1;

        while(left <= right){
            int mid = left+right/2;
            if(arr[mid] == target){
                return mid;
            }else if(arr[mid] < target){
                left = mid+1;
            }else{
                right = mid-1;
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
