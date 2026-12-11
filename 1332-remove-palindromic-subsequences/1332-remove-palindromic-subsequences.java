class Solution {
    public int removePalindromeSub(String s) {

        if (s.isEmpty()) {
            return 0;
        }

        if (checkPalindrome(s)) {
            return 1;
        }

        return 2;      
        
    }

    private static boolean checkPalindrome(String s){

            int i = 0;
            int j = s.length() - 1;

            while(i<j){
                if(s.charAt(i) != s.charAt(j)){
                    return false;
                }
                i++;
                j--;
            }

            return true;
        }
}