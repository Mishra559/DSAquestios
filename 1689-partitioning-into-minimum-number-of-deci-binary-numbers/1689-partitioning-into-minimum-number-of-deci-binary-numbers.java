class Solution {
    public int minPartitions(String n) {

        int result = 0;

        for(char ch:n.toCharArray()){

            int x = ch - '0';

            result = Math.max(x,result);
        }

        return result;
        
    }
}