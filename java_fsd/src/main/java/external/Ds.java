package external;

import org.apache.commons.collections4.Bag;
import org.apache.commons.collections4.BidiMap;
import org.apache.commons.collections4.bag.HashBag;
import org.apache.commons.collections4.bidimap.TreeBidiMap;

public class Ds {


    public static void bagging () {
        Bag<String> bag = new HashBag();
        bag.add("francis");
        bag.add("francis");
        bag.add("odogwu");
        System.out.println(bag.getCount("francis"));
    }

    public static void bidiMap () {
        BidiMap<Integer, String> bidiMap = new TreeBidiMap<>();
        bidiMap.put(1,"one");
        bidiMap.put(2,"two");
        bidiMap.put(3,"one");
        System.out.println(bidiMap.get(1));
        System.out.println(bidiMap.getKey("one"));
    }




    public static void main(String[] args) {
        bagging();
    }


}
