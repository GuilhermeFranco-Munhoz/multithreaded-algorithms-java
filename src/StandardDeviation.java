/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author gfm08
 */
import java.util.List;
import java.util.concurrent.*;
import java.util.ArrayList;

public class StandardDeviation {

    // Calculates the standard deviation of a list of integers using multiple threads
    public static double calculate(List<Integer> data, int numThreads) throws InterruptedException, ExecutionException {
        int size = data.size();

        // First, calculate the mean (average) of the data
        double sum = 0;
        for (int value : data) {
            sum += value;
        }
        double mean = sum / size;

        // Prepare a thread pool to process the squared differences in parallel
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);
        List<Future<Double>> futures = new ArrayList<>();

        // Split the data into chunks, one for each thread
        int chunkSize = size / numThreads;

        for (int i = 0; i < numThreads; i++) {
            int start = i * chunkSize;
            int end = (i == numThreads - 1) ? size : start + chunkSize;

            // Each thread calculates the sum of squared differences for its chunk
            Future<Double> future = executor.submit(() -> {
                double partialSum = 0;
                for (int j = start; j < end; j++) {
                    double diff = data.get(j) - mean;
                    partialSum += diff * diff;
                }
                return partialSum;
            });

            futures.add(future); // Store the future result
        }

        // Shut down the executor and wait for all threads to complete
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        // Combine all the partial results from the threads
        double totalSquaredDiffs = 0;
        for (Future<Double> future : futures) {
            totalSquaredDiffs += future.get(); // Get result from each thread
        }

        // Return the final standard deviation result
        return Math.sqrt(totalSquaredDiffs / size);
    }
}
