class Solution {
    public int flipLights(int n, int presses) {
        if (presses == 0) return 1;
        return Math.min(4 * presses, (int) Math.pow(2, n));
    }
}