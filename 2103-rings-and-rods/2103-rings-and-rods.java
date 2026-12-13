class Solution {
    public int countPoints(String rings) {

        boolean[][] seen = new boolean[10][3];

        for(int i = 0;i<rings.length();i+=2){
            char colour = rings.charAt(i);
            int row = rings.charAt(i+1) - '0';

            if(colour == 'B'){
                seen[row][0] = true;
            }
            else if(colour == 'G'){
                seen[row][1] = true;
            }
            else if(colour == 'R'){
                seen[row][2] = true;
            }
        }

        int count = 0;

        for(int i = 0;i<seen.length;i++){

            boolean[] arr = seen[i];

            if(arr[0] == true && arr[1] == true && arr[2] == true){
                count++;
            }
        }

        return count;
        
    }
}