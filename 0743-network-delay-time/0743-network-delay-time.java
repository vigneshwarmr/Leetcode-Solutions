class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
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

        PriorityQueue<int[]>minHeap = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        int[]distances = new int[n];
        Arrays.fill(distances,(int)1e9);
        distances[k-1]=0;
        minHeap.offer(new int[]{0,k-1});

        while(!minHeap.isEmpty()){
            int []node = minHeap.poll();
            int time = node[0];
            int currentNode = node[1];

            if(time>distances[currentNode]) continue;

            for(int[]edge:adj.get(currentNode)){
                int timeWeight = edge[0];
                int neighbor = edge[1];
                int newTime = timeWeight+time;

                if(newTime<distances[neighbor]){
                    distances[neighbor]=newTime;
                    minHeap.offer(new int[]{newTime,neighbor});
                    
                }
            }
        }

        int time=0;
        for(int i=0;i<n;i++){
            if(distances[i]==(int)1e9)return-1;
            time = Math.max(time,distances[i]);
        }
        return time;
        
    }
}