class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> h=new HashSet<>();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                int d=ch-'0';
                h.add(d);
            }
        }
        int a[]=new int[h.size()];
        int i=0;
        for(int n:h){
         a[i++]=n;
        }
        if(i>=2){
        return a[i-2];}
        else{
            return -1;
        }
    }
}