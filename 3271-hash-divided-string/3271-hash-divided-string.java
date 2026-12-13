class Solution {
    public String stringHash(String s, int k) {

        StringBuilder sb = new StringBuilder();

        int sum = 0;
        int count = 0;

        for(int i = 0;i<s.length();i++){

            sum += s.charAt(i) - 'a';
            count++;

            if(count == k){
                int result = sum%26;
                char ch = (char) ('a' + result);
                sb.append(ch);
                count = 0;
                sum = 0;
            }



        }

        return sb.toString();


        
    }
}