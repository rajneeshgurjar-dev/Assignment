import java.util.Scanner;

class SharedResource{
    int i=0;
    int n;
    boolean x[];

    SharedResource(){
        x=new boolean[10];
    }

    SharedResource(int n){
        this.n=n;
        x=new boolean[n];
    }

    boolean flag;
    public synchronized void produce(){
        if(flag){
            try{wait();}catch (Exception e) {}
        }

        for(int i=0;i<n;i++){
            if(x[i]!=true){
                x[i]=true;
            }
            if(i==n-1){
                System.out.println(" Resource is filled ready to use");
            }
        }
        try{Thread.sleep(500);}catch(Exception e){}
        flag = true;
        notify();
    }
    public synchronized void consume(){
        int i=1;
            if (!flag) {
                try {
                    wait();
                } catch (Exception e) {
                }
            }
            int n1 = (int) Math.random() * (n - 1);
            x[n1] = false;
            System.out.println("resource is used by consumer");
            i++;

       try{Thread.sleep(500);}catch(Exception e){}
        flag = false;
        notify();
    }
}

class Producer implements Runnable{
    private SharedResource sr;
    public Producer(SharedResource sr){
        this.sr = sr;
    }
    @Override
    public void run() {
        //System.out.println(Thread.currentThread().getName()+ " started");
        for(int i=1;i<=10;i++){
            sr.produce();
        }
    }
}

class Consumer implements Runnable{
    private SharedResource sr;
    public Consumer(SharedResource sr){
        this.sr = sr;

    }
    @Override
    public void run() {
        //System.out.println(Thread.currentThread().getName()+ " started");
        for(int i=1;i<=10;i++){
            sr.consume();
        }
    }
}
public class Assign2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Buffer Size greater than 10 for Producer : ");
        int n = input.nextInt();
        System.out.println("----------------------------------------------------");
        SharedResource sr = new SharedResource(n);
        Producer p = new Producer(sr);
        Consumer c = new Consumer(sr);
        Thread t1 = new Thread(p,"Producer Thread");
        Thread t2 = new Thread(c, "Consumer Thread");
        t1.start();
        t2.start();
    }
}
