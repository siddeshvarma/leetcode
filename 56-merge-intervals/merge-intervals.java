class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]>result=new ArrayList<>();
        int prevStart=intervals[0][0];
        int prevLast=intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]<=prevLast){
                if(intervals[i][1]>prevLast)
                prevLast=intervals[i][1];
            }
            else{
                result.add(new int[]{prevStart,prevLast});
                prevStart=intervals[i][0];
                prevLast=intervals[i][1];
            }
        }
        result.add(new int[]{prevStart,prevLast});
        return result.toArray(new int[result.size()][]);
    }
}