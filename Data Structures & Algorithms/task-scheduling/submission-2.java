class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (char task : tasks) {
            count[task - 'A']++;
        }
        
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for(int val:count){
            if(val>0){
                maxHeap.offer(val);
            }
        }

        Queue<int[]> coolDown = new LinkedList<>();  //stores an array of [remainingCount, nextTimeToBeScheduled]
        int time = 0;

        while(!maxHeap.isEmpty()||!coolDown.isEmpty()){
            
            time++;

            if(maxHeap.isEmpty()){
                time = coolDown.peek()[1];
            }
            else{
                int cnt = maxHeap.poll()-1;
                if(cnt>0){
                    coolDown.offer(new int[]{cnt, time+n});
                }
            }

            if(!coolDown.isEmpty() && coolDown.peek()[1]==time){
                maxHeap.offer(coolDown.poll()[0]);
            }
        }

        return time;
    }
}