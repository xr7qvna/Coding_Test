class Solution {
    public int solution(int a, int b) {
        int gcd = getGcd(a, b);
        
        int denom = b / gcd;
        
        while (denom % 2 == 0) {
            denom /= 2;
        }
        while (denom % 5 == 0) {
            denom /= 5;
        }
        if (denom == 1) {
            return 1;
        } else {
            return 2;
        }
    }
    private int getGcd(int x, int y) {
        while (y != 0) {
            int temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
}