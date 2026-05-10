package PairLearn;
import java.util.Objects;

public class Main{
    public static void main(String[] args){
        Pair<Integer,String> pair1 = new Pair(10,"hello");
        System.out.println(pair1.toString());
        System.out.println(pair1.getFirst());
        System.out.println(pair1.getSecond());
        Pair<Pair,String> pair2 = new Pair(pair1,"world");
        System.out.println(pair2.toString());
        System.out.println(pair2.getFirst());
        System.out.println(pair2.getSecond());;
    }
}
