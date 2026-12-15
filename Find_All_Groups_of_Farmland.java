class Solution {
    int[] find(int r,int c,int[][]land,int i,int j)
    {
        int m=land.length;
        int n=land[0].length;
        // for(int i=0;i<l;i++)
        // {
        //     arr[i]=
        // }
        int[] arr=new int[4];
        arr[0]=i-r;
        arr[1]=c-j;
        arr[2]=i-1;
        arr[3]=j-1;
        return arr;
    }
    public int[][] findFarmland(int[][] land) {
        int k=0,r=0,c=0;
        int m=land.length;
        int n=land[0].length;
        // int[] ans=new int[k];
        // for(int i=0;i<m;i++)
        // {
        //     for(int j=0;j<n;j++)
        //     {
        //         if(land[i][j]==1)
        //         {
        //             // ans[i]=[i,j];
        //             countr++;
        //             countc++;
        //             // ans[i][j]=i;
        //         }
        //         else
        //         {
        //             ans[k++]=find(countr,countc,land,i,j);
        //             countr=0;
        //             countc=0;
        //         }
        //     }
        // }
        // return ans;
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(land[i][j]==1&&
                (i==0||land[i-1][j]==0)&&
                (j==0||land[i][j-1]==0))
                {
                    r=i;
                    c=j;
                    while(r+1<m && land[r+1][j]==1)
                    {r++;}
                    while(c+1<n && land[i][c+1]==1)
                    {c++;}
                    ans.add(new int[]{i,j,r,c});
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}
