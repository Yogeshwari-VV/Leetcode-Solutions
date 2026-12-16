class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        int i = 0, j = 0;
        int p = 0, q = 0;
        
        //Check each character
        while(i < word1.length && j < word2.length){
            if(word1[i].charAt(p) != word2[j].charAt(q)){
                return false;
            }
            p++;
            q++; //move to the next character
              
            //Move to the next String in word1
            if(p == word1[i].length()){
                i++;
                p = 0;
            }
            
            //Move to the next String in word2
            if(q == word2[j].length()){
                j++;
                q = 0;
            }
        }
        return i == word1.length && j == word2.length;
    }
}