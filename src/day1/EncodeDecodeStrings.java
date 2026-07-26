package day1;

import java.util.ArrayList;
import java.util.List;

public class EncodeDecodeStrings {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            // Prefix each string with its length so decode can split unambiguously
            // even if the string itself contains the '#' delimiter.
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(str.substring(i, j));
            String value = str.substring(j + 1, j + 1 + length);
            result.add(value);
            i = j + 1 + length;
        }
        return result;
    }
}
