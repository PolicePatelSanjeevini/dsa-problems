class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String res = s.concat(s);
        res = res.substring(1, res.length() - 1);

        return res.contains(s);
    }
}