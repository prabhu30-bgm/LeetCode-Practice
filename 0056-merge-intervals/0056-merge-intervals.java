class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        List<int[]> MergeIntervals = new ArrayList<>();

        for(int[] interval : intervals)
        {
            if(MergeIntervals.isEmpty() || MergeIntervals.get(MergeIntervals.size() - 1)[1] < interval[0])
            {
                MergeIntervals.add(interval);
            }
            else
            {
                MergeIntervals.get(MergeIntervals.size() - 1)[1] = Math.max(MergeIntervals.get(MergeIntervals.size() - 1)[1], interval[1]);
            }
        }
        return MergeIntervals.toArray(new int[MergeIntervals.size()][]);
    }
}