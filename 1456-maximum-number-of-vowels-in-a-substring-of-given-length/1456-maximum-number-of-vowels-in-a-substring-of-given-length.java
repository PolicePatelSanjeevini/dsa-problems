class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        int maxCount=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                count++;
            }
        }
        maxCount=count;
        for(int i=k;i<s.length();i++){
            char removed=s.charAt(i-k);
            char added=s.charAt(i);
            if(removed=='a'||removed=='e'||removed=='i'||removed=='o'||removed=='u'){
                count--;
            }
            if (added == 'a' || added == 'e' ||added == 'i' || added == 'o' || added == 'u') {
                count++;
            }
            maxCount=Math.max(count,maxCount);
        }
        return maxCount;
    }
}