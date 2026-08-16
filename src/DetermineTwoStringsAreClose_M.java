import java.util.Arrays;

public class DetermineTwoStringsAreClose_M {
    public boolean closeStrings(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        }

        int[] freq1 = new int[26]; // Frequency array for word1
        int[] freq2 = new int[26]; // Frequency array for word2
        boolean[] present1 = new boolean[26]; // To track presence of characters in word1
        boolean[] present2 = new boolean[26]; // To track presence of characters in word2

        for (char c : word1.toCharArray()) {
            freq1[c - 'a']++;
            present1[c - 'a'] = true;
        }

        for (char c : word2.toCharArray()) {
            freq2[c - 'a']++;
            present2[c - 'a'] = true;
        }

        // Compare character frequencies
        for (int i = 0; i < 26; i++) {
            if ((freq1[i] == 0 && freq2[i] > 0) || (freq1[i] > 0 && freq2[i] == 0)) {
                return false; // Different characters
            }
        }

        // Compare sorted frequency lists
        Arrays.sort(freq1);
        Arrays.sort(freq2);
        if (!Arrays.equals(freq1, freq2)) {
            return false;
        }

        // Compare sets of characters
        for (int i = 0; i < 26; i++) {
            if (present1[i] != present2[i]) {
                return false; // Different characters
            }
        }

        return true;
    }
}
