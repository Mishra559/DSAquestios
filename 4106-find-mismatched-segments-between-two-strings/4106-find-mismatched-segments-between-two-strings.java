class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {

        List<List<String>> list = new ArrayList<>();

        int i = 0;

        while (i < s1.length()) {

            char ch1 = s1.charAt(i);
            char ch2 = s2.charAt(i);

            if (ch1 != ch2) {

                List<String> list1 = new ArrayList<>();

                StringBuilder sb1 = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();

                while(i < s1.length() && (s1.charAt(i) != s2.charAt(i))){
                    sb1.append(s1.charAt(i));
                    sb2.append(s2.charAt(i));
                    i++;
                }

                list1.add(sb1.toString());
                list1.add(sb2.toString());

                list.add(list1);
            }
            else{
                i++;
            }

        }

        return list;

    }
}