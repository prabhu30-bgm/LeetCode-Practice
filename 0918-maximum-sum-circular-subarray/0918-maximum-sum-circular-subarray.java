class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int TotalSum = 0, MaxSum = nums[0], MinSum = nums[0], Curmin = 0, Curmax = 0;

        for(int num : nums)
        {
            TotalSum = TotalSum + num;

            Curmax = Math.max(Curmax + num, num);
            MaxSum = Math.max(Curmax, MaxSum);

            Curmin = Math.min(Curmin + num, num);
            MinSum = Math.min(Curmin, MinSum);
        }
        
        if(MaxSum < 0)
            return MaxSum;

        return Math.max(TotalSum - MinSum, MaxSum);
    }
}