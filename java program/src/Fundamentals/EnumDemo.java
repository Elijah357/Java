package Fundamentals;

public class EnumDemo {
    byte a = 3;
    short b = 4;
    long c = 5L;
    float d = 5.0F;
    double e = 5.0;

    int age;

    EnumDemo(int ages){
        this.age = ages;
    }

    final double PI = 3.142;


    enum Day {
        Sunday(0), Monday(1), Tuesday(2), Wednesday(3),
        Thursday(4), Friday(5), Saturday(6);

        int subject;

        Day(int subject) {
            this.subject = subject;
        }
        public void display() {
            System.out.println(subject);
        }
    }


    public void showAge(){
        System.out.println("age is  " + age );
        int a = 1;
        byte b = (byte) a;
        double c = 4.0;
        Double d = 5.0;
        long e = d.longValue();
        Float f = 6.0F;
        double z = f.doubleValue();
        int q = 4;
        Integer t = q;
        Double dd = 5.0;
        double ff = dd;
    }


    public static void main(String[] args) {
        EnumDemo enumDemo = new EnumDemo(15);
        enumDemo.showAge();
        System.out.println(Day.Sunday);
        System.out.println(Day.Sunday.subject);
    }
}
