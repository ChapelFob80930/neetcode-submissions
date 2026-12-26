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
        Map<Integer, Integer> rooms = new HashMap<>();

        intervals.sort((a,b)->Integer.compare(a.start, b.start));

        for(Interval meeting: intervals){
            boolean assigned = false;

            for(int i = 0; i<rooms.size(); i++){
                if(meeting.start>=rooms.get(i)){
                    rooms.put(i, meeting.end);
                    assigned = true;
                    break;
                }
            }

            if(!assigned){
                rooms.put(rooms.size(), meeting.end);
            }
        }

        return rooms.size();
    }
}
