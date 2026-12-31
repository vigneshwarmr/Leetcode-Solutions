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
        int n= accounts.size();
        Map<String,Integer> MapMailNode = new HashMap<>();
        disjoint ds = new disjoint(n);

        for(int i=0;i<n;i++){
            for(int j=1;j<accounts.get(i).size();j++){
                String mail = accounts.get(i).get(j);
                if(!MapMailNode.containsKey(mail)){
                    MapMailNode.put(mail,i);
                }else {
                    ds.union(i,MapMailNode.get(mail));
                }
            }
        }

        List<List<String>> mergedMail = new ArrayList<>();

        for(int i=0;i<n;i++){
            mergedMail.add(new ArrayList<>());
        }

        for(Map.Entry<String,Integer> it : MapMailNode.entrySet()){
            String mail = it.getKey();
            int node = ds.find(it.getValue());
            mergedMail.get(node).add(mail);
        }

        List<List<String>> res = new ArrayList<>();

        for(int i=0;i<n;i++){
            if(mergedMail.get(i).isEmpty())continue;
            Collections.sort(mergedMail.get(i));
            List<String> temp = new ArrayList<>();

            temp.add(accounts.get(i).get(0));

            for(String mail: mergedMail.get(i)){
                temp.add(mail);
            }
            res.add(temp);
        }
        res.sort((a,b)->a.get(0).compareTo(b.get(0)));
        return res;

        
    }
}