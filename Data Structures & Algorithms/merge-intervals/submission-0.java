class Solution {
    public int[][] merge(int[][] intervals) {
     if(intervals.length<=1){
        return intervals;
     }   
     List<int[]> ans = new ArrayList<>();
     Arrays.sort(intervals, Comparator.comparingInt(i->i[0]));
     int[] newInterval = intervals[0];
     ans.add(newInterval);

     for(int i = 1;i<intervals.length;i++){
        int[] interval = intervals[i];

        if(interval[0]<=newInterval[1]){
            newInterval[1] = Math.max(interval[1],newInterval[1]);
        }else{
            newInterval = interval;
            ans.add(newInterval);
        }
     }
     return ans.toArray(new int[ans.size()][]);
    }
}
