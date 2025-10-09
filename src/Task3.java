import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.concurrent.*;

class DbConnection implements Callable<Statement>{
    private final CountDownLatch latch;

    DbConnection(CountDownLatch latch) {
        this.latch = latch;
    }

    @Override
    public Statement call() throws Exception {
        Connection con = null;
        Statement st=null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql:///iclass", "root", "Root");
            st = con.createStatement();
            System.out.println("Statement Object is created ready to use. ");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally{
            con.close();
            latch.countDown();
        }
        return st;
    }
}

public class Task3 {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int numberOfThreads = 4;
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfThreads);

        CountDownLatch latch = new CountDownLatch(numberOfThreads);

        executorService.submit(new DbConnection(latch));
        executorService.submit(new DbConnection(latch));
        executorService.submit(new DbConnection(latch));
        executorService.submit(new DbConnection(latch));

        latch.await();

        System.out.println("\n-----All thread work done-----");
        executorService.shutdown();
    }
}
