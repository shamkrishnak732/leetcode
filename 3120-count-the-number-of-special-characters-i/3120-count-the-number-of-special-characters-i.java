class Solution {
    public int numberOfSpecialChars(String word) {
        int count=0;
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
             if(ch >= 'a' && ch <= 'z' &&word.indexOf(ch)==i&&
               word.contains("" + Character.toUpperCase(ch))) {
                count++;
            }
        }
           return count;
    }
}