package dsa.strings;

public class NumMatchingSubseq_792 {

    public static void main(String[] args) {
        NumMatchingSubseq_792 n = new NumMatchingSubseq_792();
        String[] words = {"ahjpjau","ja","ahbwzgqnuk","tnmlanowax"};
        System.out.println(n.numMatchingSubseq("dsahjpjauf", words));
    }

    public int numMatchingSubseq(String s, String[] words) {
        int count = 0;
        for (String word: words) {
            if (isSubsequence(s, word)) {
                count++;
            }
        }

        return count;
    }

    public boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                j++;
            }
            i++;
        }
        return j == t.length();
    }
}
