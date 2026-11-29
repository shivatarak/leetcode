class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        Set<Integer> s = new HashSet<>();
        ArrayList<int[]> l = new ArrayList<>();
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int max = -1;
        for(int i = 0; i < n; i++){
            int start = intervals[i][0];
            int end = intervals[i][1];
            if(!s.isEmpty() && !s.contains(start)){
                l.add(new int[]{Collections.min(s), max});
                s.clear();
                max = -1;
            }
            for(int j = Math.max(start, max + 1); j <= end; j++){
                s.add(j);
            }
            max = Math.max(max, end);
        }
        if(!s.isEmpty()){
            l.add(new int[]{Collections.min(s), max});
        }
        int[][] res = new int[l.size()][2];
        for(int i = 0; i < l.size(); i++){
            res[i] = l.get(i);
        }
        return res;
    }
}