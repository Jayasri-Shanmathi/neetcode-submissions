class Solution {
    public boolean isAnagram(String s, String t) {
        int sl=s.length();
        if(sl!=t.length()) return false;
        int[]ind=new int[26];
        for(int i=0;i<sl;i++){
            char ch=s.charAt(i);
            ind[ch-'a']++;
        }
         for(int i=0;i<sl;i++){
            char ch=t.charAt(i);
            ind[ch-'a']--;
        }
        for(int n:ind){
            if(n!=0) return false;
        }
        return true;

    }
}
