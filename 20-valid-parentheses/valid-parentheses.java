class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        if(s.length()==0||s.length()==1)
        return false;
        int i=0;
        while(i<s.length())
        {
            if(s.charAt(i)=='(')
            {
                stack.push(')');
            }
            else if(s.charAt(i)=='{')
            {
                stack.push('}');
            }
            else if(s.charAt(i)=='[')
            {
                stack.push(']');
            }
            else
            {
                if(stack.isEmpty()||stack.pop()!=s.charAt(i))
                return false;
            }
            i++;
        }
        if(!stack.isEmpty())
        return false;
        return true;
    }
}