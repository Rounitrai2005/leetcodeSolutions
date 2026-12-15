class Solution {
    public int getMaximumGenerated(int n) {
        int[] arr=new int[n+1];
        int max=Integer.MIN_VALUE;
        for(int i=0;i<=n;i++){
            if(i==0){
                arr[i]=0;
                if(arr[i]>max){
                    max=arr[i];
                }
            }
            else if(i==1){
                arr[i]=1;
                if(arr[i]>max){
                    max=arr[i];
                }
            }
            else if(i%2==0){
                int j=i/2;
                arr[i]=arr[j];
                if(arr[i]>max){
                    max=arr[i];
                }
            }
            else if((i-1)%2==0){
                int j=(i-1)/2;
                arr[i]=arr[j]+arr[j+1];
                if(arr[i]>max){
                    max=arr[i];
                }
            }
        }
        return max;
    }
}