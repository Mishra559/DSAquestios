class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> stack = new Stack<>();

        for (String s : operations) {
            if (s.equals("+")) {
                    int first = stack.peek();
                    int second = stack.get(stack.size() - 2);
                    int result = first+second;
                    stack.push(result);   
            }

            else if(s.equals("D")){
                int previous = stack.peek();
                stack.push(2*previous);
            }

            else if(s.equals("C")){
                stack.pop();
            }

            else{
                stack.push(Integer.parseInt(s));
            }
            
            
        }

        if(stack.size() == 0){
            return 0;
        }

        int sum = 0;


        for(int s:stack){
            sum += s;
        }

        return sum;

    }
}