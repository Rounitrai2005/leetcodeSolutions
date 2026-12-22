class Solution {
    public char findKthBit(int n, int k) {
        String s="0";
        for(int i=2;i<=n;i++){
            StringBuilder invert=new StringBuilder();
            for(int j=0;j<s.length();j++){
                if(s.charAt(j)=='0'){
                    invert.append('1');
                }else{
                    invert.append('0');
                }
            }
            invert.reverse();
            s=s+"1"+invert.toString();
        }
        return s.charAt(k-1);
    }
}