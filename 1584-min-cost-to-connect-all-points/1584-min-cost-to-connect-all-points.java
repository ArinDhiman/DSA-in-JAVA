class Solution {
    int find(int[] parent,int x){
        if(parent[x]==x){
            return x;
        }
        return parent[x]=find(parent,parent[x]);
    }
    void union(int[] parent,int[] rank,int x,int y){
        int xroot=find(parent,x);
        int yroot=find(parent,y);
        if(xroot==yroot){
            return;
        }
        if(rank[xroot]<rank[yroot]){
            parent[xroot]=yroot;
        }else if(rank[xroot]>rank[yroot]){
            parent[yroot]=xroot;
        }else{
            parent[yroot]=xroot;
            rank[yroot]++;
        }
    }

    public int minCostConnectPoints(int[][] points) {
        int n=points.length;
        int cost=0;
        int count=0;
        int[] parent=new int[n];
        int[] rank=new int[n];
        ArrayList<int[]> edges=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int wt=Math.abs(points[i][0]-points[j][0])+Math.abs(points[i][1]-points[j][1]);
                edges.add(new int[]{wt,i,j});
            }
        }
        Collections.sort(edges,(a,b)->a[0]-b[0]);
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        
        for(int[] e:edges){
            int wt=e[0];
            int u=e[1];
            int v=e[2];
            int x=find(parent,u);
            int y=find(parent,v);
            if (x != y) {
                union(parent, rank, u, v);
                cost += wt;
                count++;
            }
            if (count == n - 1) {
                break;
            }
        }
        return cost;
    }
}