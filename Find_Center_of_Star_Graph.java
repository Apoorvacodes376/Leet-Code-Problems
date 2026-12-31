class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, Integer>map=new HashMap<>();
        for(int ed[]:edges)
        {
            int u=ed[0];
            int v=ed[1];
            map.put(u,map.getOrDefault(u,0)+1);
            map.put(v,map.getOrDefault(v,0)+1);
        }
        int ans=0,max=0;
        for(Map.Entry<Integer,Integer>m:map.entrySet())
        {
            if(m.getValue()>max)
            {
                max=m.getValue();
                ans=m.getKey();
            }
        }
        return ans;
    }
}
