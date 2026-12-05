class Solution {
    public String resultingString(String s) {
        Stack<Character> stack=new Stack<>();
        // for(int i=0;i<s.length()-1;i++)
        // {
        //     char c=s.charAt(i);
        //     int j=i+1;
        //     char d=s.charAt(j);
        //     if(d==c+'0')
        //     {
        //         stack.push(c);
        //         stack.push(d);
        //     }
        // }
        // String str="";
        // for(int i=0;i<s.length();i++)
        // {
        //     char c=s.charAt(i);
        //     if(!stack.empty()&&stack.peek()!=c)
        //     {
        //         str+=c;
        //     }
        //     else
        //     {
        //         if(!stack.empty())
        //         stack.pop();
        //     }
        // }
        // return str;
        int l=s.length();
        for(int i=0;i<l;i++)
        {
            char c=s.charAt(i);
            // char
            if(stack.empty())
            {
                stack.push(c);
            }
            else
            {
                if(Math.abs(stack.peek()-c)==1||(stack.peek()=='a'&&c=='z'||stack.peek()=='z'&&c=='a'))
                {
                    stack.pop();
                }
                else
                {
                    stack.push(c);
                }
            }
        }
        String str="";
        StringBuilder sb=new StringBuilder();
        while(!stack.empty())
        {
            sb.append(stack.pop());
        }
        // for(char ch:stack)
        // {
        //     sb.append(ch);
        // }
        return sb.reverse().toString();
    }
}
