class Solution {
    int digitpro(int x)
    {
        int pro=1;
        while(x!=0)
        {
            int rem=x%10;
            pro*=rem;
            x/=10;
        }
        return pro;
    }
    public int smallestNumber(int n, int t) {
        // int x=digitpro(n);
        // if(x==t) return n;
        // else
        // {
            while(digitpro(n)%t!=0)
            {
                n++;
                // return n--;
            }
        // }
        return n;
        // int pro=1;
        // int n1=n;
        // while(n!=0)
        // {
        //     int rem=n%10;
        //     pro*=rem;
        //     n/=10;
        // }
        // int x=Math.abs(pro%t);
        // if(x==0) return pro/t;
        // // else
        // {
        //     // double num=pro/n;
        //     // n=math.ceil(num);
        //     // int i=pro/t;
        //     int i=0;
        //     while(pro%t!=0)
        //     {
        //         // i++;
        //         // x=pro/i;
        //         x++;
        //         // t++;
        //     }
        // }
        // return x;
    }
}
