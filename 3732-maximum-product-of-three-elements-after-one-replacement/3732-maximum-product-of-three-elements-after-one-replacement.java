class Solution {
    public long maxProduct(int[] nums) {
        long MaxNum1 = 0, MaxNum2 = 0;

        for(long num : nums)
        {
            long AbsNum = Math.abs((long)num);
            if(AbsNum > MaxNum1)
            {
                MaxNum2 = MaxNum1;
                MaxNum1 = AbsNum;
            }
            else if(AbsNum > MaxNum2)
            {
                MaxNum2 = AbsNum;
            }
        }
        return MaxNum2 * MaxNum1 * 100_000L;
    }
}