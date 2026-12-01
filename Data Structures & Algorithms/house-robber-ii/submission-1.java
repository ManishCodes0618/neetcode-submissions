class Solution {
    public int rob(int[] nums) {
        int n= nums.length;
        if(n==1){
            return nums[0];
        }
        if(n==2){
            return Math.max(nums[0],nums[1]);
        }
        int[] dp1= new int[n];
        Arrays.fill(dp1,-1);
        dp1[0]= nums[0];
        dp1[1]= Math.max(nums[0],nums[1]);
        //last is excluded for this. so last index would be n-2
        recur(n-2,n,nums,dp1);
        int[] dp2= new int[n];
        Arrays.fill(dp2,-1);
        dp2[0]= 0;
        dp2[1]= nums[1];
        //last is included for this but first (index 0 ) is not. so last index would be n-1
        recur(n-1,n,nums,dp2);
        return Math.max(dp1[n-2],dp2[n-1]);
    }
    public static int recur(int idx, int n, int[] nums, int[] dp){
        if(idx<2){
            return dp[idx];
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int pick= nums[idx]+recur(idx-2,n,nums,dp);
        int nopick= recur(idx-1,n,nums,dp);
        dp[idx]=Math.max(pick,nopick);
        return dp[idx];
    }
    
}
