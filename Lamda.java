public class Lamda {
    interface a{
        void display();
        void dis();
    }

    public static void main(String[] args) {
        a a1=new a(){
            public void display(){
                System.out.println("hello buddy");
            }
            public void dis(){
                System.out.println("hello");
            }
        };
        a1.display();
        a1.dis();
    }
}
