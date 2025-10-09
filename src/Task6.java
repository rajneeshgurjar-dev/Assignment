import java.util.Scanner;
import java.util.concurrent.Semaphore;

class CarParking{
    Semaphore sem;
    CarParking(int num){
        sem=new Semaphore(num);
    }

    public void parking(String carName){
        try {
            System.out.println(carName + " is waiting for a parking spot");
            sem.acquire();
            System.out.println(carName + " got a spot and parked");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            System.out.println(carName + " is leaving the spot.");
            sem.release();
        }
    }

}
public class Task6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of Parking lot to park Car: ");
        int num=input.nextInt();
        CarParking parkingLot=new CarParking(num);
        for(int  i=0;i<num+4;i++) {
            new Thread(() -> parkingLot.parking("Car")).start();
        }
    }
}
