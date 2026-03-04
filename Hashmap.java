import java.util.HashMap;

public class Hashmap {
    public static void main(String[] args) {
        HashMap<Integer,Character> h=new HashMap<>();
        h.put(1,'v');
        h.put(2,'a');
        h.put(3,'s');
        System.out.println(h);
        h.remove(2);
        System.out.println(h);
    }
}
