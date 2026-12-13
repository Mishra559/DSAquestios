class Solution {
    public int calPoints(String[] operations) {

        Stack<String> stack = new Stack<>();

        for (String s : operations) {
            if (s.equals("+")) {

                String result = "";

                if (stack.size() >= 2) {
                    int first = Integer.parseInt(stack.peek());
                    int second = Integer.parseInt(stack.get(stack.size() - 2));
                    result = Integer.toString(first+second);
                    stack.push(result);
                }   
            }

            else if(s.equals("D")){
                int previous = Integer.parseInt(stack.peek());
                stack.push(Integer.toString(2*previous));
            }

            else if(s.equals("C")){
                stack.pop();
            }

            else{
                stack.push(s);
            }
            
            
        }

        if(stack.size() == 0){
            return 0;
        }

        int sum = 0;


        for(String s:stack){
            int score = Integer.parseInt(s);
            sum += score;
        }

        return sum;

    }
}