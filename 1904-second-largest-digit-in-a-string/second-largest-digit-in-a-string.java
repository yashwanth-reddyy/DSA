class Solution {
    public int secondHighest(String s) {
       int max=Integer.MIN_VALUE;
        int sec=Integer.MIN_VALUE;
        for(int i =0;i<s.length();i++){
            char c=s.charAt(i);
            int x=c-'0';
            if(x>=0&&x<=9){
                if(x>max){
                    sec=max;
                    max=x;
                }else if(x<max&&x>sec){
                    sec=x;
                }
            }
        }
        if(sec!=Integer.MIN_VALUE){
            return sec;
        }
        return -1;
    }
}