class Solution {
    public char findTheDifference(String s, String t) {
        int x = 0;
        for(char v : s.toCharArray()){
            x^=v;
        }
        for(char c : t.toCharArray()){
            x^=c;
        }
        return (char)x;
    }
}