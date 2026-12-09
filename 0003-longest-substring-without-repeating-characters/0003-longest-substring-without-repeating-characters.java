class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxCount = 0;

        for(int i = 0; i < s.length(); i++)
        {
            int count = 0;
            HashSet<Character> Set = new HashSet<>();
            for(int j = i; j < s.length(); j++)
            {
                boolean subString = Set.contains(s.charAt(j));

                if(subString == true)
                {
                    break;
                }
                Set.add(s.charAt(j));
                count++;

                if(count > maxCount)
                {
                    maxCount = count;
                }
            }
        }
        return maxCount;
    }
}