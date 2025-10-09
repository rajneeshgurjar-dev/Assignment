import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Task4 {
    public static void main(String[] args){
        String dirUrl = "D:\\innogent\\assignment5TerxtFile";
        File directory = new File(dirUrl);
        File[] textFiles = directory.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));

        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<Integer>> futures = new ArrayList<>();

        for (File file : textFiles) {
            Callable<Integer> task = () -> countLines(file);
            futures.add(executor.submit(task));
        }

        int totalLines = 0;
        for (Future<Integer> future : futures) {
            try {
                totalLines += future.get(); // get() blocks until result is ready
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        executor.shutdown();
        System.out.println("Total lines : " + totalLines);

    }
    public static int countLines(File file){
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            while (br.readLine() != null) count++;
            System.out.println(Thread.currentThread().getName() + " processed " + file.getName());
        } catch (IOException e) {
            System.err.println("Error reading file " + file.getName() + ": " + e.getMessage());
        }
        return count;
    }
}
