class Solution {
    public int[] decompressRLElist(int[] nums) {


        List<Integer> list = new ArrayList<>();

        for(int i = 0;i<nums.length;i+=2){
            int freq = nums[i];

            while(freq>0){
                list.add(nums[i+1]);
                freq--;
            }
        }

        return list.
                stream()
                .mapToInt(Integer::intValue)
                .toArray();
        
    }
}