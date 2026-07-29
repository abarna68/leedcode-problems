class Solution {
    public int evalRPN(String[] tokens) {
       Stack<Integer> stack=new Stack<>();
       for(int i=0;i<tokens.length;i++){
          switch(tokens[i]){
            case"+":{
                int f=stack.pop();
                stack.push(stack.pop()+f);
                break;
            }
            case"-":{
                int f1=stack.pop();
                stack.push(stack.pop()-f1);
                break;
            }
            case"/":{
                int f2=stack.pop();
                stack.push(stack.pop()/f2);
                break;
            }
            case"*":{
                stack.push(stack.pop()*stack.pop());
                break;
            }
            default:{
                stack.push(Integer.parseInt(tokens[i]));
            }
          }
       } 
       return stack.peek(); 
    }
}