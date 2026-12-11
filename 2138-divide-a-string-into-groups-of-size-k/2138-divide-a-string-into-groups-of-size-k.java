class Solution {
    public String[] divideString(String s, int k, char fill) {

        List<String> list = new ArrayList<>();

        char[] arr = s.toCharArray();


        int count = 0;

        StringBuilder sb = new StringBuilder();

        for(char ch:arr){
            sb.append(ch);
            count++;
            if(count == k){
                list.add(sb.toString());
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
            list.add(sb.toString());
        }

        return list.toArray(String[]::new);
        
    }
}