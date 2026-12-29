class Solution {
    public int minDeletion(String s, int k) {
        HashSet<Character> set = new HashSet<>();
        int arr[] = new int[26];
        for(int i=0; i<s.length(); i++){
            arr[s.charAt(i) - 'a']++;
        }
        ArrayList<Integer> ll = new ArrayList<>();
        for(int i=0; i<26; i++){
            if(arr[i] > 0){
                ll.add(arr[i]);
            }
        }
        Collections.sort(ll);
        int ans = 0;
        int idx = 0;
        while(k<ll.size()-idx){
            ans += ll.get(idx);
            idx++;
        }
        return ans;
    }
}