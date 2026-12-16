class Solution {
    public int minPartitions(String n) {

        int result = 0;

        for(int i = 9;i>=0;i--){

            if(n.indexOf(Integer.toString(i)) != -1){
                result = i;
                break;
            }
        }

        return result;
        
    }
}