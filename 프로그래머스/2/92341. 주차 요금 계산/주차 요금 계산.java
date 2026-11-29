import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {
        Map<String, Integer> inTime = new HashMap<>();
        Map<String, Integer> totalTime = new TreeMap<>();
        
        for (String record : records) {
            String[] parts = record.split(" ");
            String[] stringTime = parts[0].split(":");
            int time = Integer.parseInt(stringTime[0]) * 60 + Integer.parseInt(stringTime[1]);
            String car = parts[1];
            
            if (parts[2].equals("IN")) {
                inTime.put(car, time);
            } else {
                int stay = time - inTime.get(car);
                totalTime.put(car, totalTime.getOrDefault(car, 0) + stay);
                inTime.remove(car);
            }
        }
        
        for (String car : inTime.keySet()) {
            int stay = (23 * 60 + 59) - inTime.get(car);
            totalTime.put(car, totalTime.getOrDefault(car, 0) + stay);
        }
        
        int[] answer = new int[totalTime.size()];
        int idx = 0;
        for (int t : totalTime.values()) {
            if (t <= fees[0]) {
                answer[idx++] = fees[1];
            } else {
                answer[idx++] = fees[1] + (int) Math.ceil((double) (t - fees[0]) / fees[2]) * fees[3];
            }
        }
        
        return answer;
    }
}