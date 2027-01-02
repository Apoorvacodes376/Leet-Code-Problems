class Solution {
    public int secondHighest(String s) {
        HashMap<Integer, Integer>ht=new HashMap<>();
        int l=s.length();
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<l;i++)
        {
            char c=s.charAt(i);
            // if(!Character.isAlphabetic(c))
            if(Character.isDigit(c))
            {
                list.add(c-'0');
            }
        }
        int len=list.size();
        // for(int i=0;i<len;i++)
        // {
        //     int x = list.get(i);
        //     s
        // }
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < len; i++) {
            map.put(list.get(i), map.getOrDefault(list.get(i), 0) + 1);
        }
        int[] arr = list.stream().mapToInt(Integer::intValue).toArray();
        Arrays.sort(arr);
        if(arr.length<=1)return -1;
        int max = arr[arr.length - 1];

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] < max) {
                return arr[i];
            }
        }

        return -1;
        // return map.get()
    }
}
