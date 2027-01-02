class Solution {
    private List<List<double[]>> adj;

    private void createAdj(int n, int[][] edges, double[] succProb){
        adj = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            int v0 = edges[i][0];
            int v1 = edges[i][1];
            double p = succProb[i];

            adj.get(v0).add(new double[]{p,v1});
            adj.get(v1).add(new double[]{p,v0});
        }
    }

    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        createAdj(n,edges,succProb);

        double[]prob = new double[n];
        PriorityQueue <double[]>pq = new PriorityQueue<>((a,b)->Double.compare(b[0],a[0]));
        pq.offer(new double[]{1.0,start_node});

        prob[start_node]=1.0;

        while(!pq.isEmpty()){
            double[]curr = pq.poll();
            double currProb = curr[0];
            int currNode = (int)curr[1];

            if(currNode==end_node)return currProb;

            for(double[]edge :adj.get(currNode)){
                double nextprob = edge[0];
                int neighborNode = (int)edge[1];

                double newProb = nextprob*currProb;

                if(newProb>prob[neighborNode]){
                    prob[neighborNode]=newProb;
                    pq.offer(new double[]{newProb,neighborNode});
                }
            }
        }
        return 0.0;
        
    }
}