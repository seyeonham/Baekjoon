import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        PriorityQueue<Integer> maxPq = new PriorityQueue<>(Collections.reverseOrder());
        for (int p : priorities) {
            maxPq.offer(p);
        }
        
        int answer = 0;
        while (!maxPq.isEmpty()) {
            for (int i = 0; i < priorities.length; i++) {
                if (priorities[i] == maxPq.peek()) {
                    maxPq.poll();
                    answer++;
                    if (i == location) {
                        return answer;
                    }
                }
            }
        }
        
        return answer;
    }
}