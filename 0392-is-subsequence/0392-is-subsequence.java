class Solution {
    public boolean isSubsequence(String s, String t) {
        int start = 0;
        for(int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            boolean found = false;

            for(int j = start; j < t.length(); j++) {
                char b = t.charAt(j);
                if(a == b) {
                    start = j+1;
                    found = true;
                    break;
                } 
            }

            if(!found) return false;
        }

        return true;
    }
}