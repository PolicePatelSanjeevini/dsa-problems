class Solution {
    public String capitalizeTitle(String title) {
        String[] words=title.split(" ");
        StringBuilder b=new StringBuilder();
        for(int i=0;i<words.length;i++){
            String word = words[i].toLowerCase();
            if(word.length()>2){
               word= Character.toUpperCase(word.charAt(0))+word.substring(1);
            }
            b.append(word);
            if (i < words.length - 1) {
                b.append(" ");
            }

        }
        return b.toString();
    }
}