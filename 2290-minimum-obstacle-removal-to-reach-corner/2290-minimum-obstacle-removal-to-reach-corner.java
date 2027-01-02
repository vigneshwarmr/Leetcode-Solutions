class Tuple{
    int obstacle;
    int row;
    int col;

    public Tuple(int obstacle,int row,int col){
        this.obstacle = obstacle;
        this.row = row;
        this.col= col;
    }
}

class Solution {
    public boolean isValid(int n,int m ,int nr,int nc){
        return nr<n && nc<m && nr>=0 && nc>=0;
    }
    public int minimumObstacles(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[]dr = {-1,1,0,0};
        int []dc ={0,0,-1,1};

        PriorityQueue<Tuple> pq = new PriorityQueue<>((a,b)->Integer.compare(a.obstacle,b.obstacle));
        int[][]distances = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                distances[i][j]=(int)1e9;
            }
        }

        distances[0][0]=grid[0][0];
        pq.offer(new Tuple(grid[0][0],0,0));

        while(!pq.isEmpty()){
            Tuple Node = pq.poll();
            int obstacle = Node.obstacle;
            int row = Node.row;
            int col = Node.col;

            if(row==n-1 && col==m-1)return obstacle;

            for(int i=0;i<4;i++){
                int nrow = row+dr[i];
                int ncol = col+dc[i];

                if(isValid(n,m,nrow,ncol)){
                    int newobst = obstacle + grid[nrow][ncol];
                    if(newobst<distances[nrow][ncol]){
                        distances[nrow][ncol]= newobst;
                        pq.offer(new Tuple(newobst,nrow,ncol));
                    }
                }
            }
        }
        return -1;
    }
}