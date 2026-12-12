class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        int MaxFreq = 0;

        for(char task : tasks)
        {
            freq[task - 'A']++;
            MaxFreq = Math.max(MaxFreq, freq[task - 'A']);
        }

        int MaxCount = 0;
        for(int f : freq)
        {
            if(f == MaxFreq)
                MaxCount++;
        } 
        int MinIntervals = (MaxFreq - 1) * (n + 1) + MaxCount;

        return Math.max(tasks.length, MinIntervals);
    }
}