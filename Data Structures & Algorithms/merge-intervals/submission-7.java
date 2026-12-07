class Solution {
    public int[][] merge(int[][] intervals) {
        //O(nlogn);
        Arrays.sort(intervals, (a,b)->a[0]-b[0]);
        ArrayList<int[]> store = new ArrayList<>();
        for(int[] interval : intervals){
            if(store.size()==0){
                store.add(interval);
            } else {
                int[] last = store.get(store.size()-1);
                if(interval[0] <= last[1]){
                    last[1] = Math.max(interval[1], last[1]);
                } else {
                    store.add(interval);
                }
            }
        }
        int[][] ret = new int[store.size()][2];
        for(int i = 0; i<store.size(); i++){
            ret[i] = store.get(i);
        }
        return ret;
    }
}
