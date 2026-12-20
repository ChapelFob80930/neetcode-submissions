class KthLargest {

    PriorityQueue<Integer> pqueue;
    int k;


    public KthLargest(int k, int[] nums) {
        this.pqueue = new PriorityQueue<>();
        this.k = k;

        for(int i : nums){
            add(i);
        }

    }
    
    public int add(int val) {

        this.pqueue.offer(val);

        if(this.pqueue.size()>this.k)
        {
            pqueue.poll();
        }


        return this.pqueue.peek();
    }
}