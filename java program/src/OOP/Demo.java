package OOP;

public class Demo {
    int value;

    public Demo (int value ){
        System.out.println("Value");
    }
    public Demo (int value, int anotherValue ) {
        System.out.println("Value and anotherValue");
    }
    private int pin = 988723;

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

}
