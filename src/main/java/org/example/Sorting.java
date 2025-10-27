package org.example;

import java.util.Arrays;

class SortSearch {

    int[] data;
    int n;

    public SortSearch(int[] data) {
        this.data = data;
        this.n = data.length;
    }

    // ---------------------- BUBBLE SORT ----------------------
    public void bubbleSort() {
        int z = 0;
        for (int j = n - 1; j > 0; j--) {
            System.out.print("Lintasan " + (++z) + " : ");
            for (int i = 0; i < j; i++) {
                if (data[i] > data[i + 1]) {
                    int temp = data[i];
                    data[i] = data[i + 1];
                    data[i + 1] = temp;
                }
            }
            show();
        }
    }

    // ---------------------- SELECTION SORT ----------------------
    public void selectionSort() {
        int z = 0;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (data[j] < data[minIndex]) {
                    minIndex = j;
                }
            }
            // Tukar elemen terkecil ke posisi i
            int temp = data[minIndex];
            data[minIndex] = data[i];
            data[i] = temp;

            System.out.print("Lintasan " + (++z) + " : ");
            show();
        }
    }

    // ---------------------- INSERTION SORT ----------------------
    public void insertionSort() {
        int z = 0;
        for (int i = 1; i < n; i++) {
            int key = data[i];
            int j = i - 1;
            while (j >= 0 && data[j] > key) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;
            System.out.print("Lintasan " + (++z) + " : ");
            show();
        }
    }

    // ---------------------- SHOW DATA ----------------------
    public void show() {
        System.out.println(Arrays.toString(data));
    }

}

public class Sorting {
    public static void main(String[] args) {
        int[] array = {9, 2, 3, 4, 5, 6, 7, 8, 9};
        SortSearch ss = new SortSearch(array);

        System.out.println("Data awal:");
        ss.show();

        System.out.println("\n=== Bubble Sort ===");
        ss.bubbleSort();

        // Reset data untuk percobaan berikutnya
        int[] array2 = {9, 2, 3, 4, 5, 6, 7, 8, 9};
        ss = new SortSearch(array2);

        System.out.println("\n=== Selection Sort ===");
        ss.selectionSort();

        int[] array3 = {9, 2, 3, 4, 5, 6, 7, 8, 9};
        ss = new SortSearch(array3);

        System.out.println("\n=== Insertion Sort ===");
        ss.insertionSort();
    }
}

