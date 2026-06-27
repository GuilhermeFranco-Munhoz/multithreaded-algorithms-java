/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author gfm08
 */

import java.io.*; 
import java.util.*;
import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) {
        List<List<Integer>> matrix = new ArrayList<>();

        // Read data from the CSV file into a 2D list (matrix)
        try (BufferedReader br = new BufferedReader(new FileReader("data.csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                List<Integer> row = new ArrayList<>();
                for (String value : values) {
                    row.add(Integer.parseInt(value.trim()));
                }
                matrix.add(row);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Flatten the 2D matrix into a single list for tasks 1 and 3
        List<Integer> flatList = new ArrayList<>();
        for (List<Integer> row : matrix) {
            flatList.addAll(row);
        }

        // Print the flattened list to confirm values are loaded correctly
        System.out.println("Flattened List:");
        System.out.println(flatList);

        // Calculate standard deviation using multiple threads
        try {
            double stdDev = StandardDeviation.calculate(flatList, 4); // Using 4 threads
            System.out.println("Standard Deviation: " + stdDev);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        // Prepare two 5x5 matrices for the matrix multiplication task
        int size = 5;
        int[][] matrixA = new int[size][size];
        int[][] matrixB = new int[size][size];

        // Fill matrix A using the first 5 rows of the input
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrixA[i][j] = matrix.get(i).get(j);
            }
        }

        // Fill matrix B using the next 5 rows of the input
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrixB[i][j] = matrix.get(i + size).get(j);
            }
        }

        // Print matrix A
        System.out.println("Matrix A:");
        for (int[] row : matrixA) {
            System.out.println(Arrays.toString(row));
        }

        // Print matrix B
        System.out.println("Matrix B:");
        for (int[] row : matrixB) {
            System.out.println(Arrays.toString(row));
        }

        // Multiply matrices A and B using 5 threads (1 thread per row)
        try {
            int[][] product = MatrixMultiplier.multiply(matrixA, matrixB, 5);
            System.out.println("Matrix A × B = ");
            for (int[] row : product) {
                System.out.println(Arrays.toString(row));
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Use threaded merge sort to sort the flattened list in descending order
        MergeSorter sorter = new MergeSorter(flatList);
        sorter.start();

        // Wait for the merge sort to finish and then print the result
        try {
            sorter.join();
            List<Integer> sorted = sorter.getSorted();
            System.out.println("Sorted List (Descending):");
            System.out.println(sorted);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
