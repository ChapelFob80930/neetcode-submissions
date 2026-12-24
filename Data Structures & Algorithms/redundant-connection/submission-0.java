class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int[] parents = new int[edges.length+1];  // +1 cause we use 1 indexing for nodes, so index 0 is always 0 as we only have nodes from 1 to n
        int[] rank = new int[edges.length+1];

        for(int i = 0; i<edges.length; i++){
            parents[i] = i;
            rank[i] = 1;
        }

        for(int[] edge: edges){
            if(!union(edges, parents, rank, edge[0], edge[1])){
                return new int[]{edge[0], edge[1]};
            }
        }

        return new int[0];
    }

    public int find(int[] parents, int node){
        int p = parents[node];

        while(p!=parents[p]){  
            parents[p] = parents[parents[p]];  // path compression
            p = parents[p];
        }

        return p;
    }

    public boolean union(int[][] edges, int[] parents, int[] rank, int node1, int node2){
        int p1 = find(parents, node1);
        int p2 = find(parents, node2);

        if(p1==p2){
            return false;
        }

        if(rank[p1]>p2){
            parents[p2] = p1;
            rank[p1] += rank[p2];
        }

        else{
            parents[p1] = p2;
            rank[p2] += rank[p1];
        }

        return true;
    }
}