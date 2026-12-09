class Solution {
    public boolean checkValidString(String s) {
        int min = 0, max = 0;

    for (char c : s.toCharArray()) {
        if (c == '(') {
            min++;
            max++;
        } else if (c == ')') {
            min--;
            max--;
        } else { // '*' forks: ')', '', '('
            min--;
            max++;
        }

        // no valid path remains
        if (max < 0) return false; 

        // clip negative-balance paths
        min = Math.max(min, 0); 
    }

    // ∃ path ends with balance 0
    return min == 0; 
    }
}