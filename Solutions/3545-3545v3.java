import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        for (int x : freq) {
            if (x > 0) distinct++;
        }

        int deletions = 0;
        int remove = distinct - k;

        for (int i = 0; i < 26 && remove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                remove--;
            }
        }

        return deletions;
    }
}