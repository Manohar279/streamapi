package streamoperations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Demo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));

        list.stream().forEach((elem) -> System.out.println(elem));

        list.stream()
                .filter((elem)->elem%2==0)
                .forEach((elem)->System.out.println(elem));

        list.stream()
                .filter((elem)->elem%2==0)
                .map((elem)->elem*elem)
                .forEach((elem)->System.out.println(elem));
    }
}
