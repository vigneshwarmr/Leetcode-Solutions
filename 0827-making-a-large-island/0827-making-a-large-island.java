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
        int ny= find(y);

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
    int[]dr ={0,0,-1,1};
    int []dc={-1,1,0,0};

    public boolean isValid(int n ,int m ,int nr,int nc){
        return nr>=0 && nr<n && nc>=0 && nc<m;
    }

    public void mergeIsland(int[][] grid,disjoint ds) {
        int n = grid.length;
        int m = grid[0].length;

        for(int row=0;row<n;row++){
            for(int col=0;col<m;col++){
                if(grid[row][col]==0)continue;

                for(int i=0;i<4;i++){
                    int nr = dr[i]+row;
                    int nc= dc[i]+col;

                    if(isValid(n,m,nr,nc)){
                        if(grid[nr][nc]==1){
                            int NodeNo = row*m +col;
                            int adjNode = nr*m +nc;
                            ds.union(NodeNo,adjNode);
                        }
                    }
                }
            }
        }
    }

    public int largestIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int ans=0;

        disjoint ds = new disjoint (n*m);
        mergeIsland(grid,ds);

        Set<Integer> component = new HashSet<>();

          for(int row=0;row<n;row++){
            for(int col=0;col<m;col++){
                if(grid[row][col]==1)continue;
                component.clear();
                for(int i=0;i<4;i++){
                    int nr = dr[i]+row;
                    int nc= dc[i]+col;

                    if(isValid(n,m,nr,nc)){
                        if(grid[nr][nc]==1){
                            int adjNode = nr*m +nc;
                            component.add(ds.find(adjNode));
                        }
                    }
                }
                int maxSize=0;

                for(int parent:component){
                    maxSize+=ds.size[parent];
                }
                ans= Math.max(ans,maxSize+1);
            }
          }
          for(int i=0;i<n*m;i++){
            ans = Math.max(ans,ds.size[ds.find(i)]);
          }
          return ans;

    }
}