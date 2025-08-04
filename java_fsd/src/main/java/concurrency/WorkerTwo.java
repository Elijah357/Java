package concurrency;

public class WorkerTwo extends Thread{
    @Override
    public void run() {
        for (int i = 0; i < 5 ; i++) {
            System.out.println("\nWorker Two : " + i);
        }

    }
}
