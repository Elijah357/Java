package sing;

public class Transaction {
        private double balance;

        Transaction(double balance){
            this.balance = balance;
        }

        public synchronized void withdraw(){
            if (balance > 0){
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                balance--;
                System.out.println(Thread.currentThread().getName() + "withdrawn and balance is : "+ balance);
            }
        }

        public static void main(String[] args) {
            sing.Transaction transaction =new sing.Transaction(10);

            new Thread(()->{
                for (int i = 0; i < 5; i++) {
                    transaction.withdraw();
                }
            }).start();

            new Thread(()->{
                for (int i = 0; i < 5; i++) {
                    transaction.withdraw();
                }
            }).start();

        }
    }

