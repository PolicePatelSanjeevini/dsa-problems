class Solution {
    public boolean wordPattern(String pattern, String s) {
        Map<Character,String> map1=new HashMap<>();
        Map<String,Character> map2=new HashMap<>();
        String[] res=s.split(" ");
        if(res.length!=pattern.length()){
            return false;
        }
        for(int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            String word = res[i];
            if(map1.containsKey(ch) && !map1.get(ch).equals(word)) {
                return false;
            }

            if(map2.containsKey(word) && map2.get(word) != ch) {
                return false;
            }

            map1.put(ch, word);
            map2.put(word, ch);

        }
        return true;
        
    }
}