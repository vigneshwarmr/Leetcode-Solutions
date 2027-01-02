class Tuple{
    int distance;
    int row;
    int col;
    public Tuple(int distance,int row,int col){
        this.distance = distance;
        this.row = row;
        this.col = col;
    }
}

class Solution {
    public boolean isValid(int n, int m, int nr,int nc){
        return nr<n && nr>=0 && nc>=0 && nc<m;
    }

    public int minimumEffortPath(int[][] heights) {
        int[]dr ={-1,1,0,0};
        int[]dc ={0,0,-1,1};
        int n = heights.length;
        int m = heights[0].length;

        PriorityQueue<Tuple> pq = new PriorityQueue <>((a,b)->a.distance-b.distance);
        pq.offer(new Tuple(0,0,0));
        
        int[][]distance = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                distance[i][j]=(int)1e9;
            }
        }
        distance[0][0]=0;

        while(!pq.isEmpty()){
            Tuple node = pq.poll();
            int diff = node.distance;
            int row = node.row;
            int col = node.col;

            if(diff>distance[row][col])continue;
            if(row==n-1 && col==m-1)return diff;

            for(int i=0;i<4;i++){
                int nrow = row + dr[i];
                int ncol = col+dc[i];

                if(isValid(n,m,nrow,ncol)){
                    int newDiff = Math.max(Math.abs(heights[row][col]-heights[nrow][ncol]),diff);
                

                if(newDiff<distance[nrow][ncol]){
                    distance[nrow][ncol]=newDiff;
                    pq.offer(new Tuple(newDiff,nrow,ncol));
                }
                }
            }
        }
        return -1;

    }
}