class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]>result=new ArrayList<>();
        //1 add all till new interval;
        int i=0;
        while(i<intervals.length && intervals[i][1]<newInterval[0]){
            result.add(intervals[i]);
            i++;
        }
        //2merge all overlapping into single
        while(i<intervals.length && intervals[i][0]<=newInterval[1]){
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }

         result.add(newInterval);
        
        // Phase 3: Add all remaining intervals
        while (i < intervals.length) {
            result.add(intervals[i]);
            i++;
        }
        
        return result.toArray(new int[result.size()][]);
    }
}