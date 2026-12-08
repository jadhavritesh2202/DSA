class MedianFinder {
    PriorityQueue<Integer> max_pq;
    PriorityQueue<Integer> min_pq;

    public MedianFinder() {
        max_pq = new PriorityQueue<>(Collections.reverseOrder());
        min_pq = new PriorityQueue<>();

    }

    public void addNum(int num) {
        max_pq.add(num);
        if (!max_pq.isEmpty() && !min_pq.isEmpty() &&
                max_pq.peek() > min_pq.peek()) {
            min_pq.add(max_pq.poll());
        }
        //initailly
        if(max_pq.size()>min_pq.size()+1){
            min_pq.add(max_pq.poll());
        }

        if(min_pq.size()>max_pq.size()){
            max_pq.add(min_pq.poll());
        }

    }

    public double findMedian() {

        if(max_pq.size()>min_pq.size()){
              return max_pq.peek();
        }

        return (max_pq.peek() + min_pq.peek()) / 2.0;

    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */