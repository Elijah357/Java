package Basics;

public class Name {
    String firstName = "Elijah";
    static String nickName = "Elite";
    String lastName = "Emmanuel";
    int name = 123;


    void displayName(){
        System.out.println("-----Name--------\n " + firstName + " " + lastName);
    }

    public static void main(String[] args) {
     //   Name name = new Name();
      //  System.out.println(name.firstName);
       // name.displayName();
        System.out.println(Name.nickName);

    }



}
