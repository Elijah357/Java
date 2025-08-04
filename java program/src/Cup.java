public class Cup {
    String color = "Grey";
    String size = "Large";
    String type = "GlassCup";


    Cup getCup() {
        return new Cup();
    }

    String getCupcolor () {
        return "Grey";
    }

    public static void main(String[] args) {
        Cup glasscup = new Cup();
        System.out.println("----Glass Cup----");
        System.out.println(glasscup.color);
        System.out.println(glasscup.size);
        System.out.println(glasscup.type);
    }

}


