class Solution {
    public int[] solution(int[] numlist, int n) {
        int len = numlist.length;
        
        for (int i = 0; i < len - 1; i++) {
            for (int j = i + 1; j < len; j++) {
                int a = numlist[i];
                int b = numlist[j];
                
                int distA = Math.abs(a - n);
                int distB = Math.abs(b - n);
                
                if (distB < distA || (distB == distA && b > a)) {
                    int temp = numlist[i];
                    numlist[i] = numlist[j];
                    numlist[j] = temp;
                }
            }
        }
        
        return numlist;
    }
}