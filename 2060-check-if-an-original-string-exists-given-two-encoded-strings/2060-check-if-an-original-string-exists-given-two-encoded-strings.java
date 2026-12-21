import java.util.*;

class Solution {
    private String s1, s2;
    private Map<String, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        memo = new HashMap<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // Process digits in s1
        int num = 0;

        for (int k = i; k < s1.length()
                && Character.isDigit(s1.charAt(k)); k++) {

            num = num * 10 + (s1.charAt(k) - '0');

            if (dfs(k + 1, j, diff + num)) {
                memo.put(key, true);
                return true;
            }
        }

        // Process digits in s2
        num = 0;

        for (int k = j; k < s2.length()
                && Character.isDigit(s2.charAt(k)); k++) {

            num = num * 10 + (s2.charAt(k) - '0');

            if (dfs(i, k + 1, diff - num)) {
                memo.put(key, true);
                return true;
            }
        }

        // Match letters
        if (diff == 0 && i < s1.length()
                && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(i + 1, j + 1, 0)) {
                memo.put(key, true);
                return true;
            }
        }

        // s1 has extra characters
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(i, j + 1, diff - 1)) {
                memo.put(key, true);
                return true;
            }
        }

        // s2 has extra characters
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(i + 1, j, diff + 1)) {
                memo.put(key, true);
                return true;
            }
        }

        memo.put(key, false);
        return false;
    }
}