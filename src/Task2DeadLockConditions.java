import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class A1 {
    public synchronized void show1() {
        System.out.println("class A show1 method");
    }

    public synchronized void show2(B1 b1) {
        System.out.println("class A show2 method");
        b1.show1();
    }
}
class B1{
    public synchronized void show1(){
        System.out.println("class B show1 method");
    }
    public synchronized void show2(A1 a1){
            System.out.println("class B show2 method");
            a1.show1();
    }
}
class C1 extends Thread{
    A1 a1;
    B1  b1;
    C1(A1 a1,B1 b1){
        this.a1=a1;
        this.b1=b1;
    }
    public void run(){
        a1.show2(b1);
    }
}
class D1 extends Thread{
    A1 a1;
    B1  b1;
    D1(A1 a1,B1 b1){
        this.a1=a1;
        this.b1=b1;
    }
    public void run(){
        b1.show2(a1);
    }
}
public class Task2DeadLockConditions {
    public static void main(String[] args){
        A1 a1 = new A1();
        B1  b1 = new B1();
        C1 c1 = new C1(a1,b1);
        D1 d1 = new D1(a1,b1);
        c1.start();
        d1.start();
    }
}

