class Solution {
    public int lengthOfLastWord(String s) {
       String[] words = s.split(" ");
    int ls = words.length-1;
    return words[ls].length();
    }
}