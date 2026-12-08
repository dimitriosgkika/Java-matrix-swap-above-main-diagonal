package com.company;

import java.util.Random;

public class Matrix {
    private static final Random RANDOM = new Random();

    private String name;
    private int[][] elements;

    public Matrix(String name, int numberOfRows, int numberOfCols) {
        this.name = name;
        elements = new int[numberOfRows][numberOfCols];
    }

    // Fills the matrix with random integers in [a, b]
    void randomElements(int a, int b) {
        for (int i = 0; i < elements.length; i++) {
            for (int j = 0; j < elements[i].length; j++) {
                elements[i][j] = RANDOM.nextInt(b - a + 1) + a;
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder();
        text.append(name).append("\n");

        for (int i = 0; i < elements.length; i++) {
            for (int j = 0; j < elements[i].length; j++) {
                text.append(String.format("%6d", elements[i][j]));
            }
            text.append("\n");
        }
        return text.toString();
    }

    // True if both matrices have the same number of rows and columns
    private boolean sameDimensions(Matrix other) {
        if (this.elements.length != other.elements.length) {
            return false;
        }
        for (int i = 0; i < elements.length; i++) {
            if (this.elements[i].length != other.elements[i].length) {
                return false;
            }
        }
        return true;
    }

    // Swaps the elements above the main diagonal (j > i) between this matrix and other
    public void swapElements(Matrix other) {
        if (!sameDimensions(other)) {
            System.out.println("The matrices do not have the same dimensions");
            return;
        }

        for (int i = 0; i < elements.length; i++) {
            for (int j = i + 1; j < elements[i].length; j++) {
                int temp = this.elements[i][j];
                this.elements[i][j] = other.elements[i][j];
                other.elements[i][j] = temp;
            }
        }
    }

    // Prints this matrix
    public void printArray() {
        System.out.println(this);
    }
}


