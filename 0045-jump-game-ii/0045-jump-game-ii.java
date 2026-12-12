class Solution {
    public int jump(int[] nums) {
        // int jumps = 0, currentEnd = 0, LastIndex = 0;

        // if(nums.length <= )
        //     return 0;

        // for(int i = 0; i < nums.length - 1; i++)
        // {
        //     currentEnd = Math.max(currentEnd, nums[i] + i);

        //     if(i == LastIndex)
        //     {
        //         LastIndex = currentEnd;
        //         jumps++;
        //     }

        //     if(LastIndex >= nums.length - 1)
        //         break;
        // }
        // return jumps;


        int jumps = 0, CurIndex = 0;

        if(nums.length <= 1)
            return 0;

        while(CurIndex + nums[CurIndex] < nums.length - 1)
        {
            int NextIndex = CurIndex + 1;
            for(int i = NextIndex; i <= CurIndex + nums[CurIndex]; i++)
            {
                if(i + nums[i] > NextIndex + nums[NextIndex])
                {
                    NextIndex = i;
                }
            }
            CurIndex = NextIndex;
            jumps++;
        }
        return jumps+1;
    }
}