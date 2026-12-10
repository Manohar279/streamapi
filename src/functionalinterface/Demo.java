package functionalinterface;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Demo {
    public static void main(String[] args){
        Predicate<Integer> p=(num)->num%2==0;

        Function<Integer,Integer> f=(num)->num*num;

        Consumer<Integer> c=(num)->System.out.println(num);

        Supplier<Integer> s=()->(int)Math.random();

    }
}
