class Tuple{
    int distance;
    int row;
    int col;
    public Tuple(int distance,int row,int col){
        this.distance = distance;
        this.row =row;
        this.col =col;
    }
}
class Solution {   
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        PriorityQueue<Tuple> pq = new PriorityQueue<>((a,b)->a.distance-b.distance);
        int[][]dist = new int[n][m];
        for(int i =0;i<n;i++){
            for(int j=0;j<m;j++){
                dist[i][j]=(int)1e9;           
                 }
        }
        int []dr={-1,1,0,0};
        int[]dc={0,0,-1,1};
        pq.offer(new Tuple(0,0,0));
        dist[0][0]=0;

        while(!pq.isEmpty()){
            Tuple node = pq.poll();
            int diff = node.distance;
            int row = node.row;
            int col = node.col;
            if(diff>dist[row][col])continue;
            if(row==n-1 && col==m-1)return diff;

            for(int i=0;i<4;i++){
                int nrow = row+dr[i];
                int ncol = col+dc[i];

                if(nrow>=0 && ncol>=0 && nrow<n && ncol<m){
                    int newdiff = Math.max(Math.abs(heights[row][col]-heights[nrow][ncol]),diff);
                
                if(newdiff<dist[nrow][ncol]){
                    dist[nrow][ncol]=newdiff;
                    pq.offer(new Tuple(newdiff,nrow,ncol));
                }
            }
        }
        }
        return -1;
    }

}