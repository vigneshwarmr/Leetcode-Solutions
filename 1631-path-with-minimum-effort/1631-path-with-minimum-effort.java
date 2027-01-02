class Tuple{
    int distance;
    int row;
    int col;

    public Tuple(int distance,int row,int col){
        this.distance = distance;
        this.row = row;
        this.col= col;
    }

}
class Solution {
    public boolean isValid(int n,int m ,int nr,int nc){
        return nr<n && nc<m && nr>=0 && nc>=0;
    }

    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        int[]dr = {-1,1,0,0};
        int []dc ={0,0,-1,1};

        PriorityQueue<Tuple> pq = new PriorityQueue<>((a,b)->Integer.compare(a.distance,b.distance));
        int[][]distances = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                distances[i][j]=(int)1e9;
            }
        }

        distances[0][0]=0;
        pq.offer(new Tuple(0,0,0));


        while(!pq.isEmpty()){
            Tuple node = pq.poll();
            int distance = node.distance;
            int row = node.row;
            int col = node.col;

            if(distance>distances[row][col]) continue;
            if(row==n-1 && col==m-1)return distance;

            for(int i=0;i<4;i++){
                int nrow = row+dr[i];
                int ncol = col+dc[i];

                if(isValid(n,m,nrow,ncol)){
                    int newDiff = Math.max(Math.abs(heights[row][col]-heights[nrow][ncol]),distance);

                    if(newDiff<distances[nrow][ncol]){
                        distances[nrow][ncol]=newDiff;
                        pq.offer(new Tuple(newDiff,nrow,ncol));
                    }
                }

            }
        }

        return 0;
    }
}