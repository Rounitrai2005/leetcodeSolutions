class Solution {
    public int countNegatives(int[][] grid) {
        int count=0;
        int colm=grid[0].length;
        for(int[] rows:grid){
            int start=0;
            int end=colm;
            while(start<end){
                int mid=start+(end-start)/2;
                if(rows[mid]<0){
                    end=mid;
                }
                else{
                    start=mid+1;
                }
            }count+=colm-start;
        }
        return count;
    }
}