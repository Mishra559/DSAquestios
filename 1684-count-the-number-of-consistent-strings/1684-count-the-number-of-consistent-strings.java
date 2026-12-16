class Solution {
    public int countConsistentStrings(String allowed, String[] words) {

        int count = 0;

        for (String str : words) {

            if(checkIfPresent(str,allowed)){
                count++;
            }

        }
        return count;

    }

    private boolean checkIfPresent(String str, String allowed) {
        int[] freq = new int[26];

        for (char ch : str.toCharArray()) {
            freq[ch - 'a']++;
        }

        for(int i = 0;i<freq.length;i++){

            if(freq[i] != 0){
                char ch = (char) (i + 'a');
                if(allowed.indexOf(ch) == -1){
                    return false;
                }
            }
        }
        return true;

    }
}