class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(String s : tokens){
            if(s.equals("+")){
                stack.push(stack.pop()+stack.pop());
            }else if(s.equals("*")){
                stack.push(stack.pop()*stack.pop());
            }else if(s.equals("/")){
                int y = stack.pop();
                int x = stack.pop();
                stack.push(x/y);
            }else if(s.equals("-")){
                int y = stack.pop();
                int x = stack.pop();
                stack.push(x-y);
            }else{
                stack.push(Integer.parseInt(s));
            }
        }
        return stack.peek();
    }
}
