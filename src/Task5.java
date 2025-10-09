import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class ReadWriteProblem{
    private int num=0;

    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private final Lock readLock=lock.readLock();
    private final Lock writeLock=lock.writeLock();

    public int readNum(){
        readLock.lock();
        try {
            return num;
        }
        finally{
            readLock.unlock();

        }

    }

    public void writeNum(int num){
        writeLock.lock();
        try{
            this.num=num;
            Thread.sleep(50);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        finally{
            writeLock.unlock();
        }
    }



}
public class Task5 {
    public static void main(String[] args){
        ReadWriteProblem rwp = new ReadWriteProblem();

        Runnable readThread = () ->{
            for(int i=0;i<10;i++){
                System.out.println(Thread.currentThread().getName() + "Number readed : " +  rwp.readNum());
            }
        };
        Runnable writeThread = () ->{
            for(int i=0;i<10;i++){
                rwp.writeNum(i);
                System.out.println(Thread.currentThread().getName() + "Number written ready ro use");
            }
        };

        Thread writerTread= new Thread(writeThread,"Write Thread ->");
        Thread readerTread1=new Thread(readThread,"Read Thread 1 ->");
        Thread readerTread2=new Thread(readThread,"Read Thread 1 ->");

        writerTread.start();
        readerTread1.start();
        readerTread2.start();

        try {
            writerTread.join();
            readerTread1.join();
            readerTread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("All Done Final Num Value is : " + rwp.readNum());
    }
}
