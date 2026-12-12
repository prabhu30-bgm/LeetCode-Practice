class Solution {
    public int findDuplicate(int[] nums) {
        // HashSet<Integer> set = new HashSet<>();
        // Tc = O(n), SC = O(n)
        // for(int num : nums)
        // {
        //     if(set.contains(num))
        //         return num;
        //     set.add(num);
        // }
        // return -1;

        // TC = O(n), SC = O(1)
        int one = nums[0], two = nums[0];

        do{
            one = nums[one];
            two = nums[nums[two]];
        }while(one != two);

        one = nums[0];

        while(one != two)
        {
            one = nums[one];
            two = nums[two];
        }
        return one;
    }
}