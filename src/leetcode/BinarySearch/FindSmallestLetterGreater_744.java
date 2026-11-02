package leetcode.BinarySearch;

public class FindSmallestLetterGreater_744 {
    public static void main(String[] args) {
        char [] arr = {'a','b','c','e'};
        char target = 'd';
        System.out.println(nextGreatestLetter(arr,target));
    }
    public static char nextGreatestLetter(char[] letters, char target) {

        int left = 0;
        int right = letters.length-1;

        while(left <= right){
            int mid = left+(right-left)/2;


            if(letters[mid] > target){
                right = mid -1;
            }else{
                left = mid +1;
            }
        }
        return letters[left % letters.length];

    }
}
