class Solution {
    public int[] twoSum(int[] nums, int target) {
        // for(int i = 0; i < nums.length; i++)
        // {
        //     for(int j = i+1; j < nums.length; j++)
        //     {
        //         if((nums[i]+nums[j]) == target)
        //         {
        //             return new int[] {i, j};
        //         }
        //     }
        // }
        // return new int[] {};

        HashMap <Integer, Integer> saw = new HashMap<>();
        for(int i = 0; i < nums.length; i++)
        {
            int sum = target - nums[i];

            if(saw.containsKey(sum))
            {
                return new int[] { saw.get(sum), i };
            }
            saw.put(nums[i], i);
        }
        return new int[] {-1,-1};
    }
}