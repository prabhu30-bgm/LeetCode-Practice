class Solution {
    public int subarraySum(int[] nums, int k) 
    {
        HashMap<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); 

        int currentSum = 0;
        int totalSubarrays = 0;

        for (int num : nums) 
        {
            currentSum += num;
            if (prefixCount.containsKey(currentSum - k)) 
            {
                totalSubarrays += prefixCount.get(currentSum - k);
            }
            prefixCount.put(currentSum, prefixCount.getOrDefault(currentSum, 0) + 1);
        }
        return totalSubarrays;
    }
}