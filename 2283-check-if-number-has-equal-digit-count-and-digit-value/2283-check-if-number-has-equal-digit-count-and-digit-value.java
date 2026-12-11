class Solution {
    public boolean digitCount(String num) {

        // Map<Character,Integer> map = new HashMap<>();

        // for(char ch:num.toCharArray()){

        //     map.put(ch,map.getOrDefault(ch,0)+1);

        // }

        // for(int i = 0;i<num.length();i++){

        //     int x = num.charAt(i) - '0';

        //     char key = (char) ('0' + i);

        //     int y = map.getOrDefault(key, 0);

        //     if(x != y){
        //         return false;
        //     }
        // }

        // return true;


        int[] freq = new int[26];

        for(char ch:num.toCharArray()){
            freq[ch - '0']++;
        }

        for(int i = 0;i<num.length();i++){
            int x = num.charAt(i) - '0';
            if(x != freq[i]){
                return false;
            }
        }
        return true;
        
    }
}