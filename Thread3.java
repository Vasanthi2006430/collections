import java.util.*;
public class Thread3 {
    static class a implements Runnable{
        public void run() {
            for (int i=0;i<5;i++){
                System.out.println("❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️");
            }
        }
    }
    static class b implements Runnable{
        public void run() {
            for(int i=0;i<5;i++){
                System.out.println("💕💕💕💕💕💕💕💕💕💕💕💕");
            }
        }
    }
    static class c implements Runnable{
        public void run(){
            for(int i=0;i<5;i++){
                System.out.println("❣️❣️❣️❣️❣️❣️❣️❣️❣️❣️❣️❣️❣️");
            }
        }
    }

    public static void main(String[] args) {
        a a1=new a();
        b b1=new b();
        c c1=new c();
        Thread t1=new Thread(a1);
        Thread t2=new Thread(b1);
        Thread t3=new Thread(c1);
        t1.start();
        t2.start();
        t3.start();
    }
}
