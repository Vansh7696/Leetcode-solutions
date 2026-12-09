class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int original = image[sr][sc];

        if(original==color){
            return image;
        }
        dfs(image,sr,sc,original,color);
        return image;
    }
    public static void dfs(int[][] image,int s,int c,int original,int color){
        if(s<0 || c<0 || s>=image.length || c>=image[0].length || image[s][c]!=original){
            return;
        }
        image[s][c] = color;
        dfs(image,s+1,c,original,color);
        dfs(image,s-1,c,original,color);
        dfs(image,s,c+1,original,color);
        dfs(image,s,c-1,original,color);
    }
}