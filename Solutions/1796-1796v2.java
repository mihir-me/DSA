class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int d = ch - '0';
                if (d > largest) {
                    secondLargest = largest;
                    largest = d;
                } else if (d < largest && d > secondLargest) {
                    secondLargest = d;
                }
            }
        }

        return secondLargest;
    }
}