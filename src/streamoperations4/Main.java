package streamoperations4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));


        list.stream()
                .filter((elem)->{
                    System.out.println("Filter method called");
                    if(elem%2==0){
                        return true;
                    }
                    return false;
                })
                .map((elem)->{
                    System.out.println("Map method called");
                    return elem*elem;
                })
                .collect(Collectors.toList());


    }
}
