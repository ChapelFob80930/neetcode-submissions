class MedianFinder {

    PriorityQueue<Integer> largerElements;
    PriorityQueue<Integer> smallerElements; 

    public MedianFinder() {
        this.largerElements = new PriorityQueue<>();
        this.smallerElements = new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        this.smallerElements.offer(num);
       
        if(this.smallerElements.size() - this.largerElements.size() > 1 || 
        !this.largerElements.isEmpty() && 
        this.smallerElements.peek()>this.largerElements.peek())
        {
            this.largerElements.offer(this.smallerElements.poll());
        }
        if(this.largerElements.size() - this.smallerElements.size() > 1){
            this.smallerElements.offer(this.largerElements.poll());
        }
    }
    
    public double findMedian() {
        if(this.smallerElements.size() == this.largerElements.size()){
            return (((double) this.smallerElements.peek()+this.largerElements.peek()))/2;
        }

        return (double)((this.smallerElements.size()>this.largerElements.size())?this.smallerElements.peek():this.largerElements.peek());
    }
}