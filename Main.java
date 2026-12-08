package com.company;

public class Main {

    public static void main(String[] args) {
        // Create two 4x4 matrices
        Matrix matrixA = new Matrix("Matrix A", 4, 4);
        Matrix matrixB = new Matrix("Matrix B", 4, 4);

        // Fill them with random integers in [-10, 10]
        matrixA.randomElements(-10, 10);
        matrixB.randomElements(-10, 10);

        // Print the original matrices
        System.out.println("Before the swap:");
        matrixA.printArray();
        matrixB.printArray();

        // Swap the elements above the main diagonal (changes both matrices)
        matrixA.swapElements(matrixB);

        // Print the matrices after the swap
        System.out.println("After the swap:");
        matrixA.printArray();
        matrixB.printArray();
    }
}
