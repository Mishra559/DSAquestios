class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {

        char[] arr = s.toCharArray();

        Map<String, String> map = new HashMap<>();

        for (List<String> innerList : knowledge) {
            map.put(innerList.get(0), innerList.get(1));
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < arr.length; i++) {

            char ch = arr[i];

            if (ch == '(') {

                StringBuilder sb1 = new StringBuilder();
                i++;

                while (arr[i] != ')') {
                    sb1.append(arr[i]);
                    i++;
                }

                if(map.containsKey(sb1.toString())){
                    sb.append(map.get(sb1.toString()));
                }
                else{
                    sb.append('?');
                }
                
            }
            else{
                sb.append(ch);
            }
        }

        return sb.toString();

    }
}