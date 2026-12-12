class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        List<int[]> MergedIntervals = new ArrayList<>();

        for(int[] interval : intervals)
        {
            if(MergedIntervals.isEmpty() || MergedIntervals.get(MergedIntervals.size() - 1)[1] < interval[0])
            {
                MergedIntervals.add(interval);
            }
            else
            {
                MergedIntervals.get(MergedIntervals.size() - 1)[1] = Math.max(MergedIntervals.get(MergedIntervals.size() - 1)[1], interval[1]);
            }
        }
        return MergedIntervals.toArray(new int[MergedIntervals.size()][]);
    }
}