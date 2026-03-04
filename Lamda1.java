public class Lamda1 {
    interface a{
        void display();
    }
    interface b{
        void dis();
    }
    public static void main(String[] args) {
        a a1=() -> {
                System.out.println("hello buddy");
        };
        b b1=()->{
            System.out.println("hello");
        };
        a1.display();
        b1.dis();
    }
}
