class Solution {
    static int col[] = {0,-1,1,0};
    static int row[] = {-1,0,0,1};
    List<int[]> list = new ArrayList<>();
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        int vis[][] = new int[n][m];
        
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(land[i][j] == 1 && vis[i][j] == 0){
                    int arr[] = {i,j,i,j};
                    
                    vis[i][j] = 1;
                    dfs(n, m, i,j,vis,land, arr);
                    list.add(arr);
                } 
            }
        }
        return list.toArray(new int[list.size()][]);
    }

    public static void dfs(int n, int m, int i, int j,int vis[][], int land[][], int arr[]){
        for(int k = 0; k < 4; k++){
            int nr = i + row[k];
            int nc = j + col[k];

            if(nr >= 0 && nr < n && nc >= 0 && nc < m && land[nr][nc] == 1 && vis[nr][nc] == 0){
                vis[nr][nc] = 1;
                arr[0] = Math.min(nr,arr[0]);
                arr[1] = Math.min(nc,arr[1]);
                arr[2] = Math.max(nr,arr[2]);
                arr[3] = Math.max(nc,arr[3]);
                dfs(n, m, nr, nc, vis, land, arr);
            }
        }
    }
}
