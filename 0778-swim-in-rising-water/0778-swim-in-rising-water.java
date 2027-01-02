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

    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[]dr = {-1,1,0,0};
        int []dc ={0,0,-1,1};

        PriorityQueue<Tuple> pq = new PriorityQueue<>((a,b)->Integer.compare(a.distance,b.distance));
        int[][]distances = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                distances[i][j]=(int)1e9;
            }
        }

        distances[0][0]=grid[0][0];
        pq.offer(new Tuple(grid[0][0],0,0));

        while(!pq.isEmpty()){
            Tuple node = pq.poll();
            int time = node.distance;
            int row = node.row;
            int col = node.col;

            if(time> distances[row][col])continue;
            if(row==n-1 && col==m-1)return time;

            for(int i=0;i<4;i++){
                int nrow = row+dr[i];
                int ncol = col+dc[i];

                if(isValid(n,m,nrow,ncol)){
                    int newTime = Math.max(time,grid[nrow][ncol]);


                    if(newTime<distances[nrow][ncol]){
                        distances[nrow][ncol]=newTime;
                        pq.offer(new Tuple(newTime,nrow,ncol));
                    }
                }
            }

        
        }
        return -1;

    }
}