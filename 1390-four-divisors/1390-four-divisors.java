class Solution {
    public int sumFourDivisors(int[] nums) {
        int sum = 0;
        for(int num : nums)
        {
            int sum1 = 0;
            int count = 0;
            for(int i = 1; i <= num; i++)
            {
                if(num % i == 0)
                {
                    sum1 += i;
                    count++;
                }
                if(count > 4)
                    break;
            }

            if(count == 4)
            {
                sum += sum1;
            }
        }
        return sum;
    }
}