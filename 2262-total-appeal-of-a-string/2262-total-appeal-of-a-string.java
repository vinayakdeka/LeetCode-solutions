
class Solution {
    public long appealSum(String s) {
        int n = s.length();

        // Stores the last occurrence of each character
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            // Contribution of current character
            ans += (long)(i - last[ch]) * (n - i);

            // Update last occurrence
            last[ch] = i;
        }

        return ans;
    }
}
