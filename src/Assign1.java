import java.util.Scanner;

class EvenOdd{
    private int n;
    int i=1;
    EvenOdd(int n){
        this.n = n;
    }
    public synchronized void even(){
//        System.out.println("Even");

        while(i<n){
            if(i%2!=0){
                try {wait();} catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println(Thread.currentThread().getName()+" -> "+i++);
            try{Thread.sleep(500);} catch (InterruptedException e){
                e.printStackTrace();
            }
            notify();
        }
    }
    public synchronized void odd(){
        while(i<n){
//            System.out.println("odd");
            if(i%2==0) {
                try {wait();} catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println(Thread.currentThread().getName()+" -> "+i++);
            try{Thread.sleep(500);} catch (InterruptedException e){
                e.printStackTrace();
            }
            notify();
        }
    }
}
public class Assign1 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number : ");
        int n = sc.nextInt();
        EvenOdd ev = new EvenOdd(n);
        Thread even = new Thread(()->ev.even(),"Even Number");
        Thread odd = new Thread(()->ev.odd(),"Odd Number");
        even.start();
        odd.start();
        even.join();
        odd.join();
        System.out.println("\nTask End");
    }
}

















//--------------------------------------Using Sleep------------------------------------------------
//class Even implements Runnable{
//    int n;
//    Even(){
//        n=10;
//    }
//    Even(int n){
//        this.n = n;
//    }
//    @Override
//    public void run() {
//        for(int i=1;i<=n;i++){
//            try{Thread.sleep(1000);}catch (Exception e){}
//            if(i%2==0){
//                System.out.println("Even -> "+i);
//            }
//        }
//    }
//}
//class Odd implements Runnable{
//    int n;
//    Odd(){
//        n=10;
//    }
//    Odd(int n){
//        this.n=n;
//    }
//    @Override
//    public void run() {
//        for(int i=1;i<=n;i++){
//            try{Thread.sleep(1000);}catch(Exception e){}
//            if(i%2==1){
//                System.out.println("Odd -> "+i);
//            }
//        }
//    }
//}
//public class Assign1 {
//    public static void main(String[] args) {
//        Even even=new Even();
//        Odd odd=new Odd();
//        Thread t1=new Thread(even);
//        Thread t2=new Thread(odd);
//        t1.start();
//        t2.start();
//    }
//}

