package primitivestreams;

import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args){
        IntStream intStream=IntStream.range(1,7);
        int sum=intStream.sum();
        System.out.println(sum);

        DoubleStream doublestream=DoubleStream.of(3.4,5.6,8.2,9.7);
        System.out.println(doublestream.average().getAsDouble());
    }
}
