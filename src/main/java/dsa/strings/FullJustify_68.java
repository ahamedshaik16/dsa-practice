package dsa.strings;

import java.util.ArrayList;
import java.util.List;

public class FullJustify_68 {

    public static void main(String[] args) {

        FullJustify_68 f = new FullJustify_68();
        String[] words = {"This", "is", "an", "example", "of", "text", "justification."};
        int maxWidth = 16;
        System.out.println(f.fullJustify(words, maxWidth));

    }

    public List<String> fullJustify(String[] words, int maxWidth) {

        List<String> result = new ArrayList<>();

        int i = 0;
        int n = words.length;

        while (i < n) {
            int lettersCount = words[i].length();

            int j = i + 1;
            int pits = 0;
            while (j < n && (words[j].length() + lettersCount + pits + 1) <= maxWidth) {
                lettersCount += words[j].length();
                j++;
                pits++;
            }

            int remainingPits = maxWidth - lettersCount;
            int equalSpaces = (pits == 0) ? 0 : (remainingPits / pits);
            int extraSpaces = (pits == 0) ? 0 : (remainingPits % pits);

            if ( j == n) {
                equalSpaces = 1;
                extraSpaces = 0;
            }

            result.add(findLine(i, j, equalSpaces, extraSpaces, words, maxWidth));
            i = j;
        }

        return result;
    }


    public String findLine(int i, int j, int equalSpaces, int extraSpaces, String[] words, int maxWidth) {
        StringBuilder s = new StringBuilder();
        for (int k = i; k < j; k++) {
            s.append(words[k]);

            if ( k == j - 1) {
                continue;
            }

            s.append(" ".repeat(Math.max(0, equalSpaces)));

            if (extraSpaces > 0) {
                s.append(" ");
                extraSpaces--;
            }
        }

        while (s.length() < maxWidth) {
            s.append(" ");
        }

        return s.toString();
    }

}
