class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs==null || strs.length==0) return "";
        String firstStr=strs[0];
        String result="";
        for(int i=0;i<firstStr.length();i++){
            char ch=firstStr.charAt(i);
            for(int j=0;j<strs.length;j++){
                if(i >= strs[j].length() ||
                   ch != strs[j].charAt(i)){
                    return result;
                }
            }
            result+=ch;
        }
        return result;
    }
}