public class Phone {
    String color = "Black";
    String size = "Medium";
    String type = "Samsung";


    Phone getPhone() {
        return new Phone();
    }


    String getPhonecolor () {
        return "Black";
    }

    public static void main(String[] args) {
        Phone samsungphone = new Phone();
        System.out.println("----Samsung----");
        System.out.println(samsungphone.color);
        System.out.println(samsungphone.size);
        System.out.println(samsungphone.type);
    }
    
}
