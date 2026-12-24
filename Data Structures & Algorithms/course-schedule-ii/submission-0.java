class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] res = new int[numCourses];
        int idx = 0;
        int[] inDegree = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();

        for(int i = 0; i<numCourses; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] preq: prerequisites){  // Each pair is [course, prerequisite], so add we an edge prerequisite -> course to ensure prerequisites are completed first.
            inDegree[preq[0]]++;
            adjList.get(preq[1]).add(preq[0]);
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
            res[idx++] = c;
            coursesFinishable++;
            List<Integer> neighbors = adjList.get(c);
            for(int nei: neighbors){
                inDegree[nei]--;
                if(inDegree[nei] == 0){
                    queue.offer(nei);
                }
            }
        }

        return (coursesFinishable==numCourses)?res:new int[0];
    }
}