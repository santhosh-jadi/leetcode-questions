class Solution {
    public int minDeletion(String s, int k) {
       HashMap<Character,Integer> map=new HashMap<>();
       for(int i=0;i<s.length();i++){
         char ch=s.charAt(i);
         map.put(ch,map.getOrDefault(ch,0)+1);
       } 
       List<Integer>l=new ArrayList<>();
       for(char ch:map.keySet()){
        l.add(map.get(ch));
       }
       l.sort(Comparator.naturalOrder());
       int d= map.size()-k;
       if(d<=0){
        return 0;
       }
       int ans=0;
       for(int i=0;i<d;i++){
             ans+=l.get(i);
       }
       return ans;

    
    }
}