class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minValue = new PriorityQueue<>();

        for(int num : nums)
        {
            minValue.offer(num);

            if(minValue.size() > k)
            {
                minValue.poll();
            }
        }
        return minValue.peek();
    }
}