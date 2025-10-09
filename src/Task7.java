import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


public class Task7 {
    public static void main(String[] args) throws InterruptedException, ExecutionException{
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Number For Which You Have to Check : ");

        int totalNumber=input.nextInt();
        List<Integer> numberList = IntStream.range(0,totalNumber).boxed().toList();

        //------ Executor Service ------
        int numThreads = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);
        List<Future<Long>> futures = new ArrayList<>();

        int chunkSize = totalNumber / numThreads;
        long executorServiceStart = System.currentTimeMillis();

        for (int t = 0; t < numThreads; t++) {
            final int start = t * chunkSize;
            final int end = (t == numThreads - 1) ? totalNumber : start + chunkSize;

            futures.add(executor.submit(() -> {
                long sum = 0;
                for (int i = start; i < end; i++) {
                    sum += numberList.get(i);
                }
                return sum;
            }));
        }

        long totalSum = 0;
        for (Future<Long> f : futures) totalSum += f.get();

        long executorServiceEnd = System.currentTimeMillis();
        executor.shutdown();

        System.out.println("ExecutorService Sum Time Taken : " + (executorServiceEnd-executorServiceStart));


        //------ Parallel Stream ------
        long parallelStart = System.currentTimeMillis();
        long parallelSum = numberList.parallelStream().mapToLong(i->{
            //try{Thread.sleep(10);}catch(InterruptedException e){}
            return i;
        }).sum();
        long parallelEnd = System.currentTimeMillis();
        System.out.println("Parallel Sum Time Taken : " + (parallelEnd-parallelStart));


    }
}
