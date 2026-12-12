class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int maxFreq = 0, maxLen = 0, left = 0;

        for(int i = 0; i < s.length(); i++)
        {
            freq[s.charAt(i)- 'A']++;
            maxFreq = Math.max(maxFreq,freq[s.charAt(i)- 'A']);

            while((i-left+1)-maxFreq > k)
            {
                freq[s.charAt(left)- 'A']--;
                left++;
            }
            maxLen = Math.max(maxLen, i - left + 1);
        }
        return maxLen;
    }
}