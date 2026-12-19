class Solution {
    public List<List<Integer>> generate(int n) {
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
            for(int j=0;j<=i;j++){
                if(j==0 || j==i){
                    list.get(i).add(j,1);
                }
                else{
                    int a=list.get(i-1).get(j);
                    int b=list.get(i-1).get(j-1);
                    list.get(i).add(j,a+b);
                }
            }
        }
        return list;
    }
}