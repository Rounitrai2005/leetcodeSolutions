class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int max2=-1;
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int n=s.charAt(i)-'0';
                list.add(n);
                if(n>max){
                    max2=max;
                    max=n;
                }else if(n<max && n>max2){
                    max2=n;
                }
            }
        }
        return max2;
    }
}