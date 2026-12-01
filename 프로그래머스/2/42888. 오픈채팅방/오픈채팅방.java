import java.util.*;

class Solution {
    public String[] solution(String[] record) {
        Map<String, String> map = new HashMap<>();
        for (String r : record) {
            String[] parts = r.split(" ");
            String state = parts[0];
            String userId = parts[1];
            
            if (state.equals("Enter") || state.equals("Change")) {
                map.put(userId, parts[2]);
            }
        }
        
        List<String> list = new ArrayList<>();
        for (String r : record) {
            String[] parts = r.split(" ");
            String state = parts[0];
            String userId = parts[1];
            
            if (state.equals("Enter")) {
                list.add(map.get(userId) + "님이 들어왔습니다.");
            } else if (state.equals("Leave")) {
                list.add(map.get(userId) + "님이 나갔습니다.");
            }
        }
        
        return list.toArray(new String[0]);
        
    }
}