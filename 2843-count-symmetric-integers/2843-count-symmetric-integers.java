class Solution {
    public int countSymmetricIntegers(int low, int high) {

        int count = 0;

        for (int i = low; i <= high; i++) {

            String num = Integer.toString(i);

            if (num.length() % 2 != 0) {
                continue;
            }

            int firstSum = 0;
            int secondSum = 0;

            for (int j = 0; j < num.length() / 2; j++) {
                firstSum += num.charAt(j) - '0';
                secondSum += num.charAt(j + num.length() / 2) - '0';
            }

            if(firstSum == secondSum){
                count++;
            }

        }
        return count;
    }

}