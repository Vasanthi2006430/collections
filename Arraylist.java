import java.util.ArrayList;
public class Arraylist{
    public static void main(String[] args) {
        ArrayList<String> a=new ArrayList<>();
        a.add("cse");
        a.add("eee");
        a.add("ece");
        System.out.println(a);
        a.remove(2);
        System.out.println(a);
    }
}
