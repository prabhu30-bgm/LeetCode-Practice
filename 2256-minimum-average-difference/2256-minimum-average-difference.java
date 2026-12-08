class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        for(int i = 0; i < nums.length; i++)
        {
            sum += nums[i];
        }

        long leftSum = 0;
        long rightSum = 0;
        long avg = Long.MAX_VALUE;
        int idx = -1;

        for(int i = 0; i < nums.length; i++)
        {
            leftSum += nums[i];
            rightSum = sum - leftSum;

            int n1 = i+1;
            int n2 = nums.length - n1;

            long avg1 = leftSum / n1;
            long avg2 = (n2 == 0) ? 0 : (rightSum / n2);

            long diff = Math.abs(avg1 - avg2);

            if(avg > diff)
            {
                avg = diff;
                idx = i;
            }
        }
        return idx;
    }   
}