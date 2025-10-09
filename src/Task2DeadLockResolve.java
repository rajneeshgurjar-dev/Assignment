import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class A {
//    Lock lock = new ReentrantLock();
    Lock lock;
    A(Lock lock){
        this.lock = lock;
    }
    public boolean show1() {
        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                try {
                    System.out.println(Thread.currentThread().getName() + " -> class A show1() executed");
                    return true;
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " -> class A show1() lock busy, giving up");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void show2(B b1){
        int attempts=0;
        while(attempts<3) {
            try {
                if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                    try {
                        System.out.println(Thread.currentThread().getName() + "class A show2 method acquire Lock");
                        if (b1.show1()) {
                            System.out.println(Thread.currentThread().getName() + " -> class A show2() completed");
                        } else {
                            System.out.println(Thread.currentThread().getName() + " -> could not execute B.show1()");
                        }
                    } finally {
                        lock.unlock();
                        break;
                    }
                 }else {
                    System.out.println("lock is aquired by other thread we will retry after some time");
                    attempts++;
                    try{Thread.sleep(200);}catch (Exception e){}
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        if(attempts==3) {
            System.out.println(Thread.currentThread().getName() + "class A show2 method gave up after 3 attempts");
        }
    }
}

class B{
//    Lock lock=new ReentrantLock();
    Lock lock;
    B(Lock lock){
        this.lock = lock;
    }
    public boolean show1() {
        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                try {
                    System.out.println(Thread.currentThread().getName() + " -> class B show1() executed");
                    return true;
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " -> class B show1() lock busy, giving up");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }
    public void show2(A a1){
        int attemts=0;
        while(attemts<3) {
            try {
                if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                    try {
                        System.out.println(Thread.currentThread().getName() + "class B show2 method acquire Lock");
                        if (a1.show1()) {
                            System.out.println(Thread.currentThread().getName() + " -> class B show2() completed");
                        } else {
                            System.out.println(Thread.currentThread().getName() + " -> could not execute A.show1()");
                        }
                    } finally {
                        lock.unlock();
                        break;
                    }
                } else {
                    System.out.println("lock is aquired by other thread we will retry after some time");
                    attemts++;
                    try{Thread.sleep(200);}catch (Exception e){}
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if(attemts==3) {
            System.out.println(Thread.currentThread().getName() + "class B show2 method gave up after 3 attempts");
        }
    }
}
class C extends Thread{
    A a1;
    B  b1;
    C(A a1,B b1){
        this.a1=a1;
        this.b1=b1;
    }
    public void run(){

        a1.show2(b1);
    }
}
class D extends Thread{
    A a1;
    B  b1;
    D(A a1,B b1){
        this.a1=a1;
        this.b1=b1;
    }
    public void run(){
        b1.show2(a1);
    }
}
public class Task2DeadLockResolve {
    public static void main(String[] args){
        Lock lock = new ReentrantLock();
        A a1=new A(lock);
        B b1=new B(lock);
        C c1=new C(a1,b1);
        D d1=new D(a1,b1);
        c1.setName("C Thread");
        d1.setName("D Thread");
        c1.start();
        d1.start();
    }
}
