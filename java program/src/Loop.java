public class Loop {


    void forLoop() {
        for (int num = 0; num < 3; num++) {
            System.out.println("Elijah");

        }
    }

    void whileLoop() {
        int num = 0;
        while (num<3){
            System.out.println("Elijah");
            num++;
        }
    }

    void doWhileLoop(){
        int num = 0;
         do{
             System.out.println("Francis is drinking");
             num++;
         }
         while (num<3);
    }


    public static void main(String[] args) {
        Loop loop = new Loop();
        //loop.whileLoop();
        //loop.forLoop();
        loop.doWhileLoop();



        for (int num = 1; num <3; ++num){
            System.out.println("000"+num);
        }
    }

}




