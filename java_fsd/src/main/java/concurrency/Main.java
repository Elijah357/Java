package concurrency;

public class Main {
    public static void main(String[] args) {
        WorkerOne workerOne = new WorkerOne();
        workerOne.start();
        WorkerTwo workerTwo = new WorkerTwo();
        workerTwo.start();

        WorkerThree workerThree = new WorkerThree();
        Thread thread = new Thread(workerThree);
        thread.start();
    }
}
