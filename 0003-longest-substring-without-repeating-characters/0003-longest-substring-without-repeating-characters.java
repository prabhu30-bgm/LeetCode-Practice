// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//         int maxCount = 0;

//         for(int i = 0; i < s.length(); i++)
//         {
//             int count = 0;
//             HashSet<Character> Set = new HashSet<>();

//             for(int j = i; j < s.length(); j++)
//             {
//                 boolean subString = Set.contains(s.charAt(j));

//                 if(subString == true)
//                 {
//                     break;
//                 }
//                 Set.add(s.charAt(j));
//                 count++;

//                 maxCount = Math.max(count, maxCount);
//             }
//         }
//         return maxCount;
//     }
// }

class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0, maxCount = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxCount = Math.max(maxCount, right - left + 1);
        }
        return maxCount;
    }
}
