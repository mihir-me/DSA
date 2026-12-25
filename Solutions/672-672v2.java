import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        if (presses == 0) return 1;

        Set<String> states = new HashSet<>();

        for (int mask = 0; mask < 4; mask++) {
            StringBuilder sb = new StringBuilder();

            for (int i = 1; i <= n; i++) {
                int bulb = 1;

                if ((mask & 1) != 0) bulb ^= 1;
                if ((mask & 2) != 0 && i % 2 == 0) bulb ^= 1;
                if ((mask & 4) != 0 && i % 2 == 1) bulb ^= 1;
                if ((mask & 8) != 0 && (i - 1) % 3 == 0) bulb ^= 1;

                sb.append(bulb);
            }

            states.add(sb.toString());
        }

        return states.size();
    }
}