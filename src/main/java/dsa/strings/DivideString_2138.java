package dsa.strings;

import java.util.Arrays;

public class DivideString_2138 {

    public static void main(String[] args) {
        DivideString_2138 d = new DivideString_2138();
        String[] result = d.divideString("ctoyjrwtngqwt",8, 'x');
        System.out.println(Arrays.toString(result));
    }

    public String[] divideString(String s, int k, char fill) {
        int resultLength = s.length() / k;
        int extraLength = ((s.length() % k)  == 0) ? 0 : ((s.length() % k) > k ? (s.length() % k) : 1);
        int totalLength = resultLength + extraLength;
        String[] result = new String[totalLength];

        int n = s.length();
        int j = 0;
        for (int i = 0; i < n; i= i+k) {
            if (i+k <= n) {
                String word = s.substring(i, i+k);
                result[j] = word;
            } else {
                String word = s.substring(i);
                result[j] = s.substring(i) + String.valueOf(fill).repeat(k - word.length());
            }
            j++;
        }

        return result;
    }
}
