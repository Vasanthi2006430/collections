import java.util.Stack;

public class Stack1 {
    public static void main(String[] args) {
        Stack<Integer> stk=new Stack<>();
        stk.push(46);
        stk.push(34);
        stk.add(67);
        stk.add(45);
        System.out.println(stk);
        stk.remove(1);
        stk.pop();
        System.out.println(stk);
    }
}
