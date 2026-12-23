class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;

        while (i < words.length) {
            int j = i;
            int totalChars = 0;

            while (j < words.length &&
                   totalChars + words[j].length() + (j - i) <= maxWidth) {
                totalChars += words[j].length();
                j++;
            }

            int count = j - i;
            int spaces = maxWidth - totalChars;
            StringBuilder line = new StringBuilder();

            if (j == words.length || count == 1) {
                for (int k = i; k < j; k++) {
                    line.append(words[k]);

                    if (k < j - 1) {
                        line.append(" ");
                    }
                }

                while (line.length() < maxWidth) {
                    line.append(" ");
                }
            } else {
                int gaps = count - 1;
                int spacesPerGap = spaces / gaps;
                int extraSpaces = spaces % gaps;

                for (int k = i; k < j; k++) {
                    line.append(words[k]);

                    if (k < j - 1) {
                        int currentSpaces = spacesPerGap;

                        if (extraSpaces > 0) {
                            currentSpaces++;
                            extraSpaces--;
                        }

                        line.append(" ".repeat(currentSpaces));
                    }
                }
            }

            result.add(line.toString());
            i = j;
        }

        return result;
    }
}