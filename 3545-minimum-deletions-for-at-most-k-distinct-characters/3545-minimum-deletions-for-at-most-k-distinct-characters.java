import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        Collections.sort(list);

        int deletions = 0;

        while (list.size() > k) {
            deletions += list.get(0);
            list.remove(0);
        }

        return deletions;
    }
}