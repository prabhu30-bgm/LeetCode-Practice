class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(int num : nums)
        {
            set.add(num);
        }

        int count = 0;

        for(int num : set)
        {
            if(num == Integer.MAX_VALUE || !set.contains(num - 1))
            {
                int cur = num;
                int cunt = 1;

                while(cur != Integer.MIN_VALUE && set.contains(cur + 1))
                {
                    cunt++;
                    cur++;
                }
                count = Math.max(count, cunt);
            }
        }
        return count;
    }
}