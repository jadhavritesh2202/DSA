class Solution {
    int n,m;
    int[] r = {-1, 0, 1, 0};
    int[] c = {0, 1, 0, -1};
    public int[][] findFarmland(int[][] land) {
         n=land.length;
         m=land[0].length;
        ArrayList<int[]> ans=new ArrayList<>();
        boolean[][] visit=new boolean[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visit[i][j] && land[i][j]==1){
                    int[] bound=bfs(i,j,land,visit);
                    ans.add(new int[]{i,j,bound[0],bound[1]});
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
    public int[] bfs(int i,int j,int[][] land,boolean[][] visit){
         
         Queue<int[]> q=new LinkedList<>();

         q.add(new int[]{i,j});
         visit[i][j]=true;

         int maxRow=i;
         int maxCol=j;

         while(!q.isEmpty()){
            int[] curr=q.poll();
            int row=curr[0];
            int col=curr[1];

            maxRow=Math.max(maxRow,row);
            maxCol=Math.max(maxCol,col);

            for(int k=0;k<4;k++){
                 int nr = row + r[k];
                int nc = col + c[k];

                if (nr >= 0 && nc >= 0 &&
                    nr < n && nc < m &&
                    land[nr][nc] == 1 &&
                    !visit[nr][nc]) {

                    visit[nr][nc] = true;
                    q.add(new int[]{nr, nc});
                }
            }
         }
         return new int[]{maxRow,maxCol};








    }
}