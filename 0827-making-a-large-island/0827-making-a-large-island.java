class disjoint{
    int[]parent;
    int[]size;

    public disjoint(int n){
        parent = new int[n];
        size = new int[n];

        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
    }

    public int find(int node){
        if(parent[node]!=node){
            parent[node]=find(parent[node]);
        }
        return parent[node];
    }

    public void union(int x,int y){
        int nx = find(x);
        int ny = find(y);

        if(nx==ny)return;

        if(size[nx]<size[ny]){
            parent[nx]=ny;
            size[ny]+=size[nx];
        }else{
            parent[ny]=nx;
            size[nx]+=size[ny];
        }
    }
}
       
class Solution {
    int[]dr = {-1,1,0,0};
    int[]dc= {0,0,-1,1};

    public boolean isValid(int m,int n, int nr,int nc){
        return nr>=0 && nr<n && nc >=0 && nc<m;
    }

    public void mergeIsland (int[][]grid, disjoint ds){
        int n = grid.length;
        int m = grid[0].length;

        for(int row =0;row<n;row++){
            for(int col =0;col<m;col++){
                if(grid[row][col]==0)continue;

                for(int i=0;i<4;i++){
                    int nr = row + dr[i];
                    int nc = col + dc[i];

                    if(isValid(n,m,nr,nc)){
                        if(grid[nr][nc]==1){
                            int Nodeno = row *m +col;
                            int adjNode = nr*m +nc;
                            ds.union(Nodeno,adjNode);
                        }
                    }
                }
            }
        }
    }
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        disjoint ds = new disjoint(n*m);
        int ans =0;

        mergeIsland(grid,ds);

        for(int row =0;row<n;row++){
            for(int col =0;col<m;col++){
                
                if(grid[row][col]==1)continue;
                Set<Integer> components = new HashSet<>();

                for(int i=0;i<4;i++){
                    int nr = row + dr[i];
                    int nc = col + dc[i];

                    if(isValid(n,m,nr,nc)){
                        if(grid[nr][nc]==1){
                            int adjNode = nr*m +nc;
                            components.add(ds.find(adjNode));
                        }
                    }
                }
                int maxSize =0;

                for(int parent: components){
                    maxSize+=ds.size[parent];
                }
                ans = Math.max(ans,maxSize+1);
            }
        }

        for(int i=0;i<n*m;i++){
            ans = Math.max(ans,ds.size[ds.find(i)]);
        }

        return ans;
    }
}