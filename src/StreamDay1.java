import java.util.*;
import java.util.stream.Collectors;


public class StreamDay1 {

    public static void main(String[] args) {

        List<String> list = List.of("ankit", " ashish", "yogesh    ", "anurag", "", " akshat  ", "om");

        List<String> str = list.stream()
                            .filter(s -> !s.isBlank())
                            .map(String::trim)
                            .map(String::toUpperCase)
                            .sorted(Comparator.comparingInt(String::length))
                            .collect(Collectors.toList());

        System.out.println(str);

    }
}
