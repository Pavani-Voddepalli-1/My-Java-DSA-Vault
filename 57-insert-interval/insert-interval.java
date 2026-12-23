class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> al = new ArrayList<>();
        int i=0,n=intervals.length;

        // 1. Add intervals before newInterval
        while(i<n && intervals[i][1]<newInterval[0]){
            al.add(intervals[i]);
            i++;
        }

        // 2. Merge overlapping intervals
        while(i<n && intervals[i][0]<=newInterval[1]){
            newInterval[0]=Math.min(newInterval[0],intervals[i][0]);
            newInterval[1]=Math.max(newInterval[1],intervals[i][1]);
            i++;
        }

        al.add(newInterval);

        // 3. Add remaining intervals
        while(i<n){
            al.add(intervals[i]);
            i++;
        }

        return al.toArray(new int[al.size()][]);
    }
}