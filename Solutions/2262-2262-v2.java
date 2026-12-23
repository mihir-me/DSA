class Solution {
    public long appealSum(String s) {
        int n = s.length();
        return (long) n * (n + 1) * (n + 2) / 6;
    }
}