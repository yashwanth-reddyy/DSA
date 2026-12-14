class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>>t= new ArrayList<>();
        for(int i =0;i<n;i++){
            t.add(new ArrayList<>());
        }
        for(int i =0;i<edges.length;i++){
               t.get(edges[i][0]).add(edges[i][1]);
               t.get(edges[i][1]).add(edges[i][0]);
        }
        for(int i =0;i<t.size();i++){
            System.out.println(t.get(i));
        }
    int vis[]=new int[n];
     boolean b =dfs(t,source,destination,vis);
     return b;
    }
    public boolean dfs(ArrayList<ArrayList<Integer>>t,int source,int destination,int vis[]){
        if(vis[source]==1){
            return false;
        }
        if(source==destination){
            return true;
        }
        vis[source]=1;
        boolean b=false;
        for(int i =0;i<t.get(source).size();i++){
          b =dfs(t,t.get(source).get(i),destination,vis);
          if(b){
            return true;
          }
        }
        return b;
    }
}