class Solution {
    public int findComplement(int n) {
        String binary = Integer.toBinaryString(n);

        StringBuilder sb = new StringBuilder();

        for (char ch : binary.toCharArray()) {
            sb.append(ch == '0' ? '1' : '0');
        }

        int result = Integer.parseInt(sb.toString(), 2);

        return result;

    }
}