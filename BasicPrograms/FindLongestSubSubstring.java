package BasicPrograms;

public class FindLongestSubSubstring {
    public static void main(String[] args) {
        System.out.println("Welcome Bro!");
        String input = "abcab";
        String longestSubst = longestSubString(input, 2); // Allow up to 2 distinct characters
        System.out.println("The longest substring with at most two distinct characters is: " + longestSubst);
    }

    public static String longestSubString(String st, int maxDistinct) {
        if (st == null || st.isEmpty()) {
            return "";
        }

        int[] charCount = new int[128]; // ! Array to track character frequency
        int distinctCount = 0, maxLength = 0;
        int start = 0;
        String longestSubstring = "";

        for (int end = 0; end < st.length(); end++) {
            char currentChar = st.charAt(end);

            // ! Add the character to the window
            if (charCount[currentChar] == 0) {
                distinctCount++;
            }
            charCount[currentChar]++;

            // ! Shrink the window until we have at most maxDistinct distinct characters
            while (distinctCount > maxDistinct) {
                char startChar = st.charAt(start);
                charCount[startChar]--;
                if (charCount[startChar] == 0) {
                    distinctCount--;
                }
                start++;
            }

            // ! Update the longest substring if the current window is longer
            if (end - start + 1 > maxLength) {
                maxLength = end - start + 1;
                longestSubstring = st.substring(start, end + 1);
            }
        }

        return longestSubstring;
    }
}
