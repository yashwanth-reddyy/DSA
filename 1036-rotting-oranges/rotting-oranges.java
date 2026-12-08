class Solution {
    public int orangesRotting(int[][] grid) {
    int org=0;
      Queue<int[]> t= new LinkedList<>();
      for(int i =0;i<grid.length;i++){
        for(int j =0;j<grid[0].length;j++){
            if(grid[i][j]==2){
                int arr[]=new int[2];
                arr[0]=i;
                arr[1]=j;
                t.add(arr);
            }
            else if(grid[i][j]==1){
                org++;
            }
        }
      }
      if(org==0){
        return 0;
      }
      int count =0;
      while(!t.isEmpty()){
        int x= t.size();
        count++;
        for(int y=0;y<x;y++){
            int arr[]=t.poll();
            int g =arr[0];
            int h=arr[1];
            if(g-1>=0&&g-1<grid.length){
                if(grid[g-1][h]==1){
                    grid[g-1][h]=2;
                    org--;
                    t.add(new int[]{g-1,h});
                }
            }
            if(g+1>=0&&g+1<grid.length){
                if(grid[g+1][h]==1){
                    grid[g+1][h]=2;
                    org--;
                    t.add(new int[]{g+1,h});
                }
            }
            if(h-1>=0&&h-1<grid[0].length){
                if(grid[g][h-1]==1){
                     grid[g][h-1]=2;
                     org--;
                    t.add(new int[]{g,h-1});
                }
            }
            if(h+1>=0&&h+1<grid[0].length){
                if(grid[g][h+1]==1){
                    org--;
                    grid[g][h+1]=2;
                    t.add(new int[]{g,h+1});
                }
            }
        }
      }
      
      return org>0?-1:count-1;
    }
}