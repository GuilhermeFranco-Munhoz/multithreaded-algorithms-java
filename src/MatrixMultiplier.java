/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gfm08
 */
import java.util.concurrent.*;

public class MatrixMultiplier {

    // Multiplies two square matrices A and B using multiple threads
    public static int[][] multiply(int[][] A, int[][] B, int numThreads) throws InterruptedException {
        int size = A.length;
        int[][] result = new int[size][size];

        // Create a fixed thread pool with the given number of threads
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);

        // For each row in the result matrix, assign a thread to compute it
        for (int i = 0; i < size; i++) {
            int row = i; // Needed because the variable must be effectively final in the lambda
            executor.execute(() -> {
                // Calculate one row of the result matrix
                for (int col = 0; col < size; col++) {
                    int sum = 0;
                    for (int k = 0; k < size; k++) {
                        sum += A[row][k] * B[k][col];
                    }
                    result[row][col] = sum; // Store the result
                }
            });
        }

        // Shut down the executor and wait for all threads to finish
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        // Return the completed result matrix
        return result;
    }
}
