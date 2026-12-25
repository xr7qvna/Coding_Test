class Solution {
    public int solution(int[][] lines) {
        int answer = 0;
        int[] rail = new int[200];
        
        for (int i = 0; i < lines.length; i++) {
            int start = lines[i][0] + 100;
            int end = lines[i][1] + 100;
            
            for (int j = start; j < end; j++) {
                rail[j]++;
            }
        }
    
        for (int i = 0; i < rail.length; i++) {
            if (rail[i] >= 2) {
                answer++;
            }
        }
        
        return answer;
    }
}