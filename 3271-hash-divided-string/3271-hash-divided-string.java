class Solution {
    public String stringHash(String s, int k) {

        StringBuilder sb = new StringBuilder(s.length()/k);

        int sum = 0;

        for(int i = 0;i<s.length();i++){

            sum += s.charAt(i) - 'a';

            if((i+1)%k == 0){
                int result = sum%26;
                char ch = (char) ('a' + result);
                sb.append(ch);
                sum = 0;
            }



        }

        return sb.toString();


        
    }
}