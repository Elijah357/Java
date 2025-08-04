public class Ball {
    String color = "yellow";
    String size = "medium";
    double radius;

    Ball getBall() {
        return new Ball();
    }

    String getBallcolor() {
        return "yellow";
    }

    void setColor() {

    }

    public static void main(String[] args) {
        Ball tennisBall = new Ball();
        System.out.println("---Tennis  Ball---");
        System.out.println(tennisBall.color);
        System.out.println(tennisBall.size);
        System.out.println(tennisBall.radius);
        tennisBall.radius = 2.3;
        System.out.println(tennisBall.radius);

        Ball basketBall = new Ball();
        System.out.println(" Basket Ball");
        System.out.println(basketBall.size);
        System.out.println(basketBall.color);
        System.out.println(basketBall.radius);
        basketBall.radius = 3.3;
        System.out.println(basketBall.radius);





    }

}


