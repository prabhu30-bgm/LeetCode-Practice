class Solution {
    public int minimumBuckets(String hamsters) {
        int count = 0, i = 0, n = hamsters.length();
        while( i < n )
        {
            if(hamsters.charAt(i) == 'H')
            {
                if(i + 1 < n && hamsters.charAt(i+1) == '.')
                {
                    count++;
                    i += 3;
                }
                else if(i - 1 >= 0 && hamsters.charAt(i-1) == '.')
                {
                    count++;
                    i += 1;
                }
                else
                {
                    return -1;
                }
            }
            else
                i++;
        }
        return count;
    }
}