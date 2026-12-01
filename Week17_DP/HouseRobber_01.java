package Week17_DP;

public class HouseRobber_01 {
	/** LEETCODE 198*/
	
	static int rob(int[] nums) {
        int n = nums.length;
        if(n == 1){
            return nums[0];
        }

        int dp[] = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for(int i=2; i<n; i++){
            int robCurrent = dp[i-2] + nums[i];
            int skipCurrent = dp[i-1];
            dp[i] = Math.max(robCurrent, skipCurrent);
        }

        return dp[n-1];
    }
	
	public static void main(String[] args) {
		int[] nums = new int[]{1, 2, 3, 1};
		System.out.println(rob(nums));
	}
}
