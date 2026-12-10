package streamoperations3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));

        Stream<Integer> s=list.stream();

                s.filter((elem)->elem%2==0)
                .map((elem)->elem*elem)
                .collect(Collectors.toList());

                s.filter((elem)->elem%3==0);
    }
}
