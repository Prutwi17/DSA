package leetcode.BinarySearch;

import java.util.Arrays;

public class FindFirstLastInSortedArray_34 {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,4,4,4,5,6};
        int target = 4;
        System.out.println(Arrays.toString(searchRange(arr, target)));
    }
    public static int[] searchRange(int[] nums, int target) {
        int first = searchFirst(nums, target);
        int last = searchLast(nums, target);
        return new int[]{first, last};

    }

    public static int searchFirst(int[] nums, int target){
        int left = 0;
        int right = nums.length-1;
        int ans = -1;

        while(left <= right){

            int mid = left + (right - left)/2;

            if(nums[mid] == target){
                ans = mid;
                right = mid - 1;
            }else if(nums[mid] > target){
                right = mid - 1;
            }else{
                left = mid + 1;
            }

        }
        return ans;
    }
    public static int searchLast(int[] nums, int target){
        int left = 0;
        int right = nums.length-1;
        int ans = -1;

        while(left <= right){

            int mid = left + (right - left)/2;

            if(nums[mid] == target){
                ans = mid;
                left = mid + 1;
            }else if(nums[mid] > target){
                right = mid - 1;
            }else{
                left = mid + 1;
            }

        }
        return ans;
    }
}
