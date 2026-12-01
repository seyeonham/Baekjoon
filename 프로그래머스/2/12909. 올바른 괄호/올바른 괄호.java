class Solution {
    public boolean solution(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                count++;
            } else {
                count--;
                if (count == -1) {
                    return false;
                }
            }
        }
        
        if (count == 0) return true;
        return false;
    }
}