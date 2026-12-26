class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length%groupSize != 0){
            return false;
        }

        Map<Integer, Integer> counts = new HashMap<>();

        for(int c: hand){
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(counts.keySet());

        while(!minHeap.isEmpty()){
            int startCard = minHeap.peek();

            for(int i = startCard; i<startCard+groupSize; i++){

                if(!counts.containsKey(i)){
                    return false;
                }

                counts.put(i, counts.get(i)-1);

                if(counts.get(i) == 0){
                    if(!(minHeap.peek() == i)){
                        return false;
                    }

                    minHeap.poll();
                }
            }
        }

        return true;
    }
}