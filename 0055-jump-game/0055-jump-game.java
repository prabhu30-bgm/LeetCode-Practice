class Solution {
    public boolean canJump(int[] nums) {
        int CurIndex = 0;

        for(int i = 0; i < nums.length ; i++)
        {
            if(i > CurIndex)
                return false;
                
            CurIndex = Math.max(CurIndex, i+nums[i]);

            if(CurIndex >= nums.length - 1)
                return true;
        }
        return true;
    }
}