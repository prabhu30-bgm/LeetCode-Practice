class Solution {
    public long maxProduct(int[] nums) {
        long MaxNum1 = 0, MaxNum2 = 0;

        for(int num : nums)
        {
            long finalValue = Math.abs((long)num);
            if(finalValue > MaxNum1)
            {
                MaxNum2 = MaxNum1;
                MaxNum1 = finalValue;
            }
            else if(finalValue > MaxNum2)
            {
                MaxNum2 = finalValue;
            }
        }
        return MaxNum1 * MaxNum2 * 100_000L;
    }
}