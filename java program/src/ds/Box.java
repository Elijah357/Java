package ds;

public class Box<A> {
    A boxing(A num){
        return num;
    }

    public static void main(String[] args) {
        Box<Integer> boxOne = new Box<>();
        boxOne.boxing(5);
        Box<String> boxTwo = new Box<>();
        System.out.println(boxTwo.boxing("Francis"));


    }
}
