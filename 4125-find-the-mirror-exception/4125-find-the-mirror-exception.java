class Solution {
    public int findMirrorException(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for(int x:nums){
            set.add(x);
        }

        for(int x:nums){

            int reverse = reverseDigit(x);

            if(!set.contains(reverse)){
                return x;
            } 

        }

        return -1;


        
    }

    private static int reverseDigit(int x) {
        int reverse = 0;

        while (x > 0) {
            int d = x % 10;
            reverse = reverse * 10 + d;
            x = x / 10;
        }

        return reverse;
    }
}