class Disjoint{
    int[]parent ;
    int[]size;

    public Disjoint(int n){
        parent = new int[n];
        size = new int[n];

        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
    }

    public int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x,int y){
        int nx = find(x);
        int ny = find(y);

        if(nx==ny)return;

        if(size[nx]<size[ny]){
            parent[nx]=ny;
        }else if(size[ny]<size[nx]){
            parent[ny]=nx;
        }else{
            parent[nx]=ny;
            size[ny]++;
        }
    }
}


class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        Disjoint dsu = new Disjoint(n);

        int count=n;

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(isConnected[i][j]==1){
                    int nx = dsu.find(i);
                    int ny = dsu.find(j);

                    if(nx!=ny){
                        dsu.union(i,j);
                        count--;
                    }
                }
            }
        }
        return count;
    }
}