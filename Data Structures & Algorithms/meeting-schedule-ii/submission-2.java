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
        // Map<Integer, Integer> rooms = new HashMap<>();

        intervals.sort((a,b)->Integer.compare(a.start, b.start));

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();


        for(Interval meeting: intervals){
            boolean assigned = false;

            if(!minHeap.isEmpty()){
                if(meeting.start>=minHeap.peek()){
                    minHeap.poll();
                    minHeap.offer(meeting.end);
                    assigned = true;
                }
            }

            if(!assigned){
                minHeap.offer(meeting.end);
            }
        }

        return minHeap.size();
    }
}
