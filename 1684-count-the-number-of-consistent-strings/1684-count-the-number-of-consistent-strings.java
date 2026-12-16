class Solution {
    public int countConsistentStrings(String allowed, String[] words) {

        int count = 0;

        for (String str : words) {

            if(checkIfPresent(str,allowed)){
                count++;
            }

        }
        return count;

    }

    private boolean checkIfPresent(String str, String allowed) {
        
        for(char ch:str.toCharArray()){

            if(allowed.indexOf(ch) == -1){
                return false;
            }
        }
        return true;

    }
}