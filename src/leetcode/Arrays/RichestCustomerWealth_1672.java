package leetcode.Arrays;

public class RichestCustomerWealth_1672 {
    public static void main(String[] args) {
        int arr[][] = {{1,2,3},{3,2,4}};
        System.out.println(maximumWealth(arr));

    }
    public static int maximumWealth(int[][] accounts) {
        int maxWealth = 0;
        for(int []person : accounts){
            int wealth = 0;
            for(int account:person){
                wealth += account;
            }
            maxWealth = Math.max(maxWealth,wealth);
        }
        return maxWealth;
    }
}
