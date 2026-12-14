class Solution {
    public int minMergedInteger(int[] nums) {

        int min = Integer.MAX_VALUE;

        for(int i = 0;i<nums.length-1;i+=2){

            int result = concatanate(nums[i],nums[i+1]);
            min = Math.min(result,min);

        }

        return min;
        
    }

    private int concatanate(int a,int b){

        String str1 = Integer.toString(a);
        String str2 = Integer.toString(b);

        return Integer.parseInt(str1+str2);
    }
}