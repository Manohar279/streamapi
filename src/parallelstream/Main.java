package parallelstream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<String> names=new ArrayList<>(Arrays.asList("Arjun","Avinash","Surya","Anubhav","Anand","Ravi","Mano","Rohit","Kohli","Charan"));

        names.parallelStream()
                .filter((str)->str.startsWith("A"))
                .forEach((name)->System.out.println(name));
    }
}
