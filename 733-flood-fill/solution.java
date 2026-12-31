// 1 ms | 46.6 MB
class Solution {
    public int[][] floodFill(int[][] arr, int sr, int sc, int color) {
        int oldColor=arr[sr][sc];
        if(oldColor==color)return arr;
        fill(arr,sr,sc,oldColor,color);
        return arr;
    }
    public void fill(int[][] arr,int sr,int sc,int oldColor,int color){
        if(sr<0||sc<0||sr>=arr.length||sc>=arr[0].length||arr[sr][sc]!=oldColor)return;
        arr[sr][sc]=color;
        fill(arr,sr+1,sc,oldColor,color);
        fill(arr,sr-1,sc,oldColor,color);
        fill(arr,sr,sc+1,oldColor,color);
        fill(arr,sr,sc-1,oldColor,color);
    }
}