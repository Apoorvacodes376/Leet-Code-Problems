class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // HashTable<Integer, Boolean> ht=new HashTable<>();
        // for(int i=0;i<bulbs.size();i++){}
        Set<Integer> on = new TreeSet<>();
        for (int x : bulbs)
            if (!on.remove(x))
                on.add(x);

        return new ArrayList<>(on); 
    }
}
