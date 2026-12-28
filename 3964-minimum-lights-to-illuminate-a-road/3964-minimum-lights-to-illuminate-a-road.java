class Solution {
    public int minLights(int[] lights) { 
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                diff[Math.max(0, i - lights[i])]++;
                diff[Math.min(n, i + lights[i] + 1)]--;
            }
        }

        int result = 0, active = 0, dark = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            if (active == 0) {
                dark++;
            } else {
                result += (dark + 2) / 3;
                dark = 0;
            }
        }
        return result + (dark + 2) / 3;
    }
}