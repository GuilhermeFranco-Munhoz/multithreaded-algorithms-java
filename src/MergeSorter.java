/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gfm08
 */
import java.util.*;

public class MergeSorter extends Thread {
    private List<Integer> list;

    // Constructor that receives the list to sort
    public MergeSorter(List<Integer> list) {
        this.list = list;
    }

    // Getter method to return the sorted list
    public List<Integer> getSorted() {
        return list;
    }

    @Override
    public void run() {
        // If the list has one or zero elements, it's already sorted
        if (list.size() <= 1) return;

        // Split the list into two halves
        int mid = list.size() / 2;
        List<Integer> leftPart = new ArrayList<>(list.subList(0, mid));
        List<Integer> rightPart = new ArrayList<>(list.subList(mid, list.size()));

        // Create new threads to sort each half
        MergeSorter left = new MergeSorter(leftPart);
        MergeSorter right = new MergeSorter(rightPart);

        left.start();
        right.start();

        // Wait for both threads to finish
        try {
            left.join();
            right.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Merge the two sorted halves into one sorted list
        list = merge(left.getSorted(), right.getSorted());
    }

    // Method to merge two sorted lists into one sorted list in descending order
    private List<Integer> merge(List<Integer> left, List<Integer> right) {
        List<Integer> merged = new ArrayList<>();
        int i = 0, j = 0;

        // Compare elements from both lists and add the larger one first
        while (i < left.size() && j < right.size()) {
            if (left.get(i) >= right.get(j)) {
                merged.add(left.get(i++));
            } else {
                merged.add(right.get(j++));
            }
        }

        // Add any remaining elements from the left list
        while (i < left.size()) merged.add(left.get(i++));

        // Add any remaining elements from the right list
        while (j < right.size()) merged.add(right.get(j++));

        return merged;
    }
}
