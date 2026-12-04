/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        intervals.sort((a,b)-> a.start-b.start);
        int max = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(Interval interval : intervals){
            while(!pq.isEmpty() && pq.peek()<=interval.start){
                pq.poll();
            }
            pq.offer(interval.end);
            max = Math.max(max,pq.size());
        }
        return max;
    }
}
