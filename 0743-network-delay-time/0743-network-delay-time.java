class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        List<List<int[]>> adj = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[]edge:times){
            int u = edge[0]-1;
            int v= edge[1]-1;
            int w = edge[2];
            adj.get(u).add(new int[]{w,v});
        }

        int[]distances = new int[n];
        Arrays.fill(distances,(int)1e9);
        distances[k-1]=0;
        pq.offer(new int[]{0,k-1});

        while(!pq.isEmpty()){
            int []node= pq.poll();
            int time= node[0];
            int currNode = node[1];

            if(time> distances[currNode]) continue;

            for(int[]edge:adj.get(currNode)){
                int nexTime = edge[0];
                int neighbor = edge[1];

                int newTime =  nexTime+distances[currNode];

                if(newTime<distances[neighbor]){
                    distances[neighbor]=newTime;
                    pq.offer(new int[]{newTime,neighbor});
                }
            }

        }
        int time =0;
        for(int d:distances){
            if(d==(int)1e9)return-1;
            time = Math.max(time,d);
        }
        return time;

    }
}