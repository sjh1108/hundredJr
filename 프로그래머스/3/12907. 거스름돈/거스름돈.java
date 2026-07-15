class Solution {
    public int solution(int n, int[] money) {
        int MOD = 1_000_000_007;
        int size = money.length;
        int[] DP = new int[n + 1];
        
        DP[0] = 1;
        for(int i = 0; i < size; i++){
            for(int j = money[i]; j <= n; j++){
                DP[j] += DP[j - money[i]];
                DP[j] %= MOD;
            }
        }
        return DP[n];
    }
}