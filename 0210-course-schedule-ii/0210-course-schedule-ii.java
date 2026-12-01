class Solution {
    public int[] findOrder(int V, int[][] preq) {
         ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        
        for(int[] it : preq) {
            int u = it[1];
            int v = it[0];

            adj.get(u).add(v);
        }
       int indegree[]=new int[V];
        for(int i=0;i<V;i++)
        {
            for(int it: adj.get(i)){
                indegree[it]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<V;i++)
        {
            if(indegree[i]==0)
            q.add(i);
        }
        int topo[]=new int[V];
        int i=0;
        while(!q.isEmpty())
        {
            int node=q.peek();
            q.remove();
            topo[i++]=node;

            for(int it: adj.get(node))
            {
                indegree[it]--;
                if(indegree[it]==0)
                q.add(it);
            }
        }
        if(i==V)
        return topo;
        return new int[0];
    }
}