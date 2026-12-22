class Solution {
    public int minDeletion(String s, int k) {
        // HashMap<Character, Integer> hm=new HashMap;
        // int count=0;
        // for (char c : s.toCharArray()) {
        //     hm.put(c, hm.getOrDefault(c, 0) + 1);
        // }
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            cnt[s.charAt(i) - 'a']++;
        }
        Arrays.sort(cnt);
        int sum = 0;
        for (int i = 0; i < 26 - k; i++) {
            sum += cnt[i];
        }
        return sum;
    }
}
