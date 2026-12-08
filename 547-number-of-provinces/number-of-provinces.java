class Solution {
    public int findCircleNum(int[][] isConnected) {
     ArrayList<ArrayList<Integer>> t= new ArrayList<>();
     for(int i =0;i<isConnected.length;i++){
        t.add(new ArrayList<>());
     }
     for(int i =0;i<isConnected.length;i++){
        for(int j =0;j<isConnected[i].length;j++){
            if(i!=j&&isConnected[i][j]==1){
                t.get(i).add(j);
            }
        }
     }
     int count=0;
     int vis[]=new int[isConnected.length];
     for(int i =0;i<isConnected.length;i++){
        if(vis[i]==0){
            count++;
            dfs(i,t,vis);
        }
     }
     return count;
    }
    public void dfs(int i,ArrayList<ArrayList<Integer>> t,int vis[]){
        vis[i]=1;
        for(int j =0;j<t.get(i).size();j++){
            if(vis[t.get(i).get(j)]==0){
            dfs(t.get(i).get(j),t,vis);
            }
        }
    }
}