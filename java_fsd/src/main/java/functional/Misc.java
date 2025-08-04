package functional;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Misc {
    public static void main(String[] args) {
        Runnable runnable = () -> {
        };

        Consumer<String> printConsumer = t-> System.out.println(t);
        printConsumer.accept("how");
        List<String> cities = Arrays.asList("Sydney", "Dhake", "New york", "london");

    }

}
