class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<double[]>> adj  = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            double w = succProb[i];

            adj.get(u).add(new double[]{w,v});
            adj.get(v).add(new double[]{w,u});
        }

        PriorityQueue<double[]> pq = new PriorityQueue<>((a,b)->Double.compare(b[0],a[0]));
        double []prob = new double[n];
        prob[start_node]=1.0;

        pq.offer(new double[]{1.0,start_node});

        while(!pq.isEmpty()){
            double[]curr = pq.poll();
            double currProb = curr[0];
            int currNode = (int)curr[1];

            if(currNode==end_node) return currProb;

            for(double[]edge:adj.get(currNode)){
                double nextProb = edge[0];
                int nextNode = (int)edge[1];

                double newProb = nextProb*currProb;

                if(newProb>prob[nextNode]){
                    prob[nextNode]=newProb;
                    pq.offer(new double[]{newProb,nextNode});
                }
            }
        }
        return 0.0;
    }
}