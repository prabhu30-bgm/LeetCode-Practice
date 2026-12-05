class Solution {
    public int firstMatchingIndex(String s) {
        if(s.length() == 0)
            return -1;

        int j = s.length() - 1;
        for(int i = 0; i < s.length(); i++)
        {
            if(s.charAt(i) == s.charAt(j))
                return i;
            j--;
        }
        return -1;
    }
}