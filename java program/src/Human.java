public class Human {
    int age;
    String name;

    void setAge(){
        age = 4;
    }

    public static void main(String[] args) {
        Human favour = new Human();
        favour.setAge();
        System.out.println("Favour age is " + favour.age);


    }

}


