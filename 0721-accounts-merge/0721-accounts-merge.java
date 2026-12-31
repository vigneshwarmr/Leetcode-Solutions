class DSU{
    int[]parent;
    int[]size;
    public DSU(int n){
        parent = new int[n];
        size = new int[n];

        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
    }

    public int find(int node){
        if(parent[node]!=node){
            parent[node]= find(parent[node]);
        }
        return parent[node];
}

    public void union(int x ,int y){
        int nx = find(x);
        int ny = find(y);

        if(nx==ny)return;
        if(parent[nx]<parent[ny]){
            parent[nx]=ny;
            size[ny]+=size[nx];
        }else{
            parent[ny]=nx;
            size[nx]+=size[ny];
        }
    }
}

class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        Map<String,Integer> mapMailNode = new HashMap<>();
        DSU dsu = new DSU(n);

        for(int i=0;i<n;i++){
            for(int j=1;j<accounts.get(i).size();j++){
                String mail = accounts.get(i).get(j);
                if(!mapMailNode.containsKey(mail)){
                    mapMailNode.put(mail,i);
                }else{
                    dsu.union(i,mapMailNode.get(mail));
                }
            }
        }

        List<List<String>> mergedMail = new  ArrayList<>();

        for(int i=0;i<n;i++){
            mergedMail.add(new ArrayList<>());
        }

        for(Map.Entry<String,Integer> map : mapMailNode.entrySet()){
            String mail = map.getKey();
            int node = dsu.find(map.getValue());
            mergedMail.get(node).add(mail);

        }

        List<List<String>> result = new  ArrayList<>();

        for(int i=0;i<n;i++){
            if(mergedMail.get(i).isEmpty())continue;
            Collections.sort(mergedMail.get(i));

            List<String> temp = new  ArrayList<>();
            temp.add(accounts.get(i).get(0));

            for(String mail :mergedMail.get(i)){
                temp.add(mail);
            }
            result.add(temp);
        }
        return result;


    }
}