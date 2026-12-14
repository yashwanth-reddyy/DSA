class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int max=Integer.MIN_VALUE;
        for(int i =0;i<grid.length;i++){
            for(int j =0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    int count=1+dfs(grid,i,j);
                    max=Math.max(max,count);
                }
            }
        }
        return max>0?max:0;
    }
    public int dfs(int grid[][],int i ,int j ){
        if(i<0||i>=grid.length){
            return 0;
        }
        if(j<0||j>=grid[0].length){
            return 0;
        }
        grid[i][j]=0;
        int left=0;
        int right=0;
        int up=0;
        int down=0;
        if(i-1>=0&&i-1<grid.length){
            if(grid[i-1][j]==1){
                left=1+dfs(grid,i-1,j);
            }
        }
        if(i+1>=0&&i+1<grid.length){
            if(grid[i+1][j]==1){
                right=1+dfs(grid,i+1,j);
            }
        }
        if(j+1>=0&&j+1<grid[0].length){
            if(grid[i][j+1]==1){
                up=1+dfs(grid,i,j+1);
            }
        }
        if(j-1>=0&&j-1<grid[0].length){
            if(grid[i][j-1]==1){
                down=1+dfs(grid,i,j-1);
            }
        }
        return left+right+up+down;   
    }
}