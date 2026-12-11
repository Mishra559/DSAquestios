class Solution {
    public int[] numberOfLines(int[] widths, String s) {


        int[] result = new int[2];

        int sum = 0;

        int count = 0;


        for(char ch:s.toCharArray()){

            if(sum + widths[ch - 'a'] > 100){
                sum = 0;
                count++;
                sum += widths[ch - 'a'];
            }
            else{
                sum += widths[ch - 'a'];
            }
        }

        result[0] = count+1;
        result[1] = sum;

        return result;

        
        
    }
}