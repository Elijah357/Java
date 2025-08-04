package concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPool {
    public static void main(String[] args) {
        ExecutorService service = Executors.newFixedThreadPool(10);
        service.submit(()-> {
            for (int i = 0; i < 10; i++){
                System.out.println("first task : " + i);
            }
        });

        service.submit(()-> {
            for (int i = 0; i < 10; i++){
                System.out.println("second task : " + i);
            }
        });
    }
}
