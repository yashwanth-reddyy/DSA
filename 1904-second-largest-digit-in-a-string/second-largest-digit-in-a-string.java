class Solution {
    public int secondHighest(String s) {
       int max=Integer.MIN_VALUE;
        int sec=Integer.MIN_VALUE;
        for(int i =0;i<s.length();i++){
            char c=s.charAt(i);
            if(c-'0'>=0&&c-'0'<=9){
                if(c-'0'>max){
                    sec=max;
                    max=c-'0';
                }else if(c-'0'<max&&c-'0'>sec){
                    sec=c-'0';
                }
            }
        }
        if(sec!=Integer.MIN_VALUE){
            return sec;
        }
        return -1;
    }
}