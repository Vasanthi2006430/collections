import java.util.HashSet;

public class Hashset {
    public static void main(String[] args) {
        HashSet<Integer> h=new HashSet<>();
        h.add(45);
        h.add(56);
        h.add(78);
        System.out.println(h);
        h.remove(56);
        System.out.println(h);

    }
}
