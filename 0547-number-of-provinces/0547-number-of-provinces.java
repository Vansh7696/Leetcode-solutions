class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean vis[] = new boolean[isConnected.length];
        int count=0;
        ArrayList<ArrayList<Integer>> adjLs = new ArrayList<ArrayList<Integer>>();
        for(int i=0;i<isConnected.length;i++){
            adjLs.add(new ArrayList<Integer>());
        }
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected.length;j++){
                if(isConnected[i][j]==1 && i!=j){
                    adjLs.get(i).add(j);
                    adjLs.get(j).add(i);
                }
            }
        }
        for(int i=0;i<isConnected.length;i++){
            if(vis[i]==false){
                count++;
                dfs(i,adjLs,vis);
            }
        }
        return count;
    }
    public void dfs(int node,ArrayList<ArrayList<Integer>> adjLs,boolean vis[]){
        vis[node] = true;
        for(Integer x:adjLs.get(node)){
            if(vis[x]==false){
                dfs(x,adjLs,vis);
            }
        }
    }
}