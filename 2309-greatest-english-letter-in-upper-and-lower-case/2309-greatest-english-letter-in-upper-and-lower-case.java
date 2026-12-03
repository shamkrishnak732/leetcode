class Solution {
    public String greatestLetter(String s) {
       for(char ch ='Z';ch>='A';ch--){
          if(s.contains(""+ch) && s.contains(""+Character.toLowerCase(ch))){
            return ""+ch;
          }
       }
    return "";}  
    }
