
class Solution {
    public boolean isPrefixString(String s, String[] words) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            // Append current word
            sb.append(words[i]);

            // If length exceeds s, it cannot match
            if (sb.length() > s.length()) {
                return false;
            }

            // Check whether both strings are equal
            if (sb.toString().equals(s)) {
                return true;
            }
        }

        return false;
    }
}
