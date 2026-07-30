import java.util.*;

class Solution {
    
    int n, m;
    char[][] map;
    
    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};
    
    public int solution(String[] storage, String[] requests) {
        
        n = storage.length;
        m = storage[0].length();
        
        map = new char[n + 2][m + 2];
        
        for (char[] row : map) {
            Arrays.fill(row, '.');
        }
        
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                map[r + 1][c + 1] = storage[r].charAt(c);
            }
        }
        
        for (String request : requests) {
            
            char target = request.charAt(0);
            
            if (request.length() == 1) {
                removeByForklift(target);
            } else {
                removeByCrane(target);
            }
        }
        
        int answer = 0;
        
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= m; c++) {
                if (map[r][c] != '.') {
                    answer++;
                }
            }
        }
        
        return answer;
    }
    
    // 지게차 처리
    private void removeByForklift(char target) {
        
        boolean[][] visited = new boolean[n + 2][m + 2];
        Queue<int[]> queue = new ArrayDeque<>();
        
        queue.offer(new int[]{0, 0});
        visited[0][0] = true;
        
        while (!queue.isEmpty()) {
            
            int[] current = queue.poll();
            int r = current[0];
            int c = current[1];
            
            for (int d = 0; d < 4; d++) {
                
                int nr = r + dr[d];
                int nc = c + dc[d];
                
                if (nr < 0 || nr >= n + 2 ||
                    nc < 0 || nc >= m + 2 ||
                    visited[nr][nc]) {
                    
                    continue;
                }
                
                visited[nr][nc] = true;
                
                if (map[nr][nc] == '.') {
                    queue.offer(new int[]{nr, nc});
                } else if (map[nr][nc] == target) {
                    map[nr][nc] = '.';
                }
            }
        }
    }
    
    // 크레인 처리
    private void removeByCrane(char target) {
        
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= m; c++) {
                if (map[r][c] == target) {
                    map[r][c] = '.';
                }
            }
        }
    }
}