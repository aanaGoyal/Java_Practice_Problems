package Week17_DP;

public class HouseRobberII_02 {
	/** LEETCODE 213*/
	
	static int solveHelper(int nums[], int start, int end){
        int twoPrev = 0;
        int onePrev = 0;
        for(int i=start; i<=end; i++){
            int robCurrent = nums[i] + twoPrev;
            int skipCurrent = onePrev;
            twoPrev = onePrev;
            onePrev = Math.max(robCurrent, skipCurrent);
        }

        return onePrev;
    }


    static int rob(int[] nums) {
        int n = nums.length;
        if(n == 1){
            return nums[0];
        }

        int takeFirst = solveHelper(nums, 0, n-2);
        int skipFirst = solveHelper(nums, 1, n-1);
        return Math.max(takeFirst, skipFirst);
    }
    
    public static void main(String[] args) {
    	int[] nums = new int[]{2, 3, 2};
    	System.out.println(rob(nums));
	}
}
