package dsa.strings;

import java.util.ArrayList;
import java.util.List;

public class ReorderSpaces_1592 {

    public static void main(String[] args) {
        ReorderSpaces_1592 r = new ReorderSpaces_1592();
        System.out.println(r.reorderSpaces("  hello"));
    }

    public String reorderSpaces(String text) {
        int spacesCount = 0;
        List<String> words = new ArrayList<>();
        String[] splitWords = text.split("\\s");
        for (String word: splitWords) {
            if (!word.equals(" ") && !word.isEmpty()) {
                words.add(word);
            }
        }
        for (char ch: text.toCharArray()) {
            if (ch == ' ') {
                spacesCount++;
            }
        }

        int betweenSpaces = (words.size() - 1) == 0 ? 0 : spacesCount / (words.size() - 1);
        int extraSpacesAtEnd = (words.size() - 1) == 0 ? 0 : spacesCount % (words.size() - 1);

        StringBuilder result = new StringBuilder();

        if (words.size() == 1) {
            result.append(words.get(0));
            result.append(" ".repeat(Math.max(0, spacesCount)));
            return result.toString();
        }

        for (int i = 0; i < words.size(); i++) {
            result.append(words.get(i));
            if (i == words.size()-1) {
                continue;
            }
            result.append(" ".repeat(Math.max(0, betweenSpaces)));
        }

        result.append(" ".repeat(Math.max(0, extraSpacesAtEnd)));
        return result.toString();
    }
}
