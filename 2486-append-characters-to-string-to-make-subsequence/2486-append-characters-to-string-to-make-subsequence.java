class Solution {
    public int appendCharacters(String s, String t) {
        int i = 0;
        int j = 0;
        int n = t.length();

        while (i < t.length() && j < s.length()) {
            if(t.charAt(i) == s.charAt(j)) {
                i++;
            }
            j++;
        }
        return n-i;
    }
}