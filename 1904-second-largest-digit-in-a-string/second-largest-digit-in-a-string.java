class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> t= new ArrayList<>();
        HashSet<Integer> e= new HashSet<>();
        for(int i =0;i<s.length();i++){
            char c=s.charAt(i);
            if(c-'0'>=0&&c-'0'<=9){
              t.add(c-'0');
              e.add(c-'0');
            }
        }
        if(t.size()<2){
            return -1;
        }
        Collections.sort(t);
        int count=0;
        int max=Integer.MAX_VALUE;
       for(int i =t.size()-1;i>=0;i--){
           if(max>t.get(i)&&count<2){
            max=t.get(i);
            count++;
           }
       }
       if(count<2){
        return -1;
       }
       return max;
    }
}