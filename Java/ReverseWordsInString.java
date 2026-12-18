package Java;

import java.util.Arrays;
import java.util.List;
import java.util.Collections;

public class ReverseWordsInString {

    public String reverseWords(String s ){

        String trimmedString = s.trim();

        String[] arrStr = trimmedString.split("\\s+");

        List<String> listStr = Arrays.asList(arrStr);

        Collections.reverse(listStr);

        return String.join(" ", listStr);
    }
    public static void main(String[] args) {

    ReverseWordsInString obj = new ReverseWordsInString();

    String result = obj.reverseWords("  hello world java  ");

    System.out.println(result);
}
}
