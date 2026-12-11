class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> Set = new HashSet<>();
        int maxcount = 0, left = 0;

        for(int i = 0; i < s.length(); i++)
        {
            while(Set.contains(s.charAt(i)))
            {
                Set.remove(s.charAt(left));
                left++;
            }
            Set.add(s.charAt(i));
            maxcount = Math.max(maxcount, i - left + 1);
        }
        return maxcount;
    }
}

