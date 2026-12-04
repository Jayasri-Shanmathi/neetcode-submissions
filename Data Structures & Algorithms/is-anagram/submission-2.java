class Solution {
    public boolean isAnagram(String s, String t) {
        int sl=s.length();
        if(sl!=t.length()) return false;
        char[]sch=s.toCharArray();
        char[]tch=t.toCharArray();
        Arrays.sort(sch);
        Arrays.sort(tch);
        for(int i=0;i<sl;i++){
            if(sch[i]!=tch[i]) return false;
        }
        return true;

    }
}
