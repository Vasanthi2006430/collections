import java.util.LinkedList;
public class Linked {
        public static void main(String[] args) {
            LinkedList<Integer> l=new LinkedList<>();
            l.add(65);
            l.add(34);
            l.add(87);
            System.out.println(l);
            l.remove(2);
            System.out.println(l);
        }
}
