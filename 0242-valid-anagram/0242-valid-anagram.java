class Solution {
    public boolean isAnagram(String s, String t) {
        int first=s.length();
        int second=t.length();
        HashMap<Character,Integer> have=new HashMap<>();
        HashMap<Character,Integer> need=new HashMap<>();
        if(first!=second){
            return false;
        }
        for(int i=0;i<first;i++){
            have.put(s.charAt(i),have.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<second;i++){
            need.put(t.charAt(i),need.getOrDefault(t.charAt(i),0)+1);
        }
        for(char ch:need.keySet()){
            if(need.get(ch)>have.getOrDefault(ch,0)){
                return false;
            }
        }
        return true;
    }
}