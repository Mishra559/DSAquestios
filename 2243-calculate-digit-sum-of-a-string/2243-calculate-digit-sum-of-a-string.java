class Solution {
    public String digitSum(String s, int k) {

        StringBuilder sb = new StringBuilder(s);

        while (sb.length() > k) {


            StringBuilder result = new StringBuilder();

            int count = 0;
            int internalSum = 0;

            for (int i = 0; i < sb.length(); i++) {
                internalSum += sb.charAt(i) - '0';
                count++;

                if (count == k) {
                    result.append(internalSum);
                    count = 0;
                    internalSum = 0;
                }

            }

            if(count != 0){
                result.append(internalSum);
            }

            sb = result;

        }

        return sb.toString();

    }
}