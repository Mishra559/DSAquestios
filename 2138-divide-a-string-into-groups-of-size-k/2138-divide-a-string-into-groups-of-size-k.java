class Solution {
    public String[] divideString(String s, int k, char fill) {

        //List<String> list = new ArrayList<>();

        int n = (s.length() + k - 1) / k;

        String[] strArr = new String[n];

        char[] arr = s.toCharArray();

        int j = 0;


        int count = 0;

        StringBuilder sb = new StringBuilder();

        for(char ch:arr){
            sb.append(ch);
            count++;
            if(count == k){
               strArr[j++] = sb.toString();
                sb = new StringBuilder();
                count = 0;
            }
        }

        if(count != 0){

            int x = k - count;
            while(x != 0){
                sb.append(fill);
                x--;
            }
            strArr[j] = sb.toString();
        }

        return strArr;
        
    }
}