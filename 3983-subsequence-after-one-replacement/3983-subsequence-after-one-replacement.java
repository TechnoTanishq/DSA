
import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        // Build prefix array
        int j = 0;

        for (int i = 0; i < m; i++) {
            if (j < n && s.charAt(j) == t.charAt(i)) {
                left[j] = i;
                j++;
            }
        }

        // Already a subsequence
        if (j == n) return true;

        // Build suffix array
        j = n - 1;

        for (int i = m - 1; i >= 0; i--) {
            if (j >= 0 && s.charAt(j) == t.charAt(i)) {
                right[j] = i;
                j--;
            }
        }

        // Try replacing each character
        for (int i = 0; i < n; i++) {

            boolean leftOk = (i == 0) || (left[i - 1] != -1);
            boolean rightOk = (i == n - 1) || (right[i + 1] != -1);

            if (leftOk && rightOk) {

                int l = (i == 0) ? -1 : left[i - 1];
                int r = (i == n - 1) ? m : right[i + 1];

                if (r - l > 1) {
                    return true;
                }
            }
        }

        return false;
    }
}
