class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();

        for(int i = 0; i<numCourses; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] preq: prerequisites){
            inDegree[preq[1]]++;
            adjList.get(preq[0]).add(preq[1]);
        }

        Queue<Integer> queue = new LinkedList<>();

        for(int i = 0; i<inDegree.length; i++){
            if(inDegree[i] == 0){
                queue.offer(i);
            }
        }

        int coursesFinishable = 0;

        while(!queue.isEmpty()){
            int c = queue.poll();
            coursesFinishable++;
            List<Integer> neighbors = adjList.get(c);
            for(int nei: neighbors){
                inDegree[nei]--;
                if(inDegree[nei] == 0){
                    queue.offer(nei);
                }
            }
        }

        return coursesFinishable == numCourses;
    }
}