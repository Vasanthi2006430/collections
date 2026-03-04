import java.util.ArrayList;
import java.util.Iterator;

public class Iterators {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();
        a.add("cse");
        a.add("eee");
        a.add("ece");
        Iterator<String> it = a.iterator();
        try {
            while (it.hasNext()) {
                System.out.println(it.next());
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}