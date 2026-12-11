class Solution {
    public int maxArea(int[] height) {
        int MaxWater = 0;
        int left = 0;
        int right = height.length - 1;

        while(left < right)
        {
            int CurWater = (right - left) * Math.min(height[left], height[right]);
            MaxWater = Math.max(MaxWater, CurWater);

            if(height[left] > height[right])
                right--;
            else
                left++;
        }
        return MaxWater;
    }
}