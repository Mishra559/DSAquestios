class Solution {
    public int findPermutationDifference(String s, String t) {

        int result = 0;

        for(int i  = 0;i<s.length();i++){
            int temp = Math.abs(i-t.indexOf(s.charAt(i)));
            result += temp;
        }
        return result;
        
    }
}