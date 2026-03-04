import java.util.LinkedList;
import java.util.Queue;

public class Queue1 {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        q.add(65);
        q.add(34);
        q.add(87);
        System.out.println(q);
        System.out.println(q.peek());
        q.remove(34);
        System.out.println(q);
    }
}
