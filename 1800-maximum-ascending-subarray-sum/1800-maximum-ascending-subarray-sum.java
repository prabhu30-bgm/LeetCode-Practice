class Solution {
    public int maxAscendingSum(int[] nums) {
        int MaxSum = Integer.MIN_VALUE;
        
        for(int i = 0; i < nums.length; i++)
        {
            int sum = nums[i];
            for(int j = i+1; j < nums.length; j++)
            {
                if(nums[j] > nums[j-1])
                {
                    sum = nums[j]+sum;
                }
                else
                {
                    break;
                }
            }
            MaxSum = Math.max(MaxSum, sum);
        }
        return MaxSum;
    }
}