import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int t : tangerine) {
            map.put(t, map.getOrDefault(t, 0) + 1);
        }
        
        List<Integer> counts = new ArrayList<>(map.values());
        counts.sort(Collections.reverseOrder());
        
        int answer = 0;
        int totalCount = 0;
        for (int count : counts) {
            totalCount += count;
            answer++;
            if (totalCount >= k) {
                return answer;
            }
        }
        
        return answer;
    }
}