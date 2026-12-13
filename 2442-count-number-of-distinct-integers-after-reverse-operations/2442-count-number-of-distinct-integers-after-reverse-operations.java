class Solution {
    public int countDistinctIntegers(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for(int x:nums){
            set.add(x); 

            int y = reverseNum(x);
            set.add(y);            
        }

        return set.size();
        
    }

    private int reverseNum(int x){

        int y = 0;

        while(x>0){
            int d = x%10;
            y = y*10+d;
            x = x/10;
        }
        return y;
    }
}