class Solution {
    public boolean canConstruct(String s, int k) {
        int l=s.length();
        if(k>l)return false;
        if(k==l)return true;
        // else
        // {
            HashMap<Character,Integer> ht=new HashMap<>();
            int count=0;
            for(int i=0;i<l;i++)
            {
                char c=s.charAt(i);
                // ht.put(c,count++);
                ht.put(c,ht.getOrDefault(c, 0) + 1);
            }
            // if
            // int count = 0;

            for (char c : ht.keySet()) {
                if (ht.get(c) % 2 != 0) {
                    count++;
                }
            }

            return count <= k;
        // }
    }
}
