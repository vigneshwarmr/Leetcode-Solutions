class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int []edge:flights){
            int u = edge[0];
            int v= edge[1];
            int w = edge[2];
            adj.get(u).add(new int[]{w,v});
        }

        Queue<int[]> q = new LinkedList<>();
        int[]distances = new int[n];
        Arrays.fill(distances,(int)1e9);

        distances[src]=0;

        q.offer(new int[]{0,src,0});


        while(!q.isEmpty()){
            int []node = q.poll();
            int stops = node[0];
            int currentNode = node[1];
            int cost = node[2];

            if(stops>k)continue;

            for(int[]edge: adj.get(currentNode)){
                int edgeWeight = edge[0];
                int neighborNode = edge[1];
                int currentDistance =  edgeWeight+cost;

                if(currentDistance<distances[neighborNode] ){
                    distances[neighborNode] =currentDistance;
                    q.offer(new int[]{stops+1,neighborNode,currentDistance});
                    
                }
            }
        }

        if(distances[dst]==(int)1e9)return -1;
        return distances[dst];

    }
}