class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<n; i++){
            if(set.contains(bulbs.get(i))){
                set.remove(bulbs.get(i));
            }
            else{
                set.add(bulbs.get(i));
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(int x : set){
            ans.add(x);
        }

        Collections.sort(ans);
        return ans;
    }
}