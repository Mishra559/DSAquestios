class Solution {
    public int minMoves(int[] nums) {

        int max = Integer.MIN_VALUE;

        for(int x:nums){
            max = Math.max(max,x);
        }

        int count = 0;

        for(int x:nums){
            count = count + (max - x);
        }

        return count;
        
    }
}