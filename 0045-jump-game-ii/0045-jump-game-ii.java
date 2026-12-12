class Solution {
    public int jump(int[] nums) {
        int jumps = 0, currentEnd = 0, LastIndex = 0;

        if(nums.length == 0)
            return 0;
            
        for(int i = 0; i < nums.length - 1; i++)
        {
            currentEnd = Math.max(currentEnd, nums[i] + i);

            if(i == LastIndex)
            {
                LastIndex = currentEnd;
                jumps++;
            }

            if(LastIndex == nums.length - 1)
                break;
        }
        return jumps;
    }
}