class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for (char c : s.toCharArray()) {
            if (freq[c - 'a']++ == 0) distinct++;
        }

        return distinct > k ? distinct - k : 0;
    }
}